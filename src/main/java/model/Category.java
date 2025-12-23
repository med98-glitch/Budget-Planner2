package model;

public class Category {
    protected int categoryid;
    protected String name;
    protected String type;


    public Category() {

    }

    //gettres and sitters

    public int getCategoryid() {
        return categoryid;
    }


    public void setCategoryid(int categoryid) {
        this.categoryid = categoryid;
    }


    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }


    public String getType() {
        return type;
    }


    public void setType(String type) {
        this.type = type;
    }

}
