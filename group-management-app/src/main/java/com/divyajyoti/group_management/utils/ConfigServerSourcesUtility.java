package com.divyajyoti.group_management.utils;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

@Component
@Getter
@RefreshScope
public class ConfigServerSourcesUtility {

    private final String uriUserServiceGetUserDetailsListByContact;

    private final String uriUserServiceGetUserDetailsListById;

    public ConfigServerSourcesUtility(@Value("${microservices.user-management-service-endpoints.fetch-user-list-by-contact-uri}") final String uriUserServiceGetUserDetailsListByContact,
                                      @Value("${microservices.user-management-service-endpoints.fetch-user-list-by-id}") final String uriUserServiceGetUserDetailsListById){
        this.uriUserServiceGetUserDetailsListByContact = uriUserServiceGetUserDetailsListByContact;
        this.uriUserServiceGetUserDetailsListById = uriUserServiceGetUserDetailsListById;
    }

}
