package de.quidrex.aoc.y2026

import de.quidrex.aoc.Day

fun main() {
    Day05().run()
}

typealias Button = (Int) -> Int
typealias Microwave = List<Button>

class Day05 : Day() {
    private fun parseInput(input: String): Microwave =
        input.trim().split(' ').map(::buttonFromString)

    private fun buttonFromString(buttonString: String): Button {
        val buttonFactoryByRegex = mapOf<Regex, (List<String>) -> Button>(
            Regex("""\[(\d)]""") to { groups ->
                val digit = groups[1].toInt();
                { it * 10 + digit }
            },
            Regex("""\[\*(\d)]""") to { groups ->
                val digit = groups[1].toInt();
                { it * digit }
            },
            Regex("""\[/(\d)]""") to { groups ->
                val digit = groups[1].toInt();
                { it / digit }
            },
            Regex("""\[(\d)->(\d)]""") to { groups ->
                val fromChar = groups[1][0]
                val toChar = groups[2][0];
                { it.toString().replace(fromChar, toChar).toInt() }
            },
            Regex("""\[oct]""") to { _ ->
                { it.toString(8).toInt() }
            },
            Regex("""\[bksp]""") to { _ ->
                { it / 10 }
            }
        )

        return buttonFactoryByRegex.entries.firstNotNullOf { (regex, factory) ->
            regex.matchEntire(buttonString)?.let { factory(it.groupValues) }
        }
    }

    override fun solvePart1(input: String): String {
        val microwave = parseInput(input)

        val values = mutableSetOf(0)

        for (button1 in microwave) {
            val value1 = button1(0)
            values.add(value1)
            for (button2 in microwave) {
                val value2 = button2(value1)
                values.add(value2)
                for (button3 in microwave) {
                    val value3 = button3(value2)
                    values.add(value3)
                }
            }
        }

        return values.sum().toString()
    }

    override fun solvePart2(input: String): String {
        val microwave = parseInput(input)

        val values = mutableSetOf(0)
        val unvisitedValues = ArrayDeque<Int>().apply { addLast(0) }

        while (unvisitedValues.isNotEmpty()) {
            val value = unvisitedValues.removeFirst()
            for (button in microwave) {
                val nextValue = button(value)
                if (nextValue < 10000 && values.add(nextValue)) {
                    unvisitedValues.addLast(nextValue)
                }
            }
        }

        return values.sum().toString()
    }
}
