# 周笔记

1. 类型写在名字后面，如 name: String
2. 一切默认public
3. val表示只读，或者变量复制；var表示可变变量，可以赋值和修改
4. kotlin声明函数时，著构造函数加val/var就成为属性，如：Rgb(val r:Int, val g:Int, val b:Int)
5. when相当于switch，当穷尽检查时，可以没有else，也就是default；当没有穷尽时，需要添加else
6. kotlin的扩展函数写法更精简，直接省略static和参数，使用类型来扩展函数，函数为小驼峰
7. 学习了kotlin的部分LINQ使用，如排序sorted，倒序sortedDescending，其他方法没有怎么用，需要继续学习
8. 字符串转Int，使用toIntOrNull()，类似与int.TryParse，解析失败给null
9. 异步函数用suspend，不是async，直接使用函数fun，不用Task
10. 线程等待用delay，不用await Task.Delay
11. 还有测试用例的学习，标记@Test，不适用属性[Test]等
12. 同时测试用例中可以直接使用对应的方法