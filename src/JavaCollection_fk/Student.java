package JavaCollection_fk;

public class Student implements Comparable<Student> {

    public int age;

    public String name;

    public int weight;

    public Student(int age,  String name, int weight){
        this.age = age;
        this.name = name;
        this.weight = weight;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String   toString() {
        return "Student{" +
                "age=" + age +
                ", name='" + name + '\'' +
                ", weight=" + weight +
                '}';
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public int compareTo(Student that) {
       // return 0;
        // this method is  called for current object

        // we will define our sorting logic

        // sort basis on the age

        return that.age - this.age;

    }
}
