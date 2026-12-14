package com.example.assignment1

fun reverseArray(list: MutableList<Int>): MutableList<Int>{
    val halfSize = list.size / 2
    for (i in 0 until halfSize){
        val temp: Int = list[i]
        list[i] = list[list.size - 1 - i]
        list[list.size - 1 - i] = temp
    }
    return list
}

fun main(){
    val list = mutableListOf<Int>(4,6,10,20,3,5,3,7,8,4,100)
    println(reverseArray(list))
}