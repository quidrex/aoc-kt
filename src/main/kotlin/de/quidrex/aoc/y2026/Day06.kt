package de.quidrex.aoc.y2026

import de.quidrex.aoc.Day
import de.quidrex.aoc.util.Graph
import de.quidrex.aoc.util.grid.Grid
import de.quidrex.aoc.util.grid.Point
import kotlin.math.sqrt

fun main() {
    Day06().run()
}

class Day06 : Day() {
    private fun parseInput(input: String): Graph =
        Graph(nodes = input.trim().lines().associateTo(mutableMapOf()) { line ->
            val lineSplit = line.trim().split('-')
            val id = lineSplit[0].toInt()
            id to lineSplit[1].split(',').mapTo(mutableSetOf()) { it.toInt() }
        })

    override fun solvePart1(input: String): String {
        val graph = parseInput(input).toUndirected()
        val grid = buildNodeIdGrid(graph)
        val gridCenterIdx = grid.rowCount / 2
        val centerNodeId = grid[gridCenterIdx, gridCenterIdx]

        return centerNodeId.toString()
    }

    override fun solvePart2(input: String): String {
        val graph = parseInput(input).toUndirected()
        val baseGrid = buildNodeIdGrid(graph)

        val possibleGrids = mutableListOf(baseGrid)
        possibleGrids.add(possibleGrids[0].rotate())
        possibleGrids.add(possibleGrids[1].rotate())
        possibleGrids.add(possibleGrids[2].rotate())
        possibleGrids.add(possibleGrids[0].transpose())
        possibleGrids.add(possibleGrids[1].transpose())
        possibleGrids.add(possibleGrids[2].transpose())
        possibleGrids.add(possibleGrids[3].transpose())

        val pointOf2026 = possibleGrids.firstNotNullOf { grid ->
            val pointOf1 = grid.pointOf(1)!!
            val pointOf2 = grid.pointOf(2)!!
            val pointOf3 = grid.pointOf(3)!!

            val offset = Point(30, 47) - pointOf1
            if (pointOf2 + offset == Point(59, 29) && pointOf3 + offset == Point(35, 56)) {
                grid.pointOf(2026)!! + offset
            } else {
                null
            }
        }

        return "${pointOf2026.x},${pointOf2026.y}"
    }

    fun buildNodeIdGrid(graph: Graph): Grid<Int?> {
        val gridSize = sqrt(graph.nodes.size.toDouble()).toInt()
        val grid = Grid.empty<Int>(gridSize, gridSize)

        val cornerNodeIds = graph.nodes.filter { (_, edges) -> edges.size == 2 }.keys.toList()
        val topLeftNodeId = cornerNodeIds[0]
        grid[0, 0] = topLeftNodeId

        val topLeftNodeTargetNodeIds = graph.nodes[topLeftNodeId]!!.toList()
        var currentTopRightNodeId = topLeftNodeTargetNodeIds[0]
        var currentBottomLeftNodeId = topLeftNodeTargetNodeIds[1]
        graph.removeNode(topLeftNodeId)

        for (currentSubgridLastIdx in 1..<gridSize) {
            val path = graph.shortestPathBetween(currentTopRightNodeId, currentBottomLeftNodeId)

            val pathIterator = path.iterator()
            for (rowIdx in 0..currentSubgridLastIdx) {
                grid[rowIdx, currentSubgridLastIdx] = pathIterator.next()
            }
            for (colIdx in currentSubgridLastIdx - 1 downTo 0) {
                grid[currentSubgridLastIdx, colIdx] = pathIterator.next()
            }

            if (currentSubgridLastIdx == gridSize - 1) {
                break
            }

            currentTopRightNodeId = graph.nodes[currentTopRightNodeId]!!
                .single { targetNodeId -> targetNodeId != path[1] }
            currentBottomLeftNodeId = graph.nodes[currentBottomLeftNodeId]!!
                .single { targetNodeId -> targetNodeId != path[path.size - 2] }

            for (pathNodeId in path) {
                graph.removeNode(pathNodeId)
            }
        }

        return grid
    }
}
