package lra.alertas.bd;

import java.util.ArrayList;
import java.util.Collection;

import archit.database.SqlQueryBD;
import archit.logger.Trace;
import archit.objects.ArchitException;
import archit.objects.IOobject;
import utils.Literales;

/**
 * Consulta parametrizable sobre la tabla {@code LR2TALV2} - {@code LR2TALDO}.
 * <br>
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
 * </ul>
 * Variables de Salida:
 * <ul>
 *   <li>Rejilla con las columnas {@code cdgestor}, {@code fhaltaxx}, {@code tpalerta}, {@code cdcompan},
 *       {@code nbhtmlal}, {@code txasunto}, {@code txemafor}, {@code txemaccc}, {@code txemacco} y {@code txparame}.</li>
 * </ul>
 * 
 * * Características destacadas:
 * </p>
 * <ul>
 *   <li>Filtrado por campos exactos (igualdad) sobre la PK y el código de
 *       compañía.</li>
 *   <li>Rangos de fechas con operadores {@code >=} y {@code <=} para
 *       {@code FHALTAXX}.</li>
 *   <li>Coincidencias parciales case-sensitive mediante {@code LIKE} para los
 *       campos textuales solicitados.</li>
 *   <li>Ordenación fija por {@code CDGESTOR} y fecha descendente, facilitando
 *       la lectura de las alertas más recientes.</li>
 * </ul>
 * 
 * @author RafaelBallester
 * @version 1.0
 */
public class ListALV2ALDOBD extends SqlQueryBD {

    private String cdgestor;
    private String cdcompan;
    private String fhaltaxx;
    private String fhdesde;
    private String fhhasta;
    private String tpalerta;
    private String nbhtmlal;
    private String txasunto;
    private String txemafor;
    private String txemaccc;
    private String txemacco;

    /**
     * Constructor sin parámetros. 
     */
    public ListALV2ALDOBD() {
        // Vacio
    }

    /**
     * Constructor principal que extrae los valores del {@link IOobject} de
     * entrada. Cada campo se almacena en una variable de instancia para ser
     * utilizado durante la generación de la sentencia SQL.
     *
     * @param bdata objeto con las variables definidas en {@link ListALV2BDIn}.
     * @throws ArchitException si se produce algún error al leer los valores del
     *                         {@code IOobject}.
     */
    public ListALV2ALDOBD(IOobject bdata) throws ArchitException {
        super(bdata);
        cdgestor = bdata.getStringValue(Literales.CDGESTOR);
        cdcompan = bdata.getStringValue(Literales.CDCOMPAN);
        fhaltaxx = bdata.getStringValue(Literales.FHALTAXX);
        fhdesde = bdata.getStringValue(Literales.FHDESDEX);
        fhhasta = bdata.getStringValue(Literales.FHHASTAX);
        tpalerta = bdata.getStringValue(Literales.TPALERTA);
        nbhtmlal = bdata.getStringValue(Literales.NBHTMLAL);
        txasunto = bdata.getStringValue(Literales.TXASUNTO);
        txemafor = bdata.getStringValue(Literales.TXEMAFOR);
        txemaccc = bdata.getStringValue(Literales.TXEMACCC);
        txemacco = bdata.getStringValue(Literales.TXEMACCO);
    }

    /**
     * Genera la sentencia SELECT parametrizada aplicando únicamente las
     * condiciones para las que se haya informado valor.
     *
     * @return cadena SQL lista para ser preparada por {@code SqlQueryBD}.
     */
    @Override
    public String getSelectStatement() {
        StringBuilder sql = new StringBuilder();
        sql.append(" SELECT alv2.CDGESTOR, TO_CHAR(alv2.FHALTAXX,'dd/mm/yyyy') AS FHALTAXX, ");
        sql.append(" alv2.TPALERTA, alv2.CDCOMPAN, alv2.NBHTMLAL, alv2.TXASUNTO, alv2.TXEMAFOR, alv2.TXEMACCC, alv2.TXEMACCO, alv2.TXPARAME, ");
        sql.append(" aldo.NBDOCALE, aldo.MCENCRIP, aldo.EXTENDOC ");
        sql.append(" FROM LR2TALV2 alv2, LR2TALDO aldo ");
        sql.append(" WHERE aldo.CDGESTOR = alv2.CDGESTOR ");
        sql.append(" AND aldo.FHALTAXX = alv2.FHALTAXX ");
        

        addWhere(sql, "alv2.CDGESTOR", cdgestor);
        addWhere(sql, "alv2.CDCOMPAN", cdcompan);
        addWhereDate(sql, "alv2.FHALTAXX", fhaltaxx);
        addWhereDateFrom(sql, "alv2.FHALTAXX", fhdesde);
        addWhereDateTo(sql, "alv2.FHALTAXX", fhhasta);
        addWhereLike(sql, "alv2.TPALERTA", tpalerta);
        addWhereLike(sql, "alv2.NBHTMLAL", nbhtmlal);
        addWhereLike(sql, "alv2.TXASUNTO", txasunto);
        addWhereLike(sql, "alv2.TXEMAFOR", txemafor);
        addWhereLike(sql, "alv2.TXEMACCC", txemaccc);
        addWhereLike(sql, "alv2.TXEMACCO", txemacco);

        sql.append(" ORDER BY alv2.CDGESTOR, alv2.FHALTAXX DESC ");

        Trace.trace(Trace.INFO, this.getClass().getName() + " -- SQL -- " + sql);
        return sql.toString();
    }

