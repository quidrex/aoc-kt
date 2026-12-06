package de.quidrex.aoc.util.grid

class Grid<T> private constructor(
    val rowCount: Int,
    val colCount: Int,
    val rows: List<MutableList<T>>,
) {
    companion object {
        fun <T> empty(rowCount: Int, colCount: Int): Grid<T?> =
            Grid(
                rowCount,
                colCount,
                rows = MutableList(rowCount) {
                    MutableList(colCount) { null }
                }
            )

        fun booleanFromString(input: String, trueChar: Char): Grid<Boolean> {
            val lines = input.lines()

            val rowCount = lines.size
            val colCount = lines.map { line -> line.length }.distinct().single()
            val rows = lines.map { line -> line.mapTo(mutableListOf()) { it == trueChar } }

            return Grid(rowCount, colCount, rows)
        }
    }

    fun transpose(): Grid<T> = Grid(
        this.colCount,
        this.rowCount,
        (0..<this.colCount)
            .map { col -> (0..<this.rowCount).mapTo(mutableListOf()) { row -> this[row, col] } }
    )

    fun rotate(): Grid<T> = Grid(
        this.colCount,
        this.rowCount,
        (0..<this.colCount)
            .map { col -> (0..<this.rowCount).mapTo(mutableListOf()) { row -> this[this.rowCount - 1 - row, col] } }
    )

    operator fun get(row: Int, col: Int): T =
        rows[row][col]

    operator fun get(point: Point): T =
        rows[point.y][point.x]

    operator fun set(row: Int, col: Int, value: T) {
        rows[row][col] = value
    }

    operator fun set(point: Point, element: T) {
        rows[point.y][point.x] = element
    }

    fun getOrNull(point: Point): T? =
        if (point.y in 0..<rowCount && point.x in 0..colCount) {
            rows[point.y][point.x]
        } else {
            null
        }

    fun pointOf(element: T): Point? {
        for (row in 0..<rowCount) {
            for (col in 0..<colCount) {
                if (rows[row][col] == element) {
                    return Point(row, col)
                }
            }
        }

        return null
    }
}

fun Grid<Boolean>.isSet(point: Point): Boolean =
    point.y in 0..<rowCount && point.x in 0..colCount && rows[point.y][point.x]
