package org.example.apigateway;

import org.example.loadbalancer.CandidatRandomLoadBalancerConfig;
import org.springframework.cloud.loadbalancer.annotation.LoadBalancerClient;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration(proxyBeanMethods = false)
@Profile("gateway-random")
@LoadBalancerClient(name = "candidat", configuration = CandidatRandomLoadBalancerConfig.class)
public class CandidatRandomLoadBalancerProfile {
}
