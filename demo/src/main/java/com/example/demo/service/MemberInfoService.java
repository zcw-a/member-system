package com.example.demo.service;

import com.example.demo.entity.MemberInfo;
import java.util.List;

public interface MemberInfoService {
    List<MemberInfo> findAll();
    MemberInfo findById(Integer id);
    void save(MemberInfo member);
    void update(MemberInfo member);
    void deleteById(Integer id);
}