package com.college.democollege.model;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Location {
    private String State;
    private String City;
    private double latitude;
    private double longitude;
    private String NearByAddress;

}
