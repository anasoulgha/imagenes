package es.etg.dam.imagen;

public class GestorConversor implements Conversor {

    private static final String RUTA = "imagen/src/main/resources/";
    private static final String COMANDO_CONVERT = "convert ";

    public void convertir(String imagenEntrada, String imagenSalida) throws Exception {

        String rutaEntrada = RUTA + imagenEntrada;

        String comando = COMANDO_CONVERT + rutaEntrada + " " + imagenSalida;

        Process proceso = Runtime.getRuntime().exec(comando);

    }

}
