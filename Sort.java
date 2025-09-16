/** Samuel Rincon Rodriguez y Marco Rodriguez **/
import java.util.Scanner;

public class Sort {
    public static void main(String[] args) {
        String[] nombre = new String[30];
        float[] salario = new float[30];

        boolean ACTIVO = true;
        Scanner datos = new Scanner(System.in);
        int totalUsuarios = 0;
        char opcion;
        int posEditar;
        int posBorrar;
        String lineaDatos;
        char subopcion;

        while (ACTIVO) {
            opcion = menu();
            switch (opcion) {
                case '1' -> {
                    if (totalUsuarios < 30) {
                        System.out.println("Escriba el nombre de usuario:");
                        nombre[totalUsuarios] = datos.nextLine();

                        System.out.println("Escriba el salario del usuario:");
                        salario[totalUsuarios] = datos.nextFloat();
                        datos.nextLine();

                        totalUsuarios++;
                    } else {
                        System.out.println("No se pueden agregar mas usuarios (maximo 30).");
                    }
                }

                case '2' -> {
                    if (totalUsuarios == 0) {
                        System.out.println("No hay usuarios registrados.");
                    } else {
                        
                        sortOrdenar(nombre, salario, 0, totalUsuarios - 1);

                        for (int i = 0; i < totalUsuarios; i++) {
                            System.out.println("\nUsuario #" + i);
                            System.out.println("Nombre: " + nombre[i]);
                            System.out.println("Salario: " + salario[i]);
                        }
                    }
                }

                case '3' -> {
                    if (totalUsuarios == 0) {
                        System.out.println("No hay usuarios para editar.");
                        break;
                    }

                    System.out.println("Ingrese la posición del usuario a editar (0 - " + (totalUsuarios - 1) + "):");
                    posEditar = datos.nextInt();
                    datos.nextLine();
                    
                    if (posEditar < 0 || posEditar >= totalUsuarios) {
                        System.out.println("Posición inválida.");
                        break;
                    }
                    
                    subopcion = editar();
                    
                    switch (subopcion) {
                        case '1':
                            System.out.println("Nuevo nombre:");
                            nombre[posEditar] = datos.nextLine();
                            break;
                            
                        case '2':
                            System.out.println("Nuevo salario:");
                            salario[posEditar] = datos.nextFloat();
                            datos.nextLine(); // limpiar buffer
                            break;
                            
                        default:
                            System.out.println("Edición cancelada.");
                            break;
                    }           }

                case '4' -> {
                    if (totalUsuarios == 0) {
                        System.out.println("No hay usuarios para borrar.");
                    } else {
                        System.out.println("Ingrese la posicion del usuario a borrar (0 - " + (totalUsuarios - 1) + "):");
                        posBorrar = datos.nextInt();
                        datos.nextLine();

                        if (posBorrar >= 0 && posBorrar < totalUsuarios) {
                            for (int i = posBorrar; i < totalUsuarios - 1; i++) {
                                nombre[i] = nombre[i + 1];
                                salario[i] = salario[i + 1];
                            }
                            nombre[totalUsuarios - 1] = "";
                            salario[totalUsuarios - 1] = 0;

                            totalUsuarios--;
                            System.out.println("Usuario borrado.");
                        } else {
                            System.out.println("Posicion invalida.");
                        }
                    }
                }

                case '5' -> ACTIVO = false;

                default -> System.out.println("Opcion no reconocida.");
            }
        }

        datos.close();
    }

    public static char menu() {
        Scanner input = new Scanner(System.in);
        System.out.println("-----------------------");
        System.out.println("|       Menu          |");
        System.out.println("| 1 - Crear usuario   |");
        System.out.println("| 2 - Ver usuarios    |");
        System.out.println("| 3 - Editar usuario  |");
        System.out.println("| 4 - Borrar usuario  |");
        System.out.println("| 5 - Terminar        |");
        System.out.println("-----------------------");
        System.out.print("Opcion: ");
        String entrada = input.nextLine();
        return entrada.charAt(0);
    }

    public static char editar() {
        Scanner input = new Scanner(System.in);
        System.out.println("-----------------------");
        System.out.println("|   Editar usuario    |");
        System.out.println("| 1 - Nombre          |");
        System.out.println("| 2 - Salario         |");
        System.out.println("| 3 - Cancelar        |");
        System.out.println("-----------------------");
        System.out.print("Opcion: ");
        String entrada = input.nextLine();
        return entrada.charAt(0);
    }

    public static void sortOrdenar(String[] nombre, float[] salario, int inicio, int fin) {
    int mitad;
    if (inicio < fin) {
        mitad = particion(nombre, salario, inicio, fin);
        sortOrdenar(nombre, salario, inicio, mitad - 1);
        sortOrdenar(nombre, salario, mitad + 1, fin);
    }
}
public static int particion(String[] nombre, float[] salario, int inicio, int fin) {
    String pivot = nombre[fin];
    int i = inicio - 1;
    int j;
    String tempNombre;
    float tempSalario;

    for (j = inicio; j < fin; j++) {
        if (nombre[j].compareToIgnoreCase(pivot) <= 0) {
            i++;

            tempNombre = nombre[i];
            nombre[i] = nombre[j];
            nombre[j] = tempNombre;

            tempSalario = salario[i];
            salario[i] = salario[j];
            salario[j] = tempSalario;
        }
    }

    
    tempNombre = nombre[i + 1];
    nombre[i + 1] = nombre[fin];
    nombre[fin] = tempNombre;

    tempSalario = salario[i + 1];
    salario[i + 1] = salario[fin];
    salario[fin] = tempSalario;

    return i + 1;
}
}
