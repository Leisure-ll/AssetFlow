package com.assetflow.domain;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Asset {
    public enum Status { IN_STOCK, IN_USE, TRANSFERRING, SCRAPPED, DISPOSED }
    private String id;
    private String assetCode;
    private String name;
    private String category;
    private BigDecimal originalValue;
    private BigDecimal residualRate = new BigDecimal("0.05");
    private Integer usefulLifeMonths = 60;
    private LocalDate purchaseDate;
    private String department;
    private String owner;
    private Status status = Status.IN_STOCK;
    private BigDecimal accumulatedDepreciation = BigDecimal.ZERO;
    private int version = 1;
    public Asset() {}
    public String getId(){return id;} public void setId(String v){id=v;}
    public String getAssetCode(){return assetCode;} public void setAssetCode(String v){assetCode=v;}
    public String getName(){return name;} public void setName(String v){name=v;}
    public String getCategory(){return category;} public void setCategory(String v){category=v;}
    public BigDecimal getOriginalValue(){return originalValue;} public void setOriginalValue(BigDecimal v){originalValue=v;}
    public BigDecimal getResidualRate(){return residualRate;} public void setResidualRate(BigDecimal v){residualRate=v;}
    public Integer getUsefulLifeMonths(){return usefulLifeMonths;} public void setUsefulLifeMonths(Integer v){usefulLifeMonths=v;}
    public LocalDate getPurchaseDate(){return purchaseDate;} public void setPurchaseDate(LocalDate v){purchaseDate=v;}
    public String getDepartment(){return department;} public void setDepartment(String v){department=v;}
    public String getOwner(){return owner;} public void setOwner(String v){owner=v;}
    public Status getStatus(){return status;} public void setStatus(Status v){status=v;}
    public BigDecimal getAccumulatedDepreciation(){return accumulatedDepreciation;} public void setAccumulatedDepreciation(BigDecimal v){accumulatedDepreciation=v;}
    public int getVersion(){return version;} public void setVersion(int v){version=v;}
}
