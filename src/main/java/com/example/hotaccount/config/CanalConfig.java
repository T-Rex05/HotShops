package com.example.hotaccount.config;

/**
 * @author huahai
 */
import com.alibaba.otter.canal.client.CanalConnector;
import com.alibaba.otter.canal.client.CanalConnectors;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.net.InetSocketAddress;

@Configuration
public class CanalConfig {

    @Value("${canal.client.instance.host}")
    private String host;

    @Value("${canal.client.instance.port}")
    private int port;

    @Value("${canal.client.instance.destination}")
    private String destination;

    @Value("${canal.client.instance.username}")
    private String username;

    @Value("${canal.client.instance.password}")
    private String password;

    @Bean
    public CanalConnector canalConnector() {
        return CanalConnectors.newSingleConnector(new InetSocketAddress(host, port), destination, username, password);
    }
} 