package lra.alertas.bd;

import archit.objects.ArchitException;
import archit.objects.Grid;
import archit.objects.IOobject;
import archit.objects.IOobjectBD;
import utils.Literales;

/**
 * Contenedor de filtros para la consulta de documentos LR2TALDO. Reproduce la
 * arquitectura de {@link ListALV2BDIn} para ofrecer un contrato homogéneo con
 * la capa de servicios y facilitar el traspaso de parámetros hacia
 * {@link ListALDOBD}.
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
 * @author RafaelBallester
 * @version 1.0
 */
public class ListALDOBDIn extends IOobjectBD {

    private static final long serialVersionUID = 1L;

    /**
     * Constructor por defecto.
     */
    public ListALDOBDIn() {
        super();
    }

    /**
     * Constructor que copia los valores existentes en un {@link IOobject}
     * genérico, reutilizado cuando el servicio recibe ya un contenedor poblado.
     *
     * @param input origen con los filtros ya informados
     */
    public ListALDOBDIn(IOobject input) {
        super(input);
    }

    /**
     * Registra los literales que admite la consulta. Es invocado por el
     * framework inmediatamente después de crear la instancia, permitiendo que
     * el objeto valide nombres de campos y gestione valores nulos de forma
     * homogénea.
     *
     * @throws ArchitException si ocurre un error al registrar algún literal
     */
    @Override
    public void defineVars() throws ArchitException {
        addVariable(Literales.CDGESTOR);
        addVariable(Literales.NBDOCALE);
        addVariable(Literales.FHALTAXX);
        addVariable(Literales.FHDESDEX);
        addVariable(Literales.FHHASTAX);
        addVariable(Literales.MCENCRIP);
        addVariable(Literales.EXTENDOC);
    }
}
