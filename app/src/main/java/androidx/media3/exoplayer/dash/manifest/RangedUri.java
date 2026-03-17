package androidx.media3.exoplayer.dash.manifest;

import androidx.media3.common.util.UriUtil;

/* JADX INFO: loaded from: classes6.dex */
public final class RangedUri {
    public final String ColorUtils;
    private int FlutterError;
    public final long IsEnabledMessage;
    public final long IsEnabledMessageCompanion;

    public RangedUri(String str, long j, long j2) {
        this.ColorUtils = str == null ? "" : str;
        this.IsEnabledMessage = j;
        this.IsEnabledMessageCompanion = j2;
    }

    public final RangedUri IsEnabledMessage(RangedUri rangedUri, String str) {
        String strColorUtils = UriUtil.ColorUtils(str, this.ColorUtils);
        if (rangedUri == null || !strColorUtils.equals(UriUtil.ColorUtils(str, rangedUri.ColorUtils))) {
            return null;
        }
        long j = this.IsEnabledMessageCompanion;
        if (j != -1) {
            long j2 = this.IsEnabledMessage;
            if (j2 + j == rangedUri.IsEnabledMessage) {
                long j3 = rangedUri.IsEnabledMessageCompanion;
                return new RangedUri(strColorUtils, j2, j3 != -1 ? j + j3 : -1L);
            }
        }
        long j4 = rangedUri.IsEnabledMessageCompanion;
        if (j4 == -1) {
            return null;
        }
        long j5 = rangedUri.IsEnabledMessage;
        if (j5 + j4 == this.IsEnabledMessage) {
            return new RangedUri(strColorUtils, j5, j != -1 ? j4 + j : -1L);
        }
        return null;
    }

    public final int hashCode() {
        if (this.FlutterError == 0) {
            int i = (int) this.IsEnabledMessage;
            this.FlutterError = ((((i + 527) * 31) + ((int) this.IsEnabledMessageCompanion)) * 31) + this.ColorUtils.hashCode();
        }
        return this.FlutterError;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RangedUri rangedUri = (RangedUri) obj;
        return this.IsEnabledMessage == rangedUri.IsEnabledMessage && this.IsEnabledMessageCompanion == rangedUri.IsEnabledMessageCompanion && this.ColorUtils.equals(rangedUri.ColorUtils);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RangedUri(referenceUri=");
        sb.append(this.ColorUtils);
        sb.append(", start=");
        sb.append(this.IsEnabledMessage);
        sb.append(", length=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(")");
        return sb.toString();
    }
}
