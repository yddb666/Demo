package cn.demo.pojo;

/**
 * @author yindadaibiao
 * @date 2019-07-06
 */
public class Student {
    private Integer stId;//学号
    private String stName;//姓名
    private String stSex;//性别
    private String stAge;//年龄
    private String stTel;//电话
    private String stState; //状态

    public Student(Integer stId, String stName, String stSex, String stAge, String stTel, String stState) {
        this.stId = stId;
        this.stName = stName;
        this.stSex = stSex;
        this.stAge = stAge;
        this.stTel = stTel;
        this.stState = stState;
    }

    public Student(String stName, String stSex, String stAge, String stTel, String stState) {
        this.stId = stId;
        this.stName = stName;
        this.stSex = stSex;
        this.stAge = stAge;
        this.stTel = stTel;
        this.stState = stState;
    }

    public Student() {
    }

    public Integer getStId() {
        return stId;
    }

    public void setStId(Integer stId) {
        this.stId = stId;
    }

    public String getStName() {
        return stName;
    }

    public void setStName(String stName) {
        this.stName = stName;
    }

    public String getStSex() {
        return stSex;
    }

    public void setStSex(String stSex) {
        this.stSex = stSex;
    }

    public String getStAge() {
        return stAge;
    }

    public void setStAge(String stAge) {
        this.stAge = stAge;
    }

    public String getStTel() {
        return stTel;
    }

    public void setStTel(String stTel) {
        this.stTel = stTel;
    }

    public String getStState() {
        return stState;
    }

    public void setStState(String stState) {
        this.stState = stState;
    }
}