package com.hason.lab.week01

/**
 * Week 1 练习题实现文件。
 * 当前状态:桩(stub)——全部 TODO(),可编译,测试全红。
 * 你的任务:逐个把 TODO() 换成真实实现,让 KotlinBasicsTest 全绿。
 *
 * 签名(不要改,测试依赖它们):
 *  - data class Product(name: String, partId: String, price: Double)
 *  - sealed class Part { Wheel(radiusMm) / Gear(teeth) / Bolt(lengthMm, diameterMm) }
 *  - fun describePart(part: Part): String —— when 分派,不加 else(享受穷尽检查)
 *  - fun List<Int>.secondMax(): Int
 *  - suspend fun fetchColor(): Rgb
 *  - fun parseSort(input: List<String>): List<Int>
 */

data class Rgb(val r: Int, val v: Int, val b: Int)

// ---------- 练习 1 ----------

data class Product(
    val name: String,
    val partId: String,
    val price: Double,
)

// ---------- 练习 2 ----------

sealed class Part {
    data class Wheel(val radiusMm: Double) : Part()
    data class Gear(val teeth: Int) : Part()
    data class Bolt(val lengthMm: Double, val diameterMm: Double) : Part()
}

fun describePart(part: Part): String = TODO("练习 2:用 when 对 part 分派,返回测试要求的中文描述")

// ---------- 练习 3 ----------

fun List<Int>.secondMax(): Int = TODO("练习 3:返回第二大的值,不足两个元素抛 IllegalArgumentException")

// ---------- 练习 4 ----------

suspend fun fetchColor(): Rgb = TODO("练习 4:delay(100) 后返回 Rgb(0x2E, 0x86, 0xDE)")

// ---------- 练习 5 ----------

fun parseSort(input: List<String>): List<Int> = TODO("练习 5:toIntOrNull 过滤 null,升序返回")
