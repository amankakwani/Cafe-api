package org.example.cafeapi.service;


import org.example.cafeapi.dto.RequestDTO;
import org.example.cafeapi.model.Menu;
import org.springframework.stereotype.Service;

import java.util.List;
@Service

public class MenuServiceImpl implements MenuService {
    @Override
    public Menu CreateMenu(RequestDTO req) {
        return null;
    }

    @Override
    public List<Menu> findall() {
        return null;
    }

    @Override
    public Menu getById(Long id) {
        return null;
    }

    @Override
    public Menu deleteById(Long id) {
        return null;
    }
}
