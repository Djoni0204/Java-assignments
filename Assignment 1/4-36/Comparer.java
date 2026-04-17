public class Comparer {
    public int compareNumbers(int num1, int num2) {
        if (num1 == num2) {return 0;} 
        if (num1 > num2)  {return 1;}
        if (num1 < num2)  {return -1;}
        return -2; // returns -2 if something went wrong
    }
}
