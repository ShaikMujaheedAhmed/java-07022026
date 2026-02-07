public class Rectangle extends Shape{
    int length;
    int width;
    public Rectangle(int length , int width){
        this.length = length;
        this.width = width;
    }
    @Override
    public int area(){
        int area = length*width;
        return area;
    }
    @Override
    public int perimeter(){
        int perimeter = 2*(length+width);
        return perimeter;
    }
}