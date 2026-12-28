package Entity;

public class ResourceRole {

    private int id;
    private int resourceID;
    private String resourceName;
    private int roleId;
    private String roleName;
    private boolean canCreate;
    private boolean canUpdate;
    private boolean canDelete;
    private boolean canRead;

    public ResourceRole() {
    }

    public ResourceRole(int id, int resourceID, String resourceName, int roleId, String roleName, boolean canCreate, boolean canUpdate, boolean canDelete, boolean canRead) {
        this.id = id;
        this.resourceID = resourceID;
        this.resourceName = resourceName;
        this.roleId = roleId;
        this.roleName = roleName;
        this.canCreate = canCreate;
        this.canUpdate = canUpdate;
        this.canDelete = canDelete;
        this.canRead = canRead;
    }

    public ResourceRole(int id, String resourceName, String roleName, boolean canCreate, boolean canUpdate, boolean canDelete, boolean canRead) {
        this.id = id;
        this.resourceName = resourceName;
        this.roleName = roleName;
        this.canCreate = canCreate;
        this.canUpdate = canUpdate;
        this.canDelete = canDelete;
        this.canRead = canRead;
    }
    
    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getResourceID() {
        return resourceID;
    }

    public void setResourceID(int resourceID) {
        this.resourceID = resourceID;
    }

    public String getResourceName() {
        return resourceName;
    }

    public void setResourceName(String resourceName) {
        this.resourceName = resourceName;
    }

    public int getRoleId() {
        return roleId;
    }

    public void setRoleId(int roleId) {
        this.roleId = roleId;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public boolean isCanCreate() {
        return canCreate;
    }

    public void setCanCreate(boolean canCreate) {
        this.canCreate = canCreate;
    }

    public boolean isCanUpdate() {
        return canUpdate;
    }

    public void setCanUpdate(boolean canUpdate) {
        this.canUpdate = canUpdate;
    }

    public boolean isCanDelete() {
        return canDelete;
    }

    public void setCanDelete(boolean canDelete) {
        this.canDelete = canDelete;
    }

    public boolean isCanRead() {
        return canRead;
    }

    public void setCanRead(boolean canRead) {
        this.canRead = canRead;
    }

    @Override
    public String toString() {
        return "ResourceRole{" + "id=" + id + ", resourceName=" + resourceName + ", roleName=" + roleName + ", canCreate=" + canCreate + ", canUpdate=" + canUpdate + ", canDelete=" + canDelete + ", canRead=" + canRead + '}';
    }
    
    

}
