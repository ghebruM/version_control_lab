/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author mgheb
 */
public class Complex {
    private double real;
    private double imaginary;
    
    public Complex (double real, double imaginary)
    {
        this.real = real;
        this.imaginary = imaginary;
    }
    
    public Complex (double real)
    {
        this.real = real;
    }
    
    public Complex add(Complex other) 
    {
        return new Complex(
            this.real + other.real,
            this.imaginary + other.imaginary
        );
    }
    
    /*
    public Complex add(Complex other) 
    {
        return new Complex(this.real + other.real, this.imaginary + other.imaginary);
    }
    */
    
    /*
    public Complex add(Complex other) 
    {
        return new Complex(this.real + other.getReal(), this.imaginary + other.getImaginary());
    }
    */
    
    
    
}
