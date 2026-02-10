package lra.alertas.services;

import archit.controller.Service;
import archit.logger.Trace;
import archit.objects.ArchitException;
import archit.objects.IOobject;
import lra.alertas.bd.UpdALV2BD;
import lra.alertas.bd.UpdALV2BDIn;
import utils.Literales;
import utils.Utilidades;

/**
 * Servicio de mantenimiento de la tabla {@code LR2TALV2} (Alertas).<br>
 * <p>
 * Orquesta operaciones de inserción, actualización y borrado en función del
 * valor del parámetro {@code accion} recibido en el input. La transacción se
 * maneja a nivel de servicio: en caso de éxito se realiza {@code commit}; si
 * hay excepción se ejecuta {@code rollback} y se libera la conexión en el
 * bloque {@code finally}.
 * </p>
 *
 * <br>
 * <b>Variables de entrada</b>
 * <ul>
 * <li>{@code accion} - «A» (alta), «M» (modificar), «B» (borrar).</li>
 * <li>{@code cdgestor} - Código de sociedad.</li>
 * <li>{@code fhaltaxx} - Fecha de alta</li>
 * <li>{@code tpalerta} - Tipo de alerta.</li>
 * <li>{@code cdcompan} - Codigo de compañia.</li>
 * <li>{@code nbhtmlal} - Nombre fichero html alerta.</li>
 * <li>{@code txasunto} - Asunto email alerta.</li>
 * <li>{@code txemafor} - Direcciones de email en para.</li>
 * <li>{@code txemaccc} - Direcciones de email en copia.</li>
 * <li>{@code txemacco} - Direcciones de email en copia oculta.</li>
 * <li>{@code txparame} - Parametros alerta.</li>
 * </ul>
 * 
 * <h3>Parámetros de salida</h3>
 * <ul>
 * <li>{@code cderror}: «0» si OK, «1» si error.</li>
 * <li>{@code txerror}: Texto asociado al resultado.</li>
 * </ul>
 * 
 * @author RafaelBallester
 * @version 1.0
 */
public class UpdALV2Srv extends Service {

    // Variables de entrada
    private String tpaccion = "";
    private String cdgestor = "";
    private String fhaltaxx = "";
    private String cdcompan = "";
    private String tpalerta = "";
    private String nbhtmlal = "";
    private String txasunto = "";
    private String txemafor = "";
    private String txemaccc = "";
    private String txemacco = "";
    private String txparame = "";

    // Variables de salida
    private String txmensaj = "";

    /**
     * Constructor por defecto. 
     */
    public UpdALV2Srv() {
        super();
    }

    /**
     * Declara las variables que se esperan en el {@link IOobject} de entrada.
     * Se siguen los literales definidos en {@link Literales} siempre que
     * existen; para el resto de campos se recurre a constantes privadas.
     *
     * @return estructura vacia de entrada preparada para el framework
     */
    @Override
    public IOobject instanceOfInput() {
        IOobject input = null;
        try {
            input = new IOobject();
            input.addVariable(Literales.TPACCION);
            input.addVariable(Literales.CDGESTOR);
            input.addVariable(Literales.FHALTAXX);
            input.addVariable(Literales.CDCOMPAN);
            input.addVariable(Literales.TPALERTA);
            input.addVariable(Literales.NBHTMLAL);
            input.addVariable(Literales.TXASUNTO);
            input.addVariable(Literales.TXEMAFOR);
            input.addVariable(Literales.TXEMACCC);
            input.addVariable(Literales.TXEMACCO);
            input.addVariable(Literales.TXPARAME);
        } catch (Exception e) {
            Trace.trace(Trace.ERROR, e);
        }
        return input;
    }

    /**
     * Declara el objeto de salida estandar, compuesto por codigo de error y
     * mensaje informativo.
     *
     * @return estructura vacia de salida
     */
    @Override
    public IOobject instanceOfOutput() {
        IOobject output = null;
        try {
            output = new IOobject();
            output.addVariable(Literales.CDERROR);
            output.addVariable(Literales.TXMENSAJ);
        } catch (Exception e) {
            Trace.trace(Trace.ERROR, e);
        }
        return output;
    }

