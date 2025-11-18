package edificio1;
public class ButtonFloor extends Button{
    private String state;
    
    public ButtonFloor() {
        state = "detenido";
    }
    
    public void up(){
        state = " subiendo ";
    }
    
    public void down(){
        state = " bajando";
    }

    @Override
    public String toString() {
         return "Boton de piso encendido - " + state;
    }
    
    
    
}
