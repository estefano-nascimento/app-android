package androidx.media3.extractor;

/* JADX INFO: loaded from: classes6.dex */
public final class SeekPoint {
    public static final SeekPoint IsEnabledMessage = new SeekPoint(0, 0);
    public final long ColorUtils;
    public final long ColorUtilsCompanion;

    public SeekPoint(long j, long j2) {
        this.ColorUtilsCompanion = j;
        this.ColorUtils = j2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[timeUs=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", position=");
        sb.append(this.ColorUtils);
        sb.append("]");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SeekPoint seekPoint = (SeekPoint) obj;
        return this.ColorUtilsCompanion == seekPoint.ColorUtilsCompanion && this.ColorUtils == seekPoint.ColorUtils;
    }

    public final int hashCode() {
        return (((int) this.ColorUtilsCompanion) * 31) + ((int) this.ColorUtils);
    }
}
