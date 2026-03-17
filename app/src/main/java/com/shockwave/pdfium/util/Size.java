package com.shockwave.pdfium.util;

/* JADX INFO: loaded from: classes5.dex */
public class Size {
    public final int IsEnabledMessage;
    public final int IsEnabledMessageCompanion;

    public Size(int i, int i2) {
        this.IsEnabledMessage = i;
        this.IsEnabledMessageCompanion = i2;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Size)) {
            return false;
        }
        Size size = (Size) obj;
        return this.IsEnabledMessage == size.IsEnabledMessage && this.IsEnabledMessageCompanion == size.IsEnabledMessageCompanion;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.IsEnabledMessage);
        sb.append("x");
        sb.append(this.IsEnabledMessageCompanion);
        return sb.toString();
    }

    public int hashCode() {
        int i = this.IsEnabledMessageCompanion;
        int i2 = this.IsEnabledMessage;
        return i ^ ((i2 << 16) | (i2 >>> 16));
    }
}
