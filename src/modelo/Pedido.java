package modelo;

import java.util.ArrayList;
/**
 * Se encarga de formar el pedido del cliente con su nombre y los productos pedidos
 */
public class Pedido {
	
	private String cliente;
	private ArrayList<Producto> productos;
	
	/**
	 * Si el nombre es nulo o vacio imprime un mensaje de error
	 * @param cliente (el nombre del cliente que realiza el pedido
	 */
	public Pedido(String cliente) {
		if (cliente == null || cliente.isEmpty()) {
			System.out.print("El cliente no puede estar vacio o nulo");
		}
		this.cliente = cliente;
		this.productos = new ArrayList<>();
	}
	/**
	 * Se encarga de agregar un producto al pedido
	 * @param añadir (añade el producto al pedido)
	 */
	public void agregarProducto(Producto añadir) {
		productos.add(añadir);
	}
	/**
	 * Metodo que le da formato a la visualizacion del nombre del cliente con los productos solicitados
	 * @return devuelve el nombre del cliente -> y los productos pedidos
	 */
	@Override
	public String toString() {
		return cliente + " -> " + productos;
	}
}
