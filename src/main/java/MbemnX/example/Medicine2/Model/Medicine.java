package MbemnX.example.Medicine2.Model;

public class Medicine {

    private Long Id;
    private  String Name;
    private double Price;

//Empty constructor without no parameter
     public Medicine(){}

//      A constructor with full attribute with parameter
    public Medicine(Long Id,String Name,double price){
         this.Id = Id;
         this.Name =Name;
         this.Price =Price;
    }

//   getter is a method that return the value of a private variable
     public Long getId(){
         return Id;
     }
     public String getName(){
         return Name;
     }

    public double getPrice() {
         return Price;
    }

//    Setter is a method that update the value of the private variable

    public void setId(Long Id){
         this.Id = Id;
    }
    public void setName(String Name){
         this.Name =Name;
    }
    public void setPrice(double price){
        this.Price = price;
    }

}
