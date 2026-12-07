class Person { // a basic person class
    int age
    String name

    Person(a, n) { // most object-related code in Groovy is extremely similar to Java
        this.age = a
        this.name = n
    }

    def getAge() {age} // taking advantage of Groovy's implicit returns and implicit typing to write a very short method

    String toString() {
        "$name is $age years old"
    }
}

class Student extends Person {
    private studentId

    Student(a, n, i) {
        super(a, n) // just like in Java, classes can be children of others, and the super keyword jumps to the parent
        this.studentId = i
    }

    def getStudentId() {studentId}

    String toString() {
        super.toString() + ", their student ID number is $studentId"
    }
}

void main() {
    def p = new Person(21, "Ena")
    def s = new Student(21, "Ena", 1)

    println(p) // "Ena is 21 years old"
    println(s) // "Ena is 21 years old, their student ID number is 1"

    def i = s.getStudentId() // i = 1
    s.setName("Ena 2")

    println(s) // "Ena 2 is 21 years old, their student ID number is 1"
}