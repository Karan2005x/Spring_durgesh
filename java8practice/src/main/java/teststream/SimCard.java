package teststream;

import java.util.Objects;

public class SimCard {

    int customerId;
    String simStartDate;
    String simEndDate;
    String operator;
    String company;
    String plan;
    String mobileNumber; // 10-digit mobile number
    Integer price; // Price in INR

    public SimCard(int customerId, String simStartDate, String simEndDate, String operator, String company, String plan, String mobileNumber, Integer price) {
        this.customerId = customerId;
        this.simStartDate = simStartDate;
        this.simEndDate = simEndDate;
        this.operator = operator;
        this.company = company;
        this.plan = plan;
        this.mobileNumber = mobileNumber;
        this.price = price;
    }

    public SimCard(){}

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SimCard)) return false;
        SimCard simCard = (SimCard) o;
        return Objects.equals(mobileNumber, simCard.mobileNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(mobileNumber);
    }

    @Override
    public String toString() {
        return "SimCard{" +
                "customerId=" + customerId +
                ", simStartDate='" + simStartDate + '\'' +
                ", simEndDate='" + simEndDate + '\'' +
                ", operator='" + operator + '\'' +
                ", company='" + company + '\'' +
                ", plan='" + plan + '\'' +
                ", price=₹" + price +
                ", mobileNumber='" + mobileNumber + '\'' +
                '}';
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getSimStartDate() {
        return simStartDate;
    }

    public void setSimStartDate(String simStartDate) {
        this.simStartDate = simStartDate;
    }

    public String getSimEndDate() {
        return simEndDate;
    }

    public void setSimEndDate(String simEndDate) {
        this.simEndDate = simEndDate;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getPlan() {
        return plan;
    }

    public void setPlan(String plan) {
        this.plan = plan;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}