    /**
     * Añade una condición de igualdad al SQL cuando el valor no es nulo ni
     * vacío.
     *
     * @param sql   buffer sobre el que se concatena la condición.
     * @param campo literal del campo en base de datos.
     * @param valor dato informado por el llamante.
     */
    private void addWhere(StringBuilder sql, String campo, String valor) {
        if (valor != null && !"".equals(valor)) {
            sql.append(" AND ").append(campo).append(" = ? ");
            params.add(valor);
        }
    }

    /**
     * Añade un filtro {@code LIKE} envolviendo el valor con comodines
     * {@code %valor%}. Utilizado para campos textuales donde se requieren
     * búsquedas parciales.
     *
     * @param sql   buffer SQL en construcción.
     * @param campo nombre del campo a filtrar.
     * @param valor texto proporcionado por el cliente.
     */
    private void addWhereLike(StringBuilder sql, String campo, String valor) {
        if (valor != null && !"".equals(valor)) {
            sql.append(" AND ").append(campo).append(" LIKE ? ");
            params.add('%' + valor + '%');
        }
    }

    /**
     * Aplica una comparación de igualdad sobre fechas utilizando
     * {@code TO_DATE} para mantener el formato {@code dd/mm/yyyy}.
     *
     * @param sql   sentencia en construcción.
     * @param campo nombre de la columna fecha.
     * @param valor fecha recibida (formato {@code dd/mm/yyyy}).
     */
    private void addWhereDate(StringBuilder sql, String campo, String valor) {
        if (valor != null && !"".equals(valor)) {
            sql.append(" AND ").append(campo).append(" = TO_DATE(?,'dd/mm/yyyy') ");
            params.add(valor);
        }
    }

    /**
     * Añade una condición de fecha desde (>=).
     *
     * @param sql   sentencia en construcción.
     * @param campo campo fecha a comparar.
     * @param valor límite inferior (incluido).
     */
    private void addWhereDateFrom(StringBuilder sql, String campo, String valor) {
        if (valor != null && !"".equals(valor)) {
            sql.append(" AND ").append(campo).append(" >= TO_DATE(?,'dd/mm/yyyy') ");
            params.add(valor);
        }
    }

    /**
     * Añade una condición de fecha hasta (<=).
     *
     * @param sql   sentencia en construcción.
     * @param campo campo fecha a comparar.
     * @param valor límite superior (incluido).
     */
    private void addWhereDateTo(StringBuilder sql, String campo, String valor) {
        if (valor != null && !"".equals(valor)) {
            sql.append(" AND ").append(campo).append(" <= TO_DATE(?,'dd/mm/yyyy') ");
            params.add(valor);
        }
    }

    /**
     * Declara las columnas que compondrán la {@link Grid} de resultado. El
     * orden debe coincidir con el SELECT para que el framework pueda mapear los
     * valores correctamente.
     *
     * @return colección inmutable con los literales de cada columna.
     */
    @Override
    public Collection<String> defineSelect() {
        ArrayList<String> selectCols = new ArrayList<>();
        selectCols.add(Literales.CDGESTOR);
        selectCols.add(Literales.FHALTAXX);
        selectCols.add(Literales.TPALERTA);
        selectCols.add(Literales.CDCOMPAN);
        selectCols.add(Literales.NBHTMLAL);
        selectCols.add(Literales.TXASUNTO);
        selectCols.add(Literales.TXEMAFOR);
        selectCols.add(Literales.TXEMACCC);
        selectCols.add(Literales.TXEMACCO);
        selectCols.add(Literales.TXPARAME);
        selectCols.add(Literales.NBDOCALE);
        selectCols.add(Literales.MCENCRIP);
        selectCols.add(Literales.EXTENDOC);
        return selectCols;
    }
}
