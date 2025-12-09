package com.project.shop.Service.Impl;

import com.project.shop.DTO.Request.AttributeDTO;
import com.project.shop.Exception.AppException;
import com.project.shop.Exception.ErrorCode;
import com.project.shop.Mapper.AttributeMapper;
import com.project.shop.Model.Attribute;
import com.project.shop.Repository.AttributeRepository;
import com.project.shop.Service.Interface.IAttributeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AttributeService implements IAttributeService {

    private final AttributeRepository attributeRepository;
    private final AttributeMapper attributeMapper;

    @Override
    public List<Attribute> getAllAttributes() {
        return attributeRepository.findAll();
    }

    @Override
    public Attribute getAttributeById(Integer id) {
        return attributeRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.ATTRIBUTE_NOT_FOUND));
    }

    @Override
    @Transactional
    public Attribute createAttribute(AttributeDTO request) {
        if (attributeRepository.existsByNameIgnoreCase(request.getName())) {
            throw new AppException(ErrorCode.ATTRIBUTE_ALREADY_EXISTS);
        }
      Attribute attribute=   attributeMapper.toEntity(request);
        return attributeRepository.save(attribute);


    }

    @Override
    @Transactional
    public Attribute updateAttribute(Integer id, AttributeDTO request) {
        Attribute existingAttribute = getAttributeById(id);

        if (attributeRepository.existsByNameIgnoreCaseAndIdNot(request.getName(), id)) {
            throw new AppException(ErrorCode.ATTRIBUTE_ALREADY_EXISTS);
        }

        if (request.getName()!=null) {
            existingAttribute.setName(request.getName());
        }
        if (request.getIsFilterable() != null) {
            existingAttribute.setIsFilterable(request.getIsFilterable());
        }
        if(request.getDataType() != null){
            existingAttribute.setDataType(request.getDataType());
        }

        return attributeRepository.save(existingAttribute);
    }

    @Override
    @Transactional
    public void deleteAttribute(Integer id) {
        if (!attributeRepository.existsById(id)) {
            throw new AppException(ErrorCode.ATTRIBUTE_NOT_FOUND);
        }
        attributeRepository.deleteById(id);
    }

    @Override
    public List<Attribute> searchAttributes(String keyword) {
        return attributeRepository.findByNameContainingIgnoreCase(keyword);
    }
}