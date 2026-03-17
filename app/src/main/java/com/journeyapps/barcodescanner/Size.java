package com.journeyapps.barcodescanner;

/* JADX INFO: loaded from: classes10.dex */
public class Size implements Comparable<Size> {
    public final int ColorUtilsCompanion;
    public final int IsEnabledMessage;

    public Size(int i, int i2) {
        this.ColorUtilsCompanion = i;
        this.IsEnabledMessage = i2;
    }

    public final Size ColorUtils(Size size) {
        int i = this.ColorUtilsCompanion;
        int i2 = size.IsEnabledMessage;
        int i3 = size.ColorUtilsCompanion;
        int i4 = this.IsEnabledMessage;
        int i5 = i * i2;
        int i6 = i3 * i4;
        if (i5 >= i6) {
            return new Size(i3, i6 / i);
        }
        return new Size(i5 / i4, i2);
    }

    public final Size ColorUtilsCompanion(Size size) {
        int i = this.ColorUtilsCompanion;
        int i2 = size.IsEnabledMessage;
        int i3 = size.ColorUtilsCompanion;
        int i4 = this.IsEnabledMessage;
        int i5 = i * i2;
        int i6 = i3 * i4;
        if (i5 <= i6) {
            return new Size(i3, i6 / i);
        }
        return new Size(i5 / i4, i2);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
    public final int compareTo(Size size) {
        int i = this.IsEnabledMessage * this.ColorUtilsCompanion;
        int i2 = size.IsEnabledMessage * size.ColorUtilsCompanion;
        if (i2 < i) {
            return 1;
        }
        return i2 > i ? -1 : 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.ColorUtilsCompanion);
        sb.append("x");
        sb.append(this.IsEnabledMessage);
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Size size = (Size) obj;
        return this.ColorUtilsCompanion == size.ColorUtilsCompanion && this.IsEnabledMessage == size.IsEnabledMessage;
    }

    public int hashCode() {
        return (this.ColorUtilsCompanion * 31) + this.IsEnabledMessage;
    }
}
