package studentEnd.infoRelated.entity;

public class Student {
    private Integer stuId;
    private String stuAcc;
    private String stuPassword;
    private String stuAnswer1;
    private String stuAnswer2;
    private String stuName;
    private String stuAge;
    private String stuSex;
    private String stuCollege;
    private String stuDirection;
    private String stuAwards;
    private String stuJob;
    private String stuMsg;

    private boolean stuRemPass;
    private boolean stuAutoLogin;

    private String stuToken;
    private String stuAlterIsPass;

    public Student() {
    }

    public Student(Integer stuId, String stuAcc, String stuPassword, String stuAnswer1, String stuAnswer2, String stuName, String stuAge, String stuSex, String stuCollege, String stuDirection, String stuAwards, String stuJob, String stuMsg, boolean stuRemPass, boolean stuAutoLogin, String stuToken, String stuAlterIsPass) {
        this.stuId = stuId;
        this.stuAcc = stuAcc;
        this.stuPassword = stuPassword;
        this.stuAnswer1 = stuAnswer1;
        this.stuAnswer2 = stuAnswer2;
        this.stuName = stuName;
        this.stuAge = stuAge;
        this.stuSex = stuSex;
        this.stuCollege = stuCollege;
        this.stuDirection = stuDirection;
        this.stuAwards = stuAwards;
        this.stuJob = stuJob;
        this.stuMsg = stuMsg;
        this.stuRemPass = stuRemPass;
        this.stuAutoLogin = stuAutoLogin;
        this.stuToken = stuToken;
        this.stuAlterIsPass = stuAlterIsPass;
    }

    /**
     * 获取
     * @return stuId
     */
    public Integer getStuId() {
        return stuId;
    }

    /**
     * 设置
     * @param stuId
     */
    public void setStuId(Integer stuId) {
        this.stuId = stuId;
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
     * @return stuPassword
     */
    public String getStuPassword() {
        return stuPassword;
    }

    /**
     * 设置
     * @param stuPassword
     */
    public void setStuPassword(String stuPassword) {
        this.stuPassword = stuPassword;
    }

    /**
     * 获取
     * @return stuAnswer1
     */
    public String getStuAnswer1() {
        return stuAnswer1;
    }

    /**
     * 设置
     * @param stuAnswer1
     */
    public void setStuAnswer1(String stuAnswer1) {
        this.stuAnswer1 = stuAnswer1;
    }

    /**
     * 获取
     * @return stuAnswer2
     */
    public String getStuAnswer2() {
        return stuAnswer2;
    }

    /**
     * 设置
     * @param stuAnswer2
     */
    public void setStuAnswer2(String stuAnswer2) {
        this.stuAnswer2 = stuAnswer2;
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

    /**
     * 获取
     * @return stuMsg
     */
    public String getStuMsg() {
        return stuMsg;
    }

    /**
     * 设置
     * @param stuMsg
     */
    public void setStuMsg(String stuMsg) {
        this.stuMsg = stuMsg;
    }

    /**
     * 获取
     * @return stuRemPass
     */
    public boolean isStuRemPass() {
        return stuRemPass;
    }

    /**
     * 设置
     * @param stuRemPass
     */
    public void setStuRemPass(boolean stuRemPass) {
        this.stuRemPass = stuRemPass;
    }

    /**
     * 获取
     * @return stuAutoLogin
     */
    public boolean isStuAutoLogin() {
        return stuAutoLogin;
    }

    /**
     * 设置
     * @param stuAutoLogin
     */
    public void setStuAutoLogin(boolean stuAutoLogin) {
        this.stuAutoLogin = stuAutoLogin;
    }

    /**
     * 获取
     * @return stuToken
     */
    public String getStuToken() {
        return stuToken;
    }

    /**
     * 设置
     * @param stuToken
     */
    public void setStuToken(String stuToken) {
        this.stuToken = stuToken;
    }

    /**
     * 获取
     * @return stuAlterIsPass
     */
    public String getStuAlterIsPass() {
        return stuAlterIsPass;
    }

    /**
     * 设置
     * @param stuAlterIsPass
     */
    public void setStuAlterIsPass(String stuAlterIsPass) {
        this.stuAlterIsPass = stuAlterIsPass;
    }

    public String toString() {
        return "Student{stuId = " + stuId + ", stuAcc = " + stuAcc + ", stuPassword = " + stuPassword + ", stuAnswer1 = " + stuAnswer1 + ", stuAnswer2 = " + stuAnswer2 + ", stuName = " + stuName + ", stuAge = " + stuAge + ", stuSex = " + stuSex + ", stuCollege = " + stuCollege + ", stuDirection = " + stuDirection + ", stuAwards = " + stuAwards + ", stuJob = " + stuJob + ", stuMsg = " + stuMsg + ", stuRemPass = " + stuRemPass + ", stuAutoLogin = " + stuAutoLogin + ", stuToken = " + stuToken + ", stuAlterIsPass = " + stuAlterIsPass + "}";
    }
}