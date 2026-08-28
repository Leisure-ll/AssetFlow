package com.assetflow.domain;
import java.time.Instant;
import java.util.Map;
public class Approval {
 public enum Status { PENDING, APPROVED, REJECTED }
 private String id; private String assetId; private String type; private Status status=Status.PENDING; private String applicant; private String approver; private Instant createdAt=Instant.now(); private Map<String,Object> snapshot;
 public String getId(){return id;} public void setId(String v){id=v;} public String getAssetId(){return assetId;} public void setAssetId(String v){assetId=v;} public String getType(){return type;} public void setType(String v){type=v;} public Status getStatus(){return status;} public void setStatus(Status v){status=v;} public String getApplicant(){return applicant;} public void setApplicant(String v){applicant=v;} public String getApprover(){return approver;} public void setApprover(String v){approver=v;} public Instant getCreatedAt(){return createdAt;} public Map<String,Object> getSnapshot(){return snapshot;} public void setSnapshot(Map<String,Object> v){snapshot=v;}
}
