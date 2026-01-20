package com.employeeSystem.EmployeeManagementApplication.service.impl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import com.employeeSystem.EmployeeManagementApplication.service.TokenVerifyService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class TokenVerifyServiceImpl implements TokenVerifyService{
    private static final Logger log = LoggerFactory.getLogger(TokenVerifyServiceImpl.class);
    @Autowired
    private RedisTemplate<String,Object>redisTemplate;

    @Override
    public boolean verifyToken(String token) {
        log.info("Verifying token for validity");
        Object value = redisTemplate.opsForValue().get(token);

        log.info("Token verification result: {}", value != null);
        return value!=null;
    }

}
