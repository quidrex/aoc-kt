package de.quidrex.aoc.util.grid

data class Point(
    val y: Int,
    val x: Int
) {
    operator fun minus(other: Point): Vector =
        Vector(y - other.y, x - other.x)

    operator fun plus(other: Vector): Point =
        Point(y + other.y, x + other.x)
}
