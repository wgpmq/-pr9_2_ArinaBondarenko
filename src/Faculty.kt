package Exam
class Faculty (var name: String){
    fun check(abriturent: Abriturent): Boolean {
        val avg = abriturent.average()

        if (avg >= 70)
            return true
         else
            return false

    }
}