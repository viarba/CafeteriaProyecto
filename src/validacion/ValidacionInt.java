package validacion;
import java.util.Scanner;

/**
 * Valida que la opcion seleccionada para realizar las operaciones es valida
 */

public class ValidacionInt {
	/**
	 * Metodo que lee que la opcion inrtoducida sea un numero entero
	 * @param sc (escaner que se encarga de leer lo introducido por consola)
	 * @return devuelve el numero entero introducido
	 */
	public int leerEntero(Scanner sc) {
		while(!sc.hasNextInt()) {
			System.out.print("Por favor, introduce un numero valido: ");
			sc.next();
		}
		return sc.nextInt();
	}
}
