package Exam
fun main(){
    val teacher = Teacher("Иванов")
    val faculty = Faculty("Математики")

    println("Преподаватель:  ${teacher.name}")
    println("Факультет: ${faculty.name}")

    val abriturent: Abit = Abit("")

    println("введите имя абритуриента: ")

    abriturent.name = readLine() ?: ""
    if (abriturent.name.isBlank())
    {
        println("ошибка: введите имя абитуриента")
        return
    }
    if (!abriturent.name.matches(Regex("^[a-zA-Zа-яА-Я]+$"))){
        println("ошибка: имя должно содержать только буквы")
        return
    }


    println("введите оценку за 1 экзамен: ")
    abriturent.grade1 = readLine()!!.toIntOrNull() ?: -1

    if (abriturent.grade1 < 0 || abriturent.grade1 > 100){
        println("ошибка: оценка дожна быть от 1 до 100")
        return
    }
    println("введите оценку за 2 экзамен: ")
    abriturent.grade2 = readLine()!!.toIntOrNull() ?: -1

    if (abriturent.grade2 < 0 || abriturent.grade2 > 100){
        println("ошибка: оценка дожна быть от 1 до 100")
        return
    }

    println("Абритуриент:  ${abriturent.name}")
    println("средний балл: ${abriturent.average()}")

    if (faculty.check(abriturent)){
        val student: Stud = Stud(abriturent.name)
        student.en = true

        println("Абритурент зачислен")
    }else{
        println("Абритурент не поступил")
    }
}

