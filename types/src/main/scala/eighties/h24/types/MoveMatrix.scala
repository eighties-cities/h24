package eighties.h24.types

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

case class TimeSlice(from: Int, to: Int):
  def length: Int = to - from
  override def toString = s"${from}_$to"

case class Move(locationIndex: Short, ratio: Float)

type MoveMatrix = Vector[(TimeSlice, CellMatrix)]
type CellMatrix = Array[Array[Cell]]
type Cell = Map[AggregatedSocialCategory, Array[Move]]
