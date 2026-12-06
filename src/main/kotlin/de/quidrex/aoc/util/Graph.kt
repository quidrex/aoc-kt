package de.quidrex.aoc.util

import java.util.*

class Graph(
    var nodes: MutableMap<Int, MutableSet<Int>>
) {
    private data class DijkstraNode(
        var distance: Int,
        var previousNodeId: Int?,
    )

    fun toUndirected(): Graph {
        val undirectedNodes = mutableMapOf<Int, MutableSet<Int>>()
        for ((nodeId, edges) in nodes) {
            for (targetId in edges) {
                (undirectedNodes.getOrPut(nodeId) { mutableSetOf() }).add(targetId)
                (undirectedNodes.getOrPut(targetId) { mutableSetOf() }).add(nodeId)
            }
        }

        return Graph(undirectedNodes)
    }

    fun removeNode(nodeId: Int) {
        nodes.remove(nodeId)
        for (edges in nodes.values) {
            edges.remove(nodeId)
        }
    }

    fun shortestPathBetween(sourceNodeId: Int, targetNodeId: Int): List<Int> {
        val dijkstraNodes = dijkstra(sourceNodeId, targetNodeId)

        return buildList {
            add(targetNodeId)
            var currentDijkstraNode = dijkstraNodes[targetNodeId]!!
            do {
                val previousNodeId = currentDijkstraNode.previousNodeId!!
                add(previousNodeId)
                currentDijkstraNode = dijkstraNodes[previousNodeId]!!
            } while (previousNodeId != sourceNodeId)
        }.reversed()
    }

    private fun dijkstra(sourceNodeId: Int, targetNodeId: Int?): Map<Int, DijkstraNode> {
        data class QueueNode(
            val nodeId: Int,
            var distance: Int,
        )

        val dijkstraNodes = this.nodes.keys.associateWithTo(mutableMapOf()) { DijkstraNode(Int.MAX_VALUE, null) }
        dijkstraNodes[sourceNodeId]!!.distance = 0

        val queue = PriorityQueue<QueueNode>(compareBy { it.distance })
        queue.addAll(dijkstraNodes.map { (nodeId, dijkstraNode) -> QueueNode(nodeId, dijkstraNode.distance) })

        while (queue.isNotEmpty()) {
            val queueNode = queue.poll()
            val currentNodeId = queueNode.nodeId

            if (currentNodeId == targetNodeId) {
                break
            }

            val currentDijkstraNode = dijkstraNodes[currentNodeId]!!
            if (queueNode.distance != currentDijkstraNode.distance) {
                continue
            }

            for (targetNodeId in this.nodes[currentNodeId]!!) {
                val distance = queueNode.distance + 1
                val targetDijkstraNode = dijkstraNodes[targetNodeId]!!
                if (distance < targetDijkstraNode.distance) {
                    targetDijkstraNode.distance = distance
                    targetDijkstraNode.previousNodeId = currentNodeId
                    queue.add(QueueNode(targetNodeId, distance))
                }
            }
        }

        return dijkstraNodes
    }
}
