package br.com.xpinc.financecomponenents.patterns;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.RouteFlutter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u001b\u0010\u0014R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0015\u0010\u001dR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001f\u001a\u0004\b\u0019\u0010 "}, d2 = {"Lbr/com/xpinc/financecomponenents/patterns/ServiceNavigationAction;", "Lbr/com/xpinc/financecomponenents/patterns/IHomeAction;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "p0", "", "p1", "Lbr/com/xpinc/financecomponenents/patterns/ServiceActionAnalytics;", "p2", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/RouteFlutter;", "p3", "<init>", "(Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;Ljava/lang/String;Lbr/com/xpinc/financecomponenents/patterns/ServiceActionAnalytics;Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/RouteFlutter;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "ColorUtilsCompanion", "()Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "FlutterError", "Ljava/lang/String;", "ColorUtils", "Lbr/com/xpinc/financecomponenents/patterns/ServiceActionAnalytics;", "()Lbr/com/xpinc/financecomponenents/patterns/ServiceActionAnalytics;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/RouteFlutter;", "()Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/RouteFlutter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ServiceNavigationAction implements IHomeAction {
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ServiceActionAnalytics IsEnabledMessageCompanion;
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final RouteFlutter IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final NavDirection FlutterError;

    private ServiceNavigationAction(NavDirection navDirection, String str, ServiceActionAnalytics serviceActionAnalytics, RouteFlutter routeFlutter) {
        this.FlutterError = navDirection;
        this.ColorUtilsCompanion = str;
        this.IsEnabledMessageCompanion = serviceActionAnalytics;
        this.IsEnabledMessage = routeFlutter;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ServiceNavigationAction(NavDirection navDirection, String str, ServiceActionAnalytics serviceActionAnalytics, RouteFlutter routeFlutter, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = 2 % 2;
            navDirection = null;
        }
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessageCompanion + 27;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 5 / 3;
            } else {
                int i5 = 2 % 2;
            }
            str = null;
        }
        if ((i & 4) != 0) {
            int i6 = IsEnabledMessageCompanion + 45;
            WakelockPlusApi = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 2 % 2;
            }
            serviceActionAnalytics = null;
        }
        if ((i & 8) != 0) {
            int i8 = IsEnabledMessageCompanion + 49;
            WakelockPlusApi = i8 % 128;
            int i9 = i8 % 2;
            routeFlutter = null;
        }
        this(navDirection, str, serviceActionAnalytics, routeFlutter);
    }

    public final String toString() {
        int i = 2 % 2;
        NavDirection navDirection = this.FlutterError;
        String str = this.ColorUtilsCompanion;
        ServiceActionAnalytics serviceActionAnalytics = this.IsEnabledMessageCompanion;
        RouteFlutter routeFlutter = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("ServiceNavigationAction(FlutterError=");
        sb.append(navDirection);
        sb.append(", ColorUtilsCompanion=");
        sb.append(str);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(serviceActionAnalytics);
        sb.append(", IsEnabledMessage=");
        sb.append(routeFlutter);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 115;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 55 / 0;
        }
        return string;
    }

    public final int hashCode() {
        NavDirection navDirection;
        int iHashCode;
        int i;
        int iHashCode2;
        int iHashCode3;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi;
        int i4 = i3 + 109;
        IsEnabledMessageCompanion = i4 % 128;
        int iHashCode4 = 1;
        if (i4 % 2 != 0) {
            navDirection = this.FlutterError;
            if (navDirection == null) {
                i = 1;
                int i5 = i3 + 27;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                iHashCode = i;
                iHashCode2 = 0;
            } else {
                iHashCode = 1;
                iHashCode2 = navDirection.hashCode();
            }
        } else {
            navDirection = this.FlutterError;
            if (navDirection == null) {
                i = 0;
                int i52 = i3 + 27;
                IsEnabledMessageCompanion = i52 % 128;
                int i62 = i52 % 2;
                iHashCode = i;
                iHashCode2 = 0;
            } else {
                iHashCode = 0;
                iHashCode2 = navDirection.hashCode();
            }
        }
        String str = this.ColorUtilsCompanion;
        if (str == null) {
            int i7 = WakelockPlusApi + 33;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = str.hashCode();
        }
        ServiceActionAnalytics serviceActionAnalytics = this.IsEnabledMessageCompanion;
        if (serviceActionAnalytics == null) {
            int i9 = IsEnabledMessageCompanion + 73;
            WakelockPlusApi = i9 % 128;
            if (i9 % 2 != 0) {
                iHashCode4 = 0;
            }
        } else {
            iHashCode4 = serviceActionAnalytics.hashCode();
        }
        RouteFlutter routeFlutter = this.IsEnabledMessage;
        if (routeFlutter != null) {
            iHashCode = routeFlutter.hashCode();
        }
        return (((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode;
    }

    public final RouteFlutter FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 33;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        RouteFlutter routeFlutter = this.IsEnabledMessage;
        int i5 = i3 + 81;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return routeFlutter;
        }
        throw null;
    }

    public final NavDirection ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 33;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        NavDirection navDirection = this.FlutterError;
        int i5 = i2 + 11;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return navDirection;
    }

    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.ColorUtilsCompanion;
        if (i3 != 0) {
            int i4 = 17 / 0;
        }
        return str;
    }

    public final ServiceActionAnalytics IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        ServiceActionAnalytics serviceActionAnalytics = this.IsEnabledMessageCompanion;
        int i5 = i3 + 111;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return serviceActionAnalytics;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = IsEnabledMessageCompanion + 107;
            WakelockPlusApi = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(p0 instanceof ServiceNavigationAction)) {
            return false;
        }
        ServiceNavigationAction serviceNavigationAction = (ServiceNavigationAction) p0;
        if (!Intrinsics.areEqual(this.FlutterError, serviceNavigationAction.FlutterError)) {
            int i3 = WakelockPlusApi + 15;
            IsEnabledMessageCompanion = i3 % 128;
            return i3 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.ColorUtilsCompanion, serviceNavigationAction.ColorUtilsCompanion)) {
            int i4 = WakelockPlusApi + 27;
            IsEnabledMessageCompanion = i4 % 128;
            return i4 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, serviceNavigationAction.IsEnabledMessageCompanion)) {
            return false;
        }
        if (Intrinsics.areEqual(this.IsEnabledMessage, serviceNavigationAction.IsEnabledMessage)) {
            return true;
        }
        int i5 = WakelockPlusApi + 77;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public ServiceNavigationAction() {
        this(null, null, null, null, 15, null);
    }
}
