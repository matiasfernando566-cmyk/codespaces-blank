package edificio1;
public class Button {
    private boolean power;
    private boolean damage;
    
    public Button(){
        this.power=false;
        this.damage=false;
    }
    
    public void On(){
        this.power=true;
        
    }
    
    public void Off(){
        this.power=false;
    }
    
    

    public boolean isPower() {
        return power;
    }
    
    
    public boolean isDamage() {
        return damage;
    }
    
    public void setDamage(boolean d){
        this.damage=d;
    }
}
