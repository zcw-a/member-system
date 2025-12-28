package com.example.demo.entity;

public class MemberInfo {
    private Integer id;
    private String memberNo;     // 会员编号
    private String realName;     // 真实姓名
    private String tel;          // 联系电话
    private String identityId;   // 身份证号

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getMemberNo() { return memberNo; }
    public void setMemberNo(String memberNo) { this.memberNo = memberNo; }
    public String getRealName() { return realName; }
    public void setRealName(String realName) { this.realName = realName; }
    public String getTel() { return tel; }
    public void setTel(String tel) { this.tel = tel; }
    public String getIdentityId() { return identityId; }
    public void setIdentityId(String identityId) { this.identityId = identityId; }
}