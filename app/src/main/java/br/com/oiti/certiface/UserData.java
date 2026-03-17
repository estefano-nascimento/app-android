package br.com.oiti.certiface;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u000f\u001a\u00020\n8\u0007¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0011\u0010\u0010\u001a\u00020\n8\u0007¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\n8\u0007¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0011\u0010\r\u001a\u00020\n8\u0007¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\n8\u0007¢\u0006\u0006\n\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0014\u001a\u00020\n8\u0007¢\u0006\u0006\n\u0004\b\u0013\u0010\u000e"}, d2 = {"Lbr/com/oiti/certiface/UserData;", "Ljava/io/Serializable;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "IsEnabledMessage", "ColorUtilsCompanion", "ColorUtils", "IsEnabledMessageCompanion", "ToggleMessageCompanion", "WakelockPlusApi"}, k = 1, mv = {1, 4, 2})
public final /* data */ class UserData implements Serializable {
    public final String ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final String FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final String ColorUtilsCompanion;
    public final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    public final String WakelockPlusApi;

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserData(WakelockPlusApi=");
        sb.append(this.WakelockPlusApi);
        sb.append(", FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        String str = this.WakelockPlusApi;
        int iHashCode = str != null ? str.hashCode() : 0;
        String str2 = this.FlutterError;
        int iHashCode2 = str2 != null ? str2.hashCode() : 0;
        String str3 = this.ColorUtilsCompanion;
        int iHashCode3 = str3 != null ? str3.hashCode() : 0;
        String str4 = this.ColorUtils;
        int iHashCode4 = str4 != null ? str4.hashCode() : 0;
        String str5 = this.IsEnabledMessageCompanion;
        int iHashCode5 = str5 != null ? str5.hashCode() : 0;
        String str6 = this.IsEnabledMessage;
        return (((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + (str6 != null ? str6.hashCode() : 0);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof UserData)) {
            return false;
        }
        UserData userData = (UserData) p0;
        return Intrinsics.areEqual(this.WakelockPlusApi, userData.WakelockPlusApi) && Intrinsics.areEqual(this.FlutterError, userData.FlutterError) && Intrinsics.areEqual(this.ColorUtilsCompanion, userData.ColorUtilsCompanion) && Intrinsics.areEqual(this.ColorUtils, userData.ColorUtils) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, userData.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.IsEnabledMessage, userData.IsEnabledMessage);
    }
}
