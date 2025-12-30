package adminEnd.login.entity;

import adminEnd.login.service.loginService;

/**
 * 包括管理员的基本字段
 */
public class basicAdmin {
    private String admAcc;
    private String admPassword;
    private String admVerifyCode;
    private boolean admRemPass;
    private boolean admAutoLogin;

    public basicAdmin() {
    }

    public basicAdmin(String admAcc, String admPassword, String admVerifyCode, boolean admRemPass, boolean admAutoLogin) {
        this.admAcc = admAcc;
        this.admPassword = admPassword;
        this.admVerifyCode = admVerifyCode;
        this.admRemPass = admRemPass;
        this.admAutoLogin = admAutoLogin;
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
     * @return admVerifyCode
     */
    public String getAdmVerifyCode() {
        return admVerifyCode;
    }

    /**
     * 设置
     * @param admVerifyCode
     */
    public void setAdmVerifyCode(String admVerifyCode) {
        this.admVerifyCode = admVerifyCode;
    }

    /**
     * 获取
     * @return admRemPass
     */
    public boolean isAdmRemPass() {
        return admRemPass;
    }

    /**
     * 设置
     * @param admRemPass
     */
    public void setAdmRemPass(boolean admRemPass) {
        this.admRemPass = admRemPass;
    }

    /**
     * 获取
     * @return admAutoLogin
     */
    public boolean isAdmAutoLogin() {
        return admAutoLogin;
    }

    /**
     * 设置
     * @param admAutoLogin
     */
    public void setAdmAutoLogin(boolean admAutoLogin) {
        this.admAutoLogin = admAutoLogin;
    }

    public String toString() {
        return "basicAdmin{admAcc = " + admAcc + ", admPassword = " + admPassword + ", admVerifyCode = " + admVerifyCode + ", admRemPass = " + admRemPass + ", admAutoLogin = " + admAutoLogin + "}";
    }
}
