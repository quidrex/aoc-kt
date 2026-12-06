package de.quidrex.aoc

data class DaySpec(
    val part1: PartSpec?,
    val part2: PartSpec?,
)

data class PartSpec(
    val input: String,
    val result: String,
)
