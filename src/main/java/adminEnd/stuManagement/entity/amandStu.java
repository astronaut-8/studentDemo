package adminEnd.stuManagement.entity;

public class amandStu {
    private String stuAcc;
    private String stuDirection;
    private String stuJob;
    private String stuAwards;
    private String stuCollege;

    public amandStu() {
    }

    public amandStu(String stuAcc, String stuDirection, String stuJob, String stuAwards, String stuCollege) {
        this.stuAcc = stuAcc;
        this.stuDirection = stuDirection;
        this.stuJob = stuJob;
        this.stuAwards = stuAwards;
        this.stuCollege = stuCollege;
    }

    /**
     * 获取
     * @return stuAcc
     */
    public String getStuAcc() {
        return stuAcc;
    }

    /**
     * 设置
     * @param stuAcc
     */
    public void setStuAcc(String stuAcc) {
        this.stuAcc = stuAcc;
    }

    /**
     * 获取
     * @return stuDirection
     */
    public String getStuDirection() {
        return stuDirection;
    }

    /**
     * 设置
     * @param stuDirection
     */
    public void setStuDirection(String stuDirection) {
        this.stuDirection = stuDirection;
    }

    /**
     * 获取
     * @return stuJob
     */
    public String getStuJob() {
        return stuJob;
    }

    /**
     * 设置
     * @param stuJob
     */
    public void setStuJob(String stuJob) {
        this.stuJob = stuJob;
    }

    /**
     * 获取
     * @return stuAwards
     */
    public String getStuAwards() {
        return stuAwards;
    }

    /**
     * 设置
     * @param stuAwards
     */
    public void setStuAwards(String stuAwards) {
        this.stuAwards = stuAwards;
    }

    /**
     * 获取
     * @return stuCollege
     */
    public String getStuCollege() {
        return stuCollege;
    }

    /**
     * 设置
     * @param stuCollege
     */
    public void setStuCollege(String stuCollege) {
        this.stuCollege = stuCollege;
    }

    public String toString() {
        return "amandStu{stuAcc = " + stuAcc + ", stuDirection = " + stuDirection + ", stuJob = " + stuJob + ", stuAwards = " + stuAwards + ", stuCollege = " + stuCollege + "}";
    }
}
