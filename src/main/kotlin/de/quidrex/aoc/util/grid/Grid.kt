package de.quidrex.aoc.util.grid

class Grid<T> private constructor(
    val rowCount: Int,
    val colCount: Int,
    val rows: List<List<T>>,
) {
    companion object {
        fun booleanFromString(input: String, trueChar: Char): Grid<Boolean> {
            val lines = input.lines()

            val rowCount = lines.size
            val columnCount = lines.map { line -> line.length }.distinct().single()
            val rows = lines.map { line -> line.map { it == trueChar } }

            return Grid(rowCount, columnCount, rows)
        }
    }

    operator fun get(row: Int, col: Int): T =
        rows[row][col]

    operator fun get(point: Point): T =
        rows[point.y][point.x]

    fun getOrNull(point: Point): T? =
        if (point.y in 0..<rowCount && point.x in 0..colCount) {
            rows[point.y][point.x]
        } else {
            null
        }
}

fun Grid<Boolean>.isSet(point: Point): Boolean =
    point.y in 0..<rowCount && point.x in 0..colCount && rows[point.y][point.x]
