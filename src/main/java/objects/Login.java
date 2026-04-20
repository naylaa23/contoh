import java.sql.Date;
package objects;

public class Login {
    private int id;
    private int resepsionisId;
    private Date tanggal;
    private String jamMasuk;
    private String jamKeluar;
    private String status;
    
    private Login () {}
    
    public int getId() { return id; }
    public void setId(int id) {this.id = id;}
    
    /**
     *
     * @return
     */
    public int getResepsionisId() {return resepsionisId}
    public void setResepsionisId(int resepsionisId) { this.resepsionisId = resepsionisId; } 
    
}
