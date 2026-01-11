package com.example.BankSoapEndpoint.config;

import com.example.BankSoapEndpoint.ws.BanqueSoapService;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CxfConfig {

    private final Bus bus;
    private final BanqueSoapService service;

    public CxfConfig(Bus bus, BanqueSoapService service) {
        this.bus = bus;
        this.service = service;
    }

    @Bean
    public EndpointImpl endpoint() {
        EndpointImpl endpoint = new EndpointImpl(bus, service);
        endpoint.publish("/ws");
        return endpoint;
    }
}
