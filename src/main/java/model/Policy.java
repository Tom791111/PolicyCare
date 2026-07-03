package model;
import java.math.BigDecimal; import java.time.LocalDate;
public class Policy {
    private int id; private String companyName, policyName, policyNumber, policyType, insuredName, holderName, status, photoPath;
    private BigDecimal coverageAmount=BigDecimal.ZERO, annualPremium=BigDecimal.ZERO; private LocalDate startDate, endDate;
    public int getId(){return id;} public void setId(int id){this.id=id;}
    public String getCompanyName(){return companyName;} public void setCompanyName(String v){companyName=v;}
    public String getPolicyName(){return policyName;} public void setPolicyName(String v){policyName=v;}
    public String getPolicyNumber(){return policyNumber;} public void setPolicyNumber(String v){policyNumber=v;}
    public String getPolicyType(){return policyType;} public void setPolicyType(String v){policyType=v;}
    public String getInsuredName(){return insuredName;} public void setInsuredName(String v){insuredName=v;}
    public String getHolderName(){return holderName;} public void setHolderName(String v){holderName=v;}
    public BigDecimal getCoverageAmount(){return coverageAmount;} public void setCoverageAmount(BigDecimal v){coverageAmount=v==null?BigDecimal.ZERO:v;}
    public BigDecimal getAnnualPremium(){return annualPremium;} public void setAnnualPremium(BigDecimal v){annualPremium=v==null?BigDecimal.ZERO:v;}
    public LocalDate getStartDate(){return startDate;} public void setStartDate(LocalDate v){startDate=v;}
    public LocalDate getEndDate(){return endDate;} public void setEndDate(LocalDate v){endDate=v;}
    public String getStatus(){return status;} public void setStatus(String v){status=v;}
    public String getPhotoPath(){return photoPath;} public void setPhotoPath(String v){photoPath=v;}
}
