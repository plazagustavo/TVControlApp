package ar.edu.utn.fra;


public class Tv {
    private boolean encendida = false;
    private int canal = 1;
    private int volumen = 10;
    private boolean silencio = false;
    
    public void encender(){
        encendida = true;
    }
    
    public void apagar(){
        encendida = false;
    }
    
    public void canalUp(){
        if (!encendida) return; // chequeo si esta encendida
        if (canal >= 999){
            canal = 1;
        } else{
            canal = canal + 1;
        }
    }
    
    public void canalDown(){
        if (!encendida) return; // chequeo si esta encendida
        if (canal <= 1){           // sin funcion limitar
            canal = 999;
        } else{
            canal = canal - 1;
        }
    }
    
    public void setCanal (int nuevoCanal){
        if (!encendida) return;
        canal = limitar(nuevoCanal, 1, 999);
          
    }
    
    public void volumenUp(){
        if (!encendida) return;
        silencio = false;
        volumen = limitar(volumen + 1, 0, 100);
    }
    
    public void volumenDown(){
        if (!encendida) return;
        silencio = false;
        volumen = limitar(volumen - 1, 0, 100);
    }
    
    public void setSilencio(){ // TESTEAR SILENCIO PARA DEVOLVER ESTADO ANTERIOR
        if (!encendida) return;
        silencio = !silencio;
    }
    
    public boolean isEscendida(){
        return encendida;
    }
    
    public int getCanal(){
        return canal;
    }
    
    public int getVolumen(){
        return volumen;
    }
    
    public boolean isSilencio(){
        return silencio;
    }
    
    public String estado(){
        if(!encendida) return "TV apagada";
        String s = "TV encendida | Canal " + canal + "Volumen " + volumen;
        if (silencio) s = s + "(silencio)";
        return s;
    }
    
    
    
    // mantener valores de limites.
    // herramiento auxiliar
    private int limitar(int valor, int min, int max){
        if(valor < min){
            return min;
        } else if (valor > max){
            return max;
        } else {
            return valor;
        }
    } 
}
