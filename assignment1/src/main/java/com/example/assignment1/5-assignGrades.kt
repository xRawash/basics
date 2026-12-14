package com.example.assignment1

fun assignGrades(marks: MutableList<Int>) {
    val bestMark = marks.max()
    for(i in marks.indices) {
        if (marks[i] >= bestMark -10){
            println("Student ${i+1} score is 40 and grade is A")
        } else if (marks[i] >= bestMark -20){
            println("Student ${i + 1} score is 40 and grade is B")
        } else if (marks[i] >= bestMark -30){
            println("Student ${i + 1} score is 40 and grade is C")
        } else if (marks[i] >= bestMark -40){
            println("Student ${i + 1} score is 40 and grade is D")
        } else {
            println("Student ${i + 1} score is 40 and grade is F")
        }
    }
}


fun main(){
    val list = mutableListOf<Int>(10,160,1,2,3,4,-5,-1,-3,0,-15,-11,-13)
    assignGrades(list)
}