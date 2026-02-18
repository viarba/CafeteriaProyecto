package modelo;
/**
 * Contiene los atributos de los productos que son nombre y precio, construye el pedido del cliente // logica
 */

public class Producto {
	
	private String nombre;
	private double precio;
	
	/**
	 * Se encarga de que si el nombre es nulo o esta vacio y si el precio es menor o igual a 0 imprime un mensaje
	 * de error
	 * @param nombre (nombre asociado al producto)
	 * @param precio (el precio del producto)
	 */
	public Producto(String nombre, double precio) {
		if (nombre == null || nombre.isEmpty()) {
			System.out.print("El nombre no puede estar vacío o nulo");
		}
		if (precio <= 0) {
			System.out.print("El precio debe ser mayor que 0");
        }
        this.nombre = nombre;
        this.precio = precio;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}
	@Override
	/**
	 * Metodo que le da formato a la visualizacion del producto con su precio
	 * @return devuelve el nombre - precio€
	 */
	public String toString() {
		return nombre + " - " + precio + "€";
	}
}
