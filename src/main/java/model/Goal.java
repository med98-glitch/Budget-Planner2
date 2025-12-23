package model;

import java.sql.Date;

public class Goal {

    protected int goalid;
    protected int userid;
    protected String title;
    protected double targetamount;
    protected double currentamount;
    protected Date duedate;
    protected String status;


    public Goal(int goalid,int userid,String title,double targetamount,double currentamount,Date duedate,String status) {
        this.goalid=goalid;
        this.userid=userid;
        this.title=title;
        this.targetamount=targetamount;
        this.currentamount=currentamount;
        this.duedate=duedate;
        this.status=status;
    }


    //
    protected int getGoalid() {
        return goalid;
    }


    protected void setGoalid(int goalid) {
        this.goalid = goalid;
    }


    protected int getUserid() {
        return userid;
    }


    protected void setUserid(int userid) {
        this.userid = userid;
    }


    protected String getTitle() {
        return title;
    }


    protected void setTitle(String title) {
        this.title = title;
    }


    protected double getTargetamount() {
        return targetamount;
    }


    protected void setTargetamount(double targetamount) {
        this.targetamount = targetamount;
    }


    protected double getCurrentamount() {
        return currentamount;
    }


    protected void setCurrentamount(double currentamount) {
        this.currentamount = currentamount;
    }


    protected Date getDuedate() {
        return duedate;
    }


    protected void setDuedate(Date duedate) {
        this.duedate = duedate;
    }


    protected String getStatus() {
        return status;
    }


    protected void setStatus(String status) {
        this.status = status;
    }
}
