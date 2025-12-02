package com.demo.dto;

import java.math.BigDecimal;
import java.util.List;

public class SumRequest {


 private List<BigDecimal> numbers;

 public List<BigDecimal> getNumbers() {
     return numbers;
 }

 public void setNumbers(List<BigDecimal> numbers) {
     this.numbers = numbers;
 }
}
