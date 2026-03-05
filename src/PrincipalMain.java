import java.util.*;

public class PrincipalMain {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		Diccionario dic = new Diccionario("Átomo", "Unidad básica de la materia.");
		dic.addContenido("Fotosíntesis", "Proceso por el que las plantas producen alimento con luz.");
		dic.addContenido("Inercia", "Resistencia de un cuerpo a cambiar su estado.");
		dic.addContenido("Ecosistema", "Conjunto de seres vivos y su entorno.");
			
		String opcion = "10";
		while(!opcion.equals("0")) {
			
			System.out.println("Introduce el número de la opción: \n");
			pintarMenu();
			opcion = sc.nextLine();
			String palabra, significado;
			switch(Integer.parseInt(opcion)) {
			
			case 0:
				System.out.println("\nADIOS!!!!");
				break;
				
			case 1:
				System.out.println("Introduce la palabra: ");
				palabra = sc.nextLine();
				
				System.out.println("Introduce su significado: ");
				significado = sc.nextLine();
				
				if(dic.addContenido(palabra,significado))System.out.println("Palabra añadida");
				else System.out.println("Error en añadir la palabra");
				break;
				
			case 2:
				System.out.println("Introduce la palabra a eliminar: ");
				palabra = sc.nextLine();
				
				if(dic.quitarContenido(palabra)) System.out.println(palabra+" eliminada!");
				else System.out.println("Palabra no encontrada en el diccionario");
				break;
				
			case 3:
				System.out.println("Introduce la palabra a consultar: ");
				palabra = sc.nextLine();
				
				System.out.println(dic.saberValor(palabra));
				break;
				
			case 4:
				Map<String, String> recibido = dic.devolverLista();
				
				for(Map.Entry<String, String> entrada : recibido.entrySet()) {
					
					System.out.println(entrada.getKey()+" -> "+entrada.getValue());
					
				}
				System.out.println("");
				break;
				
			case 5:
				System.out.println("Actualmente hay "+dic.tamDiccionari()+" palabras dentro del diccionario\n");
				break;
				
				
			}
		}
		
	}
	public static void pintarMenu() {
		System.out.println("1 -> Introducir una palabra y su significado: ");
		System.out.println("2 -> Eliminar palabra y significado:  ");
		System.out.println("3 -> Consultar definición de una palabra:  ");
		System.out.println("4 -> Listar todo el contenido del diccionario: ");
		System.out.println("5 -> Tamaño del diccionario: ");
		System.out.println("0 -> SALIR DEL PROGRAMA");
	}

}
