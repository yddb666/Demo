package model;

/**
 * @author yindadaibiao
 * @date 2019-07-08
 */
public class Goods {
    private Integer id;
    private String name;
    private String specification;
    private String price;

    public Goods(Integer id, String name, String specification, String price) {
        this.id = id;
        this.name = name;
        this.specification = specification;
        this.price = price;
    }

    public Goods() {

    }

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

    public String getSpecification() {
        return specification;
    }

    public void setSpecification(String specification) {
        this.specification = specification;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }
}
