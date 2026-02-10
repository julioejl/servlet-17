package lra.alertas.bd;

import java.util.logging.Logger;

import archit.database.SqlQueryBD;
import archit.objects.IOobject;
import utils.Literales;

/**
 * Acceso a base de datos para la tabla {@code LR2TALV2} (Alertas).<br>
 * <br>
 * <b>Variables de entrada</b>
 * <ul>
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
 * * <h3>Transaccionalidad y logging</h3>
 * Las operaciones no gestionan la transacción por sí mismas; se espera que el
 * servicio llamante haga {@code commit} o {@code rollback}. Se registra la
 * sentencia SQL construida a nivel INFO en el logger {@code LRA} sin concatenar
 * valores, dado que los parámetros se envían por {@code params}.
 * 
 * @author RafaelBallester
 * @version 1.0
 */
public class UpdALV2BD extends SqlQueryBD {

    private String cdgestor;
    private String fhaltaxx;
    private String tpalerta;
    private String cdcompan;
    private String nbhtmlal;
    private String txasunto;
    private String txemafor;
    private String txemaccc;
    private String txemacco;
    private String txparame;

    /**
     * Crea el acceso a datos leyendo los valores de un {@link IOobject} de
     * entrada. No abre conexiones ni gestiona transacciones.
     *
     * @param bdata objeto con las variables definidas en {@code UpdALV2BDIn}
     * @throws Exception si ocurre algún problema accediendo a los valores
     */
    public UpdALV2BD(IOobject bdata) throws Exception {
        super(bdata);
        cdgestor = bdata.getStringValue("cdgestor");
        fhaltaxx = bdata.getStringValue("fhaltaxx");
        tpalerta = bdata.getStringValue("tpalerta");
        cdcompan = bdata.getStringValue("cdcompan");
        nbhtmlal = bdata.getStringValue("nbhtmlal");
        txasunto = bdata.getStringValue("txasunto");
        txemafor = bdata.getStringValue("txemafor");
        txemaccc = bdata.getStringValue("txemaccc");
        txemacco = bdata.getStringValue("txemacco");
        txparame = bdata.getStringValue("txparame");
    }

    /**
     * Construye la sentencia de inserción en {@code LR2TALV2} y rellena la lista
     * de parámetros en el mismo orden que los «?». La conversión de fecha se
     * realiza vía {@code TO_DATE} con formato {@code dd/mm/yyyy}.
     *
     * @return sentencia SQL parametrizada para ejecutar la inserción
     */
    @Override
    public String getInsertStatement() {
        StringBuilder sql = new StringBuilder();
        sql.append(" INSERT INTO LR2TALV2 ");
        sql.append(" (CDGESTOR, FHALTAXX, TPALERTA, CDCOMPAN, NBHTMLAL, TXASUNTO, TXEMAFOR, TXEMACCC, TXEMACCO, TXPARAME) ");
        sql.append(" VALUES (?,TO_DATE(?,'dd/mm/yyyy'),?,?,?,?,?,?,?,?) ");

        params.add(cdgestor);
        params.add(fhaltaxx);
        params.add(tpalerta);
        params.add(cdcompan);
        params.add(nbhtmlal);
        params.add(txasunto);
        params.add(txemafor);
        params.add(txemaccc);
        params.add(txemacco);
        params.add(txparame);

        Logger.getLogger("LRA").info(this.getClass().getName() + " -- SQL Prep INSERT -- " + sql);
        return sql.toString();
    }

    /**
     * Construye la sentencia de actualización de los campos no clave de
     * {@code LR2TALV2}. La fila a actualizar se identifica por la PK compuesta
     * {@code (CDGESTOR, FHALTAXX)}.
     *
     * @return sentencia SQL parametrizada para ejecutar la actualización
     */
    @Override
    public String getUpdateStatement() {
        StringBuilder sql = new StringBuilder();
        sql.append(" UPDATE LR2TALV2 ");
        sql.append(" SET CDGESTOR=?, FHALTAXX=TO_DATE(?,'dd/mm/yyyy') ");
        
      //campos obligatorios
        params.add(cdgestor);
        params.add(fhaltaxx);

      //campos opcionales
        addSet(sql,tpalerta, tpalerta);
        addSet(sql,cdcompan, cdcompan);
        addSet(sql,nbhtmlal, nbhtmlal);
        addSet(sql,txasunto, txasunto);
        addSet(sql,txemafor, txemafor);
        addSet(sql,txemaccc, txemaccc);
        addSet(sql,txemacco, txemacco);
        addSet(sql,txparame, txparame);

        sql.append(" WHERE CDGESTOR=? AND FHALTAXX=TO_DATE(?,'dd/mm/yyyy') ");
        

        Logger.getLogger("LRA").info(this.getClass().getName() + " -- SQL Prep UPDATE -- " + sql);
        return sql.toString();
    }

    /**
     * Construye la sentencia de borrado por clave primaria de la tabla
     * {@code LR2TALV2}.
     *
     * @return sentencia SQL parametrizada para ejecutar el borrado por PK
     */
    @Override
    public String getDeleteStatement() {
        StringBuilder sql = new StringBuilder();
        sql.append(" DELETE FROM LR2TALV2 ");
        sql.append(" WHERE CDGESTOR=? AND FHALTAXX=TO_DATE(?,'dd/mm/yyyy') ");

        params.add(cdgestor);
        params.add(fhaltaxx);

        Logger.getLogger("LRA").info(this.getClass().getName() + " -- SQL Prep DELETE -- " + sql);
        return sql.toString();
    }
    
    /**
     * Sirve para controlar las variables que no son obligatorias 
     * Añade una condición de igualdad al SQL cuando el valor no es nulo ni
     * vacío.
     *
     * @param sql   buffer sobre el que se concatena la condición.
     * @param campo literal del campo en base de datos.
     * @param valor dato informado por el llamante.
     */
    private void addSet(StringBuilder sql, String campo, String valor) {
        if ((valor != null) && (!"".equals(valor))) {
            sql.append(" , ").append(campo).append(" = ? ");
            params.add(valor);
        }
    }

}


