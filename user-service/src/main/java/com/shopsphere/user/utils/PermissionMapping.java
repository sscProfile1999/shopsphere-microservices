package com.shopsphere.user.utils;

import com.shopsphere.user.entities.enums.Permission;
import com.shopsphere.user.entities.enums.Role;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class PermissionMapping {

    private static final Map<Role, Set<Permission>> PERMISSIONS_BY_ROLE = Map.of(
        Role.CUSTOMER, Set.of(
            Permission.PRODUCT_VIEW,
            Permission.ORDER_VIEW,
            Permission.ORDER_CREATE,
            Permission.ORDER_CANCEL),
        Role.SELLER, Set.of(
            Permission.PRODUCT_VIEW,
            Permission.PRODUCT_CREATE,
            Permission.PRODUCT_UPDATE,
            Permission.PRODUCT_DELETE,
            Permission.ORDER_VIEW),
        Role.ADMIN, Set.of(Permission.values())
    );

    public static Set<SimpleGrantedAuthority> getAuthoritiesForRole(Role role) {
        return PERMISSIONS_BY_ROLE.get(role).stream()
            .map(permission -> new SimpleGrantedAuthority(permission.name()))
            .collect(Collectors.toSet());
    }
}
