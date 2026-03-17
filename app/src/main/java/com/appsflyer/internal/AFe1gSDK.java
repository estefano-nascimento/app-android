package com.appsflyer.internal;

import android.util.Base64;
import com.appsflyer.AFLogger;
import com.dynatrace.android.agent.Global;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0015\u0010\u000b\u001a\u00020\b8\u0003X\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0015\u0010\r\u001a\u00020\b8\u0003X\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0011\u0010\u000e\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00118CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u0011\u0010\t\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u000f"}, d2 = {"Lcom/appsflyer/internal/AFe1gSDK;", "", "Lcom/appsflyer/internal/AFd1pSDK;", "p0", "Lcom/appsflyer/internal/AFd1xSDK;", "p1", "<init>", "(Lcom/appsflyer/internal/AFd1pSDK;Lcom/appsflyer/internal/AFd1xSDK;)V", "", "d", "Lkotlin/Lazy;", "AFInAppEventParameterName", "values", "AFInAppEventType", "AFKeystoreWrapper", "()Ljava/lang/String;", "Lcom/appsflyer/internal/AFd1pSDK;", "", "()Z", "valueOf", "Lcom/appsflyer/internal/AFd1xSDK;", "AFLogger", "AFa1zSDK"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AFe1gSDK {
    private static AFe1hSDK AFLogger;

    /* JADX INFO: renamed from: AFInAppEventType, reason: from kotlin metadata */
    private final AFd1xSDK AFLogger;

    /* JADX INFO: renamed from: AFKeystoreWrapper, reason: from kotlin metadata */
    private final AFd1pSDK values;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy AFInAppEventParameterName;

    /* JADX INFO: renamed from: values, reason: from kotlin metadata */
    public final Lazy AFInAppEventType;

    /* JADX INFO: renamed from: AFa1zSDK, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static String valueOf = "https://%scdn-%ssettings.%s/android/v1/%s/settings";
    public static String AFInAppEventParameterName = "https://%scdn-%stestsettings.%s/android/v1/%s/settings";
    private static final List<String> unregisterClient = CollectionsKt.listOf((Object[]) new String[]{"googleplay", "playstore", "googleplaystore"});

    public AFe1gSDK(AFd1pSDK aFd1pSDK, AFd1xSDK aFd1xSDK) {
        Intrinsics.checkNotNullParameter(aFd1pSDK, "");
        Intrinsics.checkNotNullParameter(aFd1xSDK, "");
        this.values = aFd1pSDK;
        this.AFLogger = aFd1xSDK;
        this.AFInAppEventParameterName = LazyKt.lazy(new Function0<String>() { // from class: com.appsflyer.internal.AFe1gSDK.1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: valueOf */
            public final String invoke() {
                String strAFInAppEventType = AFb1tSDK.AFInAppEventType(AFe1gSDK.this.AFLogger, AFe1gSDK.this.values.AFInAppEventParameterName());
                String str = strAFInAppEventType;
                if (str != null && !StringsKt.isBlank(str)) {
                    String string = StringsKt.trim((CharSequence) str).toString();
                    Companion companion = AFe1gSDK.INSTANCE;
                    List<String> listValueOf = Companion.valueOf();
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "");
                    String lowerCase = string.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "");
                    if (!listValueOf.contains(lowerCase)) {
                        strAFInAppEventType = Global.HYPHEN.concat(String.valueOf(string));
                    } else {
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        String str2 = String.format("AF detected using redundant Google-Play channel for attribution - %s. Using without channel postfix.", Arrays.copyOf(new Object[]{string}, 1));
                        Intrinsics.checkNotNullExpressionValue(str2, "");
                        AFLogger.afWarnLog(str2);
                        strAFInAppEventType = "";
                    }
                }
                return StringsKt.trim((CharSequence) (strAFInAppEventType != null ? strAFInAppEventType : "")).toString();
            }

            AnonymousClass1() {
                super(0);
            }
        });
        this.AFInAppEventType = LazyKt.lazy(new Function0<String>() { // from class: com.appsflyer.internal.AFe1gSDK.5
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: AFInAppEventType */
            public final String invoke() {
                String packageName = AFe1gSDK.this.values.AFInAppEventParameterName.AFKeystoreWrapper.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName, "");
                return AFe1gSDK.AFKeystoreWrapper(packageName, AFe1gSDK.values(AFe1gSDK.this));
            }

            AnonymousClass5() {
                super(0);
            }
        });
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFe1gSDK$AFa1zSDK, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00058\u0007X\u0087\u0006¢\u0006\u0006\n\u0004\b\b\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00058\u0007X\u0087\u0006¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001e\u0010\b\u001a\u0004\u0018\u00010\u000e8\u0007@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\u000f\u0010\u0010\"\u0004\b\f\u0010\u0011"}, d2 = {"Lcom/appsflyer/internal/AFe1gSDK$AFa1zSDK;", "", "<init>", "()V", "", "", "unregisterClient", "Ljava/util/List;", "valueOf", "()Ljava/util/List;", "AFInAppEventParameterName", "Ljava/lang/String;", "values", "AFInAppEventType", "Lcom/appsflyer/internal/AFe1hSDK;", "AFLogger", "Lcom/appsflyer/internal/AFe1hSDK;", "(Lcom/appsflyer/internal/AFe1hSDK;)V"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static List<String> valueOf() {
            return AFe1gSDK.unregisterClient;
        }

        public static void values(AFe1hSDK aFe1hSDK) {
            AFe1gSDK.AFLogger = aFe1hSDK;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFe1gSDK$1 */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "valueOf", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    static final class AnonymousClass1 extends Lambda implements Function0<String> {
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: valueOf */
        public final String invoke() {
            String strAFInAppEventType = AFb1tSDK.AFInAppEventType(AFe1gSDK.this.AFLogger, AFe1gSDK.this.values.AFInAppEventParameterName());
            String str = strAFInAppEventType;
            if (str != null && !StringsKt.isBlank(str)) {
                String string = StringsKt.trim((CharSequence) str).toString();
                Companion companion = AFe1gSDK.INSTANCE;
                List<String> listValueOf = Companion.valueOf();
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "");
                String lowerCase = string.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "");
                if (!listValueOf.contains(lowerCase)) {
                    strAFInAppEventType = Global.HYPHEN.concat(String.valueOf(string));
                } else {
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str2 = String.format("AF detected using redundant Google-Play channel for attribution - %s. Using without channel postfix.", Arrays.copyOf(new Object[]{string}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "");
                    AFLogger.afWarnLog(str2);
                    strAFInAppEventType = "";
                }
            }
            return StringsKt.trim((CharSequence) (strAFInAppEventType != null ? strAFInAppEventType : "")).toString();
        }

        AnonymousClass1() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFe1gSDK$5 */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "AFInAppEventType", "()Ljava/lang/String;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    static final class AnonymousClass5 extends Lambda implements Function0<String> {
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: AFInAppEventType */
        public final String invoke() {
            String packageName = AFe1gSDK.this.values.AFInAppEventParameterName.AFKeystoreWrapper.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "");
            return AFe1gSDK.AFKeystoreWrapper(packageName, AFe1gSDK.values(AFe1gSDK.this));
        }

        AnonymousClass5() {
            super(0);
        }
    }

    public final String AFInAppEventParameterName() {
        AFe1kSDK aFe1kSDK;
        if (AFInAppEventType()) {
            aFe1kSDK = AFe1kSDK.DEFAULT;
        } else {
            aFe1kSDK = AFe1kSDK.API;
        }
        int i = AFa1vSDK.AFInAppEventType[aFe1kSDK.ordinal()];
        if (i == 1) {
            return (String) this.AFInAppEventType.getValue();
        }
        if (i != 2) {
            if (i == 3) {
                return "";
            }
            throw new NoWhenBranchMatchedException();
        }
        AFe1hSDK aFe1hSDK = AFLogger;
        String str = aFe1hSDK != null ? aFe1hSDK.AFInAppEventType : null;
        return str == null ? "" : str;
    }

    public final String AFKeystoreWrapper() {
        AFe1kSDK aFe1kSDK;
        if (AFInAppEventType()) {
            aFe1kSDK = AFe1kSDK.DEFAULT;
        } else {
            aFe1kSDK = AFe1kSDK.API;
        }
        int i = AFa1vSDK.AFInAppEventType[aFe1kSDK.ordinal()];
        if (i == 1) {
            return "appsflyersdk.com";
        }
        if (i != 2) {
            if (i == 3) {
                return "";
            }
            throw new NoWhenBranchMatchedException();
        }
        AFe1hSDK aFe1hSDK = AFLogger;
        String str = aFe1hSDK != null ? aFe1hSDK.values : null;
        return str == null ? "" : str;
    }

    public static final /* synthetic */ String AFKeystoreWrapper(String str, String str2) throws NoSuchAlgorithmException {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(str2);
        String string = sb2.toString();
        Intrinsics.checkNotNullParameter(string, "");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "");
        String strEncodeToString = Base64.encodeToString(bArrDigest, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "");
        String lowerCase = strEncodeToString.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        String strSubstring = new Regex("[^\\w]+").replace(lowerCase, "").substring(0, 6);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "");
        sb.append(strSubstring);
        sb.append('-');
        return sb.toString();
    }

    public static final /* synthetic */ String values(AFe1gSDK aFe1gSDK) {
        return (String) aFe1gSDK.AFInAppEventParameterName.getValue();
    }

    public static final void values(AFe1hSDK aFe1hSDK) {
        Companion.values(aFe1hSDK);
    }

    public final /* synthetic */ class AFa1vSDK {
        public static final /* synthetic */ int[] AFInAppEventType;

        static {
            int[] iArr = new int[AFe1kSDK.values().length];
            iArr[AFe1kSDK.DEFAULT.ordinal()] = 1;
            iArr[AFe1kSDK.API.ordinal()] = 2;
            iArr[AFe1kSDK.RC.ordinal()] = 3;
            AFInAppEventType = iArr;
        }
    }

    public static boolean AFInAppEventType() {
        return AFLogger == null;
    }
}
