package com.teamwarrior.framework.pagination;

import com.teamwarrior.framework.annotation.Pagination;
import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Pagination
@Interceptor
@Priority(Interceptor.Priority.APPLICATION)
public class PaginationInterceptor {

    @AroundInvoke
    public Object validate(InvocationContext context) throws Exception {
        Object[] params = context.getParameters();
        if (params.length >= 2
                && params[0] instanceof Integer page
                && params[1] instanceof Integer size) {
            if (page < 0) {
                throw new IllegalArgumentException("Page must be zero or greater");
            }

            if (size <= 0) {
                throw new IllegalArgumentException(
                        "Size must be greater than zero");
            }
        }

        return context.proceed();
    }
}
