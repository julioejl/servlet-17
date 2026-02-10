package lra.alertas.services;

import archit.controller.Service;
import archit.logger.Trace;
import archit.objects.Grid;
import archit.objects.IOobject;
import lra.alertas.bd.ListALV2BD;
import lra.alertas.bd.ListALV2BDIn;
import utils.Literales;

/**
 * Servicio de consulta para la tabla {@code LR2TALV2}.
 * <p>
 * Este servicio expone un conjunto de filtros opcionales que permiten recuperar
 * las alertas configuradas en el sistema aplicando múltiples criterios sobre la
 * tabla fuente.
 * Entradas:
 * <ul>
 *   <li>{@code cdgestor} (String): Identificador del gestor cuyas alertas se desean revisar.</li>
 *   <li>{@code cdcompan} (String): Código de la compañía para acotar el ámbito de búsqueda.</li>
 *   <li>{@code fhaltaxx} (String dd/MM/yyyy): Fecha concreta del alta de la alerta.</li>
 *   <li>{@code fhdesdex} (String dd/MM/yyyy): Fecha inicial del rango temporal de filtrado.</li>
 *   <li>{@code fhhastax} (String dd/MM/yyyy): Fecha final del rango temporal de filtrado.</li>
 *   <li>{@code tpalerta} (String): Tipo funcional de la alerta almacenada.</li>
 *   <li>{@code nbhtmlal} (String): Nombre del HTML asociado al contenido de la alerta.</li>
 *   <li>{@code txasunto} (String): Texto del asunto utilizado en la notificación.</li>
 *   <li>{@code txemafor} (String): Dirección de correo del remitente.</li>
 *   <li>{@code txemaccc} (String): Lista de direcciones incluidas en copia oculta.</li>
 *   <li>{@code txemacco} (String): Lista de direcciones incluidas en copia.</li>
 * </ul>
 * Salidas:
 * <ul>
 *   <li>{@code cderror} (String): Código numérico de error; 0 indica ejecución correcta.</li>
 *   <li>{@code txerror} (String): Mensaje asociado al código de error.</li>
 *   <li>{@code gdAlertas} ({@link Grid}): Rejilla con las alertas recuperadas.</li>
 * </ul>
 * La capa BD se delega en {@link lra.gestion.bd.ListALV2BD}, obteniendo el
 * resultado dentro de un {@link Grid} que se deja en la salida. El servicio
 * vuelve siempre con código de error y mensaje informativo para facilitar su
 * integración con la capa web.
 * </p>
 * 
 * @author RafaelBallester
 * @version 1.0
 */
public class ListALV2Srv extends Service {

	/**
     * Declara las variables que el servicio aceptará como parámetros de entrada.
     * <p>
     * Se registran todos los filtros definidos como opcionales en la
     * especificación del listado:
     * </p>
     * <ul>
     *   <li>{@code cdgestor}, {@code cdcompan} y {@code fhaltaxx} para búsquedas
     *       directas por clave.</li>
     *   <li>{@code fhdesdex} y {@code fhhastax} para acotar temporalmente.</li>
     *   <li>{@code tpalerta}, {@code nbhtmlal}, {@code txasunto},
     *       {@code txemafor}, {@code txemaccc} y {@code txemacco} como filtros
     *       por texto.</li>
     * </ul>
     *
     * @return un {@link IOobject} vacío con la estructura esperada por el
     *         framework Archit.
     */
    @Override
    public IOobject instanceOfInput() {
        IOobject input = null;
        try {
            input = new IOobject();
            input.addVariable(Literales.CDGESTOR);
            input.addVariable(Literales.CDCOMPAN);
            input.addVariable(Literales.FHALTAXX);
            input.addVariable(Literales.FHDESDEX);
            input.addVariable(Literales.FHHASTAX);
            input.addVariable(Literales.TPALERTA);
            input.addVariable(Literales.NBHTMLAL);
            input.addVariable(Literales.TXASUNTO);
            input.addVariable(Literales.TXEMAFOR);
            input.addVariable(Literales.TXEMACCC);
            input.addVariable(Literales.TXEMACCO);
        } catch (Exception e) {
            Trace.trace(Trace.ERROR, e);
        }
        return input;
    }

    /**
     * Define la estructura de salida del servicio.
     * <p>
     * Se incluyen únicamente el código y el texto de error estándar junto con
     * la rejilla {@code gdAlertas} donde se volcará el resultado de la consulta.
     * </p>
     *
     * @return {@link IOobject} preparado con las variables de salida soportadas.
     */
    @Override
    public IOobject instanceOfOutput() {
        IOobject output = null;
        try {
            output = new IOobject();
            output.addVariable(Literales.CDERROR);
            output.addVariable(Literales.TXERROR);
            output.addVariable("gdAlertas");
        } catch (Exception e) {
            Trace.trace(Trace.ERROR, e);
        }
        return output;
    }

    /**
     * Ejecuta la lógica principal del servicio:
     * <ol>
     *   <li>Transfiere los filtros recibidos al contenedor tipado
     *       {@link lra.gestion.bd.ListALV2BDIn}.</li>
     *   <li>Invoca a {@link lra.gestion.bd.ListALV2BD} para materializar la
     *       consulta contra la base de datos.</li>
     *   <li>Coloca la {@link Grid} resultante en la salida y gestiona el código
     *       de error.</li>
     * </ol>
     * <p>
     * Ante cualquier excepción se registra la traza, se devuelve código de
     * error "1" y un mensaje genérico para la capa consumidora.
     * </p>
     *
     * @param input  parámetros recibidos desde la capa web o llamante.
     * @param output contenedor donde se escribirán los datos de respuesta.
     */
    @Override
    public void process(IOobject input, IOobject output) {
        String cderror = "0";
        String txerror = "OK";

        try {
            ListALV2BDIn bdIn = new ListALV2BDIn(input);
			
            ListALV2BD bd = new ListALV2BD(bdIn);
            bd.setConnection(this.getConnection());
            Grid gdAlertas = bd.execSelect();
            output.setGrid("gdAlertas", gdAlertas);
        } catch (Exception e) {
            cderror = "1";
            txerror = "Error consultando alertas LR2TALV2";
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