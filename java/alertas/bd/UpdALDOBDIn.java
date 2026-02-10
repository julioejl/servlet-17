package lra.alertas.bd;

import archit.objects.ArchitException;
import archit.objects.IOobject;
import archit.objects.IOobjectBD;

/**
 * Contenedor tipado de entrada para las operaciones sobre {@code LR2TALDO}.
 * Define los mismos campos que utiliza {@link UpdALDOBD} y mantiene la
 * consistencia con el esquema aplicado en {@code UpdALV2BDIn}.
 * 
 *  *  Variables de Entrada:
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
public class UpdALDOBDIn extends IOobjectBD {

    private static final long serialVersionUID = 1L;

    /**
     * Constructor por defecto. 
     */
    public UpdALDOBDIn() {
        super();
    }

    /**
     * Constructor de copia que parte de un {@link IOobject} existente, útil
     * cuando el servicio ya dispone de valores parciales y desea preservarlos.
     *
     * @param input objeto IO ya poblado desde el canal de entrada
     */
    public UpdALDOBDIn(IOobject input) {
        super(input);
    }

    /**
     * Registra en el contenedor los nombres de todas las variables admitidas
     * por las operaciones CRUD de {@code LR2TALDO}. Se invoca automáticamente
     * por el framework cuando se instancia el objeto.
     *
     * @throws ArchitException si ocurre un error al declarar alguna variable
     */
    @Override
    public void defineVars() throws ArchitException {
        addVariable("cdgestor");
        addVariable("nbdocale");
        addVariable("fhaltaxx");
        addVariable("mcencrip");
        addVariable("extendoc");
    }
}
