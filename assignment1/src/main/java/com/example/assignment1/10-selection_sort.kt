package com.example.assignment1

fun selectionSort(list: MutableList<Int>): MutableList<Int>{
    for (i in 0 until list.size - 1){
        var minIndex = i
        for (j in i + 1 until list.size){
            if (list[j] < list[minIndex]){
                minIndex = j
            }
        }
        val temp = list[i]
        list[i] = list[minIndex]
        list[minIndex] = temp
    }
    return list
}

fun main(){
    val list = mutableListOf<Int>(4,6,10,20,3,5,3,7,8,4,20,10,8,150,300)
    println(selectionSort(list))
}