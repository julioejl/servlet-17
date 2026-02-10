package lra.alertas.bd;

import java.util.ArrayList;
import java.util.Collection;

import archit.database.SqlQueryBD;
import archit.logger.Trace;
import archit.objects.Grid;
import archit.objects.IOobject;
import utils.Literales;

/**
 * Construye la consulta parametrizada contra {@code LR2TALDO} aplicando los
 * filtros opcionales definidos para el listado de documentos adjuntos.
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
public class ListALDOBD extends SqlQueryBD {

    private String cdgestor;
    private String nbdocale;
    private String fhaltaxx;
    private String fhdesde;
    private String fhhasta;
    private String mcencrip;
    private String extendoc;

    /**
     * Constructor que recibe el contenedor tipado y extrae cada filtro en una
     * variable de instancia para reutilizarlo durante el ensamblado del SQL.
     *
     * @param bdata objeto con los filtros definidos en {@link ListALDOBDIn}
     * @throws Exception si ocurre un error al recuperar alguno de los valores
     */
    public ListALDOBD(IOobject bdata) throws Exception {
        super(bdata);
        cdgestor = bdata.getStringValue(Literales.CDGESTOR);
        nbdocale = bdata.getStringValue(Literales.NBDOCALE);
        fhaltaxx = bdata.getStringValue(Literales.FHALTAXX);
        fhdesde = bdata.getStringValue(Literales.FHDESDEX);
        fhhasta = bdata.getStringValue(Literales.FHHASTAX);
        mcencrip = bdata.getStringValue(Literales.MCENCRIP);
        extendoc = bdata.getStringValue(Literales.EXTENDOC);
    }

    /**
     * Construye la sentencia SELECT aplicando únicamente aquellas condiciones
     * cuyo valor se ha informado. Se apoya en los métodos privados helpers para
     * no repetir lógica (igualdad, LIKE, rangos de fecha).
     *
     * @return SQL parametrizado listo para {@link SqlQueryBD#execSelect()}
     */
    @Override
    public String getSelectStatement() {
        StringBuilder sql = new StringBuilder();
        sql.append(" SELECT CDGESTOR, NBDOCALE, TO_CHAR(FHALTAXX,'dd/mm/yyyy') AS FHALTAXX, MCENCRIP, EXTENDOC ");
        sql.append(" FROM LR2TALDO ");
        sql.append(" WHERE 1=1 ");

        addWhere(sql, Literales.CDGESTOR, cdgestor);
        addWhereLike(sql, Literales.NBDOCALE, nbdocale);
        addWhereDate(sql, Literales.FHALTAXX, fhaltaxx);
        addWhereDateFrom(sql, Literales.FHALTAXX, fhdesde);
        addWhereDateTo(sql, Literales.FHALTAXX, fhhasta);
        addWhere(sql, Literales.MCENCRIP, mcencrip);
        addWhere(sql, Literales.EXTENDOC, extendoc);

        sql.append(" ORDER BY CDGESTOR, FHALTAXX DESC, NBDOCALE ");

        Trace.trace(Trace.INFO, this.getClass().getName() + " -- SQL -- " + sql);
        return sql.toString();
    }

    /**
     * Añade comparaciones por igualdad cuando el valor no es nulo/vacío.
     */
    private void addWhere(StringBuilder sql, String campo, String valor) {
        if (valor != null && !valor.isEmpty()) {
            sql.append(" AND ").append(campo).append(" = ? ");
            params.add(valor);
        }
    }

    /**
     * Añade filtros por coincidencia parcial (%valor%).
     */
    private void addWhereLike(StringBuilder sql, String campo, String valor) {
        if (valor != null && !valor.isEmpty()) {
            sql.append(" AND ").append(campo).append(" LIKE ? ");
            params.add('%' + valor + '%');
        }
    }

    /**
     * Añade comparaciones de fecha exacta usando TO_DATE.
     */
    private void addWhereDate(StringBuilder sql, String campo, String valor) {
        if (valor != null && !valor.isEmpty()) {
            sql.append(" AND ").append(campo).append(" = TO_DATE(?,'dd/mm/yyyy') ");
            params.add(valor);
        }
    }

    /**
     * Añade un límite inferior de fecha (>=).
     */
    private void addWhereDateFrom(StringBuilder sql, String campo, String valor) {
        if (valor != null && !valor.isEmpty()) {
            sql.append(" AND ").append(campo).append(" >= TO_DATE(?,'dd/mm/yyyy') ");
            params.add(valor);
        }
    }

    /**
     * Añade un límite superior de fecha (<=).
     */
    private void addWhereDateTo(StringBuilder sql, String campo, String valor) {
        if (valor != null && !valor.isEmpty()) {
            sql.append(" AND ").append(campo).append(" <= TO_DATE(?,'dd/mm/yyyy') ");
            params.add(valor);
        }
    }

    /**
     * Declara el orden y nombre de las columnas que compondrán la grid.
     *
     * @return lista inmutable con los literales de salida
     */
    @Override
    public Collection<String> defineSelect() {
        ArrayList<String> cols = new ArrayList<>();
        cols.add(Literales.CDGESTOR);
        cols.add(Literales.NBDOCALE);
        cols.add(Literales.FHALTAXX);
        cols.add(Literales.MCENCRIP);
        cols.add(Literales.EXTENDOC);
        return cols;
    }
}
