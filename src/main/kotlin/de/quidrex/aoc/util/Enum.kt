package de.quidrex.aoc.util

import kotlin.enums.enumEntries

inline fun <reified E : Enum<E>> Enum<E>.nextOrFirst() =
    enumEntries<E>().let { entries ->
        if (ordinal == entries.size) {
            entries.first()
        } else {
            entries[ordinal + 1]
        }
    }

inline fun <reified E : Enum<E>> Enum<E>.previousOrLast() =
    enumEntries<E>().let { entries ->
        if (ordinal == 0) {
            entries.last()
        } else {
            entries[ordinal - 1]
        }
    }
