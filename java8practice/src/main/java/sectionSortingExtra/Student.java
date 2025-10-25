package sectionSortingExtra;

 class  Student implements Comparable<Student> {
     private String name;
     private int age;

    public Student(String name, int age) {
         this.name = name;
         this.age = age;
     }

     @Override
     public int compareTo(Student other) {
 /*       if(this.age > other.age)
        {
            return  -1;
        }
        else if (this.age < other.age)
        {
            return  1;
        }
        else {
            return 0;
        }*/
         return this.age > other.age ? 1 : (this.age < other.age ? -1 : 0);
      //   return this.age - other.age ;
     }

     @Override
     public String toString() {
         return name + " (" + age + ")";
     }
 }