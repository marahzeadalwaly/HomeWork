
public class Department {
    private String name;
    private Professor[] professors;
    private int professorCount;
        
       public Department(String name,int capacity){ 
          this.name = name;
          this.professors = new Professor[capacity];
          this.professorCount = 0;
} 
       /*الاستاذ مرتبط بالقسم ولكن  يتم انشاؤه بشكل مستقل عن القسم ثم يتم اضافته الى القسم اي ان الاستاذ كائن مستقل عن القسم
       ففي حال تم حذف او تدمير القسم فالأستاذيظل ولا يتم حذفه */
       public boolean addProfessor(Professor professor){
           if(professorCount < professors.length){
               professors[professorCount] = professor;
               professorCount++;
               return true;
}
           return false;
}
       public boolean removeProfessor(int professorId){
          for( int i = 0; i < professorCount; i++){
              for(int j =i; j < professorCount - 1; j++){
                  professors[j] = professors[j + 1];
       
}
              professors[professorCount - 1] = null;
              professorCount--;
              return true;
}
          return false;
}
       public void displayDepartmentInfo(){
           System.out.println("Department name is " + name);
           System.out.println(" The professors at the department");
           if(professorCount == 0){
                 System.out.println(" No professors yet ");
}
           else{
               for(int i = 0; i < professorCount; i++){
                     System.out.println(" --- ");
                     professors[i].displayInfo();
               }
           }
              System.out.println(" ------------------------ ");      
           }
       public String getName(){
           return name;
       }

    
}
