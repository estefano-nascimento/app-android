package br.com.xpinc.finance.navigations.deeplinks.global;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/global/NotificationDeeplink;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NotificationDeeplink {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("NotificationDeeplink(IsEnabledMessageCompanion=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.IsEnabledMessageCompanion.hashCode();
        if (i3 != 0) {
            int i4 = 42 / 0;
        }
        return iHashCode;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r6 instanceof br.com.xpinc.finance.navigations.deeplinks.global.NotificationDeeplink) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.IsEnabledMessageCompanion, ((br.com.xpinc.finance.navigations.deeplinks.global.NotificationDeeplink) r6).IsEnabledMessageCompanion) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        r6 = br.com.xpinc.finance.navigations.deeplinks.global.NotificationDeeplink.IsEnabledMessage + 25;
        br.com.xpinc.finance.navigations.deeplinks.global.NotificationDeeplink.ColorUtils = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r2 = r2 + 85;
        br.com.xpinc.finance.navigations.deeplinks.global.NotificationDeeplink.IsEnabledMessage = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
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
            int r1 = br.com.xpinc.finance.navigations.deeplinks.global.NotificationDeeplink.IsEnabledMessage
            int r1 = r1 + 23
            int r2 = r1 % 128
            br.com.xpinc.finance.navigations.deeplinks.global.NotificationDeeplink.ColorUtils = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L16
            r1 = 61
            int r1 = r1 / r4
            if (r5 != r6) goto L20
            goto L18
        L16:
            if (r5 != r6) goto L20
        L18:
            int r2 = r2 + 85
            int r6 = r2 % 128
            br.com.xpinc.finance.navigations.deeplinks.global.NotificationDeeplink.IsEnabledMessage = r6
            int r2 = r2 % r0
            return r3
        L20:
            boolean r1 = r6 instanceof br.com.xpinc.finance.navigations.deeplinks.global.NotificationDeeplink
            if (r1 != 0) goto L25
            return r4
        L25:
            br.com.xpinc.finance.navigations.deeplinks.global.NotificationDeeplink r6 = (br.com.xpinc.finance.navigations.deeplinks.global.NotificationDeeplink) r6
            java.lang.String r1 = r5.IsEnabledMessageCompanion
            java.lang.String r6 = r6.IsEnabledMessageCompanion
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L3b
            int r6 = br.com.xpinc.finance.navigations.deeplinks.global.NotificationDeeplink.IsEnabledMessage
            int r6 = r6 + 25
            int r1 = r6 % 128
            br.com.xpinc.finance.navigations.deeplinks.global.NotificationDeeplink.ColorUtils = r1
            int r6 = r6 % r0
            return r4
        L3b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.navigations.deeplinks.global.NotificationDeeplink.equals(java.lang.Object):boolean");
    }
}
