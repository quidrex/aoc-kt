package de.quidrex.aoc.y2026

import de.quidrex.aoc.Day

fun main() {
    Day04().run()
}

enum class Color(
    val char: Char
) {
    RED('r'),
    ORANGE('o'),
    YELLOW('y'),
    GREEN('g'),
    BLUE('b'),
    VIOLET('v'),
    UNKNOWN('?'),
}

class Day04 : Day() {
    private fun parseInput(input: String): List<List<Color>> =
        input.trim().lines().map { line ->
            line.trim().map { char -> Color.entries.single { it.char == char } }
        }

    override fun solvePart1(input: String): String {
        val barcodes = parseInput(input)
        val count = barcodes.sumOf { barcode -> findShortestProgramLength(barcode) }
        return count.toString()
    }

    override fun solvePart2(input: String): String {
        val barcode = parseInput(input).flatten()
        val count = findShortestProgramLength(barcode)
        return count.toString()
    }

    private fun findShortestProgramLength(expectedBarcode: List<Color>): Int {
        var programLength = 1

        do {
            val isValid = (0..<programLength).all { programIndex ->
                expectedBarcode.filterIndexed { barcodeIndex, color ->
                    barcodeIndex % programLength == programIndex && color != Color.UNKNOWN
                }.distinct().size <= 1
            }

            if (isValid) {
                return programLength
            }

            programLength++
        } while (true)
    }
}
