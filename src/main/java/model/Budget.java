package model;
import java.util.Date;

public class Budget {

    protected int budgetid;
    protected int userid;
    protected int categoryid;
    protected double amountlimit;
    protected Date startdate;
    protected Date enddate;




    public Budget(int budgetid,int userid,int categoryid,double amountlimit,Date startdate,Date enddate) {
        this.budgetid=budgetid;
        this.userid=userid;
        this.categoryid=categoryid;
        this.amountlimit=amountlimit;
        this.startdate=startdate;
        this.enddate=enddate;
    }

    //getters and sitters

    protected int getBudgetid() {
        return budgetid;
    }



    protected void setBudgetid(int budgetid) {
        this.budgetid = budgetid;
    }



    protected int getUserid() {
        return userid;
    }



    protected void setUserid(int userid) {
        this.userid = userid;
    }



    protected int getCategoryid() {
        return categoryid;
    }



    protected void setCategoryid(int categoryid) {
        this.categoryid = categoryid;
    }



    protected double getAmountlimit() {
        return amountlimit;
    }



    protected void setAmountlimit(double amountlimit) {
        this.amountlimit = amountlimit;
    }



    protected Date getStartdate() {
        return startdate;
    }



    protected void setStartdate(Date startdate) {
        this.startdate = startdate;
    }



    protected Date getEnddate() {
        return enddate;
    }



    protected void setEnddate(Date enddate) {
        this.enddate = enddate;
    }


}
