package com.appsflyer.internal;

import android.net.Uri;
import com.appsflyer.AFLogger;
import com.dynatrace.android.agent.Global;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\f\u001a\u00020\b*\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\f\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\b*\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0010\u001a\u00020\u0012*\u00020\u00122\b\u0010\u0003\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0013R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016"}, d2 = {"Lcom/appsflyer/internal/AFi1fSDK;", "", "Lcom/appsflyer/internal/AFd1pSDK;", "p0", "Lcom/appsflyer/internal/AFi1hSDK;", "p1", "<init>", "(Lcom/appsflyer/internal/AFd1pSDK;Lcom/appsflyer/internal/AFi1hSDK;)V", "", "values", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/appsflyer/internal/AFh1wSDK;", "valueOf", "(Lcom/appsflyer/internal/AFh1wSDK;)Ljava/lang/String;", "", "(Ljava/lang/String;Z)Ljava/lang/String;", "AFInAppEventType", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/net/Uri$Builder;", "(Landroid/net/Uri$Builder;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;", "Lcom/appsflyer/internal/AFd1pSDK;", "AFInAppEventParameterName", "Lcom/appsflyer/internal/AFi1hSDK;", "AFKeystoreWrapper", "AFa1tSDK"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AFi1fSDK {
    public static final String AFKeystoreWrapper;
    public static final String AFLogger;
    public static final String d;
    public static String e;
    public static final String registerClient;
    public static final String unregisterClient;
    private static final String v;
    public static final String valueOf;
    public static final String values;

    /* JADX INFO: renamed from: AFInAppEventParameterName, reason: from kotlin metadata */
    public final AFi1hSDK AFKeystoreWrapper;

    /* JADX INFO: renamed from: AFInAppEventType, reason: from kotlin metadata */
    public final AFd1pSDK valueOf;

    private AFi1fSDK(AFd1pSDK aFd1pSDK, AFi1hSDK aFi1hSDK) {
        Intrinsics.checkNotNullParameter(aFd1pSDK, "");
        Intrinsics.checkNotNullParameter(aFi1hSDK, "");
        this.valueOf = aFd1pSDK;
        this.AFKeystoreWrapper = aFi1hSDK;
    }

    public /* synthetic */ AFi1fSDK(AFd1pSDK aFd1pSDK, AFi1gSDK aFi1gSDK, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(aFd1pSDK, (i & 2) != 0 ? new AFi1gSDK() : aFi1gSDK);
    }

    static {
        StringBuilder sb = new StringBuilder();
        sb.append(AFb1tSDK.AFInAppEventType);
        sb.append("/androidevent?app_id=");
        String string = sb.toString();
        v = string;
        StringBuilder sb2 = new StringBuilder("https://%sattr.%s/api/v");
        sb2.append(string);
        values = sb2.toString();
        AFKeystoreWrapper = "https://%sadrevenue.%s/api/v2/generic/v6.12.6/android?app_id=";
        valueOf = "https://%sadrevenue.%s/api/v2/log/AdImpression/v6.12.6/android?app_id=";
        StringBuilder sb3 = new StringBuilder("https://%sconversions.%s/api/v");
        sb3.append(string);
        unregisterClient = sb3.toString();
        StringBuilder sb4 = new StringBuilder("https://%slaunches.%s/api/v");
        sb4.append(string);
        AFLogger = sb4.toString();
        StringBuilder sb5 = new StringBuilder("https://%sinapps.%s/api/v");
        sb5.append(string);
        d = sb5.toString();
        registerClient = "https://%smonitorsdk.%s/api/remote-debug/v2.0?app_id=";
        StringBuilder sb6 = new StringBuilder("https://%svalidate.%s/api/v");
        sb6.append(AFb1tSDK.AFInAppEventType);
        sb6.append("/androidevent?buildnumber=6.12.6&app_id=");
        e = sb6.toString();
    }

    private static Uri.Builder AFInAppEventType(Uri.Builder builder, String str, String str2) {
        if (str == null || str2 == null) {
            String str3 = str == null ? "devKey" : Constants.TIMESTAMP;
            AFLogger.afErrorLog(str3.concat(" is null at attempt to generate ddl event url"), new IllegalStateException(str3.concat(" is null")));
            return builder;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(str);
        builder.appendQueryParameter("af_sig", AFb1lSDK.AFInAppEventParameterName(sb.toString(), str));
        return builder;
    }

    public final String valueOf(AFh1wSDK p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (!(p0 instanceof AFh1tSDK)) {
            if (!(p0 instanceof AFh1uSDK)) {
                throw new UnsupportedOperationException();
            }
            String strAFKeystoreWrapper = this.AFKeystoreWrapper.AFKeystoreWrapper(e);
            StringBuilder sb = new StringBuilder();
            sb.append(strAFKeystoreWrapper);
            sb.append(this.valueOf.AFInAppEventParameterName.AFKeystoreWrapper.getPackageName());
            return sb.toString();
        }
        return this.AFKeystoreWrapper.AFKeystoreWrapper("https://%ssdk-services.%s/validate-android-signature");
    }

    public static String valueOf(String str, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(!z ? "&buildnumber=6.12.6" : "");
        return sb.toString();
    }

    public final String AFInAppEventType(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String strAFInAppEventParameterName = this.valueOf.AFInAppEventParameterName();
        String strConcat = strAFInAppEventParameterName != null ? "&channel=".concat(String.valueOf(strAFInAppEventParameterName)) : null;
        if (strConcat == null) {
            strConcat = "";
        }
        sb.append(strConcat);
        return sb.toString();
    }

    public final String values(String p0, String p1) {
        String packageName = this.valueOf.AFInAppEventParameterName.AFKeystoreWrapper.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "");
        String strAFInAppEventParameterName = this.valueOf.AFInAppEventParameterName();
        String str = strAFInAppEventParameterName;
        if (str != null && !StringsKt.isBlank(str)) {
            strAFInAppEventParameterName = Global.HYPHEN.concat(String.valueOf(StringsKt.trim((CharSequence) str).toString()));
        }
        if (strAFInAppEventParameterName == null) {
            strAFInAppEventParameterName = "";
        }
        String string = StringsKt.trim((CharSequence) strAFInAppEventParameterName).toString();
        Uri.Builder builderBuildUpon = Uri.parse(this.AFKeystoreWrapper.AFKeystoreWrapper("https://%sdlsdk.%s/v1.0/android/")).buildUpon();
        StringBuilder sb = new StringBuilder();
        sb.append(packageName);
        sb.append(string);
        Uri.Builder builderAppendPath = builderBuildUpon.appendPath(sb.toString());
        Intrinsics.checkNotNullExpressionValue(builderAppendPath, "");
        String string2 = AFInAppEventType(builderAppendPath, p0, p1).appendQueryParameter("sdk_version", AFb1tSDK.AFInAppEventType).build().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "");
        return string2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AFi1fSDK(AFd1pSDK aFd1pSDK) {
        this(aFd1pSDK, null, 2, null);
        Intrinsics.checkNotNullParameter(aFd1pSDK, "");
    }
}
