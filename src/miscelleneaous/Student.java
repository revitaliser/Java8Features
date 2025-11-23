package miscelleneaous;

public class Student {
   private String name;
    private Integer id;

    public Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    @Override
    public int hashCode() {
        return this.id.hashCode() + this.name.hashCode();
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;


        if (obj.getClass() != this.getClass())
              return false;


        Student student = (Student) obj;

        if(this.id.equals(student.id) && this.name.equals(student.name)) return true;

        return false;
    }

    public static void main(String[] args) {
         Student student = new Student("Rakesh", 1);
         Student student1 = new Student("Rakesh", 1);
        System.out.println(student.equals(student1));

        System.out.println(student);
        System.out.println(student1); // student1 is not the hashcode
    }
}

// == checks the ref
// equals method is returning you true
// hashcodes for 2 objects are different


// java says equals and hashcode method
// equals should return true only when hashcodes are same. This is the contract