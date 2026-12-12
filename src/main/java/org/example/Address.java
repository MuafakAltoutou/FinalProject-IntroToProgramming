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


    public Address(int streetNo, String street, Province province, String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.streetNo = streetNo;
            this.street = street;
            this.province = province;
            this.postalCode = postalCode;
        } else {
            this.streetNo = Integer.parseInt(null);
            this.street = null;
            this.province = null;
            this.postalCode = null;
        }
    }

    /**
     * checks if a postal code is valid, the format must be CDCDCD (C is a letter, D is a digit)
     * @param postalCode the postal code to check
     * @return true if the postal code is valid, otherwise false
     */
    public static boolean isPostalCodeValid(String postalCode) {
        if (postalCode.length() != 6) {
            return false;
        }

        String upperCode = postalCode.toUpperCase();

        for (int i = 0; i < upperCode.length(); i++) {
            char c = upperCode.charAt(i);

            if (i % 2 == 0) {

                if (c < 'A' || c > 'Z') {
                    return false;
                }
            } else {

                if (c < '0' || c > '9') {
                    return false;
                }
            }
        }

        return true;
    }
}
