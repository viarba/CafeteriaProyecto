package principal;
import validacion.ValidacionInt;
import gestion.Cafeteria;
import java.util.Scanner;

public class Main {
	/**
	 * Se encarga de ejecutar o lanzar el programa java, mostrar el menu y realizar las opciones u
	 * operaciones seleccionadas // lanzador, vista
	 */
	private static Scanner sc = new Scanner(System.in);

	/**
	 * Ejecuta el programa
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Main().ejecutar();
	}
	/**
	 * Hace posible la muestra del menu y la ejecucion de sus opciones
	 */
	public void ejecutar() {
		Cafeteria cafeteria = new Cafeteria();
		ValidacionInt validacion = new ValidacionInt();
		
		int opcion;
		do {
			opcion = menuPrincipal(validacion);
			procesarOpcion(opcion, cafeteria);

		} while (opcion != 0);
	}
	
	/**
	 * Metodo que se encarga de mostrar el menu y asegurarse que se haga una validacion
	 * @param validacion (valida que la opcion seleccionada sea un entero lo saca de ValidacionInt)
	 * @return devuelve la opcion seleccionada para realizar la operacion
	 */
	public int menuPrincipal(ValidacionInt validacion) {
		System.out.println("\n╔════════════════════════════════╗");
		System.out.println("║   MENÚ PRINCIPAL -- CAFETERIA  ║");
		System.out.println("╠════════════════════════════════╣");
		System.out.println("║ 1. Añadir pedido               ║");
		System.out.println("║ 2. Mostrar pedidos             ║");
		System.out.println("║ 3. Mostrar menú                ║");
		System.out.println("║ 4. Atender siguiente pedido    ║");
		System.out.println("║ 0. Salir                       ║");
		System.out.println("╚════════════════════════════════╝");
		System.out.println("Seleccione una opcion: ");
		int opcion = validacion.leerEntero(sc);
		sc.nextLine();
		return opcion;
	}
	/**
	 * Metodo que se encarga de realizar las opciones seleccionadas que se encuentran en la cafeteria
	 * @param opcion (opcion seleccionada por el cliente)
	 * @param cafeteria (se encarga de gestionar las opciones a realizar)
	 */
	private void procesarOpcion(int opcion, Cafeteria cafeteria) {
		switch(opcion) {
		case 1:
			cafeteria.añadirPedido();
			
			break;
		case 2:
			cafeteria.mostrarPedidos();
			
			break;
		case 3:
			
			cafeteria.mostrarMenu();
			
			break;
		case 4:
			
			cafeteria.atenderPedido();
			
			break;
		default:
			System.out.println("Error");
			break;
		}
	}

}
