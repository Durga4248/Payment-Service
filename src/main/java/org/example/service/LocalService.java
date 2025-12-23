package org.example.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("local")
public class LocalService implements ProfileService{
    @Override
    public String getMessage() {
        return "Hi, This is from Local service";
    }
}

@Component
@Profile("dev")
class DevService implements ProfileService{
    @Override
    public String getMessage() {
        return "Hi, This is from Dev service";
    }
}

@Component
@Profile("prod")
class ProdService implements ProfileService{
    @Override
    public String getMessage() {
        return "Hi, This is from Prod service";
    }
}
