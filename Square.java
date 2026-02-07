public class Square extends Shape{
    int side;

public Square(int side){
    this.side = side;
}
@Override
public int area(){
    int areaSquare = side*side;
    return areaSquare;
}
@Override
public int perimeter(){
    int perimeterSquare = 4*side;
    return perimeterSquare;
}
}
