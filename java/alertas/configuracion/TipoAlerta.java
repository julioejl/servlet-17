package lra.alertas.configuracion;

/**
 *
 * @author  CGI
 * @version 1.0
 */
public class TipoAlerta {	
	
    /** Creates new TipoAlerta */
    private TipoAlerta() {
    }
    
    public static TipoAlerta getInstance() {
      return tipoAlerta;
    }
    
    private static TipoAlerta tipoAlerta = new TipoAlerta();
    

    /** Holds value of property codAlertaMovimientosAutocartera. IBE, LDA*/
    private String codAlertaMovimientosAutocartera = "A";
	
	/** Holds value of property codAlertaMovimientosAccReferencia. VID*/
    private String codAlertaMovimientosAccReferencia = "B";
	
	/** Holds value of property codAlertaMovimientosConsejo. IBE, VID*/
    private String codAlertaMovimientosConsejo = "C";
	
	/** Holds value of property codAlertaMovimientosDirectivos. VID*/
    private String codAlertaMovimientosDirectivos = "D";
	
	/** Holds value of property codAlertaMovimientosEmpleados. VID*/
    private String codAlertaMovimientosEmpleados = "E";
	
	/** Holds value of property codAlertaMovimientosCategorias. ECR*/
    private String codAlertaMovimientosCategorias = "F";
	
	/** Holds value of property codAlertaMovimientosGestoras. ALBA, SICAV*/
    private String codAlertaMovimientosGestoras = "G";
	
	/** Holds value of property codAlertaMovimientosTipoAccionista. ADX*/
    private String codAlertaMovimientosTipoAccionista = "H";

	/** Holds value of property codAlertaMovimientosAdicionales.  ADX */
    private String codAlertaMovimientosAdicionales = "L";
	
	/** Holds value of property codAlertaMovimientosAcciones. IBE, LIWE, ECR, TLGO, REE, PRS, SCYR, MINOR, ADX, LAR, ALBA, OHL, MAP, COX */
    private String codAlertaMovimientosAcciones = "M";
	
	/** Holds value of property codAlertaNuevosAccionistas. ENG*/
    private String codAlertaNuevosAccionistas = "N";
	
	/** Holds value of property codAlertaTramosAcciones. ALBA*/
    private String codAlertaTramosAcciones = "O";
	
	/** Holds value of property codAlertaEvolucionComposicion. FCC, VID, TLGO, REE, SCYR, OPTIMUN, MINOR, ADX, LAR, ALBA, OHL, MAP, REN, TUB*/
    private String codAlertaEvolucionComposicion = "P";
	
	/** Holds value of property codAlertaRIC. END, ECR, LDA, ITX*/
    private String codAlertaRIC = "R";
	
	/** Holds value of property codAlertaEvolucionEstadisticas. FCC*/
    private String codAlertaEvolucionEstadisticas = "S";	

	/** Holds value of property codAlertaTopAccionistas. FCC, ENG, VID, TLGO, REE, SCYR, OPTIMUN, MINOR, ADX, LAR, ALBA, OHL, MAP, REN, TUB */
    private String codAlertaTopAccionistas = "T";
	
	/** Holds value of property codAlertaVariacionesSignificativas. FCC, ENG, VID, TLGO, REE, SCYR, OPTIMUN, MINOR, ADX, LAR, ALBA, OHL, MAP, REN, COX, TUB*/
    private String codAlertaVariacionesSignificativas = "V";   

  
    /** Getter for property codAlertaMovimientosAutocartera.
     * @return Value of property codAlertaMovimientosAutocartera.
     */
    public String getCodAlertaMovimientosAutocartera() {
      return codAlertaMovimientosAutocartera;
    }
    
    /** Setter for property codAlertaMovimientosAutocartera.
     * @param codAlertaMovimientosAutocartera New value of property codAlertaMovimientosAutocartera.
     */
    public void setCodAlertaMovimientosAutocartera(String codAlertaMovimientosAutocartera) {
      this.codAlertaMovimientosAutocartera = codAlertaMovimientosAutocartera;
    }
    
     /** Getter for property codAlertaMovimientosAccReferencia.
     * @return Value of property codAlertaMovimientosAccReferencia.
     */
    public String getCodAlertaMovimientosAccReferencia() {
      return codAlertaMovimientosAccReferencia;
    }
    
    /** Setter for property codAlertaMovimientosAccReferencia.
     * @param codAlertaMovimientosAccReferencia New value of property codAlertaMovimientosAccReferencia.
     */
    public void setCodAlertaMovimientosAccReferencia(String codAlertaMovimientosAccReferencia) {
      this.codAlertaMovimientosAccReferencia = codAlertaMovimientosAccReferencia;
    }

