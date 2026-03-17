package com.auth0.android.result;

import com.google.gson.annotations.SerializedName;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000bR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\f\u0010\u000bR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0014\u0010\u000bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0010\u0010\u000bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u000b"}, d2 = {"Lcom/auth0/android/result/OptionalCredentials;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessage", "Ljava/util/Date;", "FlutterError", "Ljava/util/Date;", "IsEnabledMessageCompanion", "()Ljava/util/Date;", "ColorUtilsCompanion", "WakelockPlusApi", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class OptionalCredentials {

    @SerializedName("access_token")
    private final String ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    @SerializedName("scope")
    private final String IsEnabledMessageCompanion;

    @SerializedName("expires_at")
    private final Date FlutterError;

    @SerializedName("id_token")
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    @SerializedName("refresh_token")
    private final String ColorUtilsCompanion;

    @SerializedName("token_type")
    private final String WakelockPlusApi;

    public final String toString() {
        StringBuilder sb = new StringBuilder("OptionalCredentials(IsEnabledMessage=");
        sb.append((Object) this.IsEnabledMessage);
        sb.append(", ColorUtils=");
        sb.append((Object) this.ColorUtils);
        sb.append(", WakelockPlusApi=");
        sb.append((Object) this.WakelockPlusApi);
        sb.append(", ColorUtilsCompanion=");
        sb.append((Object) this.ColorUtilsCompanion);
        sb.append(", FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append((Object) this.IsEnabledMessageCompanion);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        String str = this.IsEnabledMessage;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.ColorUtils;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.WakelockPlusApi;
        int iHashCode3 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.ColorUtilsCompanion;
        int iHashCode4 = str4 == null ? 0 : str4.hashCode();
        Date date = this.FlutterError;
        int iHashCode5 = date == null ? 0 : date.hashCode();
        String str5 = this.IsEnabledMessageCompanion;
        return (((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + (str5 != null ? str5.hashCode() : 0);
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final String getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final String getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final String getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final String getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final Date getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final String getColorUtils() {
        return this.ColorUtils;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof OptionalCredentials)) {
            return false;
        }
        OptionalCredentials optionalCredentials = (OptionalCredentials) p0;
        return Intrinsics.areEqual(this.IsEnabledMessage, optionalCredentials.IsEnabledMessage) && Intrinsics.areEqual(this.ColorUtils, optionalCredentials.ColorUtils) && Intrinsics.areEqual(this.WakelockPlusApi, optionalCredentials.WakelockPlusApi) && Intrinsics.areEqual(this.ColorUtilsCompanion, optionalCredentials.ColorUtilsCompanion) && Intrinsics.areEqual(this.FlutterError, optionalCredentials.FlutterError) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, optionalCredentials.IsEnabledMessageCompanion);
    }
}
