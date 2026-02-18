package gestion;

import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;
import modelo.Menu;
import modelo.Pedido;
import modelo.Producto;
/**
 * Gestionar opciones del menu // controlador
 */
public class Cafeteria {
	private Menu menu;
	private List<Pedido> pedidosArrayList;
	private LinkedList<Pedido> pedidosLinkedList;
	private static Scanner sc = new Scanner(System.in);
	private static final String COMANDO_FIN = "fin";
	
	public Cafeteria() {
		menu = new Menu();
		this.pedidosArrayList = new ArrayList<>();
		this.pedidosLinkedList = new LinkedList<>();
	}
	
	public void añadirPedido() {
		System.out.println("Nombre del cliente: ");
		String cliente = sc.nextLine().trim();
		
		Pedido pedido = new Pedido(cliente);
		
		while(true) {
			System.out.println("Introduce producto a tu pedido (o ' " + COMANDO_FIN + " ' para terminar): ");
			String entrada = sc.nextLine().trim();
			
			if (entrada.equalsIgnoreCase(COMANDO_FIN)) {
				break;
			}
			String productoValido = menu.buscarProductoEnMenu(entrada);
			if(productoValido != null) {
				double precio = menu.getPrecio(productoValido);
				
				Producto producto = new Producto(productoValido, precio);
				pedido.agregarProducto(producto);
				
				System.out.println("Producto añadido correctamente.");
			} else {
				System.out.println("Producto no añadido. No existe");
			}
		}
		pedidosArrayList.add(pedido);
		pedidosLinkedList.add(pedido);
		System.out.println("Pedido añadido");
	}
	
	public void mostrarPedidos() {
		System.out.println("Pedidos en ArrayList (orden de llegada): ");
		for (Pedido pedidos : pedidosArrayList) {
			System.out.println(pedidos);
		}
		
		System.out.println("Pedidos en LinkedList (cola de atencion): ");
		for (Pedido pedidos : pedidosLinkedList) {
			System.out.println(pedidos);
		}
	}
	
	public void mostrarMenu() {
		menu.mostrarHashMap("Menu (HashMap, sin ordenar):", menu.getMenuDesordenado());
		menu.mostrarTreeMap("Menu (TreeMap, ordenado):", menu.getMenuOrdenado());
	}
	
	public void atenderPedido() {
		System.out.println("Atendiendo pedido");
		if (!pedidosLinkedList.isEmpty()) {
			Pedido pedidoAtendido = pedidosLinkedList.removeFirst();
		    pedidosArrayList.remove(pedidoAtendido);
		    
		    System.out.println("Atendiendo a " + pedidoAtendido);
		} else {
			System.out.println("No quedan pedidos");
		}
	}
	
}
