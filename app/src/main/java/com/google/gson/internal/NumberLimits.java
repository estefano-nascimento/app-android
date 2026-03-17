package com.google.gson.internal;

import com.google.android.recaptcha.RecaptchaDefinitions;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class NumberLimits {
    private static final int MAX_NUMBER_STRING_LENGTH = 10000;

    private NumberLimits() {
    }

    private static void checkNumberStringLength(String str) {
        if (str.length() <= 10000) {
            return;
        }
        StringBuilder sb = new StringBuilder("Number string too large: ");
        sb.append(str.substring(0, 30));
        sb.append("...");
        throw new NumberFormatException(sb.toString());
    }

    public static BigDecimal parseBigDecimal(String str) throws NumberFormatException {
        checkNumberStringLength(str);
        BigDecimal bigDecimal = new BigDecimal(str);
        if (Math.abs(bigDecimal.scale()) < RecaptchaDefinitions.DEFAULT_TIMEOUT_INIT) {
            return bigDecimal;
        }
        StringBuilder sb = new StringBuilder("Number has unsupported scale: ");
        sb.append(str);
        throw new NumberFormatException(sb.toString());
    }

    public static BigInteger parseBigInteger(String str) throws NumberFormatException {
        checkNumberStringLength(str);
        return new BigInteger(str);
    }
}
