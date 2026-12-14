package com.example.assignment1

fun calculateEven (list: MutableList<Int>): Int{
    var sum = 0
    for (i in list) {
        if (i % 2 == 0) {
            sum += i
        }
    }
    return sum
}

fun main(){
    val list = mutableListOf<Int>(10,160,1,2,3,4,-5,-1,-3,0,-15,-11,-13)
    println(calculateEven(list))
}