//LOGICAL OPERATORS

class day5 {
    public static void main(String[] args) {

        int x = 8;
        int y = 4;

        int a = 2;
        int b = 7;

        // solving this use AND operator
        boolean result = x > y && a > b ;
        System.out.println(result);
        //it will print FALSE as output

        // solving this using NOT operator 
        boolean result2 = a > b;
        System.out.println(!result2);
        // it will print TRUE as output

        /* solving this using OR operator */
        boolean result3 = x < y || a < b || a > 1 ;
        System.out.println(result3);
        // it will print TRUE as output

    }
}


/*

LOGICAL operators are - AND / OR 
& - AND , | - OR , ! - NOT
NOT operation is to chnage true to false
and false to true using (!)

insted of & we can use && 
insted of | we can use ||
and for ! we use only  !

*/

