package com.senac.johnny.service;

import com.senac.johnny.entity.Role;
import com.senac.johnny.entity.RoleName;
import com.senac.johnny.repository.RoleRepository;
import org.springframework.context.support.BeanDefinitionDsl;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public Role getRolesByName(RoleName roleName){
        return roleRepository.findByNome(roleName).orElse(null);
    }

}
