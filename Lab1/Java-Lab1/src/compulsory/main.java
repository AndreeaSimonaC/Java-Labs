/**
 * @author Ciobanu Andreea Simona
 */
public static void main(String[] args) {

//Compulsory
    System.out.println("Hello World!");

    String[] languages = {"C", "C++", "C#", "Python", "Go", "Rust", "JavaScript", "PHP", "Swift", "Java" };

    int n = (int) (Math.random() * 1_000_000);
    System.out.println(n);
    //multiply n by 3;
    int result = 0;
    result = n * 3;
    //add the binary number 10101 to the result;
    result = result + 0b10101;
    //add the hexadecimal number FF to the result;
    result = result + 0xFF;
    //multiply the result by 6;
    result = result * 6;

    while (result > 9) {
        int sum = 0;
        while(result>0) {
            sum = sum + result % 10;
            result = result /10;
        }
        result = sum;
    }
    System.out.println("Willy-nilly, this semester I will learn " + languages[result] + ".");
}

