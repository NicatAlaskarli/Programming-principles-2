package week06;

public class Person {
   private String firstName, lastName, gender;
   public Person(String firstName, String lastName, String gender){
      this.firstName = firstName;
      this.lastName = lastName;
      this.gender = gender;
   }
   public String toString(){return firstName + " " + lastName + " " + gender; }
   public String Get_firstName(){ return firstName;}
   public String Get_lastName(){ return lastName;}
   public String Get_gender(){ return gender; }
   public void Set_firstName(String firstName){ this.firstName = firstName;}
   public void Set_lastName(String lastName){ this.lastName = lastName;}
   public void Set_gender(String gender){ this.gender = gender;}
   public boolean equals(Person P){
      return (P.firstName.equals(this.firstName)) && (P.lastName.equals(this.lastName)) && (P.gender.equals(this.gender));
   }
}

class Teacher extends Person{
   private String department, courses;
   public Teacher(String firstName, String lastName, String gender, String department, String courses){
      super(firstName, lastName, gender);
      this.department = department;
      this.courses = courses;
   }
   public String Get_department(){return this.department;}
   public String Get_courses(){return this.courses;}
   public void Set_department(String department){this.department = department;}
   public void Set_courses(String courses){this.courses = courses;}

   @Override
   public String toString(){
      return super.toString() + " " + this.department + " " + this.courses;
   }
   public boolean equals(Teacher T){
      return super.equals(T) && this.department.equals(department) && this.courses.equals(courses);
   }
}