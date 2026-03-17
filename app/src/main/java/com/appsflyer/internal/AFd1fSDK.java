package com.appsflyer.internal;

import android.os.Build;
import android.text.TextUtils;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFd1hSDK;
import com.google.common.net.HttpHeaders;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class AFd1fSDK implements AFd1hSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int[] afInfoLog = {-1254990934, -2139714730, 1134248112, 1828953655, 1197013469, 603219996, -2093188521, -1856271027, -412079969, -512124133, 129440203, -424271832, 921990966, 1748148755, -1530135464, 749113556, 803841057, 985358990};
    private static int i = 1;
    private static int v;
    private final Lazy AFInAppEventParameterName;
    private final Lazy AFInAppEventType;
    private final Lazy AFKeystoreWrapper;
    private final String AFLogger;
    private final Lazy d;
    private final Lazy e;
    private final Lazy registerClient;
    private AFd1hSDK.AFa1ySDK unregisterClient;
    private AFd1mSDK valueOf;
    private final Lazy values;

    public AFd1fSDK(AFd1mSDK aFd1mSDK) {
        Intrinsics.checkNotNullParameter(aFd1mSDK, "");
        this.valueOf = aFd1mSDK;
        this.values = LazyKt.lazy(new Function0<AFf1eSDK>() { // from class: com.appsflyer.internal.AFd1fSDK.1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: AFKeystoreWrapper, reason: merged with bridge method [inline-methods] */
            public final AFf1eSDK invoke() {
                AFf1eSDK aFf1eSDKRegisterClient = AFd1fSDK.AFKeystoreWrapper(AFd1fSDK.this).registerClient();
                Intrinsics.checkNotNullExpressionValue(aFf1eSDKRegisterClient, "");
                return aFf1eSDKRegisterClient;
            }

            {
                super(0);
            }
        });
        this.AFInAppEventType = LazyKt.lazy(new Function0<AFd1pSDK>() { // from class: com.appsflyer.internal.AFd1fSDK.4
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: AFInAppEventType, reason: merged with bridge method [inline-methods] */
            public final AFd1pSDK invoke() {
                AFd1pSDK aFd1pSDKValues = AFd1fSDK.AFKeystoreWrapper(AFd1fSDK.this).values();
                Intrinsics.checkNotNullExpressionValue(aFd1pSDKValues, "");
                return aFd1pSDKValues;
            }

            {
                super(0);
            }
        });
        this.AFInAppEventParameterName = LazyKt.lazy(new Function0<AFd1xSDK>() { // from class: com.appsflyer.internal.AFd1fSDK.5
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: AFKeystoreWrapper, reason: merged with bridge method [inline-methods] */
            public final AFd1xSDK invoke() {
                AFd1xSDK aFd1xSDKValueOf = AFd1fSDK.AFKeystoreWrapper(AFd1fSDK.this).valueOf();
                Intrinsics.checkNotNullExpressionValue(aFd1xSDKValueOf, "");
                return aFd1xSDKValueOf;
            }

            {
                super(0);
            }
        });
        this.AFKeystoreWrapper = LazyKt.lazy(new Function0<AFg1xSDK>() { // from class: com.appsflyer.internal.AFd1fSDK.6
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: AFKeystoreWrapper, reason: merged with bridge method [inline-methods] */
            public final AFg1xSDK invoke() {
                AFg1xSDK aFg1xSDKForce = AFd1fSDK.AFKeystoreWrapper(AFd1fSDK.this).force();
                Intrinsics.checkNotNullExpressionValue(aFg1xSDKForce, "");
                return aFg1xSDKForce;
            }

            {
                super(0);
            }
        });
        this.registerClient = LazyKt.lazy(new Function0<ExecutorService>() { // from class: com.appsflyer.internal.AFd1fSDK.3
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: values, reason: merged with bridge method [inline-methods] */
            public final ExecutorService invoke() {
                ExecutorService executorServiceAFInAppEventParameterName = AFd1fSDK.AFKeystoreWrapper(AFd1fSDK.this).AFInAppEventParameterName();
                Intrinsics.checkNotNullExpressionValue(executorServiceAFInAppEventParameterName, "");
                return executorServiceAFInAppEventParameterName;
            }

            {
                super(0);
            }
        });
        this.AFLogger = "6.12.6";
        this.d = LazyKt.lazy(new Function0<AFd1gSDK>() { // from class: com.appsflyer.internal.AFd1fSDK.2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: valueOf, reason: merged with bridge method [inline-methods] */
            public final AFd1gSDK invoke() {
                AFd1nSDK aFd1nSDKV = AFd1fSDK.AFKeystoreWrapper(AFd1fSDK.this).v();
                Intrinsics.checkNotNullExpressionValue(aFd1nSDKV, "");
                return new AFd1gSDK(aFd1nSDKV);
            }

            {
                super(0);
            }
        });
        this.e = LazyKt.lazy(new Function0<AFd1bSDK>() { // from class: com.appsflyer.internal.AFd1fSDK.7
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: AFInAppEventType, reason: merged with bridge method [inline-methods] */
            public final AFd1bSDK invoke() {
                return new AFd1bSDK(AFd1fSDK.this.AFKeystoreWrapper());
            }

            {
                super(0);
            }
        });
    }

    public static final /* synthetic */ AFd1mSDK AFKeystoreWrapper(AFd1fSDK aFd1fSDK) {
        int i2 = i + 45;
        v = i2 % 128;
        AFd1mSDK aFd1mSDK = aFd1fSDK.valueOf;
        if (i2 % 2 == 0) {
            return aFd1mSDK;
        }
        throw new ArithmeticException();
    }

    private final AFf1eSDK values() {
        i = (v + 63) % 128;
        AFf1eSDK aFf1eSDK = (AFf1eSDK) this.values.getValue();
        i = (v + 63) % 128;
        return aFf1eSDK;
    }

    private final AFd1pSDK valueOf() {
        int i2 = i + 17;
        v = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        AFd1pSDK aFd1pSDK = (AFd1pSDK) this.AFInAppEventType.getValue();
        int i3 = i + 53;
        v = i3 % 128;
        if (i3 % 2 == 0) {
            return aFd1pSDK;
        }
        throw null;
    }

    private final AFd1xSDK d() {
        v = (i + 81) % 128;
        AFd1xSDK aFd1xSDK = (AFd1xSDK) this.AFInAppEventParameterName.getValue();
        int i2 = i + 125;
        v = i2 % 128;
        if (i2 % 2 == 0) {
            return aFd1xSDK;
        }
        throw null;
    }

    private final AFg1xSDK e() {
        i = (v + 9) % 128;
        AFg1xSDK aFg1xSDK = (AFg1xSDK) this.AFKeystoreWrapper.getValue();
        i = (v + 23) % 128;
        return aFg1xSDK;
    }

    private final ExecutorService unregisterClient() {
        v = (i + 41) % 128;
        ExecutorService executorService = (ExecutorService) this.registerClient.getValue();
        v = (i + 105) % 128;
        return executorService;
    }

    private final AFh1pSDK AFLogger() {
        AFh1oSDK aFh1oSDK = values().AFInAppEventParameterName.valueOf;
        if (aFh1oSDK != null) {
            i = (v + 63) % 128;
            AFh1qSDK aFh1qSDK = aFh1oSDK.AFInAppEventParameterName;
            if (aFh1qSDK != null) {
                int i2 = v + 89;
                i = i2 % 128;
                AFh1pSDK aFh1pSDK = aFh1qSDK.AFKeystoreWrapper;
                if (i2 % 2 != 0) {
                    return aFh1pSDK;
                }
                throw null;
            }
        }
        int i3 = v + 73;
        i = i3 % 128;
        if (i3 % 2 != 0) {
            return null;
        }
        throw null;
    }

    public final AFd1jSDK AFKeystoreWrapper() {
        int i2 = v + 123;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            throw new ArithmeticException();
        }
        AFd1jSDK aFd1jSDK = (AFd1jSDK) this.d.getValue();
        i = (v + 57) % 128;
        return aFd1jSDK;
    }

    private AFd1iSDK registerClient() {
        i = (v + 95) % 128;
        AFd1iSDK aFd1iSDK = (AFd1iSDK) this.e.getValue();
        i = (v + 9) % 128;
        return aFd1iSDK;
    }

    @Override // com.appsflyer.internal.AFd1hSDK
    public final void AFKeystoreWrapper(final Throwable th, final String str) {
        int i2 = v + 115;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(th, "");
            Intrinsics.checkNotNullParameter(str, "");
            unregisterClient().execute(new Runnable() { // from class: com.appsflyer.internal.AFd1fSDK$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    AFd1fSDK.AFInAppEventType(this.f$0, th, str);
                }
            });
            throw new ArithmeticException();
        }
        Intrinsics.checkNotNullParameter(th, "");
        Intrinsics.checkNotNullParameter(str, "");
        unregisterClient().execute(new Runnable() { // from class: com.appsflyer.internal.AFd1fSDK$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                AFd1fSDK.AFInAppEventType(this.f$0, th, str);
            }
        });
        int i3 = i + 53;
        v = i3 % 128;
        if (i3 % 2 != 0) {
            throw new ArithmeticException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AFInAppEventType(AFd1fSDK aFd1fSDK, Throwable th, String str) {
        Intrinsics.checkNotNullParameter(aFd1fSDK, "");
        Intrinsics.checkNotNullParameter(th, "");
        Intrinsics.checkNotNullParameter(str, "");
        AFh1pSDK aFh1pSDKAFLogger = aFd1fSDK.AFLogger();
        if (aFh1pSDKAFLogger != null) {
            v = (i + 113) % 128;
            if (!aFd1fSDK.values(aFh1pSDKAFLogger)) {
                v = (i + 113) % 128;
                return;
            }
            int i2 = v + 91;
            i = i2 % 128;
            if (i2 % 2 != 0) {
                aFd1fSDK.AFKeystoreWrapper().AFInAppEventParameterName(th, str);
            }
        }
    }

    @Override // com.appsflyer.internal.AFd1hSDK
    public final void AFInAppEventParameterName(AFd1hSDK.AFa1ySDK aFa1ySDK) {
        int i2 = v + 15;
        i = i2 % 128;
        int i3 = i2 % 2;
        this.unregisterClient = aFa1ySDK;
        ExecutorService executorServiceUnregisterClient = unregisterClient();
        if (i3 != 0) {
            executorServiceUnregisterClient.execute(new Runnable() { // from class: com.appsflyer.internal.AFd1fSDK$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    AFd1fSDK.AFInAppEventType(this.f$0);
                }
            });
        } else {
            executorServiceUnregisterClient.execute(new Runnable() { // from class: com.appsflyer.internal.AFd1fSDK$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    AFd1fSDK.AFInAppEventType(this.f$0);
                }
            });
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AFInAppEventType(AFd1fSDK aFd1fSDK) {
        v = (i + 5) % 128;
        Intrinsics.checkNotNullParameter(aFd1fSDK, "");
        aFd1fSDK.afInfoLog();
        int i2 = v + 27;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFd1hSDK
    public final void AFInAppEventParameterName() {
        int i2 = v + 99;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            unregisterClient().execute(new Runnable() { // from class: com.appsflyer.internal.AFd1fSDK$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    AFd1fSDK.AFInAppEventParameterName(this.f$0);
                }
            });
            throw new ArithmeticException();
        }
        unregisterClient().execute(new Runnable() { // from class: com.appsflyer.internal.AFd1fSDK$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                AFd1fSDK.AFInAppEventParameterName(this.f$0);
            }
        });
        i = (v + 39) % 128;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AFInAppEventParameterName(AFd1fSDK aFd1fSDK) {
        i = (v + 117) % 128;
        Intrinsics.checkNotNullParameter(aFd1fSDK, "");
        aFd1fSDK.w();
        int i2 = v + 89;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFd1hSDK
    public final void AFInAppEventType() {
        v = (i + 109) % 128;
        unregisterClient().execute(new Runnable() { // from class: com.appsflyer.internal.AFd1fSDK$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AFd1fSDK.values(this.f$0);
            }
        });
        int i2 = i + 87;
        v = i2 % 128;
        if (i2 % 2 != 0) {
            throw new ArithmeticException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void values(AFd1fSDK aFd1fSDK) {
        int i2 = i + 31;
        v = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(aFd1fSDK, "");
            aFd1fSDK.v();
            throw null;
        }
        Intrinsics.checkNotNullParameter(aFd1fSDK, "");
        aFd1fSDK.v();
        i = (v + 67) % 128;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0093, code lost:
    
        if (r6 != null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0173, code lost:
    
        if (r0.intValue() != (-1)) goto L92;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c2 A[Catch: all -> 0x022c, TryCatch #5 {, blocks: (B:3:0x0001, B:5:0x000e, B:7:0x0014, B:9:0x0019, B:11:0x0027, B:14:0x0048, B:16:0x004f, B:18:0x0056, B:20:0x005d, B:22:0x0061, B:24:0x0075, B:26:0x0080, B:31:0x0095, B:33:0x00a0, B:35:0x00a6, B:37:0x00ac, B:43:0x00b8, B:45:0x00c2, B:47:0x00d0, B:49:0x00de, B:51:0x00e4, B:53:0x00ef, B:55:0x00fa, B:57:0x0100, B:59:0x0106, B:66:0x011f, B:68:0x0129, B:70:0x012f, B:72:0x0135, B:74:0x0139, B:76:0x013f, B:78:0x0145, B:80:0x0149, B:82:0x0154, B:83:0x0159, B:87:0x0163, B:89:0x0166, B:93:0x0177, B:107:0x0211, B:109:0x0215, B:111:0x021b, B:112:0x021f, B:95:0x0188, B:97:0x0193, B:98:0x01af, B:102:0x01d1, B:104:0x01d4, B:105:0x01f0, B:90:0x016f, B:60:0x0113, B:64:0x011d, B:38:0x00b1, B:41:0x00b6, B:29:0x008b, B:106:0x0201, B:117:0x0226, B:120:0x022b, B:99:0x01ca, B:100:0x01cf, B:84:0x015c, B:85:0x0161, B:39:0x00b4, B:118:0x0229, B:61:0x0116, B:62:0x011b), top: B:134:0x0001, inners: #0, #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ef A[Catch: all -> 0x022c, TryCatch #5 {, blocks: (B:3:0x0001, B:5:0x000e, B:7:0x0014, B:9:0x0019, B:11:0x0027, B:14:0x0048, B:16:0x004f, B:18:0x0056, B:20:0x005d, B:22:0x0061, B:24:0x0075, B:26:0x0080, B:31:0x0095, B:33:0x00a0, B:35:0x00a6, B:37:0x00ac, B:43:0x00b8, B:45:0x00c2, B:47:0x00d0, B:49:0x00de, B:51:0x00e4, B:53:0x00ef, B:55:0x00fa, B:57:0x0100, B:59:0x0106, B:66:0x011f, B:68:0x0129, B:70:0x012f, B:72:0x0135, B:74:0x0139, B:76:0x013f, B:78:0x0145, B:80:0x0149, B:82:0x0154, B:83:0x0159, B:87:0x0163, B:89:0x0166, B:93:0x0177, B:107:0x0211, B:109:0x0215, B:111:0x021b, B:112:0x021f, B:95:0x0188, B:97:0x0193, B:98:0x01af, B:102:0x01d1, B:104:0x01d4, B:105:0x01f0, B:90:0x016f, B:60:0x0113, B:64:0x011d, B:38:0x00b1, B:41:0x00b6, B:29:0x008b, B:106:0x0201, B:117:0x0226, B:120:0x022b, B:99:0x01ca, B:100:0x01cf, B:84:0x015c, B:85:0x0161, B:39:0x00b4, B:118:0x0229, B:61:0x0116, B:62:0x011b), top: B:134:0x0001, inners: #0, #1, #2, #3, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void afInfoLog() {
        /*
            Method dump skipped, instruction units count: 559
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1fSDK.afInfoLog():void");
    }

    private final void w() {
        i = (v + 3) % 128;
        AFh1pSDK aFh1pSDKAFLogger = AFLogger();
        if (aFh1pSDKAFLogger != null) {
            int i2 = v + 87;
            i = i2 % 128;
            if (i2 % 2 != 0) {
                if (!AFKeystoreWrapper(aFh1pSDKAFLogger)) {
                    AFg1pSDK.v$default(AFLogger.INSTANCE, AFg1jSDK.EXCEPTION_MANAGER, "skipping", false, 4, null);
                    return;
                }
                String str = e().unregisterClient;
                if (str != null) {
                    String string = new JSONObject(valueOf(AFInAppEventParameterName(aFh1pSDKAFLogger), AFKeystoreWrapper().AFKeystoreWrapper())).toString();
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    Intrinsics.checkNotNullExpressionValue(str, "");
                    valueOf(string, str);
                    return;
                }
                return;
            }
            AFKeystoreWrapper(aFh1pSDKAFLogger);
            throw null;
        }
    }

    private final void v() {
        boolean zValues;
        synchronized (this) {
            int i2 = i + 45;
            v = i2 % 128;
            if (i2 % 2 != 0) {
                AFLogger();
                throw null;
            }
            AFh1pSDK aFh1pSDKAFLogger = AFLogger();
            if (aFh1pSDKAFLogger != null) {
                if (aFh1pSDKAFLogger.AFInAppEventParameterName == -1) {
                    int i3 = v + 63;
                    i = i3 % 128;
                    if (i3 % 2 == 0) {
                        d().AFKeystoreWrapper("af_send_exc_to_server_window");
                        throw new NullPointerException();
                    }
                    d().AFKeystoreWrapper("af_send_exc_to_server_window");
                } else if (d().AFInAppEventType("af_send_exc_to_server_window", -1L) == -1) {
                    valueOf(aFh1pSDKAFLogger);
                }
                zValues = values(aFh1pSDKAFLogger);
            } else {
                v = (i + 81) % 128;
                zValues = false;
            }
            AFd1hSDK.AFa1ySDK aFa1ySDK = this.unregisterClient;
            if (aFa1ySDK != null) {
                v = (i + 85) % 128;
                aFa1ySDK.onConfigurationChanged(zValues);
                return;
            }
            return;
        }
    }

    private final void valueOf(AFh1pSDK aFh1pSDK) {
        i = (v + 27) % 128;
        int i2 = aFh1pSDK.AFKeystoreWrapper;
        int i3 = aFh1pSDK.AFInAppEventParameterName;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long millis = TimeUnit.DAYS.toMillis(i3);
        AFd1xSDK aFd1xSDKD = d();
        aFd1xSDKD.AFInAppEventParameterName("af_send_exc_to_server_window", jCurrentTimeMillis + millis);
        aFd1xSDKD.AFInAppEventParameterName("af_send_exc_min", i2);
        int i4 = v + 25;
        i = i4 % 128;
        if (i4 % 2 == 0) {
            throw new ArithmeticException();
        }
    }

    private final Map<String, String> AFInAppEventParameterName(AFh1pSDK aFh1pSDK) {
        Object[] objArr = new Object[1];
        a(new int[]{1161035676, 1494396897, 1699181089, -696007385}, TextUtils.getOffsetBefore("", 0) + 5, objArr);
        Pair pair = TuplesKt.to(((String) objArr[0]).intern(), Build.BRAND);
        Pair pair2 = TuplesKt.to("model", Build.MODEL);
        Pair pair3 = TuplesKt.to("app_id", valueOf().AFInAppEventParameterName.AFKeystoreWrapper.getPackageName());
        Pair pair4 = TuplesKt.to("p_ex", new AFb1aSDK().AFInAppEventParameterName());
        Pair pair5 = TuplesKt.to("api", String.valueOf(Build.VERSION.SDK_INT));
        Pair pair6 = TuplesKt.to("sdk", this.AFLogger);
        AFd1pSDK aFd1pSDKValueOf = valueOf();
        Map<String, String> mapMapOf = MapsKt.mapOf(pair, pair2, pair3, pair4, pair5, pair6, TuplesKt.to("uid", AFb1iSDK.AFKeystoreWrapper(aFd1pSDKValueOf.AFInAppEventParameterName, aFd1pSDKValueOf.valueOf)), TuplesKt.to("exc_config", aFh1pSDK.AFKeystoreWrapper()));
        int i2 = i + 15;
        v = i2 % 128;
        if (i2 % 2 == 0) {
            return mapMapOf;
        }
        throw new ArithmeticException();
    }

    private static Map<String, Object> valueOf(Map<String, ? extends Object> map, List<AFd1lSDK> list) {
        int i2 = i + 107;
        v = i2 % 128;
        if (i2 % 2 == 0) {
            return MapsKt.mapOf(TuplesKt.to("deviceInfo", map), TuplesKt.to("excs", AFd1cSDK.AFInAppEventParameterName(list)));
        }
        Pair[] pairArr = new Pair[3];
        pairArr[1] = TuplesKt.to("deviceInfo", map);
        pairArr[0] = TuplesKt.to("excs", AFd1cSDK.AFInAppEventParameterName(list));
        return MapsKt.mapOf(pairArr);
    }

    private final boolean AFKeystoreWrapper(AFh1pSDK aFh1pSDK) {
        i = (v + 105) % 128;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jAFInAppEventType = d().AFInAppEventType("af_send_exc_to_server_window", -1L);
        if (aFh1pSDK.AFInAppEventType >= TimeUnit.MILLISECONDS.toSeconds(jCurrentTimeMillis) && jAFInAppEventType != -1 && jAFInAppEventType >= jCurrentTimeMillis) {
            int iAFKeystoreWrapper = d().AFKeystoreWrapper("af_send_exc_min", -1);
            if (iAFKeystoreWrapper != -1) {
                int i2 = i + 113;
                v = i2 % 128;
                if (i2 % 2 != 0) {
                    AFKeystoreWrapper().AFInAppEventParameterName();
                    throw null;
                }
                if (AFKeystoreWrapper().AFInAppEventParameterName() >= iAFKeystoreWrapper) {
                    return AFInAppEventType(aFh1pSDK);
                }
            }
            v = (i + 85) % 128;
        }
        return false;
    }

    private final boolean values(AFh1pSDK aFh1pSDK) {
        i = (v + 47) % 128;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jAFInAppEventType = d().AFInAppEventType("af_send_exc_to_server_window", -1L);
        if (aFh1pSDK.AFInAppEventType < TimeUnit.MILLISECONDS.toSeconds(jCurrentTimeMillis)) {
            return false;
        }
        if (jAFInAppEventType != -1 && jAFInAppEventType >= jCurrentTimeMillis) {
            return AFInAppEventType(aFh1pSDK);
        }
        i = (v + 71) % 128;
        return false;
    }

    private final boolean AFInAppEventType(AFh1pSDK aFh1pSDK) {
        new AFd1dSDK();
        String str = this.AFLogger;
        String str2 = aFh1pSDK.values;
        Intrinsics.checkNotNullExpressionValue(str2, "");
        boolean zAFInAppEventType = AFd1dSDK.AFInAppEventType(str, str2);
        int i2 = i + 105;
        v = i2 % 128;
        if (i2 % 2 == 0) {
            return zAFInAppEventType;
        }
        throw null;
    }

    private final void valueOf(String str, String str2) {
        i = (v + 5) % 128;
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        registerClient().AFInAppEventParameterName(bytes, MapsKt.mapOf(TuplesKt.to(HttpHeaders.AUTHORIZATION, AFb1lSDK.AFInAppEventParameterName(str, str2))), 2000);
        i = (v + 45) % 128;
    }

    private static void a(int[] iArr, int i2, Object[] objArr) {
        AFj1xSDK aFj1xSDK = new AFj1xSDK();
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = afInfoLog;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            for (int i3 = 0; i3 < length; i3++) {
                $10 = ($11 + 43) % 128;
                iArr3[i3] = (int) (((long) iArr2[i3]) ^ 1030351785054471086L);
            }
            iArr2 = iArr3;
        }
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = afInfoLog;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            for (int i4 = 0; i4 < length3; i4++) {
                $10 = ($11 + 9) % 128;
                iArr6[i4] = (int) (((long) iArr5[i4]) ^ 1030351785054471086L);
            }
            iArr5 = iArr6;
        }
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        aFj1xSDK.AFKeystoreWrapper = 0;
        while (aFj1xSDK.AFKeystoreWrapper < iArr.length) {
            $10 = ($11 + 67) % 128;
            cArr[0] = (char) (iArr[aFj1xSDK.AFKeystoreWrapper] >> 16);
            cArr[1] = (char) iArr[aFj1xSDK.AFKeystoreWrapper];
            cArr[2] = (char) (iArr[aFj1xSDK.AFKeystoreWrapper + 1] >> 16);
            cArr[3] = (char) iArr[aFj1xSDK.AFKeystoreWrapper + 1];
            aFj1xSDK.values = (cArr[0] << 16) + cArr[1];
            aFj1xSDK.AFInAppEventType = (cArr[2] << 16) + cArr[3];
            AFj1xSDK.values(iArr4);
            for (int i5 = 0; i5 < 16; i5++) {
                $10 = ($11 + 101) % 128;
                aFj1xSDK.values ^= iArr4[i5];
                aFj1xSDK.AFInAppEventType = AFj1xSDK.AFKeystoreWrapper(aFj1xSDK.values) ^ aFj1xSDK.AFInAppEventType;
                int i6 = aFj1xSDK.values;
                aFj1xSDK.values = aFj1xSDK.AFInAppEventType;
                aFj1xSDK.AFInAppEventType = i6;
            }
            int i7 = aFj1xSDK.values;
            aFj1xSDK.values = aFj1xSDK.AFInAppEventType;
            aFj1xSDK.AFInAppEventType = i7;
            aFj1xSDK.AFInAppEventType ^= iArr4[16];
            aFj1xSDK.values ^= iArr4[17];
            int i8 = aFj1xSDK.values;
            int i9 = aFj1xSDK.AFInAppEventType;
            cArr[0] = (char) (aFj1xSDK.values >>> 16);
            cArr[1] = (char) aFj1xSDK.values;
            cArr[2] = (char) (aFj1xSDK.AFInAppEventType >>> 16);
            cArr[3] = (char) aFj1xSDK.AFInAppEventType;
            AFj1xSDK.values(iArr4);
            cArr2[aFj1xSDK.AFKeystoreWrapper * 2] = cArr[0];
            cArr2[(aFj1xSDK.AFKeystoreWrapper * 2) + 1] = cArr[1];
            cArr2[(aFj1xSDK.AFKeystoreWrapper * 2) + 2] = cArr[2];
            cArr2[(aFj1xSDK.AFKeystoreWrapper * 2) + 3] = cArr[3];
            aFj1xSDK.AFKeystoreWrapper += 2;
        }
        objArr[0] = new String(cArr2, 0, i2);
    }
}
