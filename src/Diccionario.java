import java.util.*;

public class Diccionario {
	Map<String, String> diccionari;

	public Diccionario(String clave, String valor){
		//lo instancio con una palabra al menos dentro del diccionario.
		this.diccionari = new HashMap<>();
		diccionari.put(clave.toUpperCase(),valor.toUpperCase());
	}
	
	public boolean addContenido(String clave, String valor) {
		//si la clave y el valor no están vacios, los añade con el 'put' dentro del HashMap (el diccionario)
		if(!clave.isBlank() && !valor.isBlank()) {
			diccionari.put(clave.toUpperCase(), valor);
			return true;
		}
		return false;
	}
	
	public boolean quitarContenido(String clave) {
		
		//miro si está la clave dentro del HashMap (la clave siempre la guardo y la busco en mayusculas para evitar errores)
		if(diccionari.containsKey(clave.toUpperCase())) {
			//entonces la borro
			diccionari.remove(clave.toUpperCase());
			return true;
			
		}
		return false;
	}
	public String saberValor(String clave) {
		
		//indicando la clave (la palabra) busca que existe dentro del HashMap y le devuelve el significado(el valor).
		if(diccionari.containsKey(clave.toUpperCase())) return diccionari.get(clave.toUpperCase());
		return "Palabra no encontrada";
	}
	
	public Map<String, String> devolverLista() {
		//devuelve el Hashmap completo para recorrerlo en un for en el main
		return diccionari;
		
	}
	
	public int tamDiccionari() {
		//numero de palabras en el diccionario
		return diccionari.size();
		
		}
}
