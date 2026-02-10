package lra.alertas.bd;

import java.util.logging.Logger;

import archit.database.SqlQueryBD;
import archit.objects.IOobject;
import utils.Literales;

/**
 * Capa de acceso a datos para la tabla {@code LR2TALDO}, responsable de los
 * documentos asociados a las alertas. Expone sentencias parametrizadas
 * alineadas con el estilo de {@link UpdALV2BD}.
 * 
 *  Variables de Entrada:
 * <ul>
 *   <li>{@code cdgestor} (String): Identificador del gestor cuyas documentos se desean revisar.</li>
 *   <li>{@code nbdocale} (String): Nombre documento adjunto alerta.</li>
 *   <li>{@code fhaltaxx} (String dd/MM/yyyy): Fecha concreta del alta del documento.</li>
 *   <li>{@code mcencrip} (String): Indicador documento encriptado.</li>
 *   <li>{@code extendoc} (String): Extension documento.</li>
 * </ul>
 * 
 * @author RafaelBallester
 * @version 1.0
 */
public class UpdALDOBD extends SqlQueryBD {

    private static final Logger LOGGER = Logger.getLogger("LRA");

    private String cdgestor;
    private String nbdocale;
    private String fhaltaxx;
    private String mcencrip;
    private String extendoc;

    /**
     * Construye el acceso a datos leyendo los valores del {@link IOobject}
     * recibido desde la capa de servicio.
     *
     * @param bdata contenedor con los campos definidos en {@code UpdALDOBDIn}
     * @throws Exception si algun valor no puede recuperarse
     */
    public UpdALDOBD(IOobject bdata) throws Exception {
        super(bdata);
        cdgestor = bdata.getStringValue("cdgestor");
        nbdocale = bdata.getStringValue("nbdocale");
        fhaltaxx = bdata.getStringValue("fhaltaxx");
        mcencrip = bdata.getStringValue("mcencrip");
        extendoc = bdata.getStringValue("extendoc");
    }

    /**
     * Construye la sentencia preparada de inserción e inyecta los valores
     * correspondientes en la lista {@code params} en el mismo orden que los interrogantes.
     * Replica la política de conversión de fechas utilizada por la serie ALV2.
     *
     * @return cadena SQL lista para ejecutarse mediante {@link SqlQueryBD#execInsert()}
     */
    @Override
    public String getInsertStatement() {
        StringBuilder sql = new StringBuilder();
        sql.append(" INSERT INTO LR2TALDO ");
        sql.append(" (CDGESTOR, NBDOCALE, FHALTAXX, MCENCRIP, EXTENDOC) ");
        sql.append(" VALUES (?, ?, TO_DATE(?,'dd/mm/yyyy'), ?, ?) ");

        params.add(cdgestor);
        params.add(nbdocale);
        params.add(fhaltaxx);
        params.add(mcencrip);
        params.add(extendoc);

        LOGGER.info(this.getClass().getName() + " -- SQL Prep INSERT -- " + sql);
        return sql.toString();
    }

    /**
     * Construye la sentencia preparada de actualización para modificar los
     * campos no clave basándose en la PK compuesta ({@code CDGESTOR}, {@code NBDOCALE}).
     * También registra la sentencia en el logger funcional.
     *
     * @return sentencia SQL parametrizada para {@link SqlQueryBD#execUpdate()}
     */
    @Override
    public String getUpdateStatement() {
        StringBuilder sql = new StringBuilder();
        sql.append(" UPDATE LR2TALDO ");
        sql.append(" SET CDGESTOR=?, NBDOCALE=? ");
        
      //campos obligatorios
        params.add(cdgestor);
        params.add(nbdocale);
        
        
      //campos opcionales
        addSet(sql,Literales.FHALTAXX, fhaltaxx);
        addSet(sql,Literales.MCENCRIP, mcencrip);
        addSet(sql,Literales.EXTENDOC, extendoc);
        
        sql.append(" WHERE CDGESTOR=? AND NBDOCALE=? ");
        params.add(cdgestor);
        params.add(nbdocale);

        LOGGER.info(this.getClass().getName() + " -- SQL Prep UPDATE -- " + sql);
        return sql.toString();
    }

    /**
     * Genera la sentencia de borrado. Detecta automáticamente si debe borrarse
     * por PK (cuando hay nombre de documento) o por fecha para un gestor dado,
     * alineando el comportamiento con el servicio.
     *
     * @return sentencia SQL a ejecutar mediante {@link SqlQueryBD#execDelete()}
     */
    @Override
    public String getDeleteStatement() {
        StringBuilder sql = new StringBuilder();
        sql.append(" DELETE FROM LR2TALDO ");
        if (hasNbdocale()) {
            sql.append(" WHERE CDGESTOR=? AND NBDOCALE=? ");
            params.add(cdgestor);
            params.add(nbdocale);
        } else {
            sql.append(" WHERE CDGESTOR=? ");
            sql.append(" AND TRUNC(FHALTAXX)=TRUNC(TO_DATE(?,'dd/mm/yyyy')) ");
            params.add(cdgestor);
            params.add(fhaltaxx);
        }

        LOGGER.info(this.getClass().getName() + " -- SQL Prep DELETE -- " + sql);
        return sql.toString();
    }

    /**
     * Indica si el nombre del documento se ha informado y, por tanto, si se
     * puede operar por clave primaria completa.
     *
     * @return {@code true} cuando existe valor para {@code nbdocale}
     */
    private boolean hasNbdocale() {
        return nbdocale != null && !nbdocale.trim().isEmpty();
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
