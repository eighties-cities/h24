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


type Coordinate = (Double, Double)
type Location = (Int, Int)

type AggregatedAge = Byte
type Sex = Byte
type AggregatedEducation = Byte

case class AggregatedSocialCategory(
  age: AggregatedAge,
  sex: Sex,
  education: AggregatedEducation)



object TimeSlice:
  def fromHours(from: Int, to: Int): TimeSlice = new TimeSlice(from * 60, to * 60)

  lazy val night: TimeSlice = timeSlices(0)
  lazy val day: TimeSlice = timeSlices(1)
  lazy val evening: TimeSlice = timeSlices(2)

  val timeSlices = Vector(
    TimeSlice.fromHours(0, 8),
    TimeSlice.fromHours(8, 16),
    TimeSlice.fromHours(16, 24)
  )


case class TimeSlice(from: Int, to: Int):
  def length: Int = to - from
  override def toString = s"${from}_$to"

case class Move(locationIndex: Short, ratio: Float)

type MoveMatrix = Vector[(TimeSlice, CellMatrix)]
type CellMatrix = Array[Array[Cell]]
type Cell = Map[AggregatedSocialCategory, Array[Move]]
