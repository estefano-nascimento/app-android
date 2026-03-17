package androidx.media3.exoplayer.dash.manifest;

import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes6.dex */
public final class Descriptor {
    public final String ColorUtils;
    public final String ColorUtilsCompanion;
    public final String IsEnabledMessage;

    public Descriptor(String str, String str2, String str3) {
        this.ColorUtils = str;
        this.ColorUtilsCompanion = str2;
        this.IsEnabledMessage = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Descriptor descriptor = (Descriptor) obj;
        return Util.IsEnabledMessageCompanion(this.ColorUtils, descriptor.ColorUtils) && Util.IsEnabledMessageCompanion(this.ColorUtilsCompanion, descriptor.ColorUtilsCompanion) && Util.IsEnabledMessageCompanion(this.IsEnabledMessage, descriptor.IsEnabledMessage);
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtils.hashCode();
        String str = this.ColorUtilsCompanion;
        int iHashCode2 = str != null ? str.hashCode() : 0;
        String str2 = this.IsEnabledMessage;
        return (((iHashCode * 31) + iHashCode2) * 31) + (str2 != null ? str2.hashCode() : 0);
    }
}
