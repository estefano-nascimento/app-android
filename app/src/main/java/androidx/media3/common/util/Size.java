package androidx.media3.common.util;

/* JADX INFO: loaded from: classes6.dex */
public final class Size {
    public final int ColorUtils;
    public final int IsEnabledMessage;
    public static final Size IsEnabledMessageCompanion = new Size(-1, -1);
    public static final Size ColorUtilsCompanion = new Size(0, 0);

    public Size(int i, int i2) {
        Assertions.ColorUtilsCompanion((i == -1 || i >= 0) && (i2 == -1 || i2 >= 0));
        this.IsEnabledMessage = i;
        this.ColorUtils = i2;
    }

    public final boolean equals(Object obj) {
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
        return this.IsEnabledMessage == size.IsEnabledMessage && this.ColorUtils == size.ColorUtils;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.IsEnabledMessage);
        sb.append("x");
        sb.append(this.ColorUtils);
        return sb.toString();
    }

    public final int hashCode() {
        int i = this.ColorUtils;
        int i2 = this.IsEnabledMessage;
        return i ^ ((i2 << 16) | (i2 >>> 16));
    }
}
