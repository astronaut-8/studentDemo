package adminEnd.stuManagement.entity;

public class checkEntity {
    private String stuAlterAcc;
    private String stuAlterCollege;
    private String stuAlterDirection;
    private String stuAlterAwards;
    private String stuAlterJob;

    public checkEntity() {
    }

    public checkEntity(String stuAlterAcc, String stuAlterCollege, String stuAlterDirection, String stuAlterAwards, String stuAlterJob) {
        this.stuAlterAcc = stuAlterAcc;
        this.stuAlterCollege = stuAlterCollege;
        this.stuAlterDirection = stuAlterDirection;
        this.stuAlterAwards = stuAlterAwards;
        this.stuAlterJob = stuAlterJob;
    }

    /**
     * 获取
     * @return stuAlterAcc
     */
    public String getStuAlterAcc() {
        return stuAlterAcc;
    }

    /**
     * 设置
     * @param stuAlterAcc
     */
    public void setStuAlterAcc(String stuAlterAcc) {
        this.stuAlterAcc = stuAlterAcc;
    }

    /**
     * 获取
     * @return stuAlterCollege
     */
    public String getStuAlterCollege() {
        return stuAlterCollege;
    }

    /**
     * 设置
     * @param stuAlterCollege
     */
    public void setStuAlterCollege(String stuAlterCollege) {
        this.stuAlterCollege = stuAlterCollege;
    }

    /**
     * 获取
     * @return stuAlterDirection
     */
    public String getStuAlterDirection() {
        return stuAlterDirection;
    }

    /**
     * 设置
     * @param stuAlterDirection
     */
    public void setStuAlterDirection(String stuAlterDirection) {
        this.stuAlterDirection = stuAlterDirection;
    }

    /**
     * 获取
     * @return stuAlterAwards
     */
    public String getStuAlterAwards() {
        return stuAlterAwards;
    }

    /**
     * 设置
     * @param stuAlterAwards
     */
    public void setStuAlterAwards(String stuAlterAwards) {
        this.stuAlterAwards = stuAlterAwards;
    }

    /**
     * 获取
     * @return stuAlterJob
     */
    public String getStuAlterJob() {
        return stuAlterJob;
    }

    /**
     * 设置
     * @param stuAlterJob
     */
    public void setStuAlterJob(String stuAlterJob) {
        this.stuAlterJob = stuAlterJob;
    }

    public String toString() {
        return "checkEntity{stuAlterAcc = " + stuAlterAcc + ", stuAlterCollege = " + stuAlterCollege + ", stuAlterDirection = " + stuAlterDirection + ", stuAlterAwards = " + stuAlterAwards + ", stuAlterJob = " + stuAlterJob + "}";
    }
}
