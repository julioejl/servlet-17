package lra.alertas.bd;

import archit.objects.ArchitException;
import archit.objects.IOobject;
import archit.objects.IOobjectBD;
import utils.Literales;

/**
 * * Entradas admitidas (todas opcionales):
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
 * Contenedor de entrada para la consulta de alertas {@code LR2TALV2} - {@code LR2TALDO}.
 * <p>
 * Define los campos opcionales admitidos por el servicio de listado y permite
 * reutilizar la misma estructura tanto desde controladores web como desde
 * otros servicios.
 * </p>
 * 
 * @author RafaelBallester
 * @version 1.0
 */
public class ListALV2ALDOBDIn extends IOobjectBD {

    private static final long serialVersionUID = 1L;

    /**
     * Constructor por defecto. Inicializa la estructura interna del
     * {@link IOobjectBD} sin asignar valores. Resulta útil cuando se va a
     * rellenar el objeto manualmente mediante llamadas a {@link #setValue}.
     */
    public ListALV2ALDOBDIn() {
        super();
    }

    /**
     * Constructor que copia el contenido de un {@link IOobject} genérico,
     * preservando únicamente las variables definidas en {@link #defineVars()}.
     * Permite pasar directamente el {@code input} recibido en un servicio sin
     * tener que repetir asignaciones campo a campo.
     *
     * @param input origen de datos que potencialmente contiene los filtros
     *              informados por la capa web.
     */
    public ListALV2ALDOBDIn(IOobject input) {
        super(input);
    }

    /**
     * Declara el conjunto completo de variables que admite la consulta. El
     * framework invoca este método tras crear la instancia para que el objeto
     * quede preparado y pueda validar nombres de campos.
     *
     * @throws ArchitException si se produce algún error durante el registro de
     *                         las variables en la estructura interna.
     */
    @Override
    public void defineVars() throws ArchitException {
        addVariable(Literales.CDGESTOR);
        addVariable(Literales.CDCOMPAN);
        addVariable(Literales.FHALTAXX);
        addVariable(Literales.FHDESDEX);
        addVariable(Literales.FHHASTAX);
        addVariable(Literales.TPALERTA);
        addVariable(Literales.NBHTMLAL);
        addVariable(Literales.TXASUNTO);
        addVariable(Literales.TXEMAFOR);
        addVariable(Literales.TXEMACCC);
        addVariable(Literales.TXEMACCO);      
        
    }
}
