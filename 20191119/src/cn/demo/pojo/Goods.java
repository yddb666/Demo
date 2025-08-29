package cn.demo.pojo;

/**
 * @author yindadaibiao
 * @date 2019-11-19
 */
public class Goods {
    private String id;
    private String name;
    private GoodsType type;
    private Float price;

    public Goods() {
    }

    public Goods(String id, String name, GoodsType type, Float price) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public GoodsType getType() {
        return type;
    }

    public void setType(GoodsType type) {
        this.type = type;
    }

    public Float getPrice() {
        return price;
    }

    public void setPrice(Float price) {
        this.price = price;
    }
}