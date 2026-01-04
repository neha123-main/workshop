package vehicle;



public class car extends vehicle 
{
    private int doors;
    
    public car (String brandName, int maxspeed, int doors) {
    {    
    super (brandName,maxSpeed);
    this.doors=doors;
        
    
    }
    
    public void displayCarDetails()
    {
        System.out.println("Car brand Name:"+super.brandName);
        System.out.println("Car 
    }
    
}