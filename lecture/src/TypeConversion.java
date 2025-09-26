public class TypeConversion {
    public static void main(String[] args) {
        // implicit = putting small value in bigger container [casting]
        float myFloat = 8f;
         System.out.println(myFloat);
        //  since float is bigger container then int so it can store the int value
        // and we can add new value after that



         // but in case of storing big value in small container [casting]
        int myInt = (int)5.67f; // f is included in float value to convey that its float value
        System.out.println(myInt);
        // Explicit conversion
        // when we run the program it will show int value bcz we added {  (int) } it will not loose the data

    }
}
