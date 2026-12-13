package com.config;


import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

@Configuration(proxyBeanMethods = false)
@ComponentScan(basePackages = ScanConfig.BASE_PACKAGE,
                excludeFilters = {
                    @ComponentScan.Filter(
                            type = FilterType.ASSIGNABLE_TYPE,
                            classes = {ScanConfig.class}
                    ),
                        @ComponentScan.Filter(
                                type = FilterType.REGEX,
                                pattern = "com\\..*\\.(test|tests)\\.."
                        )
                }
)
public class ScanConfig {

    public static final String BASE_PACKAGE = "com";
}
