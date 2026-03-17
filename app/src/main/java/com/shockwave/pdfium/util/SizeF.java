package com.shockwave.pdfium.util;

/* JADX INFO: loaded from: classes5.dex */
public class SizeF {
    public final float ColorUtils;
    public final float FlutterError;

    public SizeF(float f, float f2) {
        this.ColorUtils = f;
        this.FlutterError = f2;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeF)) {
            return false;
        }
        SizeF sizeF = (SizeF) obj;
        return this.ColorUtils == sizeF.ColorUtils && this.FlutterError == sizeF.FlutterError;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.ColorUtils);
        sb.append("x");
        sb.append(this.FlutterError);
        return sb.toString();
    }

    public int hashCode() {
        return Float.floatToIntBits(this.ColorUtils) ^ Float.floatToIntBits(this.FlutterError);
    }
}
