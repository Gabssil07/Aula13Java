 class calculadora {
    public int Somar(int a, int b){
        return a + b;
    }
    public int somar(int a, int b, int c){
        return a + b + c;
    }
    public double Somar(double a, double b){
        return a + b;
    }
}
    public class TesteSobrecarga{
    public static void main(String[] args) {
        calculadora calc = new calculadora();
        System.out.println("Soma de dois inteiros: " + calc.Somar(2, 3));
        System.out.println("Soma de tres inteiros: " + calc.somar(2, 3, 4));
        System.out.println("Soma de dois doubles: " + calc.Somar(2.5, 3.5));
    }
}
 
