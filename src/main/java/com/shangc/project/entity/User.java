package com.shangc.project.entity;

import java.util.Date;

public class User {
    private String userId;

    private String name;

    private String mobile;

    private Integer dingguanSex;

    private Date dingguanBirthday;

    private String pwd;

    private String imageUrl;

    private String nickName;

    private String uidCard;

    private Integer type;

    private Integer isDisabled;

    private Integer isDeleted;

    private Date createTime;

    private Integer isPush;

    private String isLine;

    private String isDefaultNickname;

    private Integer createSource;

    private String openId;

    private String userCode;

    private Date changeTime;

    private String shareMobile;

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId == null ? null : userId.trim();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name == null ? null : name.trim();
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile == null ? null : mobile.trim();
    }

    public Integer getDingguanSex() {
        return dingguanSex;
    }

    public void setDingguanSex(Integer dingguanSex) {
        this.dingguanSex = dingguanSex;
    }

    public Date getDingguanBirthday() {
        return dingguanBirthday;
    }

    public void setDingguanBirthday(Date dingguanBirthday) {
        this.dingguanBirthday = dingguanBirthday;
    }

    public String getPwd() {
        return pwd;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd == null ? null : pwd.trim();
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl == null ? null : imageUrl.trim();
    }

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName == null ? null : nickName.trim();
    }

    public String getUidCard() {
        return uidCard;
    }

    public void setUidCard(String uidCard) {
        this.uidCard = uidCard == null ? null : uidCard.trim();
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Integer getIsDisabled() {
        return isDisabled;
    }

    public void setIsDisabled(Integer isDisabled) {
        this.isDisabled = isDisabled;
    }

    public Integer getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(Integer isDeleted) {
        this.isDeleted = isDeleted;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Integer getIsPush() {
        return isPush;
    }

    public void setIsPush(Integer isPush) {
        this.isPush = isPush;
    }

    public String getIsLine() {
        return isLine;
    }

    public void setIsLine(String isLine) {
        this.isLine = isLine == null ? null : isLine.trim();
    }

    public String getIsDefaultNickname() {
        return isDefaultNickname;
    }

    public void setIsDefaultNickname(String isDefaultNickname) {
        this.isDefaultNickname = isDefaultNickname == null ? null : isDefaultNickname.trim();
    }

    public Integer getCreateSource() {
        return createSource;
    }

    public void setCreateSource(Integer createSource) {
        this.createSource = createSource;
    }

    public String getOpenId() {
        return openId;
    }

    public void setOpenId(String openId) {
        this.openId = openId == null ? null : openId.trim();
    }

    public String getUserCode() {
        return userCode;
    }

    public void setUserCode(String userCode) {
        this.userCode = userCode == null ? null : userCode.trim();
    }

    public Date getChangeTime() {
        return changeTime;
    }

    public void setChangeTime(Date changeTime) {
        this.changeTime = changeTime;
    }

    public String getShareMobile() {
        return shareMobile;
    }

    public void setShareMobile(String shareMobile) {
        this.shareMobile = shareMobile == null ? null : shareMobile.trim();
    }

    @Override
    public String toString() {
        return "User{" +
                "userId='" + userId + '\'' +
                ", name='" + name + '\'' +
                ", mobile='" + mobile + '\'' +
                ", dingguanSex=" + dingguanSex +
                ", dingguanBirthday=" + dingguanBirthday +
                ", pwd='" + pwd + '\'' +
                ", imageUrl='" + imageUrl + '\'' +
                ", nickName='" + nickName + '\'' +
                ", uidCard='" + uidCard + '\'' +
                ", type=" + type +
                ", isDisabled=" + isDisabled +
                ", isDeleted=" + isDeleted +
                ", createTime=" + createTime +
                ", isPush=" + isPush +
                ", isLine='" + isLine + '\'' +
                ", isDefaultNickname='" + isDefaultNickname + '\'' +
                ", createSource=" + createSource +
                ", openId='" + openId + '\'' +
                ", userCode='" + userCode + '\'' +
                ", changeTime=" + changeTime +
                ", shareMobile='" + shareMobile + '\'' +
                '}';
    }
}