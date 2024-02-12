package ca.bcit.infosys.snowsoftware.bean;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

import java.io.Serializable;

@Named("EmployeeData")
@SessionScoped
public class EmployeeData implements Serializable {

    @PostConstruct
    public void init() {}
}
