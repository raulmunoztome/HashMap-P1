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
			//pintar menu es un metodo que tengo abajo del todo para no llenar el principio de SySos
			opcion = sc.nextLine();
			String palabra, significado;
			
			//le pido al usuario el numero pero lo pido como String, porque los enteros da problemas con el Scanner.
			//luego paso el String a Entero, con el Integer.parseInt(opcion) y se lo paso al switch
			switch(Integer.parseInt(opcion)) {
			
			case 0:
				System.out.println("\nADIOS!!!!");
				break;
				
			case 1:
				//AÑADIR NUEVA PALABRA Y SIGNIFICADO
				System.out.println("Introduce la palabra: ");
				palabra = sc.nextLine();
				
				System.out.println("Introduce su significado: ");
				significado = sc.nextLine();
				
				if(dic.addContenido(palabra,significado))System.out.println("Palabra añadida");
				else System.out.println("Error en añadir la palabra");
				break;
				
			case 2:
				//ELIMINAR PALABRA Y SIG.
				System.out.println("Introduce la palabra a eliminar: ");
				palabra = sc.nextLine();
				
				if(dic.quitarContenido(palabra)) System.out.println(palabra+" eliminada!");
				else System.out.println("Palabra no encontrada en el diccionario");
				break;
				
			case 3:
				//CONSULTAR SIG.
				System.out.println("Introduce la palabra a consultar: ");
				palabra = sc.nextLine();
				
				System.out.println(dic.saberValor(palabra));
				break;
				
			case 4:
				//RECIBO EL DICCIONARIO ACTUALIZADO CADA VEZ PARA MOSTRARLO
				Map<String, String> recibido = dic.devolverLista();
				
				for(Map.Entry<String, String> entrada : recibido.entrySet()) {
					//modo de recorrerlo con HashMap for(tipo de dato(Map) + nombre que le doy a cada uno(entrada) + de donde cojo los valores(recibido.entrySet) )
					System.out.println(entrada.getKey()+" -> "+entrada.getValue());
					
				}
				System.out.println("");
				break;
				
			case 5:
				//TAMAÑO DEL DICCIONARIO
				System.out.println("Actualmente hay "+dic.tamDiccionari()+" palabras dentro del diccionario\n");
				break;
				
				
			}
		}
		sc.close();
		
	}
	public static void pintarMenu() {
		//ME PINTA EL MENU CADA VEZ QUE LO LLAMO. VOID PORQUE NO DEVUELVE NADA; SOLO PINTA
		System.out.println("1 -> Introducir una palabra y su significado: ");
		System.out.println("2 -> Eliminar palabra y significado:  ");
		System.out.println("3 -> Consultar definición de una palabra:  ");
		System.out.println("4 -> Listar todo el contenido del diccionario: ");
		System.out.println("5 -> Tamaño del diccionario: ");
		System.out.println("0 -> SALIR DEL PROGRAMA");
	}

}
