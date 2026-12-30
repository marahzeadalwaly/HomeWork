
public class Professor {
    private int id;
    private String name;
    private String specialization;
    
       public Professor(int id,String name,String specialization){ 
          this.id = id;
          this.name = name;
          this.specialization=  specialization;   
}
       
       public int getId(){
          return id;
}
       
       public String getName(){
          return name;
 
  } 

       public String getSpecialization(){
          return specialization;
}
       
       public void displayInfo(){ 
           System.out.println("professor id is " + id + ", his name is " + name + " and his specialization is " + specialization );
           
           
           
           
           
           
}
}