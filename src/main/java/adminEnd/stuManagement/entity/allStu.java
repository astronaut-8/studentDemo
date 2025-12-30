package adminEnd.stuManagement.entity;

public class allStu {
    private String stuName;
    private String stuAcc;
    private String stuDirection;

    public allStu() {
    }

    public allStu(String stuName, String stuAcc, String stuDirection) {
        this.stuName = stuName;
        this.stuAcc = stuAcc;
        this.stuDirection = stuDirection;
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

    public String toString() {
        return "allStu{stuName = " + stuName + ", stuAcc = " + stuAcc + ", stuDirection = " + stuDirection + "}";
    }
}
