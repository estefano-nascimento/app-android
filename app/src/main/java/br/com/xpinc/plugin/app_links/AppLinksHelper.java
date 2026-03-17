package br.com.xpinc.plugin.app_links;

import android.content.Intent;
import android.os.Parcel;
import com.google.firebase.dynamiclinks.internal.FirebaseDynamicLinksImpl;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\"\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\t\u0010\f"}, d2 = {"Lbr/com/xpinc/plugin/app_links/AppLinksHelper;", "", "<init>", "()V", "Landroid/content/Intent;", "p0", "", "ColorUtils", "(Landroid/content/Intent;)Ljava/lang/String;", "IsEnabledMessageCompanion", "FlutterError", "", "Ljava/util/Set;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AppLinksHelper {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    public static final AppLinksHelper INSTANCE = new AppLinksHelper();
    private static final Set<String> IsEnabledMessageCompanion = SetsKt.setOf((Object[]) new String[]{"android.intent.action.SEND", "android.intent.action.SEND_MULTIPLE", "android.intent.action.SENDTO"});

    private AppLinksHelper() {
    }

    static {
        int i = FlutterError + 81;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static String ColorUtils(Intent p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            String strFlutterError = FlutterError(p0);
            if (strFlutterError == null) {
                return IsEnabledMessageCompanion(p0);
            }
            int i3 = WakelockPlusApiCompanion + 117;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return strFlutterError;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        FlutterError(p0);
        throw null;
    }

    private static String FlutterError(Intent p0) {
        String strColorUtils;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            byte[] byteArrayExtra = p0.getByteArrayExtra(FirebaseDynamicLinksImpl.EXTRA_DYNAMIC_LINK_DATA);
            if (byteArrayExtra == null || byteArrayExtra.length == 0) {
                return null;
            }
            Parcel parcelObtain = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(parcelObtain, "");
            try {
                try {
                    parcelObtain.unmarshall(byteArrayExtra, 0, byteArrayExtra.length);
                    parcelObtain.setDataPosition(0);
                    int i3 = parcelObtain.readInt();
                    SafeParcelReader safeParcelReader = SafeParcelReader.INSTANCE;
                    strColorUtils = SafeParcelReader.ColorUtils(parcelObtain, i3);
                } catch (Exception e) {
                    Exception exc = e;
                    strColorUtils = null;
                }
                parcelObtain.recycle();
                int i4 = ColorUtilsCompanion + 99;
                WakelockPlusApiCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return strColorUtils;
                }
                obj.hashCode();
                throw null;
            } catch (Throwable th) {
                parcelObtain.recycle();
                throw th;
            }
        }
        p0.getByteArrayExtra(FirebaseDynamicLinksImpl.EXTRA_DYNAMIC_LINK_DATA);
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0060, code lost:
    
        if (kotlin.text.StringsKt.isBlank(r1) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
    
        if (kotlin.text.StringsKt.isBlank(r1) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0069, code lost:
    
        r1 = br.com.xpinc.plugin.app_links.AppLinksHelper.ColorUtilsCompanion + 79;
        br.com.xpinc.plugin.app_links.AppLinksHelper.WakelockPlusApiCompanion = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0072, code lost:
    
        if ((r1 % 2) == 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0074, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0075, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String IsEnabledMessageCompanion(android.content.Intent r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            r5.getAction()
            r5.getData()
            r5.getDataString()
            r5.getScheme()
            android.net.Uri r1 = r5.getData()
            if (r1 == 0) goto L18
            r1.getHost()
        L18:
            android.net.Uri r1 = r5.getData()
            if (r1 == 0) goto L21
            r1.getPath()
        L21:
            java.lang.String r1 = r5.getAction()
            java.util.Set<java.lang.String> r2 = br.com.xpinc.plugin.app_links.AppLinksHelper.IsEnabledMessageCompanion
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            boolean r1 = kotlin.collections.CollectionsKt.contains(r2, r1)
            r2 = 0
            if (r1 == 0) goto L31
            return r2
        L31:
            java.lang.String r5 = r5.getDataString()
            r1 = r5
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            if (r1 == 0) goto L4b
            kotlin.text.StringsKt.isBlank(r1)
            int r3 = br.com.xpinc.plugin.app_links.AppLinksHelper.WakelockPlusApiCompanion
            int r3 = r3 + 69
            int r4 = r3 % 128
            br.com.xpinc.plugin.app_links.AppLinksHelper.ColorUtilsCompanion = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L4b
            r3 = 3
            int r3 = r3 / 4
        L4b:
            if (r1 == 0) goto L76
            int r3 = br.com.xpinc.plugin.app_links.AppLinksHelper.WakelockPlusApiCompanion
            int r3 = r3 + 123
            int r4 = r3 % 128
            br.com.xpinc.plugin.app_links.AppLinksHelper.ColorUtilsCompanion = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L63
            boolean r1 = kotlin.text.StringsKt.isBlank(r1)
            r3 = 62
            int r3 = r3 / 0
            if (r1 != 0) goto L76
            goto L69
        L63:
            boolean r1 = kotlin.text.StringsKt.isBlank(r1)
            if (r1 != 0) goto L76
        L69:
            int r1 = br.com.xpinc.plugin.app_links.AppLinksHelper.ColorUtilsCompanion
            int r1 = r1 + 79
            int r3 = r1 % 128
            br.com.xpinc.plugin.app_links.AppLinksHelper.WakelockPlusApiCompanion = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L75
            return r5
        L75:
            throw r2
        L76:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.app_links.AppLinksHelper.IsEnabledMessageCompanion(android.content.Intent):java.lang.String");
    }
}
