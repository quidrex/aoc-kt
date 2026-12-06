package de.quidrex.aoc

import tools.jackson.dataformat.yaml.YAMLAnchorReplayingFactory
import tools.jackson.dataformat.yaml.YAMLMapper
import tools.jackson.module.kotlin.kotlinModule

abstract class Day {
    abstract fun solvePart1(input: String): String
    abstract fun solvePart2(input: String): String

    fun run() {
        val objectMapper = YAMLMapper
            .builder(YAMLAnchorReplayingFactory())
            .addModule(kotlinModule())
            .build()
        val basePath = this::class.simpleName?.lowercase()

        val spec = objectMapper.readValue(readResource("$basePath-spec.yml"), DaySpec::class.java)
        val input = readResource("$basePath-input.txt")

        if (spec.part1 != null) {
            val part1TestResult = solvePart1(spec.part1.input)
            println("Part 1 Test: ${formatTestResult(part1TestResult, spec.part1.result)}")
            if (part1TestResult != spec.part1.result) {
                return
            }
        }

        val part1RealResult = solvePart1(input)
        println("Part 1 Real: $part1RealResult")

        if (spec.part2 != null) {
            val part2TestResult = solvePart2(spec.part2.input)
            println("Part 2 Test: ${formatTestResult(part2TestResult, spec.part2.result)}")
            if (part2TestResult != spec.part2.result) {
                return
            }
        }

        val part2RealResult = solvePart2(input)
        println("Part 2 Real: $part2RealResult")
    }

    private fun formatTestResult(actual: String, expected: String) =
        if (actual == expected) {
            "$actual \u001b[1;32m==\u001b[0m $expected"
        } else {
            "$actual \u001b[1;31m!=\u001b[0m $expected"
        }

    private fun readResource(path: String): String {
        this::class.java
            .getResourceAsStream(path)!!
            .bufferedReader()
            .use { reader ->
                return reader.readText()
            }
    }
}