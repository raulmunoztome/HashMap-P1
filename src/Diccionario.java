import java.util.*;

public class Diccionario {
	Map<String, String> diccionari;

	public Diccionario(String clave, String valor){
		this.diccionari = new HashMap<>();
		diccionari.put(clave.toUpperCase(),valor.toUpperCase());
	}
	
	public boolean addContenido(String clave, String valor) {
		
		if(!clave.isBlank() && !valor.isBlank()) {
			diccionari.put(clave.toUpperCase(), valor);
			return true;
		}
		return false;
	}
	
	public boolean quitarContenido(String clave) {
		
		
		if(diccionari.containsKey(clave.toUpperCase())) {
			
			diccionari.remove(clave.toUpperCase());
			return true;
			
		}
		return false;
	}
	public String saberValor(String clave) {
		
		if(diccionari.containsKey(clave.toUpperCase())) return diccionari.get(clave.toUpperCase());
		return "Palabra no encontrada";
	}
	
	public Map<String, String> devolverLista() {
		
		return diccionari;
		
	}
	
	public int tamDiccionari() {
		
		return diccionari.size();
		
		}
}
