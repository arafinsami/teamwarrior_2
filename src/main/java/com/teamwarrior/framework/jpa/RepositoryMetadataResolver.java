
package com.teamwarrior.framework.jpa;

import jakarta.enterprise.context.ApplicationScoped;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

@ApplicationScoped
public class RepositoryMetadataResolver {

    @SuppressWarnings("unchecked")
    public <T> Class<T> resolveEntityClass(Class<?> repositoryClass) {
        Class<?> currentClass = repositoryClass;
        while (currentClass != null && currentClass != Object.class) {
            Type genericSuperclass = currentClass.getGenericSuperclass();
            if (genericSuperclass instanceof ParameterizedType parameterizedType) {
                Type rawType = parameterizedType.getRawType();
                if (rawType instanceof Class<?> rawClass && AbstractRepository.class.isAssignableFrom(rawClass)) {
                    Type entityType = parameterizedType.getActualTypeArguments()[0];
                    if (entityType instanceof Class<?> resolvedClass) {
                        return (Class<T>) resolvedClass;
                    }
                    throw new IllegalStateException(
                            "Entity type must be a concrete class for "
                                    + repositoryClass.getName()
                    );
                }
            }
            currentClass = currentClass.getSuperclass();
        }
        throw new IllegalStateException(
                "Unable to find AbstractRepository<T, ID> in the hierarchy of "
                        + repositoryClass.getName()
        );
    }
}

