package com.example.demo.mapper;

import com.example.demo.entity.MemberInfo;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface MemberInfoMapper {

    @Select("SELECT * FROM memberInfo")
    List<MemberInfo> findAll();

    @Select("SELECT * FROM memberInfo WHERE id = #{id}")
    MemberInfo findById(Integer id);

    @Insert("INSERT INTO memberInfo(memberNo, realName, tel, identityId) VALUES(#{memberNo}, #{realName}, #{tel}, #{identityId})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(MemberInfo member);

    @Update("UPDATE memberInfo SET memberNo=#{memberNo}, realName=#{realName}, tel=#{tel}, identityId=#{identityId} WHERE id=#{id}")
    void update(MemberInfo member);

    @Delete("DELETE FROM memberInfo WHERE id = #{id}")
    void deleteById(Integer id);
}