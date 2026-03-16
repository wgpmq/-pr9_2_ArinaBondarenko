package Exam
open class Abriturent(var name: String)
{
    var grade1: Int = 0
    var grade2: Int = 0

    fun average(): Double{
        return (grade1 + grade2) / 2.0
    }
}