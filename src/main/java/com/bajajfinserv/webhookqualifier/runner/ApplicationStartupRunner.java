package com.bajajfinserv.webhookqualifier.runner;

import com.bajajfinserv.webhookqualifier.service.WebhookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class ApplicationStartupRunner implements CommandLineRunner {
    
    private static final Logger logger = LoggerFactory.getLogger(ApplicationStartupRunner.class);
    
    @Autowired
    private WebhookService webhookService;
    
    @Override
    public void run(String... args) throws Exception {
        logger.info("Application started. Initiating webhook process...");
        webhookService.processWebhookFlow();
    }
}