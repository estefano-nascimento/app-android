package com.facetec.sdk;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public enum eg implements ek {
    IDENTITY { // from class: com.facetec.sdk.eg.1
        @Override // com.facetec.sdk.ek
        public final String e(Field field) {
            return field.getName();
        }
    },
    UPPER_CAMEL_CASE { // from class: com.facetec.sdk.eg.2
        @Override // com.facetec.sdk.ek
        public final String e(Field field) {
            return c(field.getName());
        }
    },
    UPPER_CAMEL_CASE_WITH_SPACES { // from class: com.facetec.sdk.eg.3
        @Override // com.facetec.sdk.ek
        public final String e(Field field) {
            return c(a(field.getName(), ' '));
        }
    },
    UPPER_CASE_WITH_UNDERSCORES { // from class: com.facetec.sdk.eg.4
        @Override // com.facetec.sdk.ek
        public final String e(Field field) {
            return a(field.getName(), '_').toUpperCase(Locale.ENGLISH);
        }
    },
    LOWER_CASE_WITH_UNDERSCORES { // from class: com.facetec.sdk.eg.5
        @Override // com.facetec.sdk.ek
        public final String e(Field field) {
            return a(field.getName(), '_').toLowerCase(Locale.ENGLISH);
        }
    },
    LOWER_CASE_WITH_DASHES { // from class: com.facetec.sdk.eg.10
        @Override // com.facetec.sdk.ek
        public final String e(Field field) {
            return a(field.getName(), '-').toLowerCase(Locale.ENGLISH);
        }
    },
    LOWER_CASE_WITH_DOTS { // from class: com.facetec.sdk.eg.8
        @Override // com.facetec.sdk.ek
        public final String e(Field field) {
            return a(field.getName(), '.').toLowerCase(Locale.ENGLISH);
        }
    };

    /* synthetic */ eg(byte b) {
        this();
    }

    static String a(String str, char c) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isUpperCase(cCharAt) && sb.length() != 0) {
                sb.append(c);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    static String c(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isLetter(cCharAt)) {
                if (Character.isUpperCase(cCharAt)) {
                    return str;
                }
                char upperCase = Character.toUpperCase(cCharAt);
                if (i == 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(upperCase);
                    sb.append(str.substring(1));
                    return sb.toString();
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str.substring(0, i));
                sb2.append(upperCase);
                sb2.append(str.substring(i + 1));
                return sb2.toString();
            }
        }
        return str;
    }
}
