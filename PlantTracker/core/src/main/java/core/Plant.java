package core;

import java.util.Arrays;
import java.util.List;

public class Plant {
    
    private List<String> wateringDays;
    private String name;
    private String type;
    private Integer age;

    public Plant(String name, String type){

    }
    
    public boolean validWateringDay(String day){
        List<String> validDays = Arrays.asList("Monday","Tuesday","Wednesday","Thursday","Friday","Saturday","Sunday");
        return validDays.contains(day);
    }

    public List<String> getWateringDays(){
        return this.wateringDays;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public Integer getAge() {
        return age;
    }

}
