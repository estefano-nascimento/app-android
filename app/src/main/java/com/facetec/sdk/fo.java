package com.facetec.sdk;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamException;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes4.dex */
public final class fo extends Number {
    private final String c;

    public final String toString() {
        return this.c;
    }

    public fo(String str) {
        this.c = str;
    }

    @Override // java.lang.Number
    public final int intValue() {
        try {
            try {
                return Integer.parseInt(this.c);
            } catch (NumberFormatException unused) {
                return new BigDecimal(this.c).intValue();
            }
        } catch (NumberFormatException unused2) {
            return (int) Long.parseLong(this.c);
        }
    }

    @Override // java.lang.Number
    public final long longValue() {
        try {
            return Long.parseLong(this.c);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.c).longValue();
        }
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.c);
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.c);
    }

    private Object writeReplace() throws ObjectStreamException {
        return new BigDecimal(this.c);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fo)) {
            return false;
        }
        String str = this.c;
        String str2 = ((fo) obj).c;
        return str == str2 || str.equals(str2);
    }
}
