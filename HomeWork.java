
public class HomeWork {

    public static void main(String[] args) {
      Professor p1 = new Professor(20,"Ali","Artificial Intelligence");
      Professor p2 = new Professor(21,"Ahmade","Data Systems");
      Professor p3 = new Professor(22,"Ameer","NetWorks");
      Professor p4 = new Professor(23,"Adam","Algroithms");
        
      University university = new University("Al Azhar University");
      
      Department csDep = university.getDepartment(0);
      
      System.out.println("Adding Professors to Computer Science Department");
      csDep.addProfessor(p1);
      csDep.addProfessor(p2);
      csDep.addProfessor(p3);
      
      csDep.displayDepartmentInfo();
      
      System.out.println("test case 1 capacity limit");
        boolean isAdded = csDep.addProfessor(p4);
        if(!isAdded){
            System.out.println("---Warning:Department is full could'nt add Professor Adam with id = 23 ---");
        }
         System.out.println("test case 2 successful removal and manual shifting");
            int idToRemove = 21;
            boolean isRemoved = csDep.removeProfessor(idToRemove);
            if(isRemoved){
                System.out.println("---success:Professor Ahmade with id = 21 removed and array elements shifted");
            }
           System.out.println("test case 3 Invalid removel"); 
           int invalidId = 24;
           boolean isInvalid = csDep.removeProfessor(invalidId);
           if(isInvalid ){
               System.out.println("Professor ID :" + invalidId + " not found" );
            }
        

      
      
     
     
     
        
    }
}
