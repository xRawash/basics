package com.example.assignment1

fun containsValue (list: MutableList<Int>, value: Int) {
    for (i in list){
        if (i == value){
            println("Yes")
            return
        }
    }
    println("No")
}

fun main(){
    val list = mutableListOf<Int>(10,160,1,2,3,4,-5,-1,-3,0,-15,-11,-13)
    containsValue(list, -6)
}