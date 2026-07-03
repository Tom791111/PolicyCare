package model;
import java.math.BigDecimal; import java.util.*;
public class Summary {
    public int policyCount; public BigDecimal totalCoverage=BigDecimal.ZERO; public BigDecimal totalPremium=BigDecimal.ZERO; public Map<String,BigDecimal> coverageByType=new LinkedHashMap<>(); public int expiringSoon;
}
