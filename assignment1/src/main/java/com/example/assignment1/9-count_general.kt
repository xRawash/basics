package com.example.assignment1

fun getDistinct(list: MutableList<Int>): MutableList<Int>{
    val distinctList = mutableListOf<Int>()
    for (i in list){
        if (!distinctList.contains(i)){
            distinctList.add(i)
        }
    }
    return distinctList
}

fun countGeneral (list: MutableList<Int>){
    val distinctList = getDistinct(list)
    for (distinct in distinctList) {
        var count = 0
        for (num in list) {
            if (num == distinct) count++
        }
        println("$distinct->$count")
    }
}

fun main(){
    val list = mutableListOf<Int>(4,6,10,20,3,5,3,7,8,4,20,10,8,150,300)
    countGeneral(list)
}