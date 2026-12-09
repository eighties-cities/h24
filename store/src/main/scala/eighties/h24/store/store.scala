package eighties.h24.store

/*
 * Copyright (C) 2026 Romain Reuillon
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */

import eighties.h24.types.*

type StoredMoveMatrix = org.mapdb.HTreeMap[(Location, TimeSlice), Cell]

object MoveMatrix:
  def getLocatedCells(timeSlice: MoveMatrix) =
    for
      (ts, matrix) <- timeSlice
      (l, c) <- getLocatedCellsFromCellMatrix(matrix)
    yield (ts, l, c)

  def getLocatedCellsFromCellMatrix(matrix: CellMatrix) =
    for
      (line, i) <- matrix.zipWithIndex
      (c, j) <- line.zipWithIndex
    yield ((i, j), c)

  def saveCell(moves: MoveMatrix, save: (TimeSlice, (Int, Int), Cell) => Unit): Unit =
    getLocatedCells(moves).foreach((t, l, cell) => save(t, l, cell))

  def save(moves: MoveMatrix, file: java.io.File) =
    file.getParentFile.mkdirs

    import org.mapdb.*
    val db = DBMaker.fileDB(file)
      .fileMmapEnableIfSupported() // Only enable mmap on supported platforms
      .fileMmapPreclearDisable() // Make mmap file faster
      .cleanerHackEnable().make

    val map = db.hashMap("moves").createOrOpen.asInstanceOf[HTreeMap[Any, Any]]

    def save(timeSlice: TimeSlice, location: (Int, Int), cell: Cell) = map.put((location, timeSlice), cell)

    MoveMatrix.saveCell(moves, save)
    db.close()


  def load(file: java.io.File): StoredMoveMatrix =
    import org.mapdb.*

    val thread = Thread.currentThread()
    val cl = thread.getContextClassLoader

    thread.setContextClassLoader(TimeSlice.getClass.getClassLoader)
    try
      val db = DBMaker.fileDB(file)
        .fileMmapEnableIfSupported() // Only enable mmap on supported platforms
        .fileMmapPreclearDisable() // Make mmap file faster
        .cleanerHackEnable()
        .fileLockDisable() // Do not lock file (pb since db not closed)
        .readOnly()
        .make

      db.hashMap("moves").createOrOpen.asInstanceOf[HTreeMap[(Location, TimeSlice), Cell]]
    finally thread.setContextClassLoader(cl)
