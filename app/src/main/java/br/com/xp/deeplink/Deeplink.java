package br.com.xp.deeplink;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\nJ'\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\nJ\u001d\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xp/deeplink/Deeplink;", "", "<init>", "()V", "", "p0", "p1", "", "p2", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;", "FlutterError", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Deeplink {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    public static final Deeplink INSTANCE = new Deeplink();
    private static int IsEnabledMessage;

    private Deeplink() {
    }

    public static /* synthetic */ String IsEnabledMessage$default(Deeplink deeplink, String str, String str2, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 37;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if ((i & 4) != 0) {
            int i6 = i4 + 113;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            z = false;
        }
        return deeplink.IsEnabledMessage(str, str2, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        r4 = IsEnabledMessageCompanion(r4, r5);
        r5 = br.com.xp.deeplink.Deeplink.FlutterError + 55;
        br.com.xp.deeplink.Deeplink.ColorUtils = r5 % 128;
        r5 = r5 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:?, code lost:
    
        return FlutterError(r4, r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001a, code lost:
    
        if (r6 != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0023, code lost:
    
        if (r6 != false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String IsEnabledMessage(java.lang.String r4, java.lang.String r5, boolean r6) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.deeplink.Deeplink.FlutterError
            int r1 = r1 + 41
            int r2 = r1 % 128
            br.com.xp.deeplink.Deeplink.ColorUtils = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1d
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            r1 = 43
            int r1 = r1 / 0
            if (r6 == 0) goto L2a
            goto L25
        L1d:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            if (r6 == 0) goto L2a
        L25:
            java.lang.String r4 = FlutterError(r4, r5, r6)
            goto L37
        L2a:
            java.lang.String r4 = IsEnabledMessageCompanion(r4, r5)
            int r5 = br.com.xp.deeplink.Deeplink.FlutterError
            int r5 = r5 + 55
            int r6 = r5 % 128
            br.com.xp.deeplink.Deeplink.ColorUtils = r6
            int r5 = r5 % r0
        L37:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.deeplink.Deeplink.IsEnabledMessage(java.lang.String, java.lang.String, boolean):java.lang.String");
    }

    private static String FlutterError(String p0, String p1, boolean p2) {
        int i = 2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(p0, p1, p2);
        StringBuilder sb = new StringBuilder("appxpinvestimentos://product-asset-detail?");
        sb.append(strIsEnabledMessageCompanion);
        String string = sb.toString();
        int i2 = FlutterError + 97;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 26 / 0;
        }
        return string;
    }

    private static String IsEnabledMessageCompanion(String p0, String p1, boolean p2) {
        int i = 2 % 2;
        StringBuilder sb = new StringBuilder("productId=");
        sb.append(p0);
        sb.append("&assetId=");
        sb.append(p1);
        sb.append("&isDetailProductShelf=");
        sb.append(p2);
        String string = sb.toString();
        int i2 = FlutterError + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    private static String IsEnabledMessageCompanion(String p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        StringBuilder sb = new StringBuilder("appxpinvestimentos://product-detail?productId=");
        sb.append(p0);
        sb.append("&assetId=");
        sb.append(p1);
        String string = sb.toString();
        int i2 = ColorUtils + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    static {
        int i = IsEnabledMessage + 121;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