    /** Getter for property codAlertaMovimientosConsejo.
     * @return Value of property codAlertaMovimientosConsejo.
     */
    public String getCodAlertaMovimientosConsejo() {
      return codAlertaMovimientosConsejo;
    }
    
    /** Setter for property codAlertaMovimientosConsejo.
     * @param codAlertaMovimientosConsejo New value of property codAlertaMovimientosConsejo.
     */
    public void setCodAlertaMovimientosConsejo(String codAlertaMovimientosConsejo) {
      this.codAlertaMovimientosConsejo = codAlertaMovimientosConsejo;
    }
    
    /** Getter for property codAlertaMovimientosDirectivos.
     * @return Value of property codAlertaMovimientosDirectivos.
     */
    public String getCodAlertaMovimientosDirectivos() {
      return codAlertaMovimientosDirectivos;
    }
    
    /** Setter for property codAlertaMovimientosDirectivos.
     * @param codAlertaMovimientosDirectivos New value of property codAlertaMovimientosDirectivos.
     */
    public void setCodAlertaMovimientosDirectivos(String codAlertaMovimientosDirectivos) {
      this.codAlertaMovimientosDirectivos = codAlertaMovimientosDirectivos;
    }
    
    /** Getter for property codAlertaMovimientosEmpleados.
     * @return Value of property codAlertaMovimientosEmpleados.
     */
    public String getCodAlertaMovimientosEmpleados() {
      return codAlertaMovimientosEmpleados;
    }
    
    /** Setter for property codAlertaMovimientosEmpleados.
     * @param codAlertaMovimientosEmpleados New value of property codAlertaMovimientosEmpleados.
     */
    public void setCodAlertaMovimientosEmpleados(String codAlertaMovimientosEmpleados) {
      this.codAlertaMovimientosEmpleados = codAlertaMovimientosEmpleados;
    }
    
    /** Getter for property codAlertaMovimientosCategorias.
     * @return Value of property codAlertaMovimientosCategorias.
     */
    public String getCodAlertaMovimientosCategorias() {
      return codAlertaMovimientosCategorias;
    }
    
    /** Setter for property codAlertaMovimientosCategorias.
     * @param codAlertaMovimientosCategorias New value of property codAlertaMovimientosCategorias.
     */
    public void setCodAlertaMovimientosCategorias(String codAlertaMovimientosCategorias) {
      this.codAlertaMovimientosCategorias = codAlertaMovimientosCategorias;
    }
    
    /** Getter for property codAlertaMovimientosGestoras.
     * @return Value of property codAlertaMovimientosGestoras.
     */
    public String getCodAlertaMovimientosGestoras() {
      return codAlertaMovimientosGestoras;
    }
    
    /** Setter for property codAlertaMovimientosGestoras.
     * @param codAlertaMovimientosGestoras New value of property codAlertaMovimientosGestoras.
     */
    public void setCodAlertaMovimientosGestoras(String codAlertaMovimientosGestoras) {
      this.codAlertaMovimientosGestoras = codAlertaMovimientosGestoras;
    }
    
    /** Getter for property codAlertaMovimientosTipoAccionista.
     * @return Value of property codAlertaMovimientosTipoAccionista.
     */
    public String getCodAlertaMovimientosTipoAccionista() {
      return codAlertaMovimientosTipoAccionista;
    }
    
    /** Setter for property codAlertaMovimientosTipoAccionista.
     * @param codAlertaMovimientosTipoAccionista New value of property codAlertaMovimientosTipoAccionista.
     */
    public void setCodAlertaMovimientosTipoAccionista(String codAlertaMovimientosTipoAccionista) {
      this.codAlertaMovimientosTipoAccionista = codAlertaMovimientosTipoAccionista;
    }
    
    /** Getter for property codAlertaMovimientosAdicionales.
     * @return Value of property codAlertaMovimientosAdicionales.
     */
    public String getCodAlertaMovimientosAdicionales() {
      return codAlertaMovimientosAdicionales;
    }
    
    /** Setter for property codAlertaMovimientosAdicionales.
     * @param codAlertaMovimientosAdicionales New value of property codAlertaMovimientosAdicionales.
     */
    public void setCodAlertaMovimientosAdicionales(String codAlertaMovimientosAdicionales) {
      this.codAlertaMovimientosAdicionales = codAlertaMovimientosAdicionales;
    }
    
