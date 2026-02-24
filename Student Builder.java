public class Student {

    private final String studentId;
    private final String name;

    private Student(Builder builder) {
        this.studentId = builder.studentId;
        this.name = builder.name;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Student{id='" + studentId + "', name='" + name + "'}";
    }

    public static class Builder {
        private String studentId;
        private String name;

        public Builder studentId(String studentId) {
            this.studentId = studentId;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder name(String firstName, String lastName) {
            this.name = firstName.trim() + " " + lastName.trim();
            return this;
        }

        public Student build() {
            return new Student(this);
        }
    }

    public static void main(String[] args) {
        Student a = new Student.Builder()
                .studentId("2025-00987")
                .name("Jaco Reyes")
                .build();

        System.out.println(a);

        Student b = new Student.Builder()
                .studentId("2026-31415")
                .name("Maria", "Santos")
                .build();

        System.out.println(b);

        Student c = new Student.Builder()
                .studentId("STU-777")
                .name("Juan", "Cruz")
                .build();

        System.out.println(c);
    }
}
