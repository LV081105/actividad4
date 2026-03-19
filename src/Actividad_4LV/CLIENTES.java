package Actividad_4LV;

public class CLIENTES {
	String nombre, apellido, documento, telefono, correo, direccion, ciudad, codigoPostal, categoria, tipoTarjeta,
			wallet;
	int codigoSeguridad, numeroTarjeta;
	double balanceCuenta, deudaTarjeta, balanceFinal;

	public CLIENTES() {
	}

	public CLIENTES(String nombre, String apellido, String documento, String telefono, String correo, String direccion,
			String ciudad, String codigoPostal, String categoria, String tipoTarjeta, String wallet,
			int codigoSeguridad, int numeroTarjeta, double balanceCuenta, double deudaTarjeta) {

		this.nombre = nombre;
		this.apellido = apellido;
		this.documento = documento;
		this.telefono = telefono;
		this.correo = correo;
		this.direccion = direccion;
		this.ciudad = ciudad;
		this.codigoPostal = codigoPostal;
		this.categoria = categoria;
		this.tipoTarjeta = tipoTarjeta;
		this.wallet = wallet;
		this.codigoSeguridad = codigoSeguridad;
		this.numeroTarjeta = numeroTarjeta;
		this.balanceCuenta = balanceCuenta;
		this.deudaTarjeta = deudaTarjeta;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public String getDocumento() {
		return documento;
	}

	public void setDocumento(String documento) {
		this.documento = documento;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getCiudad() {
		return ciudad;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}

	public String getCodigoPostal() {
		return codigoPostal;
	}

	public void setCodigoPostal(String codigoPostal) {
		this.codigoPostal = codigoPostal;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public String getTipoTarjeta() {
		return tipoTarjeta;
	}

	public void setTipoTarjeta(String tipoTarjeta) {
		this.tipoTarjeta = tipoTarjeta;
	}

	public String getWallet() {
		return wallet;
	}

	public void setWallet(String wallet) {
		this.wallet = wallet;
	}

	public int getCodigoSeguridad() {
		return codigoSeguridad;
	}

	public void setCodigoSeguridad(int codigoSeguridad) {
		this.codigoSeguridad = codigoSeguridad;
	}

	public int getNumeroTarjeta() {
		return numeroTarjeta;
	}

	public void setNumeroTarjeta(int numeroTarjeta) {
		this.numeroTarjeta = numeroTarjeta;
	}

	public double getBalanceCuenta() {
		return balanceCuenta;
	}

	public void setBalanceCuenta(double balanceCuenta) {
		this.balanceCuenta = balanceCuenta;
	}

	public double getDeudaTarjeta() {
		return deudaTarjeta;
	}

	public void setDeudaTarjeta(double deudaTarjeta) {
		this.deudaTarjeta = deudaTarjeta;
	}

	public String mostrarResumen() {
		return "Cliente [Nombre=" + nombre + ", Apellido=" + apellido + ", Documento=" + documento + ", telefono="
				+ telefono + ", correo=" + correo + ", direccion=" + direccion + ", ciudad=" + ciudad
				+ ", codigoPostal=" + codigoPostal + ", categoria=" + categoria + ", tipoTarjeta=" + tipoTarjeta
				+ ", wallet=" + wallet + ", codigoSeguridad=" + codigoSeguridad + ", numeroTarjeta=" + numeroTarjeta
				+ ", balanceCuenta=" + balanceCuenta + ", deudaTarjeta=" + deudaTarjeta + ", balanceFinal="
				+ balanceFinal + "]";
	}

	public void cobroMantenimiento() {
		deudaTarjeta += 5000.00;
	}

	public void interesAhorro() {
		balanceCuenta *= 1.10;
	}

	public void liquidacion() {
		balanceFinal = balanceCuenta - deudaTarjeta;

		System.out.println("A fin de mes tenes:");
		System.out.println("Saldo en cuenta: $" + balanceFinal);
	}
}