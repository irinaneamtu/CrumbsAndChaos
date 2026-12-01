package com.crumbsandchaos.web;

import java.math.BigDecimal;
import java.math.RoundingMode;
import org.springframework.stereotype.Component;

/** Small formatting helpers for templates, used as ${@fmt.qty(x)}. */
@Component("fmt")
public class Fmt {

    /** 600.00 -> "600", 0.50 -> "0.5". */
    public String qty(BigDecimal value) {
        if (value == null) {
            return "";
        }
        return value.setScale(2, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString();
    }

    /** 12.5 -> "12.50". */
    public String money(BigDecimal value) {
        return value == null ? "" : value.setScale(2, RoundingMode.HALF_UP).toPlainString();
    }

    /** 80 -> "1 h 20 min". */
    public String minutes(Integer minutes) {
        if (minutes == null) {
            return "";
        }
        if (minutes < 60) {
            return minutes + " min";
        }
        int h = minutes / 60;
        int m = minutes % 60;
        return m == 0 ? h + " h" : h + " h " + m + " min";
    }
}
