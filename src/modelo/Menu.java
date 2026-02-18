package modelo;

import java.util.Map;
import java.util.TreeMap;
import java.util.HashMap;

/**
 * Esta clase va a mostrar el menu con sus productos ordenados o desordenados // vista
 */
public class Menu {
	
	private Map<String, Double> menuDesordenado;
	private TreeMap<String, Double> menuOrdenado;
	
	public Menu() {
		menuDesordenado = new HashMap<>();
		menuOrdenado = new TreeMap<>();
		cargarProductosMenu();
	}
	/**
	 * Metodo que se encarga de cargar los productos del menu con su precio en el HasMap y luego el mismo contenido
	 * lo coloca en el TreeMap
	 */
	public void cargarProductosMenu() {
		menuDesordenado.put("Cafe", 1.50);
		menuDesordenado.put("Galletas", 1.00);
		menuDesordenado.put("Te Verde", 2.00);
		menuDesordenado.put("Churros", 3.00);
		
		menuOrdenado.putAll(menuDesordenado);
	}
	/**
	 * Metodo que recorre el menu y comprueba que el producto que se pide existe en el menu
	 * @param entrada (el producto introducido por el cliente)
	 * @return item (el producto si existe, sino no devuelve null)
	 */
	public String buscarProductoEnMenu(String entrada) {
		
		for (String item:menuDesordenado.keySet()) {
			if (item.equalsIgnoreCase(entrada)) {
				return item;
			}
		}
		return null;	
	}
	/**
	 * Metodo que devuelve el precio del producto solicitado por el cliente
	 * @param nombre (nombre del producto que hay en el menu)
	 * @return el precio del producto en el menu, asociado a su nombre
	 */
	public Double getPrecio(String nombre) {
		return menuDesordenado.get(nombre);
	}

	public Map<String, Double> getMenuDesordenado() {
		return menuDesordenado;
	}

	public void setMenuDesordenado(Map<String, Double> menuDesordenado) {
		this.menuDesordenado = menuDesordenado;
	}

	public TreeMap<String, Double> getMenuOrdenado() {
		return menuOrdenado;
	}

	public void setMenuOrdenado(TreeMap<String, Double> menuOrdenado) {
		this.menuOrdenado = menuOrdenado;
	}
	/**
	 * Metodo que imprime el producto, un guión y su precio correspondiente de forma desordenada
	 * @param titulo (el mensaje de titulo de HasMap)
	 * @param menuDesordenado (el menu desordenado o HasMap)
	 */
	public void mostrarHashMap(String titulo, Map<String, Double> menuDesordenado) {
		System.out.println(titulo);
		for (Map.Entry<String, Double> entry : menuDesordenado.entrySet()) {
			System.out.println(entry.getKey() + " - " + entry.getValue() + "€");
		}
	}
	/**
	 * Metodo que imprime el producto, un guión y su precio correspondiente de forma ordenada
	 * @param titulo (el mensaje de titulo de TreeMap)
	 * @param menuOrdenado (el menu ordenado o TreeMap)
	 */
	public void mostrarTreeMap(String titulo, Map<String, Double> menuOrdenado) {
		System.out.println(titulo);
		for (Map.Entry<String, Double> entry : menuOrdenado.entrySet()) {
			System.out.println(entry.getKey() + " - " + entry.getValue() + "€");
		}
	}


	
	
}
