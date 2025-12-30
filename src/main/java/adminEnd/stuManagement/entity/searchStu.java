package adminEnd.stuManagement.entity;

public class searchStu {
    private String stuName;
    private String stuAge;
    private String stuSex;
    private String stuCollege;
    private String stuDirection;
    private String stuAwards;
    private String stuJob;

    /**
     *根据学生姓名或者方向查找的时候的实体类
     */
    public searchStu() {
    }

    public searchStu(String stuName, String stuAge, String stuSex, String stuCollege, String stuDirection, String stuAwards, String stuJob) {
        this.stuName = stuName;
        this.stuAge = stuAge;
        this.stuSex = stuSex;
        this.stuCollege = stuCollege;
        this.stuDirection = stuDirection;
        this.stuAwards = stuAwards;
        this.stuJob = stuJob;
    }

    /**
     * 获取
     * @return stuName
     */
    public String getStuName() {
        return stuName;
    }

    /**
     * 设置
     * @param stuName
     */
    public void setStuName(String stuName) {
        this.stuName = stuName;
    }

    /**
     * 获取
     * @return stuAge
     */
    public String getStuAge() {
        return stuAge;
    }

    /**
     * 设置
     * @param stuAge
     */
    public void setStuAge(String stuAge) {
        this.stuAge = stuAge;
    }

    /**
     * 获取
     * @return stuSex
     */
    public String getStuSex() {
        return stuSex;
    }

    /**
     * 设置
     * @param stuSex
     */
    public void setStuSex(String stuSex) {
        this.stuSex = stuSex;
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

    public String toString() {
        return "searchStu{stuName = " + stuName + ", stuAge = " + stuAge + ", stuSex = " + stuSex + ", stuCollege = " + stuCollege + ", stuDirection = " + stuDirection + ", stuAwards = " + stuAwards + ", stuJob = " + stuJob + "}";
    }
}
