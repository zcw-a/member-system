package com.example.demo.service.impl;

import java.util.List;
import com.example.demo.entity.MemberInfo;
import com.example.demo.mapper.MemberInfoMapper;
import com.example.demo.service.MemberInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MemberInfoServiceImpl implements MemberInfoService {

    @Autowired
    private MemberInfoMapper memberInfoMapper;

    @Override
    public List<MemberInfo> findAll() {
        return memberInfoMapper.findAll();
    }

    @Override
    public MemberInfo findById(Integer id) {
        return memberInfoMapper.findById(id);
    }

    @Override
    public void save(MemberInfo member) {
        memberInfoMapper.insert(member);
    }

    @Override
    public void update(MemberInfo member) {
        memberInfoMapper.update(member);
    }

    @Override
    public void deleteById(Integer id) {
        memberInfoMapper.deleteById(id);
    }
}