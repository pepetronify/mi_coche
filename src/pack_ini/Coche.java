package pack_ini;

public class  Coche {

    private static final String COLOR_POR_DEFAULT = "sin color OR azul por default";

    private int ruedas;
    private int largo;
    private int ancho;
    private int motor;
    private int peso_plataforma;

    private String  color;
    private int peso_total;
    private boolean asisntos_cuero, climatizador;


    /* falta poner valores. Esto con un metodo constructor */
    public Coche(){
        ruedas = 4;
        largo = 2000;
        ancho = 300;
        motor = 1600;
        peso_plataforma = 500;
        color = COLOR_POR_DEFAULT;
    }

    /* A continuacion 5 metodos getter */

    public int getRuedas() {
        return ruedas;
    }

    public String getLargo() {
        return "El largo del coche es " + largo;
    }

    public String getColor() {
        return "El color del coche con metodo propuesto es: " + color;
    }

    public int getAncho() {
        return ancho;
    }

    public int getMotor() {
        return motor;
    }

    public int getPeso_plataforma() {
        return peso_plataforma;
    }

    public boolean isAsisntos_cuero() {
        return asisntos_cuero;
    }

    public void setClimatizador(boolean climatizador) {
        this.climatizador = climatizador;
    }

    // los 2 setters de abajo hacen casi lo mismo. Poner un color
    // la 1era. acepta paramentros y la 2da. da un color estatico
    public void setColor(String color_coche) { // esto es un setter propuesto por inteliJ
        if (color_coche == null || color_coche.trim().isEmpty()) {
            this.color = COLOR_POR_DEFAULT;
        }
        else{
            this.color = color_coche.trim();
        }
    }

    //public void establece_color(String verde_manubrio){ // tambien es un SETTER a manubrio
    public void establece_color(){ // tambien es un SETTER a manubrio
        color = "azul estatico";
    }

    public void setRuedas(int ruedas) {
        this.ruedas = exigePositivo("ruedas", ruedas);
    }

    public void setAncho(int ancho_cms) {
        this.ancho = exigePositivo("ancho", ancho_cms);
    }

    public void setMotor(int motor) {
        this.motor = exigePositivo("motor", motor);
    }

    public void setPeso_plataforma(int peso_plataforma) {
        this.peso_plataforma = exigePositivo("peso_plataforma", peso_plataforma);
    }

    public void setLargo(int largo_cm) {
        this.largo = exigePositivo("largo", largo_cm);
    }

    public void setAsisntos_cuero(String is_asisntos_cuero) {
        if (is_asisntos_cuero == null) {
            throw new IllegalArgumentException("asisntos_cuero no puede ser null; usa Y/Yes o N/No/Nel");
        }
        String valor = is_asisntos_cuero.trim();
        if (valor.equalsIgnoreCase("Y") || valor.equalsIgnoreCase("Yes") || valor.equalsIgnoreCase("Si")) {
            this.asisntos_cuero = true;
        }
        else if (valor.equalsIgnoreCase("N") || valor.equalsIgnoreCase("No") || valor.equalsIgnoreCase("Nel")) {
            this.asisntos_cuero = false;
        }
        else {
            throw new IllegalArgumentException("Valor no reconocido para asisntos_cuero: '" + is_asisntos_cuero
                    + "'; usa Y/Yes o N/No/Nel");
        }
    }

    private static int exigePositivo(String propiedad, int valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException(propiedad + " debe ser mayor que 0, pero fue " + valor);
        }
        return valor;
    }

    public boolean isClimatizador() {
        return climatizador;
    }


}

