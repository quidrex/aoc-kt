package de.quidrex.aoc.y2026

import de.quidrex.aoc.Day
import de.quidrex.aoc.util.previousOrLast

fun main() {
    Day02().run()
}

enum class Waypoint(
    val char: Char
) {
    RED('r'),
    ORANGE('o'),
    YELLOW('y'),
    GREEN('g'),
    BLUE('b'),
    VIOLET('v')
}

class Day02 : Day() {
    private fun parseInput(input: String): List<Waypoint> =
        input.trim().map { char -> Waypoint.entries.single { it.char == char } }

    override fun solvePart1(input: String): String {
        val program = parseInput(input)

        var currentWaypoint = Waypoint.RED
        var traveledDistance = 0

        for (nextWaypoint in program) {
            traveledDistance += distanceBetween(currentWaypoint, nextWaypoint)
            currentWaypoint = nextWaypoint
        }

        return traveledDistance.toString()
    }

    override fun solvePart2(input: String): String {
        val program = parseInput(input)

        val countByWaypoint = program.groupingBy { it }.eachCountTo(mutableMapOf())
        var currentWaypoint = Waypoint.RED
        var traveledDistance = 0

        while (countByWaypoint.isNotEmpty()) {
            var nextWaypoint = currentWaypoint
            while (!countByWaypoint.containsKey(nextWaypoint)) {
                nextWaypoint = nextWaypoint.previousOrLast()
            }

            traveledDistance += distanceBetween(currentWaypoint, nextWaypoint)
            traveledDistance += Waypoint.entries.size * (countByWaypoint.remove(nextWaypoint)!! - 1)

            currentWaypoint = nextWaypoint
        }

        return traveledDistance.toString()
    }

    private fun distanceBetween(currentWaypoint: Waypoint, nextWaypoint: Waypoint): Int =
        if (nextWaypoint.ordinal <= currentWaypoint.ordinal) {
            Waypoint.entries.size - (currentWaypoint.ordinal - nextWaypoint.ordinal)
        } else {
            nextWaypoint.ordinal - currentWaypoint.ordinal
        }
}
