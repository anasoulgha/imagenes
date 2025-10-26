package es.etg.dam.imagen;

public class AppConversor {

    private static final String MENSAJE_USO = "Comando para que funcione: java -cp imagen/target/classes es.etg.dam.imagen.AppConversor monalisa.jpg monalisa.png";

    public static void main(String[] args) throws Exception {
        if (args.length != 2) {
            System.out.println(MENSAJE_USO);
            return;
        }

        String imagenEntrada = args[0];
        String imagenSalida = args[1];

        Conversor conversor = new GestorConversor();
        conversor.convertir(imagenEntrada, imagenSalida);

    }
}
