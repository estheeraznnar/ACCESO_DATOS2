import model.Pedido;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/*
* apartado 1- Carga de datos con Java NIO.2 y validacion Regex
* Imprime por consonla los datos cargados
*   - Utilizando la API Java NIO.2, verifica que el fichero datos/entrada/pedidos.csv existe. Tambien puedes usar Java.io pero la clasificaion sera 0 (0.25)
*   - Filtra y carga en una lista pedido unicamente aquellos registros cuyo id_pedido cumpla el patron exacto PED- seguido de 3 digitos
*       (usando expresiones regulares, si no usas expresiones regulares la calificacion sera inferior a 0.45) El registro ORD-999 debe quedar descartado (0.75)
* apartado 2- Consultas funcionales con API Stram
* Implementa las siguientes consultas sobre la lista de pedidos cargada(sin modificar la lista original) y muestra por consola:
*   - Mostrar el importe total acumulado por cada Categoria (0.4)
*   - contar cuantos pedidos incluye n en el articulo "Funda Silicona" en su lista de articulos (devolviendo un Long) (0.4)
*   - Filtrado y ordenacion: Mostrar por consola el id_pedido, el clientr y el importe de los pedidos de la categoria "Electrónica"
*       cuyo importe sea superior a 150€, ordenados de mayor a menor importe. (0.4)
*   - Comprobacion de condicion: Comprobar si existe algun pedido en estado "cancelado" cuyo importe supoere los 100€ (debolbiendo boolean) (0.3)
* apartado3- Exportación de resultados con Java NIO.2
*   - Crea el directorio datos/salida (si no existe) y genera el fichero datos/salida/alertas_pendientes.txt excribiendo cada linea el formato cliente -> id_pedido (importe€)
*       para todos los pedido en estado pendiente que superen los 100€ (0.5)
*   Ejem: Elena Soto -> PED-107(210.0€)
*   - En caso de realizar la exportacion anterior con java.io (0.1)
* */
public class Main {
    public static void main(String[] args) {

        Path rutaEntrada = Path.of("datos", "entrada", "pedidos.csv");
        //existe el fichero?
        if (!Files.exists(rutaEntrada)){
            System.err.println("Error: El fichero " + rutaEntrada + " no existe");
            return;
        }

        List<Pedido> pedidos;
        Pattern patronId = Pattern.compile("^PED-\\d{3}$");

        //Leemos el fichero, saltamos la cabecera y pasamos el POJO
        try (Stream<String> lineas = Files.lines(rutaEntrada)){

            //System.out.println(lineas);
            pedidos = lineas.skip(1)
                    .map(linea -> linea.split(";"))
                    .filter(campos -> patronId.matcher(campos[0]).matches())
                    .map(campos -> new Pedido(
                            campos[0],
                            campos[1],
                            campos[2],
                            Double.parseDouble(campos[3]),
                            campos[4],
                            Arrays.asList(campos[5].split("\\|"))
                    ))
                    .toList();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        System.out.println(pedidos);

        //trabajo con pedidos






    }
}