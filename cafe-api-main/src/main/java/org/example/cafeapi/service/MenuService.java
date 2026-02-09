package org.example.cafeapi.service;

import org.example.cafeapi.dto.RequestDTO;
import org.example.cafeapi.model.Menu;
import java.util.*;
public interface MenuService {

    Menu CreateMenu(RequestDTO req);
    List<Menu> findall();
    Menu getById(Long id );
    Menu deleteById(Long id);
}
