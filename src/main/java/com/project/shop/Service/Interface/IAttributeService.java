package com.project.shop.Service.Interface;

import com.project.shop.DTO.Request.AttributeDTO;
import com.project.shop.Model.Attribute;
import java.util.List;

public interface IAttributeService {

    List<Attribute> getAllAttributes();

    Attribute getAttributeById(Integer id);

    Attribute createAttribute(AttributeDTO request);

    Attribute updateAttribute(Integer id, AttributeDTO request);

    void deleteAttribute(Integer id);

    List<Attribute> searchAttributes(String keyword);
}