package com.example.assignment1

fun getDistinctNumbers(list: MutableList<Int>){
    val distinctList = mutableListOf<Int>()
    for (i in list){
        if (!distinctList.contains(i)){
            distinctList.add(i)
        }
    }
    println("The number of distinct numbers is: ${distinctList.size}")
    println("The distinct numbers are: $distinctList")
}

fun main(){
    val list = mutableListOf<Int>(4,6,10,20,3,5,3,7,8,4,20,10,8,150,300)
    getDistinctNumbers(list)
}