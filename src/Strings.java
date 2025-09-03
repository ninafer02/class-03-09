public class Strings {
    public static void main(String[] args) {

        String saludo = "Bienvenido ";
        String nombre = "Pepe";

        System.out.println(saludo + nombre);

        String a = "hola";
        String b = new String("hola");

        System.out.println(a == b);
        System.out.println(a.equals(b));

        System.out.println("numeros de caracteres del saludo");
        System.out.println(saludo.length());

        System.out.println("Compara ignorando mayúsculas y minúsculas");
        System.out.println(a.equalsIgnoreCase("Hola"));

        System.out.println("Compara cadenas en orden alfabético (diccionario)");
        System.out.println(saludo.compareTo(nombre));

        System.out.println("Elimina espacios antes y despues del texto");
        System.out.println(saludo.trim() + nombre);

        System.out.println("Devuelve el carácter en una posición (inicia en 0).");
        System.out.println(saludo.charAt(4)); //deberia devoler 'v'

        System.out.println("Convierte el texto en un arreglo de caractes");
        char[] letras = saludo.toCharArray();
        System.out.println(letras[0]);
        for (char letra : letras) {
            System.out.println(letra);
        }

        System.out.println("Devuelve la subcadena de un texto");
        System.out.println(saludo.substring(0, 4));

        System.out.println("Indica la posición donde aparece un texto por primera vez.");
        String frase = "Pensamiento computacional";
        System.out.println(frase.indexOf("compu"));

        System.out.println("Divide un texto en partes según un separador.");
        String[] arreglo = frase.split(" ");
        System.out.println(arreglo[0]);
        System.out.println(arreglo[1]);

    }
}