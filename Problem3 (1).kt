open class Person(var name: String, var address: String) {
    override fun toString(): String {
        return "$name($address)"
    }
}

class Student(name: String, address: String) : Person(name, address) {
    var numCourses: Int = 0
    val courses: MutableList<String> = mutableListOf()
    val grades: MutableList<Int> = mutableListOf()

    fun addCourseGrade(course: String, grade: Int) {
        courses.add(course)
        grades.add(grade)
        numCourses++
    }

    fun printGrades() {
        for (i in courses.indices) {
            println("${courses[i]}: ${grades[i]}")
        }
    }

    fun getAverageGrades(): Double {
        if (grades.isEmpty()) return 0.0
        var sum = 0
        for (grade in grades) {
            sum += grade
        }
        return sum.toDouble() / grades.size
    }

    override fun toString(): String {
        return "Student: ${super.toString()}"
    }
}

class Teacher(name: String, address: String) : Person(name, address) {
    var numCourses: Int = 0
    val courses: MutableList<String> = mutableListOf()

    fun addCourse(course: String): Boolean {
        if (courses.contains(course)) {
            return false
        }
        courses.add(course)
        numCourses++
        return true
    }

    fun removeCourse(course: String): Boolean {
        if (!courses.contains(course)) {
            return false
        }
        courses.remove(course)
        numCourses--
        return true
    }

    override fun toString(): String {
        return "Teacher: ${super.toString()}"
    }
}

fun main() {
    val student = Student("Ali", "Cairo")
    student.addCourseGrade("Kotlin", 95)
    student.addCourseGrade("Android", 88)
    println(student)
    student.printGrades()
    println("Average Grade: ${student.getAverageGrades()}")

    val teacher = Teacher("Mohamed", "Giza")
    println(teacher)
    println("Add OOP: ${teacher.addCourse("OOP")}")
    println("Add OOP again: ${teacher.addCourse("OOP")}")
    println("Remove OOP: ${teacher.removeCourse("OOP")}")
}
