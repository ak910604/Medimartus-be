package com.medimartus.app.dto.product;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RelatedProductResponse {
     Integer id;
     String name;
     String detail;
     BigDecimal price;
     BigDecimal mrp;
     String image;
}
