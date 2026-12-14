package com.example.assignment1

fun analyzeScores (marks: MutableList<Int>){
    val average = marks.average()
    var aboveAverage = 0
    var belowAverage = 0
    var equalAverage = 0
    for (i in marks){
        if (i > average){
            aboveAverage++
        } else if (i < average){
            belowAverage++
        } else {
            equalAverage++
        }
    }
    println("Above average: $aboveAverage")
    println("Below average: $belowAverage")
    println("Equal average: $equalAverage")
}

fun main(){
    val list = mutableListOf<Int>(4,6,10,20,3,5,3,7,8,4)
    analyzeScores(list)
}