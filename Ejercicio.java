import java.util.Scanner;
public class Ejercicio {
    //Iker salvatore

            // pues aqui hago los metodos o funciones, estoy ocupando la libreria math que  ya esta por default
            static double calcularAreaCirculo(double radio) {
                return Math.PI * radio * radio;
            }

            static double calcularAreaTriangulo(double base, double altura) {
                return (base * altura) / 2;
            }

            static double calcularAreaRectangulo(double base, double altura) {
                return base * altura;
            }

            static double calcularAreaCuadrado(double lado) {
                return lado * lado;
            }

            //aqui solo pregunto y mando a llamar las funciones, es como si hiciera un tipo menu pero sin repetir
            public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);

                System.out.println("=== Calculadora de Áreas ===");
                System.out.println("1. Círculo");
                System.out.println("2. Triángulo");
                System.out.println("3. Rectángulo");
                System.out.println("4. Cuadrado");
                System.out.print("Elige una opción: ");
                int opcion = sc.nextInt();

                double resultado = 0;
// con el condicional pues soolo clasifico lo que se le solicita la usuario;
                if (opcion == 1) {
                    System.out.print("Radio: ");
                    double radio = sc.nextDouble();
                    resultado = calcularAreaCirculo(radio);

                } else if (opcion == 2) {
                    System.out.print("Base: ");
                    double base = sc.nextDouble();
                    System.out.print("Altura: ");
                    double altura = sc.nextDouble();
                    resultado = calcularAreaTriangulo(base, altura);

                } else if (opcion == 3) {
                    System.out.print("Base: ");
                    double base = sc.nextDouble();
                    System.out.print("Altura: ");
                    double altura = sc.nextDouble();
                    resultado = calcularAreaRectangulo(base, altura);

                } else if (opcion == 4) {
                    System.out.print("Lado: ");
                    double lado = sc.nextDouble();
                    resultado = calcularAreaCuadrado(lado);
                }

                System.out.println("Área = " + resultado);
                //aqui cierro el scanner y ya
                sc.close();
            }
        }
