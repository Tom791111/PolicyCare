package service.impl;
import dao.PolicyDao; import dao.impl.PolicyDaoImpl; import model.*; import service.PolicyService; import java.util.*; import java.math.BigDecimal; import java.time.LocalDate;
public class PolicyServiceImpl implements PolicyService {
    private PolicyDao dao=new PolicyDaoImpl(); private static final List<Policy> demo=new ArrayList<>(); static{ addDemo("全球人壽","終身壽險","壽險","2000","28600","2038-12-31"); addDemo("台灣人壽","醫療險","醫療險","300","22800","2026-05-20"); addDemo("富邦產險","汽車保險","車險","150","18500","2025-11-30"); }
    private static void addDemo(String c,String n,String t,String cov,String prem,String end){ Policy p=new Policy(); p.setId(demo.size()+1); p.setCompanyName(c);p.setPolicyName(n);p.setPolicyNumber("DEMO"+(1000+demo.size()));p.setPolicyType(t);p.setInsuredName("王小明");p.setHolderName("王小明");p.setCoverageAmount(new BigDecimal(cov).multiply(new BigDecimal("10000")));p.setAnnualPremium(new BigDecimal(prem));p.setStartDate(LocalDate.now().minusYears(1));p.setEndDate(LocalDate.parse(end));p.setStatus("有效"); demo.add(p); }
    public void save(Policy p){ if(p.getId()>0) dao.update(p); else dao.insert(p); }
    public void delete(int id){ dao.delete(id); }
    public Policy findById(int id){ try{return dao.findById(id);}catch(RuntimeException e){return demo.stream().filter(p->p.getId()==id).findFirst().orElse(null);} }
    public List<Policy> findAll(){ try{return dao.findAll();}catch(RuntimeException e){return new ArrayList<>(demo);} }
    public List<Policy> search(String k){ try{return dao.search(k);}catch(RuntimeException e){List<Policy> r=new ArrayList<>(); for(Policy p:demo){String all=(p.getCompanyName()+p.getPolicyName()+p.getPolicyType()); if(k==null||all.contains(k))r.add(p);} return r;} }
    public Summary summary(){Summary s=new Summary(); for(Policy p:findAll()){s.policyCount++; s.totalCoverage=s.totalCoverage.add(p.getCoverageAmount()); s.totalPremium=s.totalPremium.add(p.getAnnualPremium()); s.coverageByType.put(p.getPolicyType(), s.coverageByType.getOrDefault(p.getPolicyType(),BigDecimal.ZERO).add(p.getCoverageAmount())); if(p.getEndDate()!=null && p.getEndDate().isBefore(LocalDate.now().plusMonths(6))) s.expiringSoon++;} return s;}
}
