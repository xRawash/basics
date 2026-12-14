package com.example.assignment1

fun getSecMin(mutableList: MutableList<Int>): Int{
    var min = mutableList[0]
    var secMin = mutableList[0]
    for (i in 1 until mutableList.size){
        if(mutableList[i] < min){
            secMin = min
            min = mutableList[i]
        } else if(mutableList[i] < secMin){
            secMin = mutableList[i]
        }
    }
    return secMin
}

fun main(){
    val list = mutableListOf<Int>(10,160,1,2,3,4,-5,-1,-3,0,-15,-11,-13)
    println(getSecMin(list))
}