package p3500

import java.util.PriorityQueue

/*
 * @lc app=leetcode id=3500 lang=kotlin
 *
 * [3500] Minimum Cost to Divide Array Into Subarrays
 *
 * https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays/description/
 *
 * algorithms
 * Hard (28.33%)
 * Likes:    99
 * Dislikes: 14
 * Total Accepted:    8.8K
 * Total Submissions: 23.8K
 * Testcase Example:  '[3,1,4]\n[4,6,6]\n1'
 *
 * You are given two integer arrays, nums and cost, of the same size, and an
 * integer k.
 * 
 * You can divide nums into subarrays. The cost of the i^th subarray consisting
 * of elements nums[l..r] is:
 * 
 * 
 * (nums[0] + nums[1] + ... + nums[r] + k * i) * (cost[l] + cost[l + 1] + ... +
 * cost[r]).
 * 
 * 
 * Note that i represents the order of the subarray: 1 for the first subarray,
 * 2 for the second, and so on.
 * 
 * Return the minimum total cost possible from any valid division.
 * 
 * 
 * Example 1:
 * 
 * 
 * Input: nums = [3,1,4], cost = [4,6,6], k = 1
 * 
 * Output: 110
 * 
 * Explanation:
 * The minimum total cost possible can be achieved by dividing nums into
 * subarrays [3, 1] and [4].
 * 
 * 
 * The cost of the first subarray [3,1] is (3 + 1 + 1 * 1) * (4 + 6) = 50.
 * The cost of the second subarray [4] is (3 + 1 + 4 + 1 * 2) * 6 = 60.
 * 
 * 
 * 
 * Example 2:
 * 
 * 
 * Input: nums = [4,8,5,1,14,2,2,12,1], cost = [7,2,8,4,2,2,1,1,2], k = 7
 * 
 * Output: 985
 * 
 * Explanation:
 * The minimum total cost possible can be achieved by dividing nums into
 * subarrays [4, 8, 5, 1], [14, 2, 2], and [12, 1].
 * 
 * 
 * The cost of the first subarray [4, 8, 5, 1] is (4 + 8 + 5 + 1 + 7 * 1) * (7
 * + 2 + 8 + 4) = 525.
 * The cost of the second subarray [14, 2, 2] is (4 + 8 + 5 + 1 + 14 + 2 + 2 +
 * 7 * 2) * (2 + 2 + 1) = 250.
 * The cost of the third subarray [12, 1] is (4 + 8 + 5 + 1 + 14 + 2 + 2 + 12 +
 * 1 + 7 * 3) * (1 + 2) = 210.
 * 
 * 
 * 
 * 
 * Constraints:
 * 
 * 
 * 1 <= nums.length <= 1000
 * cost.length == nums.length
 * 1 <= nums[i], cost[i] <= 1000
 * 1 <= k <= 1000
 * 
 * 
 */

// @lc code=start
class Solution {
    /*
     * (nums[0] + nums[1] + ... + nums[r-1] + nums[r] + k * 1) * (cost[l] + cost[l+1] + ... + cost[r-1] + cost[r])
     * (nums[0] + nums[1] + ... + nums[r-1]           + k * 1) * (cost[l] + cost[l+1] + ... + cost[r-1] )
     * diff = cost[r] * (nums[0]+...+nums[r]+k*cutTime) + nums[r]*(cost[l]+cost[l+1]+...+cost[r-1])
     */
    private data class State(
        val cutTime: Int,
        val left: Int,
        val right: Int,
        val sum: Long,
    )
    @Deprecated("TLE/MLE: O(n^3) state space", replaceWith = ReplaceWith("minimumCost(nums, cost, k)"))
    fun minimumCost0(nums: IntArray, cost: IntArray, k: Int): Long {
        val n = nums.size
        val numSumArray = LongArray(n + 1)
        nums.forEachIndexed { i, v -> numSumArray[i + 1] = numSumArray[i] + v }
        val costSumArray = LongArray(n + 1)
        cost.forEachIndexed { i, v -> costSumArray[i + 1] = costSumArray[i] + v }

        fun encode(cutTime: Int, left: Int, right: Int): Long =
            (cutTime.toLong() shl 22) or (left.toLong() shl 11) or right.toLong()

        val dist = HashMap<Long, Long>()
        val start = State(1, 0, 0, 0L)
        dist[encode(1, 0, 0)] = 0L

        val que = PriorityQueue<State>(
            compareBy<State> { it.sum }
        ).apply { add(start) }

        while (que.isNotEmpty()) {
            val state = que.poll()!!
            val key = encode(state.cutTime, state.left, state.right)
            if (state.sum > dist.getOrDefault(key, Long.MAX_VALUE)) continue

            if (state.right == n) return state.sum

            state.run {
                // window step in
                val diffSum = cost[right].toLong() * (numSumArray[right + 1] + k.toLong() * cutTime) +
                    nums[right].toLong() * (costSumArray[right] - costSumArray[left])
                val nextRight = right + 1
                val nextSum = sum + diffSum
                val nextKey = encode(cutTime, left, nextRight)
                if (nextSum < dist.getOrDefault(nextKey, Long.MAX_VALUE)) {
                    dist[nextKey] = nextSum
                    que.add(state.copy(right = nextRight, sum = nextSum))
                }
            }

            state.run {
                // window cut
                if (right > left) {
                    val nextCutTime = cutTime + 1
                    val nextKey = encode(nextCutTime, right, right)
                    if (sum < dist.getOrDefault(nextKey, Long.MAX_VALUE)) {
                        dist[nextKey] = sum
                        que.add(state.copy(left = right, cutTime = nextCutTime))
                    }
                }
            }
        }

        error("?")
    }

    /*
     * 费用提前计算（贡献法）：
     * 第 i 段 [l, r] 的代价为 (P[r+1] + k * i) * (C[r+1] - C[l])
     * 其中 k * i 部分：第 1 段算 1 次，第 2 段算 2 次，...，第 m 段算 m 次。
     * 等价于每新开一段 [l, r]，就给后缀 [l, n-1] 的 cost 统一加一次 k，即 k * (C[n] - C[l])。
     * 消去段号 i 后，一维 DP 转移：
     * dp[r+1] = min_{0 <= l <= r} (dp[l] + P[r+1] * (C[r+1] - C[l]) + k * (C[n] - C[l]))
     */
    fun minimumCost(nums: IntArray, cost: IntArray, k: Int): Long {
        val n = nums.size
        val numSum = LongArray(n + 1)
        val costSum = LongArray(n + 1)
        for (i in 0 until n) {
            numSum[i + 1] = numSum[i] + nums[i]
            costSum[i + 1] = costSum[i] + cost[i]
        }

        val totalCost = costSum[n]
        val kLong = k.toLong()
        // dp[i]：划分前缀 nums[0 until i] 的最小代价（含已开各段对后缀的 k 贡献）
        val dp = LongArray(n + 1) { Long.MAX_VALUE }
        dp[0] = 0L

        for (r in 0 until n) {
            val prefixNum = numSum[r + 1]
            val prefixCost = costSum[r + 1]
            var best = Long.MAX_VALUE
            for (l in 0..r) {
                val segCost = prefixNum * (prefixCost - costSum[l]) + kLong * (totalCost - costSum[l])
                val candidate = dp[l] + segCost
                if (candidate < best) best = candidate
            }
            dp[r + 1] = best
        }

        return dp[n]
    }
}
// @lc code=end

