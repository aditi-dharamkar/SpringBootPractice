package org.example;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

//1.IOC Container up here and scans Configuation file and Component in the current package if not mensioned
@Configuration//2.Read configuration
@ComponentScan
public class AppConfig {
}
