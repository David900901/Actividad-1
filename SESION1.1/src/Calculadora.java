public class Calculadora {

    double sumar(double a, double b){
        return a + b;
    }

    double restar(double a, double b){
        return a - b;
    }

    double multiplicar(double a, double b){
        return a * b;
    }

    double dividir(double a, double b){
        if(b == 0){
            System.out.println("No se puede dividir por cero");
            return 0;
        }
        return a / b;}

}




