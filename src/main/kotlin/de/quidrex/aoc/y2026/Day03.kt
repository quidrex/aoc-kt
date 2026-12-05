package de.quidrex.aoc.y2026

import de.quidrex.aoc.Day
import de.quidrex.aoc.util.grid.Grid
import de.quidrex.aoc.util.grid.Point
import de.quidrex.aoc.util.grid.isSet

fun main() {
    Day03().run()
}

class Day03 : Day() {
    private fun parseInput(input: String): Grid<Boolean> =
        Grid.booleanFromString(input.trim(), '#')

    override fun solvePart1(input: String): String {
        val grid = parseInput(input)
        val count = countSquares(grid, includeDiagonal = false)
        return count.toString()
    }

    override fun solvePart2(input: String): String {
        val grid = parseInput(input)
        val count = countSquares(grid, includeDiagonal = true)
        return count.toString()
    }

    private fun countSquares(grid: Grid<Boolean>, includeDiagonal: Boolean): Int {
        var count = 0
        for (topY in 0..<grid.rowCount - 1) {
            for (leftX in 0..<grid.colCount - 1) {
                val point1 = Point(topY, leftX)
                if (!grid[point1]) {
                    continue
                }

                val lastBottomY = if (includeDiagonal) grid.rowCount - 1 else topY
                for (bottomY in topY..lastBottomY) {
                    for (rightX in leftX + 1..<grid.colCount) {
                        val point2 = Point(bottomY, rightX)
                        if (grid[point2] && isSquare(grid, point1, point2)) {
                            count++
                        }
                    }
                }
            }
        }

        return count
    }

    private fun isSquare(grid: Grid<Boolean>, point1: Point, point2: Point): Boolean {
        val diff = point2 - point1
        val point3 = Point(point1.y + diff.x, point1.x - diff.y)
        val point4 = Point(point2.y + diff.x, point2.x - diff.y)
        return grid.isSet(point3) && grid.isSet(point4)
    }
}
