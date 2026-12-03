package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@EqualsAndHashCode
@Getter
@Setter
public class Address {
    private int streetNo;
    private String street;
    private Province province;
    private String postalCode;

    public enum Province {
        QC, ON, BC, AB, MB, SK, NB, PEI, NL, NS
    }

    
}
