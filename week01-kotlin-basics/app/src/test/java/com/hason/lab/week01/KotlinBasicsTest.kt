package com.hason.lab.week01

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test
import kotlinx.coroutines.test.runTest

/**
 * Week 1 五道 Kotlin 练习题的测试。
 * 流程:先运行确认全红 → 实现 KotlinBasics.kt → 确认全绿。
 * 运行:gradlew test(或 AS 里右键 Run 'KotlinBasicsTest')
 */
class KotlinBasicsTest {

    // ---------- 练习 1:data class ----------

    @Test
    fun `data class equals - 同字段实例相等`() {
        val a = Product("齿轮", partId = "P-001", price = 12.5)
        val b = Product("齿轮", partId = "P-001", price = 12.5)
        assertEquals(a, b)
    }

    @Test
    fun `data class copy - 只改一个字段`() {
        val base = Product("齿轮", partId = "P-001", price = 12.5)
        val upgraded = base.copy(price = 15.0)
        assertEquals(15.0, upgraded.price, 1e-9)
        assertEquals("P-001", upgraded.partId)
        assertEquals("齿轮", base.price.let { base.name }) // 原实例未变
        assertEquals(12.5, base.price, 1e-9)
    }

    // ---------- 练习 2:sealed class + when ----------

    @Test
    fun `sealed when - 每个子类有独立描述`() {
        val parts = listOf(
            Part.Wheel(radiusMm = 55.0),
            Part.Gear(teeth = 32),
            Part.Bolt(lengthMm = 8.0, diameterMm = 3.0),
        )
        val descriptions = parts.map { describePart(it) }
        assertEquals(3, descriptions.toSet().size) // 三个描述互不相同
        assertEquals("轮子(直径 110.0mm)", descriptions[0])
        assertEquals("齿轮(32 齿)", descriptions[1])
        assertEquals("螺栓(8.0×3.0mm)", descriptions[2])
    }

    // ---------- 练习 3:扩展函数 ----------

    @Test
    fun `secondMax - 并列取同值`() {
        assertEquals(3, listOf(3, 1, 3).secondMax())
    }

    @Test
    fun `secondMax - 常规取第二`() {
        assertEquals(5, listOf(5, 1, 9, 3).secondMax())
        assertEquals(9, listOf(1, 9).secondMax())
    }

    @Test
    fun `secondMax - 不足两个元素抛异常`() {
        assertThrows(IllegalArgumentException::class.java) { listOf(7).secondMax() }
        assertThrows(IllegalArgumentException::class.java) { emptyList<Int>().secondMax() }
    }

    // ---------- 练习 4:挂起函数 ----------

    @Test
    fun `suspend fetchColor - 延迟后返回`() = runTest {
        val rgb = fetchColor()
        assertEquals(Rgb(0x2E, 0x86, 0xDE), rgb)
    }

    // ---------- 练习 5:集合管道 ----------

    @Test
    fun `管道 - 解析过滤排序`() {
        val input = listOf("42", "abc", "7", "", "13")
        assertEquals(listOf(7, 13, 42), parseSort(input))
    }

    @Test
    fun `管道 - 全部无效返回空`() {
        assertEquals(emptyList<Int>(), parseSort(listOf("x", "", "y")))
    }
}
