import java.util.Scanner;

public class App {

    static String name = "N/N", state;
    static double qualification1 = -1, qualification2 = -1, qualification3 = -1;
    static double average = 0;

    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);
        int option;

        do {
            showMenu();
            option = readInt(scanner, "Ingrese una opción --");

            scanner.nextLine();

            switch (option) {
                case 1:
                    registerStudent(scanner);
                    break;
                case 2:
                    showStudentInformation();
                    break;
                case 3:
                    qualificationAverage();
                    break;
                case 4:
                    showStudentInformation();
                    System.out.printf("Promedio: %.2f\n", average);
                    setState();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 0:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida, intente nuevamente");
            }

        } while (option != 0);

    }

    public static void showMenu() {
        System.out.println(
                "--- Sistema de Registro de Estudiantes ---\r\n" +
                        "\r\n" +
                        "1. Registrar datos de un estudiante\r\n" +
                        "2. Mostrar datos del estudiante actual\r\n" +
                        "3. Calcular promedio de notas\r\n" +
                        "4. Mostrar resumen completo del estudiante\r\n" +
                        "5. Limpiar datos del estudiante actual\r\n" +
                        "0. Salir\r\n"

        );
    }

    public static int readInt(Scanner sc, String message) {
        int number = 0;
        System.out.println(message);
        number = sc.nextInt();
        return number;
    }

    public static double readQualification(Scanner sc, String message) {
        double qualification;

        while (true) {
            System.out.println(message);
            String line = sc.nextLine().replace(",", ".");
            qualification = Double.parseDouble(line);

            if (validateQualification(qualification)) {
                break;
            } else {
                System.out.println("Ingrese un número válido");
            }
        }

        return qualification;
    }

    public static boolean validateQualification(double qualificationToValidate) {
        return qualificationToValidate >= 0 && qualificationToValidate <= 100;

    }

    public static void setState() {
        state = (average >= 60) ? "Aprobado" : "Reprobado";
        System.out.println("Estado: " + state);
    }

    public static String validateName(Scanner sc) {
        String inputName;

        while (true) {
            System.out.println("Ingrese el nombre del estudiante");
            inputName = sc.nextLine().trim();
            if (inputName.isEmpty()) {
                System.out.println("Este campo no se puede dejar vacío");
            } else {
                break;
            }
        }

        return inputName;
    }

    public static String validateUserAnswer(Scanner sc) {

        String inputUser;

        while (true) {
            System.out.println("Ya hay un estudiante registrado, ¿Desea reemplazarlo?");
            inputUser = sc.nextLine().toLowerCase().trim();
            if (inputUser.equals("s") || inputUser.equals("n")) {
                break;
            } else {
                System.out.println("Ingrese alguna de las opciones válidas 's' (Sí) o 'n' (No).");
            }
        }

        return inputUser;
    }

    public static void registerNewStudent(Scanner sc) {
        name = validateName(sc);
        qualification1 = readQualification(sc, "Ingrese la nota 1:");
        qualification2 = readQualification(sc, "Ingrese la nota 2:");
        qualification3 = readQualification(sc, "Ingrese la nota 3:");
        System.out.println("Estudiante registrado correctamente.");
    }

    public static void registerStudent(Scanner sc) {

        String userAnswer;

        if (!name.equals("N/N")) {
            userAnswer = validateUserAnswer(sc);
            if (userAnswer.equals("s")) {
                registerNewStudent(sc);
            }
        } else {
            registerNewStudent(sc);
        }

    }

    public static void showStudentInformation() {
        if (name.equals("N/N")) {
            System.out.println("No hay ningún estudiante registrado en este momento, registre uno por favor.");
        } else {
            System.out.println("Nombre del estudiante: " + name
                    + "\nNota 1: " + qualification1 +
                    "\nNota 2: " + qualification2 +
                    "\nNota 3: " + qualification3);
        }
    }

    public static void qualificationAverage() {
        if (name.equals("N/N")) {
            System.out.println("No hay ningún estudiante registrado en este momento, registre uno por favor.");
        } else {
            average = (qualification1 + qualification2 + qualification3) / 3;
            System.out.printf("Promedio: %.2f\n", average);
        }
    }

    public static void deleteStudent() {
        name = "N/N";
        average = 0;
        state = "N/N";
        System.out.println("Estudiante eliminado correctamente, ahora podrá ingresar un nuevo estudiante");

    }

}
