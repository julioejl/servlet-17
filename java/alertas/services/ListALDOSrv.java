package lra.alertas.services;

import archit.controller.Service;
import archit.logger.Trace;
import archit.objects.Grid;
import archit.objects.IOobject;
import lra.alertas.bd.ListALDOBD;
import lra.alertas.bd.ListALDOBDIn;
import utils.Literales;

/**
 * Servicio de consulta de documentos adjuntos ({@code LR2TALDO}). Permite
 * filtrar por múltiples criterios opcionales y devuelve el resultado en una
 * {@link Grid} denominada {@code gdDocumentos}.
 * 
 * Variables de Entrada:
 * <ul>
 *   <li>{@code cdgestor} (String): Identificador del gestor cuyas documentos se desean revisar.</li>
 *   <li>{@code nbdocale} (String): Nombre documento adjunto alerta.</li>
 *   <li>{@code fhaltaxx} (String dd/MM/yyyy): Fecha concreta del alta del documento.</li>
 *   <li>{@code fhdesdex} (String dd/MM/yyyy): Fecha inicial del rango temporal de filtrado.</li>
 *   <li>{@code fhhastax} (String dd/MM/yyyy): Fecha final del rango temporal de filtrado.</li>
 *   <li>{@code mcencrip} (String): Indicador documento encriptado.</li>
 *   <li>{@code extendoc} (String): Extension documento.</li>
 * </ul>
 *   
 * Variables de Salida:
 * <ul>
 *   <li>{@code cderror} (String): Código numérico de error; 0 indica ejecución correcta.</li>
 *   <li>{@code txerror} (String): Mensaje asociado al código de error.</li>
 *   <li>{@code gdDocumentos} ({@link Grid}): Rejilla con los documentos recuperados.</li>
 * </ul>
 * 
 * @author RafaelBallester
 * @version 1.0
 */
public class ListALDOSrv extends Service {

	/**
     * Declara los parámetros de entrada que admite la consulta. Todos ellos son opcionales,
     * pero se exponen en el {@link IOobject} para que el framework pueda generar formularios
     * y validaciones básicas automáticamente.
     *
     * @return estructura vacía con la definición de filtros soportados
     */
    @Override
    public IOobject instanceOfInput() {
        IOobject input = null;
        try {
            input = new IOobject();
            input.addVariable(Literales.CDGESTOR);
            input.addVariable(Literales.NBDOCALE);
            input.addVariable(Literales.FHALTAXX);
            input.addVariable(Literales.FHDESDEX);
            input.addVariable(Literales.FHHASTAX);
            input.addVariable(Literales.MCENCRIP);
            input.addVariable(Literales.EXTENDOC);
        } catch (Exception e) {
            Trace.trace(Trace.ERROR, e);
        }
        return input;
    }

    /**
     * Define la estructura de salida: código/mensaje y la rejilla con los resultados.
     *
     * @return {@link IOobject} preparado para publicar el resultado de la consulta
     */
    @Override
    public IOobject instanceOfOutput() {
        IOobject output = null;
        try {
            output = new IOobject();
            output.addVariable(Literales.CDERROR);
            output.addVariable(Literales.TXERROR);
            output.addVariable("gdDocumentos");
        } catch (Exception e) {
            Trace.trace(Trace.ERROR, e);
        }
        return output;
    }

    /**
     * Lógica principal del servicio de listado:
     * <ol>
     *   <li>Traslada los filtros recibidos al contenedor tipado {@link ListALDOBDIn}.</li>
     *   <li>Invoca a {@link ListALDOBD} para ejecutar la consulta parametrizada.</li>
     *   <li>Puebla la salida con la rejilla y el estado de la operación.</li>
     * </ol>
     * Ante cualquier excepción se informa con código 1 y se deja constancia en los logs.
     *
     * @param input  filtros proporcionados por la capa consumidora
     * @param output contenedor donde se escribirá el resultado de la consulta
     */
    @Override
    public void process(IOobject input, IOobject output) {
        String cderror = "0";
        String txerror = "OK";

        try {
            ListALDOBDIn bdin = new ListALDOBDIn(input);
			
            ListALDOBD bd = new ListALDOBD(bdin);
            bd.setConnection(getConnection());
            Grid grid = bd.execSelect();
            output.setGrid("gdDocumentos", grid);
        } catch (Exception e) {
            cderror = "1";
            txerror = "Error consultando documentos LR2TALDO";
            Trace.trace(Trace.ERROR, e);
        } finally {
            try {
                output.setValue(Literales.CDERROR, cderror);
                output.setValue(Literales.TXERROR, txerror);
            } catch (Exception ex) {
                Trace.trace(Trace.ERROR, ex);
            }
            try {
                freeConnection();
            } catch (Exception ex) {
                Trace.trace(Trace.ERROR, ex);
            }
        }
    }
}
