package de.quidrex.aoc.y2026

import de.quidrex.aoc.Day
import de.quidrex.aoc.util.SortOrder
import de.quidrex.aoc.util.productOf
import de.quidrex.aoc.util.sortedBy

fun main() {
    Day01().run()
}

class Day01 : Day() {
    override fun solvePart1(input: String): String =
        solve(input, SortOrder.Desc)

    override fun solvePart2(input: String): String =
        solve(input, SortOrder.Asc)

    private fun parseInput(input: String): List<Int> =
        input.trim().lines().map { line -> line.toInt() }

    private fun solve(input: String, sortOrder: SortOrder): String {
        val ids = parseInput(input)

        val idProduct = ids
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedBy(sortOrder) { it.value }
            .take(3)
            .productOf { it.key }

        return idProduct.toString()
    }
}
