package studentEnd.infoRelated.entity;

public class StuAlter {
    private String stuAlterAcc;
    private String stuAlterCollege;
    private String stuAlterDirection;
    private String stuAlterAwards;
    private String stuAlterJob;

    public StuAlter(){}
    public StuAlter(String stuAlterAcc, String stuAlterCollege, String stuAlterDirection, String stuAlterAwards, String stuAlterJob) {
        this.stuAlterAcc = stuAlterAcc;
        this.stuAlterCollege = stuAlterCollege;
        this.stuAlterDirection = stuAlterDirection;
        this.stuAlterAwards = stuAlterAwards;
        this.stuAlterJob = stuAlterJob;
        
    }

    public String getStuAlterAcc() {
        return stuAlterAcc;
    }

    public void setStuAlterAcc(String stuAlterAcc) {
        this.stuAlterAcc = stuAlterAcc;
    }




    public String getStuAlterCollege() {
        return stuAlterCollege;
    }

    public void setStuAlterCollege(String stuAlterCollege) {
        this.stuAlterCollege = stuAlterCollege;
    }

    public String getStuAlterDirection() {
        return stuAlterDirection;
    }

    public void setStuAlterDirection(String stuAlterDirection) {
        this.stuAlterDirection = stuAlterDirection;
    }

    public String getStuAlterAwards() {
        return stuAlterAwards;
    }

    public void setStuAlterAwards(String stuAlterAwards) {
        this.stuAlterAwards = stuAlterAwards;
    }

    public String getStuAlterJob() {
        return stuAlterJob;
    }

    public void setStuAlterJob(String stuAlterJob) {
        this.stuAlterJob = stuAlterJob;
    }

    @Override
    public String toString() {
        return "StuAlter{" +
                "stuAlterAcc='" + stuAlterAcc + '\'' +
                ", stuAlterCollege='" + stuAlterCollege + '\'' +
                ", stuAlterDirection='" + stuAlterDirection + '\'' +
                ", stuAlterAwards='" + stuAlterAwards + '\'' +
                ", stuAlterJob='" + stuAlterJob + '\'' +
                '}';
    }
}
