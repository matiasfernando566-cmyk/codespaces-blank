package edificio1;
public class Piso {
    private int id;
    private ButtonFloor controlPiso;//boton del piso sube baja
    private boolean damageButton; //saber si el boton del asensor del piso destino esta dañado
    

    public Piso(int id) {
        this.id = id;
        controlPiso = new ButtonFloor();
        damageButton=false;
    }
    
    public void setDamageButton (boolean d){
        damageButton=d;
    }

    public boolean isButtonDamaged(){
        return damageButton;
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public ButtonFloor getControlPiso() {
        return controlPiso;
    }
    
    public void OpenDoor(){
        this.controlPiso.On();
        System.out.println("Abre puerta del piso " + this.id);
    }
    
    public void CloseDoor(){
        System.out.println("Cierra puerta del piso " + this.id );
        this.controlPiso.Off();
    }
    
    
    
    

    
    
}
