String texto1 = "1234";
String texto2 = "1234a";
String texto3 = "Hola 1234";

// Patrón: exactamente 4 dígitos
System.out.println(texto1.matches("[0-9]{4}")); // true  -> toda la cadena son 4 números
System.out.println(texto2.matches("[0-9]{4}")); // false -> sobra la 'a'
System.out.println(texto3.matches("[0-9]{4}")); // false -> aunque contiene "1234", no es TODA la cadena
//DNI español (8 dígitos + 1 letra válida):
^[0-9]{8}[TRWAGMYFPDXBNJZSQVHLCKE]$
//Matrícula española actual (4 dígitos + 3 consonantes):
^[0-9]{4}[BCDFGHJKLMNPRSTVWXYZ]{3}$
