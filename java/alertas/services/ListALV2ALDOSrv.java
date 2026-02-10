package lra.alertas.services;

import archit.controller.Service;
import archit.logger.Trace;
import archit.objects.Grid;
import archit.objects.IOobject;
import lra.alertas.bd.ListALV2ALDOBD;
import lra.alertas.bd.ListALV2ALDOBDIn;
import utils.Literales;

/**
 * Servicio combinado que reutiliza los listados existentes de alertas (LR2TALV2)
 * y documentos adjuntos (LR2TALDO) para construir una salida consolidada.
 * 
 * Variables de Entrada:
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
 *   <li>{@code nbdocale} (String): Nombre documento adjunto alerta.</li>
 *   <li>{@code mcencrip} (String): Indicador documento encriptado.</li>
 *   <li>{@code extendoc} (String): Extension documento.</li>
 * </ul>
 *   
 * Variables de Salida:
 * <ul>
 *   <li>{@code cderror} (String): Código numérico de error; 0 indica ejecución correcta.</li>
 *   <li>{@code txerror} (String): Mensaje asociado al código de error.</li>
 *   <li>{@code gdAlertasDocs} ({@link Grid}): Rejilla con las alertas y documentos combinados.</li>
 * </ul>
 * 
 * @author RafaelBallester
 * @version 1.0
 */
public class ListALV2ALDOSrv extends Service {

	/**
     * Declara los filtros admitidos por el servicio. Se combinan los criterios de
     * entrada de los listados ALV2 (gestor, compañía, fechas, tipo de alerta, HTML,
     * asunto y destinatarios) con los de ALDO (documento, flag de encriptación y
     * contenido) para ofrecer una única interfaz de consulta.
     *
     * @return estructura vacía de entrada preparada para que el framework traslade valores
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
     * Estructura de salida del servicio combinado. Mantiene el código/mensaje estándar
     * y añade la rejilla `gdAlertasDocs`, donde se colocarán las filas resultantes de
     * la combinación.
     *
     * @return {@link IOobject} inicializado con las variables de salida soportadas
     */
    @Override
    public IOobject instanceOfOutput() {
        IOobject output = null;
        try {
            output = new IOobject();
            output.addVariable(Literales.CDERROR);
            output.addVariable(Literales.TXERROR);
            output.addVariable("gdAlertasDocs");
        } catch (Exception e) {
            Trace.trace(Trace.ERROR, e);
        }
        return output;
    }

    /**
     * Ejecuta la lógica completa del listado:
     * <ol>
     *   <li>Recupera las alertas aplicando los filtros ALV2.</li>
     *   <li>Por cada alerta, lanza la consulta de documentos ALDO asociados.</li>
     *   <li>Compone la fila combinada con todos los campos requeridos y la añade a la grid final.</li>
     * </ol>
     * Cualquier excepción provoca el retorno de `CDERROR=1` y un mensaje genérico.
     *
     * @param input  filtros proporcionados por la capa consumidora
     * @param output contenedor donde se publicará la rejilla combinada
     */
    @Override
    public void process(IOobject input, IOobject output) {
        String cderror = "0";
        String txerror = "OK";
        
        try {
        	ListALV2ALDOBDIn bdin = new ListALV2ALDOBDIn();
        	
        	bdin.setValue(Literales.CDGESTOR, input.getStringValue(Literales.CDGESTOR));
        	bdin.setValue(Literales.CDCOMPAN, input.getStringValue(Literales.CDCOMPAN));
        	bdin.setValue(Literales.FHALTAXX, input.getStringValue(Literales.FHALTAXX));
        	bdin.setValue(Literales.FHDESDEX, input.getStringValue(Literales.FHDESDEX));
        	bdin.setValue(Literales.FHHASTAX, input.getStringValue(Literales.FHHASTAX));
        	bdin.setValue(Literales.TPALERTA, input.getStringValue(Literales.TPALERTA));
        	bdin.setValue(Literales.NBHTMLAL, input.getStringValue(Literales.NBHTMLAL));
        	bdin.setValue(Literales.TXASUNTO, input.getStringValue(Literales.TXASUNTO));
        	bdin.setValue(Literales.TXEMAFOR, input.getStringValue(Literales.TXEMAFOR));
        	bdin.setValue(Literales.TXEMACCC, input.getStringValue(Literales.TXEMACCC));
        	bdin.setValue(Literales.TXEMACCO, input.getStringValue(Literales.TXEMACCO));        	
        	
            ListALV2ALDOBD bd = new ListALV2ALDOBD(bdin);
            bd.setConnection(getConnection());
            Grid gdAlertas = bd.execSelect(); 

            output.setGrid("gdAlertasDocs", gdAlertas);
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
