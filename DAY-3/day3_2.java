class day3_2 {

    public static void main(String[] args) {
        
        byte a = 10;
        byte b = 30;

        int result = a * b ;
        // it will change byte into the int
        // and output will be in intiger

        System.out.println(result);
        //it will print 300 as intiger in output

    }
    
}

// this is called type promotion
// 30*10 = 300 will go out of the range of intiger
// so we promoted it into the int from byte