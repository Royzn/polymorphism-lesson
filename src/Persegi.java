public class Persegi extends Shape {
    private int side = 5;

    @Override
    public double getArea(){
        return this.side * this.side;
    }

    @Override
    public double getCircumference(){
        return 4 * this.side;
    }
}
