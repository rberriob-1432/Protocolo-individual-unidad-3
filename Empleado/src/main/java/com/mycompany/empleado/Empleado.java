package com.mycompany.empleado;
public abstract class Empleado {
    private String nombre;
    private double salarioBase;

    public Empleado(String nombre, double salarioBase){
    this.nombre=nombre;
    this.salarioBase=salarioBase;
}
    public String getNombre(){
        return nombre;
    }
     public double getSalariobase(){
        return salarioBase;
    }
    public abstract double calcularSalario();      
}
