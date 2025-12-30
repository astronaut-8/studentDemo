package adminEnd.infoRelease.entity;

/**
 * 修改请求头填充包括的数据
 */
public class reqAmand {
    private String stuName = null;
    private String stuDirection = null;

    public reqAmand() {
    }

    public reqAmand(String stuName, String stuDirection) {
        this.stuName = stuName;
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
        return "reqAmand{stuName = " + stuName + ", stuDirection = " + stuDirection + "}";
    }
}