    /**
     * Despacha la peticion en funcion del valor de {@code TPACCION}.
     * <ol>
     *   <li>Normaliza los valores de entrada y los almacena en variables de
     *       instancia.</li>
     *   <li>Ejecuta la accion correspondiente (alta, modificacion o baja).
     *   </li>
     *   <li>Realiza commit si no se produce ninguna excepcion. En caso de
     *       error, ejecuta rollback e informa a la salida.</li>
     * </ol>
     *
     * @param input  estructura con los datos recibidos del canal web
     * @param output estructura donde se publican código y mensaje de retorno
     */
    public void process(IOobject input, IOobject output) {

        try {
            tpaccion = input.getStringValue(Literales.TPACCION);
            cdgestor = input.getStringValue(Literales.CDGESTOR);
            fhaltaxx = input.getStringValue(Literales.FHALTAXX);
            cdcompan = input.getStringValue(Literales.CDCOMPAN);
            tpalerta = input.getStringValue(Literales.TPALERTA);
            nbhtmlal = input.getStringValue(Literales.NBHTMLAL);
            txasunto = input.getStringValue(Literales.TXASUNTO);
            txemafor = input.getStringValue(Literales.TXEMAFOR);
            txemaccc = input.getStringValue(Literales.TXEMACCC);
            txemacco = input.getStringValue(Literales.TXEMACCO);
            txparame = input.getStringValue(Literales.TXPARAME);

            if (tpaccion == null || tpaccion.isEmpty()) {
                throw new ArchitException("Accion no informada.");
            }

            switch (tpaccion.toUpperCase()) {
            case "A":
                alta();
                txmensaj = "Alerta creada correctamente";
                break;
            case "M":
                modificacion();
                txmensaj = "Alerta actualizada correctamente";
                break;
            case "B":
                baja();
                txmensaj = "Alerta eliminada correctamente";
                break;
            default:
                throw new ArchitException("Accion no soportada: " + tpaccion);
            }

            commitConnection();
            output.setValue(Literales.CDERROR, "0");
            output.setValue(Literales.TXMENSAJ, txmensaj);

        } catch (Exception e) {
            Trace.trace(Trace.ERROR, e);
            rollbackConnection();
            try {
                output.setValue(Literales.CDERROR, "1");
                output.setValue(Literales.TXMENSAJ, e.getMessage());
            } catch (Exception ex) {
                Trace.trace(Trace.ERROR, ex);
            }
        } finally {
            freeConnection();
        }

    }

    /**
     * Ejecuta la operacion de alta en {@code LR2TALV2} validando los campos
     * obligatorios y comprobando el numero de registros insertados.
     *
     * @throws Exception propagada desde la capa de acceso a datos o por
     *         validaciones de negocio
     */
    private void alta() throws Exception {
    	camposObligatoriosAlta();
        UpdALV2BDIn bdin = buildInput();
        UpdALV2BD bd = new UpdALV2BD(bdin);
        bd.setConnection(getConnection());
        int inserted = bd.execInsert();
        if (inserted <= 0) {
            throw new ArchitException("No se pudo insertar la alerta.");
        }
    }

    /**
     * Ejecuta la operacion de modificacion sobre una alerta existente.
     * Reutiliza la validacion de campos obligatorios y verifica que la fila a
     * actualizar exista.
     *
     * @throws Exception cuando el registro no existe o se produce un error en
     *         la capa de datos
     */
    private void modificacion() throws Exception {
    	camposObligatoriosMod();
        UpdALV2BDIn bdin = buildInput();
        UpdALV2BD bd = new UpdALV2BD(bdin);
        bd.setConnection(getConnection());
        int updated = bd.execUpdate();
        if (updated <= 0) {
            throw new ArchitException("No se encontro la alerta a actualizar.");
        }
    }

