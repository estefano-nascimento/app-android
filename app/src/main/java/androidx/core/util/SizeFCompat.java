package androidx.core.util;

/* JADX INFO: loaded from: classes6.dex */
public final class SizeFCompat {
    private final float ColorUtils;
    private final float IsEnabledMessage;

    public SizeFCompat(float f, float f2) {
        this.ColorUtils = Preconditions.IsEnabledMessageCompanion(f, "width");
        this.IsEnabledMessage = Preconditions.IsEnabledMessageCompanion(f2, "height");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeFCompat)) {
            return false;
        }
        SizeFCompat sizeFCompat = (SizeFCompat) obj;
        return sizeFCompat.ColorUtils == this.ColorUtils && sizeFCompat.IsEnabledMessage == this.IsEnabledMessage;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.ColorUtils) ^ Float.floatToIntBits(this.IsEnabledMessage);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.ColorUtils);
        sb.append("x");
        sb.append(this.IsEnabledMessage);
        return sb.toString();
    }

    static final class Api21Impl {
        private Api21Impl() {
        }
    }

    public final float IsEnabledMessage() {
        return this.ColorUtils;
    }

    public final float ColorUtils() {
        return this.IsEnabledMessage;
    }
}
