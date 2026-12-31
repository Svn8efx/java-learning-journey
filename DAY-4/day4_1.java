class day4_1 {
    public static void main(String[] args) {

        int x = 5567;
        System.out.println("x: " + x);

        int y = 8755;
        System.out.println("y: " + y);
        
        int z = x + y;
        System.out.println("x + y: " + z);

        if (z > y) {
            System.out.println("z is greater than y");
        }
         else if (z == y) {
            System.out.println("z and y are equal");
        } 
        else {
            System.out.println("y is greater than z");
        }
    }
}