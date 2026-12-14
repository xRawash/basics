package com.example.assignment1

fun getMin(mutableList: MutableList<Int>): Int{
    var min = mutableList[0]
    for (i in 1 until mutableList.size){
        if(mutableList[i] < min){
            min = mutableList[i]
        }
    }
    return min
}

fun main(){
    val list = mutableListOf<Int>(10,160,1,2,3,4,-5,-1,-3,0,-11)
    println(getMin(list))
}