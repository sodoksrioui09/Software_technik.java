package thkoeln.st.basics.exercise.E05Classes;

public class Square {
    /**
     * Create a new class called "Square" in a new file in the package "E05Classes".
     *
     * The class contains:
     * Two private instance variables: width (of the type double) and color (of the type String), with default value of 1.0 and "red", respectively.
     * Two overloaded constructors - a default constructor with no argument, and a constructor which takes arguments for width and color.
     * Three public methods: getWidth(), getColor() and getArea(), which return the width, the color and area of this instance, respectively.
     *
     */
    private double width=1.0;
    private String color ="red";

    public Square(){}
    public Square(double w,String c){
       width =w;
        color=c;
    }
    public double getWidth(){return width;}
    public String getColor(){return color;}
    public double getArea(){return width*width;}


}

