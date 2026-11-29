package es.studium;

import java.util.ArrayList;

public class TestHotelASR {

    public static void main(String[] args) {

//    	CREAR
//    	Creamos un array del objeto cliente, y se añadimos varios objetos cargados
    	ArrayList<ClienteASR> clientes = new ArrayList<ClienteASR>();
    	clientes.add(new ClienteASR(null, "12345678A", "Antonio", "Sánchez Romero",   "antSanRom@asr.com","ASR"));
    	clientes.add(new ClienteASR(null, "91011121B", "Manuel",  "López",  		  "manuel@manu.com",  "1234"));
    	clientes.add(new ClienteASR(null, "31415161C", "Laura",   "Martín", 		  "laura@lauro.com",  "1234"));
//    	Se gudardan en BBDD
    	guardarClientes(clientes);

//      LEER
        System.out.println("Clientes creados:");
//      Es una función que recorre el array de clientes y muestra todos los valores de todos los clientes cargados
        mostrarDatosTodosClientes(clientes);
        
//      ACTUALIZAR
        System.out.println("\nActualizamos el email del segundo cliente:");
//      a actualizar datos le pasamos un objeto cliente a actualizar, el campo que queremos actualizar y el valor nuevo de ese campo
        actualizarDato(clientes.get(1), "email", "correo@nuevo.com");

//      ELIMINAR
        System.out.println("\nEliminamos el tercer cliente:");
//        Se le pasa el cliente a borrar y el array de los clientes
        eliminarCliente(clientes.get(2), clientes);
        
        System.out.println("\nMostramos los clientes restantes: ");
        mostrarDatosTodosClientes(clientes);

    }
    
    public static void mostrarDatosCliente(ClienteASR cliente) {
    	
//    	Aquí se lee el contenido de cada cliente y se pasa a limpio para poder mostrarlo por pantalla
    	Integer id = cliente.getIdCliente();
    	
    	System.out.println(
    			    "DNI:       " + ClientePersistenciaASR.leerCliente(id, "dni")
    			+ "\nNombre:    " + ClientePersistenciaASR.leerCliente(id, "nombre")
    			+ "\nApellidos: " + ClientePersistenciaASR.leerCliente(id, "apellidos")
    			+ "\nEmail:     " + ClientePersistenciaASR.leerCliente(id, "email")
    			+ "\nClave:     " + ClientePersistenciaASR.leerCliente(id, "clave"));
    	System.out.println();
    }
    
    public static void mostrarDatosTodosClientes(ArrayList<ClienteASR> clientes) {
    	for (ClienteASR cliente : clientes) {
			mostrarDatosCliente(cliente);
		}
    }
    
    public static void eliminarCliente(ClienteASR cliente, ArrayList<ClienteASR> clientes) {
    	
//    	si la eliminación se efectua entonces lo hace también sobre el objeto
    	if (ClientePersistenciaASR.eliminarCliente(cliente.getIdCliente())) {
    		clientes.remove(cliente);    		
    	} 
    }
    
    public static void actualizarDato(ClienteASR cliente, String columna, String nuevoDato) {

//    	Guardamos una copia del valor anterior
        String valorAntiguo = ClientePersistenciaASR.leerCliente(cliente.getIdCliente(), columna);

//        Nos aseguramos de que las columnas seleccionadas son las permitidas
        if (columna.equals("dni") || columna.equals("nombre") || columna.equals("apellidos") || columna.equals("email") || columna.equals("clave")) {
        	
//        	Si la actualización se ha efectuado pasamos a hacer el mismo cambio en el objeto
        	if (ClientePersistenciaASR.actualizarCliente(cliente.getIdCliente(), columna, nuevoDato)) {

//        		Actualizamos el valor correcto
                switch (columna) {
                    case "dni":
                        cliente.setDni(nuevoDato);
                        break;
                    case "nombre":
                        cliente.setNombre(nuevoDato);
                        break;
                    case "apellidos":
                        cliente.setApellidos(nuevoDato);
                        break;
                    case "email":
                        cliente.setEmail(nuevoDato);
                        break;
                    case "clave":
                        cliente.setClave(nuevoDato);
                        break;
                }

                System.out.println("COLUMNA: " + columna + " > Dato antiguo: " + valorAntiguo + " > Dato nuevo: " + nuevoDato);        	
	        } else {
	        	System.out.println("Error al actualizar");
	        }

        } else {
        	System.out.println("Columna no válida");
        }
    }
    
    public static Integer guardarCliente(ClienteASR cliente) {

//    	Aquí es donde se llama a la clase ClientePersistenciaASR donde ya se hace uso de la clase para subir a BBDD
//    	Esta se llena con los valores del objeto que esté en este momento circulando
        Integer id = ClientePersistenciaASR.crearCliente(
                cliente.getDni(),
                cliente.getNombre(),
                cliente.getApellidos(),
                cliente.getEmail(),
                cliente.getClave());

        cliente.setIdCliente(id);

        return id;
    }
    
    public static void guardarClientes(ArrayList<ClienteASR> clientes) {
//    	Se recorre el array y se van pasando los objetos a la funcion guardarCliente()
        for (ClienteASR cliente : clientes) {
        	guardarCliente(cliente);
        }
    }
}