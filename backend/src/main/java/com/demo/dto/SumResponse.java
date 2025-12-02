package com.demo.dto;


import java.math.BigDecimal;

public class SumResponse {
 private BigDecimal sum;

 public SumResponse(BigDecimal sum) {
     this.sum = sum;
 }

 public BigDecimal getSum() {
     return sum;
 }

 public void setSum(BigDecimal sum) {
     this.sum = sum;
 }
}
