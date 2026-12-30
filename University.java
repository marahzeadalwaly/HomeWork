 
public class University {
    private String name;
    private Department[] departments;
   /*العلاقة بين الجامعة والاقسام علاقة composition
    لان الاقسام مرتبطة بشكل مباشر بالجامعة حيث ان الاقسام تابعة للجامعة
    حيث لو تم تدمير الجامعة او حذفها ستتدمر الاقسام مباشرة لانها متعلقة بالجامعة حيث يتم انشاؤها داخل الكونستركتور الخاص بالجامعة وهي علاقة 
     حيث ان القسم جزء لا يتجزأ من الجامعة aggregationقوية  */
      public University(String name){
          this.name = name;
          this.departments = new Department[2];
          this.departments[0] = new Department("Computer Science",3);
          this.departments[1] = new Department("Mathematics",3); 
}
      public Department getDepartment(int index){ 
          if(index >= 0 && index < departments.length){
              return departments[index];
}
          return null;
}
     public void displayUniversityInfo(){   
         System.out.println("=====================");
         System.out.println("University name is " + name);
         System.out.println("=====================");
        for (int i = 0; i < departments.length; i++) {
           departments[i].displayDepartmentInfo();
        }
     } 
}