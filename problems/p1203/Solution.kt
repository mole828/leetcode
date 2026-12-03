package p1203

/*
 * @lc app=leetcode id=1203 lang=kotlin
 *
 * [1203] Sort Items by Groups Respecting Dependencies
 *
 * https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/description/
 *
 * algorithms
 * Hard (65.99%)
 * Likes:    1951
 * Dislikes: 326
 * Total Accepted:    75.4K
 * Total Submissions: 112.5K
 * Testcase Example:  '8\n2\n[-1,-1,1,0,0,1,0,-1]\n[[],[6],[5],[6],[3,6],[],[],[]]'
 *
 * There are n items each belonging to zero or one of m groups where group[i]
 * is the group that the i-th item belongs to and it's equal to -1 if the i-th
 * item belongs to no group. The items and the groups are zero indexed. A group
 * can have no item belonging to it.
 * 
 * Return a sorted list of the items such that:
 * 
 * 
 * The items that belong to the same group are next to each other in the sorted
 * list.
 * There are some relations between these items where beforeItems[i] is a list
 * containing all the items that should come before the i-th item in the sorted
 * array (to the left of the i-th item).
 * 
 * 
 * Return any solution if there is more than one solution and return an empty
 * list if there is no solution.
 * 
 * 
 * Example 1:
 * 
 * 
 * 
 * 
 * Input: n = 8, m = 2, group = [-1,-1,1,0,0,1,0,-1], beforeItems =
 * [[],[6],[5],[6],[3,6],[],[],[]]
 * Output: [6,3,4,1,5,2,0,7]
 * 
 * 
 * Example 2:
 * 
 * 
 * Input: n = 8, m = 2, group = [-1,-1,1,0,0,1,0,-1], beforeItems =
 * [[],[6],[5],[6],[3],[],[4],[]]
 * Output: []
 * Explanation: This is the same as example 1 except that 4 needs to be before
 * 6 in the sorted list.
 * 
 * 
 * 
 * Constraints:
 * 
 * 
 * 1 <= m <= n <= 3 * 10^4
 * group.length == beforeItems.length == n
 * -1 <= group[i] <= m - 1
 * 0 <= beforeItems[i].length <= n - 1
 * 0 <= beforeItems[i][j] <= n - 1
 * i != beforeItems[i][j]
 * beforeItems[i] does not contain duplicates elements.
 * 
 * 
 */

// TODO

// @lc code=start
class Solution {
    fun sortItems(n: Int, m: Int, group: IntArray, beforeItems: List<List<Int>>): IntArray {
        // 无组物品各自成组，输出时按组整块拼接，同组自然相邻。
        val g = IntArray(n)
        var groupCount = m
        for (i in 0 until n) g[i] = if (group[i] == -1) groupCount++ else group[i]

        val itemAdj = Array(n) { ArrayList<Int>() }
        val itemIn = IntArray(n)
        val groupAdj = Array(groupCount) { ArrayList<Int>() }
        val groupIn = IntArray(groupCount)
        for (v in 0 until n) {
            for (u in beforeItems[v]) { // u 在 v 前面
                if (g[u] == g[v]) {
                    itemAdj[u].add(v)
                    itemIn[v]++
                } else {
                    groupAdj[g[u]].add(g[v])
                    groupIn[g[v]]++
                }
            }
        }

        // nodes 是本次要排序的点。组内边、组间边已分开，互不干扰。
        fun topo(adj: Array<out List<Int>>, indeg: IntArray, nodes: List<Int>): IntArray? {
            val q = ArrayDeque<Int>()
            for (x in nodes) if (indeg[x] == 0) q.add(x)
            val order = IntArray(nodes.size)
            var size = 0
            while (q.isNotEmpty()) {
                val u = q.removeFirst()
                order[size++] = u
                for (v in adj[u]) if (--indeg[v] == 0) q.add(v)
            }
            return if (size == nodes.size) order else null
        }

        val members = Array(groupCount) { ArrayList<Int>() }
        for (i in 0 until n) members[g[i]].add(i)

        val groupOrder = topo(groupAdj, groupIn, List(groupCount) { it }) ?: return IntArray(0)
        val ans = IntArray(n)
        var p = 0
        for (grp in groupOrder) {
            val items = topo(itemAdj, itemIn, members[grp]) ?: return IntArray(0)
            for (item in items) ans[p++] = item
        }
        return ans
    }
}
// @lc code=end