    /** Getter for property codAlertaMovimientosAcciones.
     * @return Value of property codAlertaMovimientosAcciones.
     */
    public String getCodAlertaMovimientosAcciones() {
      return codAlertaMovimientosAcciones;
    }
    
    /** Setter for property codAlertaMovimientosAcciones.
     * @param codAlertaMovimientosAcciones New value of property codAlertaMovimientosAcciones.
     */
    public void setCodAlertaMovimientosAcciones(String codAlertaMovimientosAcciones) {
      this.codAlertaMovimientosAcciones = codAlertaMovimientosAcciones;
    }
    
    /** Getter for property codAlertaNuevosAccionistas.
     * @return Value of property codAlertaNuevosAccionistas.
     */
    public String getCodAlertaNuevosAccionistas() {
      return codAlertaNuevosAccionistas;
    }
    
    /** Setter for property codAlertaNuevosAccionistas.
     * @param codAlertaNuevosAccionistas New value of property codAlertaNuevosAccionistas.
     */
    public void setCodAlertaNuevosAccionistas(String codAlertaNuevosAccionistas) {
      this.codAlertaNuevosAccionistas = codAlertaNuevosAccionistas;
    }
    
    /** Getter for property codAlertaTramosAcciones.
     * @return Value of property codAlertaTramosAcciones.
     */
    public String getCodAlertaTramosAcciones() {
      return codAlertaTramosAcciones;
    }
    
    /** Setter for property codAlertaTramosAcciones.
     * @param codAlertaTramosAcciones New value of property codAlertaTramosAcciones.
     */
    public void setCodAlertaTramosAcciones(String codAlertaTramosAcciones) {
      this.codAlertaTramosAcciones = codAlertaTramosAcciones;
    }
    
    /** Getter for property codAlertaEvolucionComposicion.
     * @return Value of property codAlertaEvolucionComposicion.
     */
    public String getCodAlertaEvolucionComposicion() {
      return codAlertaEvolucionComposicion;
    }
    
    /** Setter for property codAlertaEvolucionComposicion.
     * @param codAlertaEvolucionComposicion New value of property codAlertaEvolucionComposicion.
     */
    public void setCodAlertaEvolucionComposicion(String codAlertaEvolucionComposicion) {
      this.codAlertaEvolucionComposicion = codAlertaEvolucionComposicion;
    }
	
	/** Getter for property codAlertaRIC.
     * @return Value of property codAlertaRIC.
     */
    public String getCodAlertaRIC() {
      return codAlertaRIC;
    }
    
    /** Setter for property codAlertaRIC.
     * @param codAlertaRIC New value of property codAlertaRIC.
     */
    public void setCodAlertaRIC(String codAlertaRIC) {
      this.codAlertaRIC = codAlertaRIC;
    }
    
    /** Getter for property codAlertaEvolucionEstadisticas.
     * @return Value of property codAlertaEvolucionEstadisticas.
     */
    public String getCodAlertaEvolucionEstadisticas() {
      return codAlertaEvolucionEstadisticas;
    }
    
    /** Setter for property codAlertaEvolucionEstadisticas.
     * @param codAlertaEvolucionEstadisticas New value of property codAlertaEvolucionEstadisticas.
     */
    public void setCodAlertaEvolucionEstadisticas(String codAlertaEvolucionEstadisticas) {
      this.codAlertaEvolucionEstadisticas = codAlertaEvolucionEstadisticas;
    }    
    
    /** Getter for property codAlertaTopAccionistas.
     * @return Value of property codAlertaTopAccionistas.
     */
    public String getCodAlertaTopAccionistas() {
      return codAlertaTopAccionistas;
    }
    
    /** Setter for property codAlertaTopAccionistas.
     * @param codAlertaTopAccionistas New value of property codAlertaTopAccionistas.
     */
    public void setCodAlertaTopAccionistas(String codAlertaTopAccionistas) {
      this.codAlertaTopAccionistas = codAlertaTopAccionistas;
    }
    
    /** Getter for property codAlertaVariacionesSignificativas.
     * @return Value of property codAlertaVariacionesSignificativas.
     */
    public String getCodAlertaVariacionesSignificativas() {
      return codAlertaVariacionesSignificativas;
    }
    
    /** Setter for property codAlertaVariacionesSignificativas.
     * @param codAlertaVariacionesSignificativas New value of property codAlertaVariacionesSignificativas.
     */
    public void setCodAlertaVariacionesSignificativas(String codAlertaVariacionesSignificativas) {
      this.codAlertaVariacionesSignificativas = codAlertaVariacionesSignificativas;
    }
	
}
