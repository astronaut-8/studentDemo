package adminEnd.register.entity;

public class admin {
    private String admAcc;
    private String admPassword;
    private String admKey;
    private String admName;
    private String admAge;
    private String admSex;
    private String admCollege;
    private String admDirection;
    private String admJob;


    public admin() {
    }

    public admin(String admAcc, String admPassword, String admKey, String admName, String admAge, String admSex, String admCollege, String admDirection, String admJob) {
        this.admAcc = admAcc;
        this.admPassword = admPassword;
        this.admKey = admKey;
        this.admName = admName;
        this.admAge = admAge;
        this.admSex = admSex;
        this.admCollege = admCollege;
        this.admDirection = admDirection;
        this.admJob = admJob;
    }

    /**
     * 获取
     * @return admAcc
     */
    public String getAdmAcc() {
        return admAcc;
    }

    /**
     * 设置
     * @param admAcc
     */
    public void setAdmAcc(String admAcc) {
        this.admAcc = admAcc;
    }

    /**
     * 获取
     * @return admPassword
     */
    public String getAdmPassword() {
        return admPassword;
    }

    /**
     * 设置
     * @param admPassword
     */
    public void setAdmPassword(String admPassword) {
        this.admPassword = admPassword;
    }

    /**
     * 获取
     * @return admKey
     */
    public String getAdmKey() {
        return admKey;
    }

    /**
     * 设置
     * @param admKey
     */
    public void setAdmKey(String admKey) {
        this.admKey = admKey;
    }

    /**
     * 获取
     * @return admName
     */
    public String getAdmName() {
        return admName;
    }

    /**
     * 设置
     * @param admName
     */
    public void setAdmName(String admName) {
        this.admName = admName;
    }

    /**
     * 获取
     * @return admAge
     */
    public String getAdmAge() {
        return admAge;
    }

    /**
     * 设置
     * @param admAge
     */
    public void setAdmAge(String admAge) {
        this.admAge = admAge;
    }

    /**
     * 获取
     * @return admSex
     */
    public String getAdmSex() {
        return admSex;
    }

    /**
     * 设置
     * @param admSex
     */
    public void setAdmSex(String admSex) {
        this.admSex = admSex;
    }

    /**
     * 获取
     * @return admCollege
     */
    public String getAdmCollege() {
        return admCollege;
    }

    /**
     * 设置
     * @param admCollege
     */
    public void setAdmCollege(String admCollege) {
        this.admCollege = admCollege;
    }

    /**
     * 获取
     * @return admDirection
     */
    public String getAdmDirection() {
        return admDirection;
    }

    /**
     * 设置
     * @param admDirection
     */
    public void setAdmDirection(String admDirection) {
        this.admDirection = admDirection;
    }

    /**
     * 获取
     * @return admJob
     */
    public String getAdmJob() {
        return admJob;
    }

    /**
     * 设置
     * @param admJob
     */
    public void setAdmJob(String admJob) {
        this.admJob = admJob;
    }

    public String toString() {
        return "admin{admAcc = " + admAcc + ", admPassword = " + admPassword + ", admKey = " + admKey + ", admName = " + admName + ", admAge = " + admAge + ", admSex = " + admSex + ", admCollege = " + admCollege + ", admDirection = " + admDirection + ", admJob = " + admJob + "}";
    }
}
