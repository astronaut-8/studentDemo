package adminEnd.stuManagement.entity;

public class registerStu {
    private int stuId;
    private String stuName;
    private String stuAcc;


    public registerStu() {
    }

    public registerStu(int stuId, String stuName, String stuAcc) {
        this.stuId = stuId;
        this.stuName = stuName;
        this.stuAcc = stuAcc;
    }

    /**
     * 获取
     * @return stuId
     */
    public int getStuId() {
        return stuId;
    }

    /**
     * 设置
     * @param stuId
     */
    public void setStuId(int stuId) {
        this.stuId = stuId;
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

    public String toString() {
        return "registerStu{stuId = " + stuId + ", stuName = " + stuName + ", stuAcc = " + stuAcc + "}";
    }
}
