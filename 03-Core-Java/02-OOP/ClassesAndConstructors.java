/*
 * Classes, Objects and Constructors
 * Class  = blueprint (what data + behaviour an object has)
 * Object = a real instance created from the class with `new`
 * Constructor = special method that runs when an object is created; same name as class,
 *               no return type. If you write none, Java adds a default no-arg constructor.
 */
public class ClassesAndConstructors {

    static class Student {
        // fields (state)
        private String name;
        private int age;
        private String course;
        private static int totalStudents = 0;    // shared by ALL objects (class-level)

        // no-arg constructor -> calls the 3-arg one with defaults (constructor chaining)
        Student() {
            this("Unknown", 18, "Not enrolled");
        }

        // 2-arg constructor -> overloading: same name, different parameters
        Student(String name, int age) {
            this(name, age, "Not enrolled");
        }

        Student(String name, int age, String course) {
            this.name = name;        // `this.name` = field, `name` = parameter
            this.age = age;
            this.course = course;
            totalStudents++;
        }

        // copy constructor: build a new object from an existing one
        Student(Student other) {
            this(other.name, other.age, other.course);
        }

        // instance method (behaviour); uses this object's data
        String introduce() {
            return "Hi, I am " + name + ", " + age + ", course: " + course;
        }

        static int getTotalStudents() {          // static method: called on the class
            return totalStudents;
        }
    }

    public static void main(String[] args) {
        Student asha = new Student("Asha", 21, "Java");
        Student ravi = new Student("Ravi", 22);
        Student unknown = new Student();
        Student copy = new Student(asha);

        System.out.println(asha.introduce());     // Hi, I am Asha, 21, course: Java
        System.out.println(ravi.introduce());     // Hi, I am Ravi, 22, course: Not enrolled
        System.out.println(unknown.introduce());  // Hi, I am Unknown, 18, course: Not enrolled
        System.out.println(copy.introduce());     // Hi, I am Asha, 21, course: Java
        System.out.println(asha == copy);         // false (two different objects)
        System.out.println(Student.getTotalStudents());   // 4
    }
}
