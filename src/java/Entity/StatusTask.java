
package Entity;


public class StatusTask {
    private int idStatus;
    private String name;

    public StatusTask() {
    }

    public StatusTask(int idStatus, String name) {
        this.idStatus = idStatus;
        this.name = name;
    }

    public int getIdStatus() {
        return idStatus;
    }

    public void setIdStatus(int idStatus) {
        this.idStatus = idStatus;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

  
  
    
}
