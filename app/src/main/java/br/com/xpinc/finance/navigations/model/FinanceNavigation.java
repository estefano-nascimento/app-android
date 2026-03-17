package br.com.xpinc.finance.navigations.model;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ4\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/FinanceNavigation;", "", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "navDirection", "", "deeplink", "routeFlutter", "<init>", "(Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/finance/navigations/model/NavigationType;", "getNavigationType", "()Lbr/com/xpinc/finance/navigations/model/NavigationType;", "component1", "()Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "component2", "()Ljava/lang/String;", "component3", "copy", "(Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/navigations/model/FinanceNavigation;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "getNavDirection", "Ljava/lang/String;", "getDeeplink", "getRouteFlutter"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FinanceNavigation {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String deeplink;
    private final NavDirection navDirection;
    private final String routeFlutter;

    public FinanceNavigation(NavDirection navDirection, String str, String str2) {
        this.navDirection = navDirection;
        this.deeplink = str;
        this.routeFlutter = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FinanceNavigation(NavDirection navDirection, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        navDirection = (i & 1) != 0 ? null : navDirection;
        str = (i & 2) != 0 ? null : str;
        if ((i & 4) != 0) {
            int i2 = ColorUtilsCompanion + 51;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 111;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str2 = null;
        }
        this(navDirection, str, str2);
    }

    public final NavigationType getNavigationType() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 13;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        NavDirection navDirection = this.navDirection;
        if (navDirection != null) {
            int i5 = i2 + 115;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return NavigationType.BY_NAV_DIRECTION;
            }
            int i6 = 93 / 0;
            return NavigationType.BY_NAV_DIRECTION;
        }
        String str = this.deeplink;
        if (str != null) {
            return NavigationType.BY_DEEPLINK;
        }
        if (this.routeFlutter != null) {
            return NavigationType.BY_ROUTE_FLUTTER;
        }
        StringBuilder sb = new StringBuilder("You shall not pass! This kind of configuration is illegal! ");
        sb.append(navDirection);
        sb.append(" ");
        sb.append(str);
        throw new IllegalArgumentException(sb.toString());
    }

    public final String toString() {
        int i = 2 % 2;
        NavDirection navDirection = this.navDirection;
        String str = this.deeplink;
        String str2 = this.routeFlutter;
        StringBuilder sb = new StringBuilder("FinanceNavigation(navDirection=");
        sb.append(navDirection);
        sb.append(", deeplink=");
        sb.append(str);
        sb.append(", routeFlutter=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        NavDirection navDirection = this.navDirection;
        int iHashCode3 = 0;
        if (navDirection == null) {
            int i2 = FlutterError + 15;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = navDirection.hashCode();
        }
        String str = this.deeplink;
        if (str == null) {
            int i4 = FlutterError + 109;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str.hashCode();
        }
        String str2 = this.routeFlutter;
        if (str2 != null) {
            int i6 = ColorUtilsCompanion + 125;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            iHashCode3 = str2.hashCode();
        }
        return (((iHashCode * 31) + iHashCode2) * 31) + iHashCode3;
    }

    public final String getRouteFlutter() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.routeFlutter;
        if (i3 != 0) {
            int i4 = 95 / 0;
        }
        return str;
    }

    public final NavDirection getNavDirection() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.navDirection;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDeeplink() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.deeplink;
        int i5 = i3 + 33;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001a, code lost:
    
        if ((r6 instanceof br.com.xpinc.finance.navigations.model.FinanceNavigation) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        r2 = r2 + 93;
        br.com.xpinc.finance.navigations.model.FinanceNavigation.FlutterError = r2 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0023, code lost:
    
        if ((r2 % 2) != 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0028, code lost:
    
        r6 = (br.com.xpinc.finance.navigations.model.FinanceNavigation) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0032, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.navDirection, r6.navDirection) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.deeplink, r6.deeplink) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.routeFlutter, r6.routeFlutter) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004a, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.navigations.model.FinanceNavigation.FlutterError
            int r1 = r1 + 121
            int r2 = r1 % 128
            br.com.xpinc.finance.navigations.model.FinanceNavigation.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L15
            r1 = 6
            int r1 = r1 / r4
            if (r5 != r6) goto L18
            goto L17
        L15:
            if (r5 != r6) goto L18
        L17:
            return r3
        L18:
            boolean r1 = r6 instanceof br.com.xpinc.finance.navigations.model.FinanceNavigation
            if (r1 != 0) goto L28
            int r2 = r2 + 93
            int r6 = r2 % 128
            br.com.xpinc.finance.navigations.model.FinanceNavigation.FlutterError = r6
            int r2 = r2 % r0
            if (r2 != 0) goto L26
            return r4
        L26:
            r6 = 0
            throw r6
        L28:
            br.com.xpinc.finance.navigations.model.FinanceNavigation r6 = (br.com.xpinc.finance.navigations.model.FinanceNavigation) r6
            br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection r0 = r5.navDirection
            br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection r1 = r6.navDirection
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L35
            return r4
        L35:
            java.lang.String r0 = r5.deeplink
            java.lang.String r1 = r6.deeplink
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L40
            return r4
        L40:
            java.lang.String r0 = r5.routeFlutter
            java.lang.String r6 = r6.routeFlutter
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 == 0) goto L4b
            return r3
        L4b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.navigations.model.FinanceNavigation.equals(java.lang.Object):boolean");
    }

    public final FinanceNavigation copy(NavDirection navDirection, String deeplink, String routeFlutter) {
        int i = 2 % 2;
        FinanceNavigation financeNavigation = new FinanceNavigation(navDirection, deeplink, routeFlutter);
        int i2 = FlutterError + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return financeNavigation;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.routeFlutter;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.deeplink;
        int i5 = i3 + 37;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final NavDirection component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.navDirection;
        }
        throw null;
    }

    public static /* synthetic */ FinanceNavigation copy$default(FinanceNavigation financeNavigation, NavDirection navDirection, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 85;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                navDirection = financeNavigation.navDirection;
                int i4 = 11 / 0;
            } else {
                navDirection = financeNavigation.navDirection;
            }
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError + 53;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                str = financeNavigation.deeplink;
                int i6 = 50 / 0;
            } else {
                str = financeNavigation.deeplink;
            }
        }
        if ((i & 4) != 0) {
            int i7 = FlutterError + 45;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                str2 = financeNavigation.routeFlutter;
                int i8 = 86 / 0;
            } else {
                str2 = financeNavigation.routeFlutter;
            }
        }
        return financeNavigation.copy(navDirection, str, str2);
    }

    public FinanceNavigation() {
        this(null, null, null, 7, null);
    }
}
