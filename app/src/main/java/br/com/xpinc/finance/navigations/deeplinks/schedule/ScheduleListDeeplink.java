package br.com.xpinc.finance.navigations.deeplinks.schedule;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0011\u0010\u000f\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/schedule/ScheduleListDeeplink;", "", "", "p0", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "IsEnabledMessage", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ScheduleListDeeplink {
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String FlutterError;

    public ScheduleListDeeplink(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.IsEnabledMessageCompanion = str;
        this.IsEnabledMessage = str2;
        this.FlutterError = "isInternalDeeplink=true";
        StringBuilder sb = new StringBuilder("type=");
        sb.append(str2);
        this.ColorUtilsCompanion = sb.toString();
    }

    public final String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        String str = this.IsEnabledMessageCompanion;
        String str2 = this.FlutterError;
        String str3 = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("://finance/schedules?");
        sb.append(str2);
        sb.append("&");
        sb.append(str3);
        String string = sb.toString();
        int i2 = IsEnabledMessage + 69;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 7 / 0;
        }
        return string;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessageCompanion;
        String str2 = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("ScheduleListDeeplink(IsEnabledMessageCompanion=");
        sb.append(str);
        sb.append(", IsEnabledMessage=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 1;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.IsEnabledMessageCompanion.hashCode();
        return i3 == 0 ? (iHashCode + 56) - this.IsEnabledMessage.hashCode() : (iHashCode * 31) + this.IsEnabledMessage.hashCode();
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = IsEnabledMessage + 59;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(p0 instanceof ScheduleListDeeplink)) {
            int i4 = WakelockPlusApi + 41;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        ScheduleListDeeplink scheduleListDeeplink = (ScheduleListDeeplink) p0;
        if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, scheduleListDeeplink.IsEnabledMessageCompanion)) {
            return Intrinsics.areEqual(this.IsEnabledMessage, scheduleListDeeplink.IsEnabledMessage);
        }
        int i6 = WakelockPlusApi + 27;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }
}
