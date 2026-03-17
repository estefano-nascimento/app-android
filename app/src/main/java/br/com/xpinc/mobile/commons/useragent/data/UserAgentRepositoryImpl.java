package br.com.xpinc.mobile.commons.useragent.data;

import android.content.Context;
import android.os.Build;
import com.dynatrace.android.agent.Global;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000e"}, d2 = {"Lbr/com/xpinc/mobile/commons/useragent/data/UserAgentRepositoryImpl;", "Lbr/com/xpinc/mobile/commons/useragent/data/UserAgentRepository;", "", "p0", "p1", "Landroid/content/Context;", "p2", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V", "FlutterError", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "ColorUtilsCompanion", "Landroid/content/Context;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UserAgentRepositoryImpl implements UserAgentRepository {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessageCompanion = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Context IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    @Inject
    public UserAgentRepositoryImpl(String str, String str2, Context context) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = str;
        this.FlutterError = str2;
        this.IsEnabledMessageCompanion = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032 A[Catch: Exception -> 0x0074, TRY_ENTER, TryCatch #0 {Exception -> 0x0074, blocks: (B:4:0x000e, B:12:0x0032, B:13:0x003e, B:16:0x005c, B:14:0x0043, B:15:0x0050, B:7:0x001b), top: B:20:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043 A[Catch: Exception -> 0x0074, TryCatch #0 {Exception -> 0x0074, blocks: (B:4:0x000e, B:12:0x0032, B:13:0x003e, B:16:0x005c, B:14:0x0043, B:15:0x0050, B:7:0x001b), top: B:20:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.String FlutterError() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.useragent.data.UserAgentRepositoryImpl.WakelockPlusApi
            int r1 = r1 + 39
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.useragent.data.UserAgentRepositoryImpl.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1b
            android.content.Context r1 = r5.IsEnabledMessageCompanion     // Catch: java.lang.Exception -> L74
            android.content.pm.PackageManager r1 = r1.getPackageManager()     // Catch: java.lang.Exception -> L74
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L74
            r3 = 71
            if (r2 < r3) goto L50
            goto L27
        L1b:
            android.content.Context r1 = r5.IsEnabledMessageCompanion     // Catch: java.lang.Exception -> L74
            android.content.pm.PackageManager r1 = r1.getPackageManager()     // Catch: java.lang.Exception -> L74
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L74
            r3 = 33
            if (r2 < r3) goto L50
        L27:
            int r2 = br.com.xpinc.mobile.commons.useragent.data.UserAgentRepositoryImpl.ToggleMessageCompanion
            int r2 = r2 + 45
            int r3 = r2 % 128
            br.com.xpinc.mobile.commons.useragent.data.UserAgentRepositoryImpl.WakelockPlusApi = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L43
            android.content.Context r2 = r5.IsEnabledMessageCompanion     // Catch: java.lang.Exception -> L74
            java.lang.String r2 = r2.getPackageName()     // Catch: java.lang.Exception -> L74
            r3 = 1
            android.content.pm.PackageManager$ApplicationInfoFlags r3 = com.facetec.sdk.af$$ExternalSyntheticApiModelOutline0.m(r3)     // Catch: java.lang.Exception -> L74
        L3e:
            android.content.pm.ApplicationInfo r2 = com.facetec.sdk.af$$ExternalSyntheticApiModelOutline0.m(r1, r2, r3)     // Catch: java.lang.Exception -> L74
            goto L5c
        L43:
            android.content.Context r2 = r5.IsEnabledMessageCompanion     // Catch: java.lang.Exception -> L74
            java.lang.String r2 = r2.getPackageName()     // Catch: java.lang.Exception -> L74
            r3 = 0
            android.content.pm.PackageManager$ApplicationInfoFlags r3 = com.facetec.sdk.af$$ExternalSyntheticApiModelOutline0.m(r3)     // Catch: java.lang.Exception -> L74
            goto L3e
        L50:
            android.content.Context r2 = r5.IsEnabledMessageCompanion     // Catch: java.lang.Exception -> L74
            java.lang.String r2 = r2.getPackageName()     // Catch: java.lang.Exception -> L74
            r3 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r2 = r1.getApplicationInfo(r2, r3)     // Catch: java.lang.Exception -> L74
        L5c:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: java.lang.Exception -> L74
            java.lang.CharSequence r1 = r1.getApplicationLabel(r2)     // Catch: java.lang.Exception -> L74
            java.lang.String r2 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)     // Catch: java.lang.Exception -> L74
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L74
            int r2 = br.com.xpinc.mobile.commons.useragent.data.UserAgentRepositoryImpl.WakelockPlusApi
            int r2 = r2 + 61
            int r3 = r2 % 128
            br.com.xpinc.mobile.commons.useragent.data.UserAgentRepositoryImpl.ToggleMessageCompanion = r3
            int r2 = r2 % r0
            goto L75
        L74:
            r1 = 0
        L75:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.useragent.data.UserAgentRepositoryImpl.FlutterError():java.lang.String");
    }

    @Override // br.com.xpinc.mobile.commons.useragent.data.UserAgentRepository
    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 23;
        WakelockPlusApi = i2 % 128;
        String str = "MinhaCarteiraXp";
        if (i2 % 2 == 0) {
            FlutterError();
            throw null;
        }
        String strFlutterError = FlutterError();
        if (strFlutterError == null) {
            int i3 = WakelockPlusApi + 1;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 3 / 4;
            }
            strFlutterError = "";
        }
        if (StringsKt.contains((CharSequence) strFlutterError, (CharSequence) "rico", true)) {
            str = "Rico";
        }
        String str2 = this.FlutterError;
        String packageName = this.IsEnabledMessageCompanion.getPackageName();
        String str3 = this.ColorUtilsCompanion;
        String str4 = Build.VERSION.RELEASE;
        int i5 = Build.VERSION.SDK_INT;
        String str5 = Build.MODEL;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("/");
        sb.append(str2);
        sb.append(" (");
        sb.append(packageName);
        sb.append(Global.SEMICOLON);
        sb.append(str3);
        sb.append(";Android ");
        sb.append(str4);
        sb.append(" API: ");
        sb.append(i5);
        sb.append(";Model: ");
        sb.append(str5);
        sb.append(")");
        return sb.toString();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/useragent/data/UserAgentRepositoryImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtils + 73;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
