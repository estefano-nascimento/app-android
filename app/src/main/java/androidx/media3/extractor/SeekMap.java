package androidx.media3.extractor;

import androidx.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes6.dex */
public interface SeekMap {
    SeekPoints ColorUtils(long j);

    boolean ColorUtilsCompanion();

    long FlutterError();

    public static class Unseekable implements SeekMap {
        private final long ColorUtils;
        private final SeekPoints FlutterError;

        @Override // androidx.media3.extractor.SeekMap
        public final boolean ColorUtilsCompanion() {
            return false;
        }

        public Unseekable(long j) {
            this(j, 0L);
        }

        public Unseekable(long j, long j2) {
            this.ColorUtils = j;
            this.FlutterError = new SeekPoints(j2 == 0 ? SeekPoint.IsEnabledMessage : new SeekPoint(0L, j2));
        }

        @Override // androidx.media3.extractor.SeekMap
        public final SeekPoints ColorUtils(long j) {
            return this.FlutterError;
        }

        @Override // androidx.media3.extractor.SeekMap
        public final long FlutterError() {
            return this.ColorUtils;
        }
    }

    public static final class SeekPoints {
        public final SeekPoint ColorUtils;
        public final SeekPoint IsEnabledMessage;

        public SeekPoints(SeekPoint seekPoint) {
            this(seekPoint, seekPoint);
        }

        public SeekPoints(SeekPoint seekPoint, SeekPoint seekPoint2) {
            this.ColorUtils = (SeekPoint) Assertions.FlutterError(seekPoint);
            this.IsEnabledMessage = (SeekPoint) Assertions.FlutterError(seekPoint2);
        }

        public final String toString() {
            String string;
            StringBuilder sb = new StringBuilder("[");
            sb.append(this.ColorUtils);
            if (this.ColorUtils.equals(this.IsEnabledMessage)) {
                string = "";
            } else {
                StringBuilder sb2 = new StringBuilder(", ");
                sb2.append(this.IsEnabledMessage);
                string = sb2.toString();
            }
            sb.append(string);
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
            SeekPoints seekPoints = (SeekPoints) obj;
            return this.ColorUtils.equals(seekPoints.ColorUtils) && this.IsEnabledMessage.equals(seekPoints.IsEnabledMessage);
        }

        public final int hashCode() {
            return (this.ColorUtils.hashCode() * 31) + this.IsEnabledMessage.hashCode();
        }
    }
}
