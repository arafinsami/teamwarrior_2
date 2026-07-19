package com.teamwarrior.framework.jpa;

import com.teamwarrior.framework.annotation.Transactional;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Interceptor
@Transactional
@Priority(Interceptor.Priority.APPLICATION)
public class TransactionInterceptor {

    @Inject
    private EntityManagerProvider provider;

    @AroundInvoke
    public Object manageTransaction(InvocationContext context) throws Exception {
        EntityManager em = provider.get();
        EntityTransaction transaction = em.getTransaction();
        try {
            if (!transaction.isActive()) {
                log.info("Starting transaction for {}.{}",
                        context.getMethod().getDeclaringClass().getSimpleName(),
                        context.getMethod().getName());
                transaction.begin();
            }
            Object result = context.proceed();
            if (transaction.isActive()) {
                log.info("Committing transaction for {}.{}",
                        context.getMethod().getDeclaringClass().getSimpleName(),
                        context.getMethod().getName());
                transaction.commit();
            }
            return result;
        } catch (Exception ex) {
            if (transaction.isActive()) {
                log.info("Rolling back transaction for {}.{} due to {}",
                        context.getMethod().getDeclaringClass().getSimpleName(),
                        context.getMethod().getName(),
                        ex.getMessage(),
                        ex
                );
                transaction.rollback();
            }
            throw ex;
        } finally {
            log.trace("Transaction interceptor finished for {}.{}",
                    context.getMethod().getDeclaringClass().getSimpleName(),
                    context.getMethod().getName()
            );
        }
    }
}
