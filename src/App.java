public class App {
    public static long InvertirNumero(long num) {
        int invertido = 0;
        num=num*10+1;
        while (num > 1) {
            int digito = (int) num % 10;
            invertido = invertido * 10 + digito;
            num /= 10;
        }
        return invertido;
    }

    public static int DigitoMaximo(long num) {
        int digito = 0;
        while (num > 0) {
            int aux = (int) num % 10;
            if (aux > digito) {
                digito = aux;
            }
            num /= 10;
        }
        return digito;
    }

    public static final String RESET = "\033[0m";
    public static final String RED_BACKGROUND = "\033[41m";
    public static final String GREEN_BACKGROUND = "\033[42m";
    public static final String BLUE_BACKGROUND = "\033[44m";
    public static final String PURPLE_BACKGROUND = "\033[45m";

    public static void main(String[] args) throws Exception {
        System.out.println("GRAPHIFY");
        System.out.println("===================");
        System.out.print("Introduce el valor mínimo del rango: ");
        long valorMinimo = Long.parseLong(System.console().readLine());
        System.out.print("Introduce el valor máximo del rango: ");
        long valorMaximo = Long.parseLong(System.console().readLine());
        System.out.print("Dibujo la gráfica en blaco y negro o en color (B|C): ");
        char opcion = System.console().readLine().toUpperCase().charAt(0);
        long valorAleatorio = (long) (Math.random() * (valorMaximo - valorMinimo + 1) + valorMinimo);
        long valorAleatorioInvertido = InvertirNumero(valorAleatorio);
        int digitoMax = DigitoMaximo(valorAleatorioInvertido);

        switch (opcion) {
            case 'B':
                while (valorAleatorioInvertido > 1) {
                    int digito = (int) valorAleatorioInvertido % 10;
                    for (int i = 0; i < digitoMax + 1; i++) {
                        System.out.print(" ---");
                    }
                    System.out.println();
                    for (int i = 0; i < digitoMax + 1; i++) {
                        System.out.printf("| %s ", (i == 0) ? digito : (i < digito + 1) ? "*" : " ");
                    }
                    System.out.println("|");

                    valorAleatorioInvertido /= 10;
                }
                for (int i = 0; i < digitoMax + 1; i++) {
                    System.out.print(" ---");
                }
                break;
            case 'C':
                String color = "";
                int fila = 1;
                while (valorAleatorioInvertido > 1) {
                    int digito = (int) valorAleatorioInvertido % 10;
                    switch (digito) {
                        case 0, 1, 2, 3, 4:
                            color = BLUE_BACKGROUND+" " + RESET;
                            break;
                        case 5, 6:
                            color = RED_BACKGROUND+" " + RESET;
                            break;
                        case 7, 8:
                            color = GREEN_BACKGROUND+" " + RESET;
                            break;
                        case 9:
                            color = PURPLE_BACKGROUND+" " + RESET;
                            break;
                    }
                    for (int i = 0; i < (digitoMax + 1) * 4; i++) {
                        System.out.printf("%s",
                                (i == 0 && fila == 1) ? "╔"
                                        : (i == 0 && fila != 1) ? "╠"
                                                : (i == (digitoMax + 1) * 4 - 1 && fila == 1) ? "═╗"
                                                        : (i == (digitoMax + 1) * 4 - 1 && fila != 1) ? "═╣"
                                                                : (i % 4 == 0 && fila == 1) ? "╦"
                                                                        : (i % 4 == 0 && fila != 1) ? "╬" : "═");
                    }
                    fila++;
                    System.out.println();
                    for (int i = 0; i < digitoMax + 1; i++) {
                        System.out.printf("║ %s ", (i == 0) ? digito : (i < digito + 1) ? color : " ");

                    }
                    System.out.println("║");

                    valorAleatorioInvertido /= 10;
                }
                for (int i = 0; i < (digitoMax + 1) * 4; i++) {
                    System.out.printf("%s",
                            (i == 0) ? "╚" : (i == (digitoMax + 1) * 4 - 1) ? "═╝" : (i % 4 == 0) ? "╩" : "═");
                }
                break;
        }

    }
}
