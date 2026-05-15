package com.student;

/**
 * Address 类 - 表示地址信息
 * 包含省份、城市、街道、门牌号等信息
 *
 * @author 于政淇
 * @version 1.0
 */
public class Address {

    /** 省份 */
    private String province;

    /** 城市 */
    private String city;

    /** 街道 */
    private String street;

    /** 门牌号 */
    private String houseNumber;

    /**
     * 构造方法
     *
     * @param province    省份
     * @param city        城市
     * @param street      街道
     * @param houseNumber 门牌号
     */
    public Address(String province, String city, String street, String houseNumber) {
        this.province = province;
        this.city = city;
        this.street = street;
        this.houseNumber = houseNumber;
    }

    /**
     * 无参构造方法（默认地址）
     */
    public Address() {
        this("未填写", "未填写", "未填写", "未填写");
    }

    // ============= Getter & Setter =============

    public String getProvince() { return province; }
    public void setProvince(String province) { this.province = province; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }

    public String getHouseNumber() { return houseNumber; }
    public void setHouseNumber(String houseNumber) { this.houseNumber = houseNumber; }

    /**
     * 返回地址的完整字符串表示
     *
     * @return 格式化地址字符串
     */
    @Override
    public String toString() {
        return province + " " + city + " " + street + " " + houseNumber;
    }
}
