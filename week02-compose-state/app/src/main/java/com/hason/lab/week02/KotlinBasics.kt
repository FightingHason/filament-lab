package com.hason.lab.week02

import kotlinx.coroutines.delay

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

fun describePart(part: Part): String {
    return when (part) {
        is Part.Wheel -> "轮子(直径 ${part.radiusMm * 2}mm)"
        is Part.Gear -> "齿轮(${part.teeth} 齿)"
        is Part.Bolt -> "螺栓(${part.lengthMm}×${part.diameterMm}mm)"
    }
}

// ---------- 练习 3 ----------
fun List<Int>.secondMax(): Int {
    if (this.size < 2) throw IllegalArgumentException()
    return this.sortedDescending()[1]
}

// ---------- 练习 4 ----------
suspend fun fetchColor(): Rgb {
    delay(100)
    return Rgb(0x2E, 0x86, 0xDE)
}

// ---------- 练习 5 ----------
fun parseSort(input: List<String>): List<Int> {
    return input.mapNotNull { it.toIntOrNull() }.sorted()
}
