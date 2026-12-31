//Area and parimeter of Rectangle


class practice {

    public static void main(String[] args) {
        
        int length = 67;
        System.out.println("length of the rectangle is :" + length); // (+) is used for joining

        int width = 27;
        System.out.println("width of the rectangle is :" + width);   // insted of (,) we use (+) in java

        int area = length * width ; 
        System.out.println("area of the rectangle is:" + area);

        int perimeter = 2*(length + width);
        System.out.println("the perimeter of rectangle is:" + perimeter);

        int total_value = perimeter + area ;
        System.out.println("total value is:" + total_value);

    }

}


