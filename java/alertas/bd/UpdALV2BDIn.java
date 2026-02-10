package lra.alertas.bd;

import archit.objects.ArchitException;
import archit.objects.IOobject;
import archit.objects.IOobjectBD;

/**
 * Parámetros de entrada para las operaciones CRUD sobre la tabla {@code LR2TALV2} (Alertas).<br>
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
 * * <h3>Uso</h3>
 * <pre>
 * in.setValue("cdgestor", "100001");
 * in.setValue("fhaltaxx", "31/12/2025");
 * in.setValue("tpalerta", "ENVIO_DIARIO");
 * // ... resto de campos opcionales
 * </pre>
 * 
 * @author RafaelBallester
 * @version 1.0
 */
public class UpdALV2BDIn extends IOobjectBD {
	
	/** Versión de serialización. */
	private static final long serialVersionUID = 1L;

	/**
	 * Constructor por defecto.
	 */
	public UpdALV2BDIn() {
		super();
	}

	/**
	 * Crea una nueva instancia de la clase UpdALV2BDIn inicializándola a
	 * partir delos valores existentes en un {@link IOobject}
	 * 
	 * @param input objeto de entrada con posibles valores preexistentes.
	 */
	public UpdALV2BDIn(IOobject input) {
		super(input);
	}

	/**
	 * Definir las variables de UpdALV2BDIn, que serán los parámetros de
	 * entrada al objeto de acceso a la base de datos
	 * 
	 * @throws ArchitException si se produce un error al registrar variables
	 */
	@Override
	public void defineVars() throws ArchitException {
		addVariable("cdgestor");
		addVariable("fhaltaxx");
		addVariable("tpalerta");
		addVariable("cdcompan");
		addVariable("nbhtmlal");
		addVariable("txasunto");
		addVariable("txemafor");
		addVariable("txemaccc");
		addVariable("txemacco");
		addVariable("txparame");
	}
}
