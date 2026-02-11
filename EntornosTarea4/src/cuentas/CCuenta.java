package cuentas;

public class CCuenta { 
    /**Creamos la clase que representa la cuenta bancaria
    * Añadimos y encapsulamos los atributos de la clase
    */
    
    private String nombre; /** Nombre del titular */
    private String cuenta; /**Número de cuenta */
    private double saldo; /**Saldo disponible */
    private double tipoInterés; /**Tipo de interés */

    
    /**Creamos los getters y setters para poder trabajar con los datos */
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCuenta() {
        return cuenta;
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getTipoInterés() {
        return tipoInterés;
    }

    public void setTipoInterés(double tipoInterés) {
        this.tipoInterés = tipoInterés;
    }
    
    public CCuenta()
    {
    }

    public CCuenta(String nom, String cue, double sal, double tipo)
    {
        nombre =nom;
        cuenta=cue;
        saldo=sal;
    }
    
    /**Instanciamos un método que permita consultar el saldo
     * @return Saldo disponible
     */
    public double estado() 
    {
        return saldo;
    }
    
    /**Otro que permita ingresar dinero a los clientes
     * @param cantidad Importe a ingresar
     * @throws Exception Salta si la cantidad es negativa
     */
    public void ingresar(double cantidad) throws Exception 
    {
        if (cantidad<0)
            throw new Exception("No se puede ingresar una cantidad negativa");
        saldo = saldo + cantidad;
    }
    
    /**Y otro que permita retirar la cantidad que se quiera
     * @param cantidad Importe a retirar
     * @throws Exception Salta si el importe en negativo o si no hay suficiente saldo
     */
    public void retirar(double cantidad) throws Exception 
    {
        if (cantidad <= 0)
            throw new Exception ("No se puede retirar una cantidad negativa");
        if (estado()< cantidad)
            throw new Exception ("No se hay suficiente saldo");
        saldo = saldo - cantidad;
    }
}
