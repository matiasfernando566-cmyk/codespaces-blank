package edificio1;
public class Ascensor {
    private ButtonAsc controlAsc;
    private int pisoActual;
    private boolean blocked; 
    
    public Ascensor(){
        this.controlAsc = new ButtonAsc();
        this.pisoActual = 1;
        this.blocked=false;
    }

    public ButtonAsc getControlAsc() {
        return this.controlAsc;
   }

    public int getPisoActual() {
        return this.pisoActual;
    }
    
    public boolean isBlocked(){
        return this.blocked;
    }
    
    public void setBlocked(boolean b){
        this.blocked=b;
    }
    
    
      
    
    public void move (Piso Origen, Piso Destino, String direccion){
        
        
        System.out.println("El usuario ingresa al asensor ");
        //se enciende el boton dentro del ascensor
        this.controlAsc.On();
        System.out.println(this.controlAsc.toString() + " del piso " + Destino.getId());
        Origen.CloseDoor();

        
                
        
        this.controlAsc.Off();
        System.out.println(this.controlAsc.toString() + " piso " + pisoActual);
        
        //validar la dirección 
        if (direccion.equals("up")){
            if (Destino.getId()<pisoActual){
                System.out.println("Redireccionando, realmente baja");
            }
        }
        
        if (direccion.equals("down")){
            if (Destino.getId()>pisoActual){
                System.out.println("Redireccionando, realmente subiendo");
            }
        }
        
        
        //Hacer movimiento 
        if (Destino.getId()>pisoActual){
            Origen.getControlPiso().up();
            System.out.println("El ascensor sube del piso " + pisoActual + " al piso " + Destino.getId());
        }
        else if (Destino.getId()<pisoActual){
            Origen.getControlPiso().down();
            System.out.println("El ascensor baja del piso " + pisoActual + " al piso " + Destino.getId());
        }
        else{
            System.out.println("Es el mismo piso ");
        }

        this.pisoActual=Destino.getId();
        this.controlAsc.Off();
        Destino.OpenDoor();
        System.out.println("El usuario sale del asensor ");
        Destino.CloseDoor();
        //Origen.getControlPiso().Off();
        //System.out.println(Origen.getControlPiso().toString());    
        System.out.println("Usted se encuentra en el piso " + Destino.getId() + " gracias por usar el servicio");
    
    }
    
    public void reposicionar (int pisoActual, Piso Destino, String direccion){
        //Hacer movimiento 
        if (Destino.getId()>pisoActual){
            //prender el boton del piso donde esta el usuario
            Destino.getControlPiso().up();
            System.out.println(Destino.getControlPiso().toString() + " Piso " +Destino.getId());
            System.out.println("El ascensor sube del piso " + pisoActual + " al piso: " + Destino.getId());
        }
        else if (Destino.getId()<pisoActual){
            //prender el boton del piso donde esta el usuario
            Destino.getControlPiso().down();
            System.out.println(Destino.getControlPiso().toString() + " Piso " +Destino.getId());
            System.out.println("El ascensor baja del piso " + pisoActual + " al piso: " + Destino.getId());
        }
        else{
            System.out.println("Es el mismo piso ");
        }

        Destino.OpenDoor();
        this.pisoActual=Destino.getId();
    }
    
    
    
}
