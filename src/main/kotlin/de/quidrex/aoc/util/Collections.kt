package de.quidrex.aoc.util

inline fun <T> Iterable<T>.productOf(selector: (T) -> Int): Int =
    this.fold(1) { acc, elem -> acc * selector(elem) }

enum class SortOrder {
    Asc,
    Desc
}

inline fun <T, R : Comparable<R>> Iterable<T>.sortedBy(order: SortOrder, crossinline selector: (T) -> R?): List<T> =
    when (order) {
        SortOrder.Asc -> sortedBy(selector)
        SortOrder.Desc -> sortedByDescending(selector)
    }
