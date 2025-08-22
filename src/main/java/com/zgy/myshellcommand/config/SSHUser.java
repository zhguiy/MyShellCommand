package com.zgy.myshellcommand.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "ssh")
@Data
public class SSHUser {

    private String ip;

    private String user;

    private String passwd;

}
