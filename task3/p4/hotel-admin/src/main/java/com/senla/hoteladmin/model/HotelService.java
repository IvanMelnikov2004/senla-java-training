package com.senla.hoteladmin.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HotelService {
    private String name;
    private BigDecimal price;

    @Override
    public String toString() {
        return "HotelService{" +
                "name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}