    /**
     * Ejecuta la operacion de borrado por clave primaria ({@code CDGESTOR} y
     * {@code FHALTAXX}).
     *
     * @throws Exception cuando faltan los campos obligatorios o no se elimina
     *         ningun registro
     */
    private void baja() throws Exception {
    	if (Utilidades.isEmpty(cdgestor) || Utilidades.isEmpty(fhaltaxx)) {
            throw new ArchitException("cdgestor y fhaltaxx son obligatorios para borrar.");
        }
        UpdALV2BDIn bdin = new UpdALV2BDIn();
        bdin.setValue(Literales.CDGESTOR, cdgestor);
        bdin.setValue(Literales.FHALTAXX, fhaltaxx);
        UpdALV2BD bd = new UpdALV2BD(bdin);
        bd.setConnection(getConnection());
        int deleted = bd.execDelete();
        if (deleted <= 0) {
            throw new ArchitException("No se encontro la alerta a eliminar.");
        }
    }

    /**
     * Verifica los campos minimos para operaciones de alta.
     *
     * @throws ArchitException si falta alguno de los campos obligatorios
     */
    private void camposObligatoriosAlta() throws ArchitException {
        if (Utilidades.isEmpty(cdgestor)) {
            throw new ArchitException("El campo " + Literales.CDGESTOR + " es obligatorio.");
        }
        if (Utilidades.isEmpty(fhaltaxx)) {
            throw new ArchitException("El campo " + Literales.FHALTAXX + " es obligatorio.");
        }
        if (Utilidades.isEmpty(tpalerta)) {
            throw new ArchitException("El campo " + Literales.TPALERTA + " es obligatorio.");
        }
    }
    
    /**
     * Verifica los campos minimos para operaciones modificacion.
     *
     * @throws ArchitException si falta alguno de los campos obligatorios
     */
    private void camposObligatoriosMod() throws ArchitException {
        if (Utilidades.isEmpty(cdgestor)) {
            throw new ArchitException("El campo " + Literales.CDGESTOR + " es obligatorio.");
        }
        if (Utilidades.isEmpty(fhaltaxx)) {
            throw new ArchitException("El campo " + Literales.FHALTAXX + " es obligatorio.");
        }

    }

    /**
     * Construye el objeto de entrada para la capa BD con todos los valores
     * informados en la peticion.
     *
     * @return instancia de {@link UpdALV2BDIn} lista para ejecutar la sentencia
     * @throws ArchitException si el contenedor detecta inconsistencias al
     *         registrar valores
     */
    private UpdALV2BDIn buildInput() throws ArchitException {
        UpdALV2BDIn bdin = new UpdALV2BDIn();
        bdin.setValue(Literales.CDGESTOR, cdgestor);
        bdin.setValue(Literales.FHALTAXX, fhaltaxx);
        bdin.setValue(Literales.TPALERTA, tpalerta);
        if (!Utilidades.isEmpty(cdcompan)) {
            bdin.setValue(Literales.CDCOMPAN, cdcompan);
        }
        if (!Utilidades.isEmpty(nbhtmlal)) {
            bdin.setValue(Literales.NBHTMLAL, nbhtmlal);
        }
        if (!Utilidades.isEmpty(txasunto)) {
            bdin.setValue(Literales.TXASUNTO, txasunto);
        }
        if (!Utilidades.isEmpty(txemafor)) {
            bdin.setValue(Literales.TXEMAFOR, txemafor);
        }
        if (!Utilidades.isEmpty(txemaccc)) {
            bdin.setValue(Literales.TXEMACCC, txemaccc);
        }
        if (!Utilidades.isEmpty(txemacco)) {
            bdin.setValue(Literales.TXEMACCO, txemacco);
        }
        if (!Utilidades.isEmpty(txparame)) {
            bdin.setValue(Literales.TXPARAME, txparame);
        }
        return bdin;
    }

}
