public class TestReferencias {

    public static void modificar(Caja c) {
        c.setContenido("modificada");
    }

    public static void reasignar(Caja c) {
        c = new Caja("nueva");
    }

    public static void incrementar(int n) {
        n += 10;
    }

    public static void main(String[] args) {
        Caja miCaja = new Caja("original");
        int numero = 5;

        // 1. Llamada a modificar(miCaja)
        // Predicción: Se mostrará "modificada", porque la referencia copiada apunta al mismo objeto en memoria.
        modificar(miCaja);
        System.out.println("Tras modificar: " + miCaja.getContenido());

        // 2. Llamada a reasignar(miCaja)
        // Predicción: Seguirá mostrando "modificada", porque reasignar solo cambia la referencia local del método.
        reasignar(miCaja);
        System.out.println("Tras reasignar: " + miCaja.getContenido());

        // 3. Llamada a incrementar(numero)
        // Predicción: Seguirá mostrando 5, porque los tipos primitivos (int) se pasan por valor (se copia el número).
        incrementar(numero);
        System.out.println("Tras incrementar: " + numero);

        // 4. Dos referencias apuntando al mismo objeto
        Caja a = new Caja("libros");
        Caja b = a;
        b.setContenido("ropa");
        System.out.println("Contenido de a tras modificar b: " + a.getContenido());


        // 5. Referencia nula y NullPointerException
        Caja c = null;
        try {
            // Predicción: Se producirá una NullPointerException porque c no apunta a ningún objeto real.
            System.out.println(c.getContenido());
        } catch (NullPointerException e) {
            System.out.println("Excepción capturada: No se puede llamar a un método sobre una referencia null.");
        }
    }
}
