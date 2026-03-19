package Actividad_4LV;

public class MAIN {

	public static void main(String[] args) {
		CLIENTES clienteUno = new CLIENTES();

        clienteUno.setNombre("Luz");
        clienteUno.setApellido("Valdivia");
        clienteUno.setDocumento("49008066");
        clienteUno.setTelefono("1126933922");
        clienteUno.setCorreo("luluagustinavaldivia08@gmail.com");
        clienteUno.setDireccion("Mariano acosta 3500");
        clienteUno.setCiudad("CABA");
        clienteUno.setCodigoPostal("1427");
        clienteUno.setCategoria("A");
        clienteUno.setTipoTarjeta("VISA");
        clienteUno.setWallet("Black");
        clienteUno.setCodigoSeguridad(754);
        clienteUno.setNumeroTarjeta(987654);
        clienteUno.setBalanceCuenta(10229.13);
        clienteUno.setDeudaTarjeta(5000.75);

        clienteUno.cobroMantenimiento();
        clienteUno.interesAhorro();
        clienteUno.liquidacion();
        System.out.println(clienteUno.mostrarResumen());
    }

	}


