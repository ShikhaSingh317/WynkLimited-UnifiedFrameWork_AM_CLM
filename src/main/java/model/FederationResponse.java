package model;

import java.util.List;

/**
 * Simple Response Model
 * Represents the Federation API response
 */
public class FederationResponse {
    
    private RuleEngineData ruleEngineData;
    private UserData userData;
    
    // Constructor
    public FederationResponse() {}
    
    // Getters and Setters
    public RuleEngineData getRuleEngineData() {
        return ruleEngineData;
    }
    
    public void setRuleEngineData(RuleEngineData ruleEngineData) {
        this.ruleEngineData = ruleEngineData;
    }
    
    public UserData getUserData() {
        return userData;
    }
    
    public void setUserData(UserData userData) {
        this.userData = userData;
    }
    
    /**
     * Rule Engine Data
     */
    public static class RuleEngineData {
        private List<Profile> profiles;
        
        public List<Profile> getProfiles() {
            return profiles;
        }
        
        public void setProfiles(List<Profile> profiles) {
            this.profiles = profiles;
        }
    }
    
    /**
     * User Data
     */
    public static class UserData {
        private List<Profile> profiles;
        
        public List<Profile> getProfiles() {
            return profiles;
        }
        
        public void setProfiles(List<Profile> profiles) {
            this.profiles = profiles;
        }
    }
    
    /**
     * Profile with key fields
     */
    public static class Profile {
        private String si;
        private String rtn;
        private String circle;
        private String si_lob;
        private String pref_comm_lang;
        private Integer aon;
        private Boolean isAirtelService;
        private String gender;
        private String fname;
        private String cust_class;
        private String cust_seg;
        
        // Getters and Setters for key fields
        public String getSi() {
            return si;
        }
        
        public void setSi(String si) {
            this.si = si;
        }
        
        public String getRtn() {
            return rtn;
        }
        
        public void setRtn(String rtn) {
            this.rtn = rtn;
        }
        
        public String getCircle() {
            return circle;
        }
        
        public void setCircle(String circle) {
            this.circle = circle;
        }
        
        public String getSi_lob() {
            return si_lob;
        }
        
        public void setSi_lob(String si_lob) {
            this.si_lob = si_lob;
        }
        
        // Additional getters for other fields
        public String getPref_comm_lang() {
            return pref_comm_lang;
        }
        
        public void setPref_comm_lang(String pref_comm_lang) {
            this.pref_comm_lang = pref_comm_lang;
        }
        
        public Integer getAon() {
            return aon;
        }
        
        public void setAon(Integer aon) {
            this.aon = aon;
        }
        
        public Boolean getIsAirtelService() {
            return isAirtelService;
        }
        
        public void setIsAirtelService(Boolean isAirtelService) {
            this.isAirtelService = isAirtelService;
        }
        
        public String getGender() {
            return gender;
        }
        
        public void setGender(String gender) {
            this.gender = gender;
        }
        
        public String getFname() {
            return fname;
        }
        
        public void setFname(String fname) {
            this.fname = fname;
        }
        
        public String getCust_class() {
            return cust_class;
        }
        
        public void setCust_class(String cust_class) {
            this.cust_class = cust_class;
        }
        
        public String getCust_seg() {
            return cust_seg;
        }
        
        public void setCust_seg(String cust_seg) {
            this.cust_seg = cust_seg;
        }
    }
}
