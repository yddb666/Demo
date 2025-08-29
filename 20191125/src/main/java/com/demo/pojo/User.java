package com.demo.pojo;

import javax.persistence.Id;
import javax.persistence.Table;

/**
 * @author yindadaibiao
 * @date 2019-11-28
 */
@Table(name="tb_user")
public class User {
    @Id
    private Integer id;
    private String name;
    private String password;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
