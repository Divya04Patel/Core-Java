class RoomDetails {
    private double l;
    private double b;

    public void setNonStaticFields(double l, double b){
        this.l = l;
        this.b = b;
    }
    public double getL(){
        return l;
    }
    public double getB(){
        return b;
    }

    public void calculateArea(){
        double area = l * b;
        System.out.println("Area of Room: " + area);
    }
    public void calculatePerimeter(){
        double perimeter = 2 * (l + b);
        System.out.println("Perimeter of Room: " + perimeter);
    }
    public void display(){
        System.out.println("Length: " + l + ", Breadth: " + b);
    }
}

public class Room {
    public static void main(String[] args){
        RoomDetails R1 = new RoomDetails();
        RoomDetails R2 = new RoomDetails();

        R1.setNonStaticFields(45, 60);
        R1.calculateArea();
        R1.calculatePerimeter();
        
        R2.setNonStaticFields(66, 80);
        R2.calculateArea();
        R2.calculatePerimeter();

        R1.display();
        R2.display();
    }
}
