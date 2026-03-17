package androidx.media3.exoplayer.dash.manifest;

import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes6.dex */
public final class ProgramInformation {
    public final String ColorUtils;
    public final String ColorUtilsCompanion;
    public final String FlutterError;
    public final String IsEnabledMessage;
    public final String IsEnabledMessageCompanion;

    public ProgramInformation(String str, String str2, String str3, String str4, String str5) {
        this.IsEnabledMessage = str;
        this.FlutterError = str2;
        this.IsEnabledMessageCompanion = str3;
        this.ColorUtils = str4;
        this.ColorUtilsCompanion = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProgramInformation)) {
            return false;
        }
        ProgramInformation programInformation = (ProgramInformation) obj;
        return Util.IsEnabledMessageCompanion(this.IsEnabledMessage, programInformation.IsEnabledMessage) && Util.IsEnabledMessageCompanion(this.FlutterError, programInformation.FlutterError) && Util.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, programInformation.IsEnabledMessageCompanion) && Util.IsEnabledMessageCompanion(this.ColorUtils, programInformation.ColorUtils) && Util.IsEnabledMessageCompanion(this.ColorUtilsCompanion, programInformation.ColorUtilsCompanion);
    }

    public final int hashCode() {
        String str = this.IsEnabledMessage;
        int iHashCode = str != null ? str.hashCode() : 0;
        String str2 = this.FlutterError;
        int iHashCode2 = str2 != null ? str2.hashCode() : 0;
        String str3 = this.IsEnabledMessageCompanion;
        int iHashCode3 = str3 != null ? str3.hashCode() : 0;
        String str4 = this.ColorUtils;
        int iHashCode4 = str4 != null ? str4.hashCode() : 0;
        String str5 = this.ColorUtilsCompanion;
        return ((((((((iHashCode + 527) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + (str5 != null ? str5.hashCode() : 0);
    }
}
