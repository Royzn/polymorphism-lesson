

public class Lingkaran extends Shape {
    private int diameter = 10;

    @Override
    public double getArea(){
        return 1/4 * Math.PI * this.diameter;
    }

    public float getArea(float r){
        return (float)(Math.PI * r * r);
    }

    @Override
    public double getCircumference(){
        return Math.PI*this.diameter;
    }

}
