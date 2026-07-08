package com.logix.saas.company.logistics.aspect;

import com.logix.saas.company.logistics.context.TenantContext;
import jakarta.persistence.EntityManager;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TenantFilterAspect {
    @Autowired
    private EntityManager entityManager;

    @Before("execution(* com.logix.saas.company.logistics.service..*.*(..))")
    public void activateTenantFilter(){
        String tenantId = TenantContext.getTenantId();
        System.out.println(tenantId);
        Session session = entityManager.unwrap(Session.class);
        session.enableFilter("tenantFilter").setParameter("tenantId",tenantId);
    }
}
