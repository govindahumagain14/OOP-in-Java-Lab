//Lab 5 - Java Program to Access private members of a class.(Access private fields using getter and setter methods)
public class SetGet {
    private String name;
    //setter
    public void setName(String name){
        this.name = name;
    } 
    //getter
    public String getName(){
        return name;
    }
}
