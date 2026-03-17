package com.appsflyer.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.appsamurai.storyly.util.ui.blur.c;
import com.appsflyer.AFInAppEventParameterName;
import com.appsflyer.AFInAppEventType;
import com.appsflyer.AFLogger;
import com.appsflyer.AFVersionDeclaration;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.AppsFlyerInAppPurchaseValidatorListener;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.PurchaseHandler;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import com.appsflyer.internal.AFd1uSDK;
import com.appsflyer.internal.AFe1cSDK.AnonymousClass5;
import com.appsflyer.internal.AFf1oSDK;
import com.appsflyer.internal.AFi1pSDK;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import com.appsflyer.internal.platform_extension.PluginInfo;
import com.dynatrace.android.agent.Global;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.firebase.dynamiclinks.DynamicLink;
import com.google.firebase.messaging.Constants;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class AFb1tSDK extends AppsFlyerLib {
    private static int $10 = 0;
    private static int $11 = 1;
    static final String AFInAppEventParameterName;
    public static final String AFInAppEventType;
    static AppsFlyerInAppPurchaseValidatorListener AFKeystoreWrapper = null;
    private static int AFVersionDeclaration = 0;
    private static char afDebugLog = 0;
    private static int afLogForce = 1;
    private static char afRDLog;
    private static char afVerboseLog;
    private static char afWarnLog;
    private static AFb1tSDK unregisterClient;
    public static final String values;
    private Map<Long, String> AFLogger;
    private AFf1jSDK afErrorLog;
    private boolean force;
    private Application i;
    private final AFd1kSDK v;
    private SharedPreferences w;
    public volatile AppsFlyerConversionListener valueOf = null;
    private long registerClient = -1;
    private long e = -1;
    private long d = TimeUnit.SECONDS.toMillis(5);
    private boolean afInfoLog = false;

    static /* synthetic */ Application AFInAppEventParameterName(AFb1tSDK aFb1tSDK) {
        int i = AFVersionDeclaration + 105;
        int i2 = i % 128;
        afLogForce = i2;
        Application application = aFb1tSDK.i;
        if (i % 2 == 0) {
            throw new ArithmeticException();
        }
        int i3 = i2 + 77;
        AFVersionDeclaration = i3 % 128;
        if (i3 % 2 == 0) {
            return application;
        }
        throw new ArithmeticException();
    }

    static /* synthetic */ void AFKeystoreWrapper(AFb1tSDK aFb1tSDK) {
        int i = AFVersionDeclaration + 103;
        afLogForce = i % 128;
        aFb1tSDK.e();
        if (i % 2 == 0) {
            throw null;
        }
    }

    static /* synthetic */ void AFKeystoreWrapper(AFb1tSDK aFb1tSDK, AFa1rSDK aFa1rSDK) {
        afLogForce = (AFVersionDeclaration + 81) % 128;
        aFb1tSDK.valueOf(aFa1rSDK);
        int i = afLogForce + 33;
        AFVersionDeclaration = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    static /* synthetic */ long valueOf(AFb1tSDK aFb1tSDK, long j) {
        int i = afLogForce;
        AFVersionDeclaration = (i + 79) % 128;
        aFb1tSDK.e = j;
        int i2 = i + 99;
        AFVersionDeclaration = i2 % 128;
        if (i2 % 2 == 0) {
            return j;
        }
        throw new ArithmeticException();
    }

    static /* synthetic */ AFf1jSDK valueOf(AFb1tSDK aFb1tSDK) {
        AFVersionDeclaration = (afLogForce + 117) % 128;
        AFf1jSDK aFf1jSDKAFLogger = aFb1tSDK.AFLogger();
        AFVersionDeclaration = (afLogForce + 45) % 128;
        return aFf1jSDKAFLogger;
    }

    static /* synthetic */ boolean valueOf(AFb1tSDK aFb1tSDK, boolean z) {
        int i = (AFVersionDeclaration + 37) % 128;
        afLogForce = i;
        aFb1tSDK.afInfoLog = z;
        AFVersionDeclaration = (i + 13) % 128;
        return z;
    }

    static {
        valueOf();
        AFInAppEventParameterName = "279";
        AFInAppEventType = "6.12";
        StringBuilder sb = new StringBuilder();
        sb.append("6.12");
        sb.append("/androidevent?buildnumber=6.12.6&app_id=");
        values = sb.toString();
        AFKeystoreWrapper = null;
        unregisterClient = new AFb1tSDK();
        int i = afLogForce + 69;
        AFVersionDeclaration = i % 128;
        if (i % 2 != 0) {
            throw new ArithmeticException();
        }
    }

    public final AFd1mSDK values() {
        int i = afLogForce;
        AFVersionDeclaration = (i + 75) % 128;
        AFd1kSDK aFd1kSDK = this.v;
        int i2 = i + 109;
        AFVersionDeclaration = i2 % 128;
        if (i2 % 2 == 0) {
            return aFd1kSDK;
        }
        throw null;
    }

    public /* synthetic */ void AFKeystoreWrapper(AFf1kSDK aFf1kSDK) {
        int i = AFVersionDeclaration + 55;
        afLogForce = i % 128;
        if (i % 2 != 0) {
            AFd1mSDK aFd1mSDKValues = values();
            if (aFf1kSDK == AFf1kSDK.SUCCESS) {
                int i2 = AFVersionDeclaration + 105;
                afLogForce = i2 % 128;
                if (i2 % 2 == 0) {
                    aFd1mSDKValues.onInstallConversionFailureNative().AFInAppEventType();
                    throw null;
                }
                aFd1mSDKValues.onInstallConversionFailureNative().AFInAppEventType();
            }
            if (!aFd1mSDKValues.afInfoLog().values()) {
                afLogForce = (AFVersionDeclaration + 69) % 128;
                aFd1mSDKValues.afErrorLogForExcManagerOnly().AFInAppEventParameterName();
                return;
            } else {
                aFd1mSDKValues.afErrorLogForExcManagerOnly().AFInAppEventType();
                return;
            }
        }
        values();
        AFf1kSDK aFf1kSDK2 = AFf1kSDK.SUCCESS;
        throw null;
    }

    private AFf1jSDK AFLogger() {
        AFf1jSDK aFf1jSDK;
        synchronized (this) {
            if (this.afErrorLog == null) {
                AFVersionDeclaration = (afLogForce + 51) % 128;
                this.afErrorLog = new AFf1jSDK() { // from class: com.appsflyer.internal.AFb1tSDK$$ExternalSyntheticLambda4
                    @Override // com.appsflyer.internal.AFf1jSDK
                    public final void onRemoteConfigUpdateFinished(AFf1kSDK aFf1kSDK) {
                        this.f$0.AFKeystoreWrapper(aFf1kSDK);
                    }
                };
                AFVersionDeclaration = (afLogForce + 25) % 128;
            }
            aFf1jSDK = this.afErrorLog;
        }
        return aFf1jSDK;
    }

    public AFb1tSDK() {
        AFVersionDeclaration.init();
        this.v = new AFd1kSDK();
        values().afErrorLogForExcManagerOnly().AFInAppEventType();
        values().afErrorLogForExcManagerOnly().valueOf();
        AFe1cSDK aFe1cSDKI = values().i();
        aFe1cSDKI.valueOf.add(new AFa1vSDK(this, (byte) 0));
    }

    public static AFb1tSDK AFInAppEventType() {
        int i = afLogForce;
        AFVersionDeclaration = (i + 81) % 128;
        AFb1tSDK aFb1tSDK = unregisterClient;
        int i2 = i + 117;
        AFVersionDeclaration = i2 % 128;
        if (i2 % 2 == 0) {
            return aFb1tSDK;
        }
        throw new ArithmeticException();
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void performOnAppAttribution(Context context, URI uri) {
        int i = (afLogForce + 89) % 128;
        AFVersionDeclaration = i;
        if (uri != null) {
            int i2 = i + 65;
            afLogForce = i2 % 128;
            if (i2 % 2 == 0) {
                throw new ArithmeticException();
            }
            if (!uri.toString().isEmpty()) {
                if (context == null) {
                    AFc1pSDK aFc1pSDKAfVerboseLog = values().afVerboseLog();
                    StringBuilder sb = new StringBuilder("Context is \"");
                    sb.append(context);
                    sb.append("\"");
                    aFc1pSDKAfVerboseLog.AFKeystoreWrapper(sb.toString(), DeepLinkResult.Error.NETWORK);
                    return;
                }
                valueOf(context);
                values().afVerboseLog().values(context, AFc1kSDK.AFInAppEventType(values().init()), Uri.parse(uri.toString()));
                return;
            }
        }
        AFc1pSDK aFc1pSDKAfVerboseLog2 = values().afVerboseLog();
        StringBuilder sb2 = new StringBuilder("Link is \"");
        sb2.append(uri);
        sb2.append("\"");
        aFc1pSDKAfVerboseLog2.AFKeystoreWrapper(sb2.toString(), DeepLinkResult.Error.NETWORK);
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setSharingFilter(String... strArr) {
        afLogForce = (AFVersionDeclaration + 79) % 128;
        setSharingFilterForPartners(strArr);
        int i = AFVersionDeclaration + 7;
        afLogForce = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setSharingFilterForAllPartners() {
        int i = AFVersionDeclaration + 67;
        afLogForce = i % 128;
        if (i % 2 == 0) {
            String[] strArr = new String[0];
            strArr[0] = TtmlNode.COMBINE_ALL;
            setSharingFilterForPartners(strArr);
        } else {
            setSharingFilterForPartners(TtmlNode.COMBINE_ALL);
        }
        int i2 = afLogForce + 25;
        AFVersionDeclaration = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setSharingFilterForPartners(String... strArr) {
        values().AFLogger$LogLevel().AFInAppEventType = new AFd1zSDK(strArr);
        afLogForce = (AFVersionDeclaration + 103) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void appendParametersToDeepLinkingURL(String str, Map<String, String> map) {
        afLogForce = (AFVersionDeclaration + 39) % 128;
        AFc1pSDK aFc1pSDKAfVerboseLog = values().afVerboseLog();
        aFc1pSDKAfVerboseLog.values = str;
        aFc1pSDKAfVerboseLog.AFInAppEventType = map;
        afLogForce = (AFVersionDeclaration + 13) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void subscribeForDeepLink(DeepLinkListener deepLinkListener) {
        int i = AFVersionDeclaration + 45;
        afLogForce = i % 128;
        if (i % 2 != 0) {
            subscribeForDeepLink(deepLinkListener, TimeUnit.SECONDS.toMillis(3L));
        } else {
            subscribeForDeepLink(deepLinkListener, TimeUnit.SECONDS.toMillis(3L));
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void performOnDeepLinking(final Intent intent, Context context) {
        int i = (AFVersionDeclaration + 103) % 128;
        afLogForce = i;
        if (intent == null) {
            values().afVerboseLog().AFKeystoreWrapper("performOnDeepLinking was called with null intent", DeepLinkResult.Error.DEVELOPER_ERROR);
            return;
        }
        if (context != null) {
            final Context applicationContext = context.getApplicationContext();
            valueOf(applicationContext);
            values().AFInAppEventParameterName().execute(new Runnable() { // from class: com.appsflyer.internal.AFb1tSDK$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.valueOf(applicationContext, intent);
                }
            });
            afLogForce = (AFVersionDeclaration + 47) % 128;
            return;
        }
        int i2 = i + 115;
        AFVersionDeclaration = i2 % 128;
        if (i2 % 2 == 0) {
            values().afVerboseLog().AFKeystoreWrapper("performOnDeepLinking was called with null context", DeepLinkResult.Error.DEVELOPER_ERROR);
        } else {
            values().afVerboseLog().AFKeystoreWrapper("performOnDeepLinking was called with null context", DeepLinkResult.Error.DEVELOPER_ERROR);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ void valueOf(android.content.Context r7, android.content.Intent r8) {
        /*
            r6 = this;
            r6.valueOf(r7)
            com.appsflyer.internal.AFd1mSDK r0 = r6.values()
            com.appsflyer.internal.AFc1pSDK r0 = r0.afVerboseLog()
            com.appsflyer.internal.AFd1mSDK r1 = r6.values()
            com.appsflyer.internal.AFd1xSDK r1 = r1.valueOf()
            r2 = 0
            if (r8 == 0) goto L2f
            java.lang.String r3 = "android.intent.action.VIEW"
            java.lang.String r4 = r8.getAction()
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L2f
            int r3 = com.appsflyer.internal.AFb1tSDK.afLogForce
            int r3 = r3 + 65
            int r3 = r3 % 128
            com.appsflyer.internal.AFb1tSDK.AFVersionDeclaration = r3
            android.net.Uri r3 = r8.getData()
            goto L30
        L2f:
            r3 = r2
        L30:
            if (r3 == 0) goto L50
            int r4 = com.appsflyer.internal.AFb1tSDK.AFVersionDeclaration
            int r4 = r4 + 19
            int r5 = r4 % 128
            com.appsflyer.internal.AFb1tSDK.afLogForce = r5
            int r4 = r4 % 2
            if (r4 == 0) goto L4a
            java.lang.String r3 = r3.toString()
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L50
            r3 = 1
            goto L51
        L4a:
            java.lang.ArithmeticException r7 = new java.lang.ArithmeticException
            r7.<init>()
            throw r7
        L50:
            r3 = 0
        L51:
            java.lang.String r4 = "ddl_sent"
            boolean r1 = r1.values(r4)
            if (r1 == 0) goto L76
            if (r3 != 0) goto L76
            int r7 = com.appsflyer.internal.AFb1tSDK.afLogForce
            int r7 = r7 + 47
            int r8 = r7 % 128
            com.appsflyer.internal.AFb1tSDK.AFVersionDeclaration = r8
            int r7 = r7 % 2
            java.lang.String r8 = "No direct deep link"
            if (r7 != 0) goto L6d
            r0.AFKeystoreWrapper(r8, r2)
            return
        L6d:
            r0.AFKeystoreWrapper(r8, r2)
            java.lang.ArithmeticException r7 = new java.lang.ArithmeticException
            r7.<init>()
            throw r7
        L76:
            com.appsflyer.internal.AFd1mSDK r1 = r0.registerClient
            com.appsflyer.internal.AFc1qSDK r1 = r1.init()
            com.appsflyer.internal.AFc1kSDK r1 = com.appsflyer.internal.AFc1kSDK.AFInAppEventType(r1)
            r0.valueOf(r1, r8, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1tSDK.valueOf(android.content.Context, android.content.Intent):void");
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void addPushNotificationDeepLinkPath(String... strArr) {
        AFVersionDeclaration = (afLogForce + 13) % 128;
        List<String> listAsList = Arrays.asList(strArr);
        List<List<String>> list = values().afVerboseLog().AFInAppEventParameterName;
        if (!list.contains(listAsList)) {
            list.add(listAsList);
        }
        int i = AFVersionDeclaration + 77;
        afLogForce = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPartnerData(String str, Map<String, Object> map) {
        String strConcat;
        AFd1qSDK aFd1qSDKAFLogger$LogLevel = values().AFLogger$LogLevel();
        if (aFd1qSDKAFLogger$LogLevel.valueOf == null) {
            aFd1qSDKAFLogger$LogLevel.valueOf = new AFc1dSDK();
        }
        AFc1dSDK aFc1dSDK = aFd1qSDKAFLogger$LogLevel.valueOf;
        if (str == null || str.isEmpty()) {
            AFLogger.afWarnLog("Partner ID is missing or `null`");
            return;
        }
        if (map != null) {
            afLogForce = (AFVersionDeclaration + 63) % 128;
            if (!map.isEmpty()) {
                StringBuilder sb = new StringBuilder("Setting partner data for ");
                sb.append(str);
                sb.append(": ");
                sb.append(map);
                AFLogger.afDebugLog(sb.toString());
                int length = new JSONObject(map).toString().length();
                if (length > 1000) {
                    AFLogger.afWarnLog("Partner data 1000 characters limit exceeded");
                    HashMap map2 = new HashMap();
                    map2.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, "limit exceeded: ".concat(String.valueOf(length)));
                    aFc1dSDK.AFInAppEventParameterName.put(str, map2);
                    return;
                }
                aFc1dSDK.AFKeystoreWrapper.put(str, map);
                aFc1dSDK.AFInAppEventParameterName.remove(str);
                return;
            }
        }
        if (aFc1dSDK.AFKeystoreWrapper.remove(str) != null) {
            strConcat = "Cleared partner data for ".concat(String.valueOf(str));
        } else {
            afLogForce = (AFVersionDeclaration + 45) % 128;
            strConcat = "Partner data is missing or `null`";
        }
        AFLogger.afWarnLog(strConcat);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDisableAdvertisingIdentifiers(boolean z) {
        int i = afLogForce + 97;
        AFVersionDeclaration = i % 128;
        if (i % 2 == 0) {
            AFLogger.afDebugLog("setDisableAdvertisingIdentifiers: ".concat(String.valueOf(z)));
            boolean z2 = true;
            if (z) {
                afLogForce = (AFVersionDeclaration + 35) % 128;
                z2 = false;
            }
            AFb1qSDK.AFKeystoreWrapper = Boolean.valueOf(z2);
            AppsFlyerProperties.getInstance().remove("advertiserIdEnabled");
            AppsFlyerProperties.getInstance().remove("advertiserId");
            return;
        }
        AFLogger.afDebugLog("setDisableAdvertisingIdentifiers: ".concat(String.valueOf(z)));
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDisableNetworkData(boolean z) {
        int i = afLogForce + 103;
        AFVersionDeclaration = i % 128;
        if (i % 2 == 0) {
            AFLogger.afDebugLog("setDisableNetworkData: ".concat(String.valueOf(z)));
            values(AppsFlyerProperties.DISABLE_NETWORK_DATA, z);
        } else {
            AFLogger.afDebugLog("setDisableNetworkData: ".concat(String.valueOf(z)));
            values(AppsFlyerProperties.DISABLE_NETWORK_DATA, z);
            throw null;
        }
    }

    public final void AFInAppEventType(Context context, Intent intent) {
        AFi1oSDK aFi1oSDK = new AFi1oSDK(intent);
        if (aFi1oSDK.AFInAppEventType("appsflyer_preinstall") != null) {
            int i = AFVersionDeclaration + 121;
            afLogForce = i % 128;
            if (i % 2 == 0) {
                d(aFi1oSDK.AFInAppEventType("appsflyer_preinstall"));
                throw null;
            }
            d(aFi1oSDK.AFInAppEventType("appsflyer_preinstall"));
        }
        AFLogger.afInfoLog("****** onReceive called *******");
        AppsFlyerProperties.getInstance();
        String strAFInAppEventType = aFi1oSDK.AFInAppEventType("referrer");
        AFLogger.afInfoLog("Play store referrer: ".concat(String.valueOf(strAFInAppEventType)));
        if (strAFInAppEventType != null) {
            values(context).valueOf("referrer", strAFInAppEventType);
            AppsFlyerProperties appsFlyerProperties = AppsFlyerProperties.getInstance();
            appsFlyerProperties.set("AF_REFERRER", strAFInAppEventType);
            appsFlyerProperties.AFKeystoreWrapper = strAFInAppEventType;
            if (AppsFlyerProperties.getInstance().valueOf()) {
                int i2 = AFVersionDeclaration + 13;
                afLogForce = i2 % 128;
                if (i2 % 2 == 0) {
                    AFLogger.afInfoLog("onReceive: isLaunchCalled");
                    AFKeystoreWrapper(context, AFg1hSDK.onReceive);
                    AFInAppEventParameterName(strAFInAppEventType);
                    throw null;
                }
                AFLogger.afInfoLog("onReceive: isLaunchCalled");
                AFKeystoreWrapper(context, AFg1hSDK.onReceive);
                AFInAppEventParameterName(strAFInAppEventType);
            }
        }
        AFVersionDeclaration = (afLogForce + 113) % 128;
    }

    private static void values(JSONObject jSONObject) {
        String str;
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = jSONObject.keys();
        AFVersionDeclaration = (afLogForce + 61) % 128;
        while (true) {
            int i = 0;
            if (!itKeys.hasNext()) {
                break;
            }
            try {
                JSONArray jSONArray = new JSONArray((String) jSONObject.get(itKeys.next()));
                while (i < jSONArray.length()) {
                    int i2 = afLogForce + 101;
                    AFVersionDeclaration = i2 % 128;
                    if (i2 % 2 != 0) {
                        arrayList.add(Long.valueOf(jSONArray.getLong(i)));
                        i += 75;
                    } else {
                        arrayList.add(Long.valueOf(jSONArray.getLong(i)));
                        i++;
                    }
                }
            } catch (JSONException e) {
                AFLogger.afErrorLogForExcManagerOnly("error at timeStampArr", e);
            }
        }
        Collections.sort(arrayList);
        Iterator<String> itKeys2 = jSONObject.keys();
        loop2: while (true) {
            str = null;
            while (itKeys2.hasNext() && str == null) {
                String next = itKeys2.next();
                try {
                    JSONArray jSONArray2 = new JSONArray((String) jSONObject.get(next));
                    int i3 = 0;
                    while (i3 < jSONArray2.length()) {
                        if (jSONArray2.getLong(i3) == ((Long) arrayList.get(0)).longValue() || jSONArray2.getLong(i3) == ((Long) arrayList.get(1)).longValue()) {
                            break;
                        }
                        int i4 = afLogForce + 119;
                        AFVersionDeclaration = i4 % 128;
                        if (i4 % 2 != 0) {
                            if (jSONArray2.getLong(i3) == ((Long) arrayList.get(arrayList.size())).longValue()) {
                                break;
                            }
                            i3++;
                            str = next;
                        } else if (jSONArray2.getLong(i3) != ((Long) arrayList.get(arrayList.size() - 1)).longValue()) {
                            i3++;
                            str = next;
                        }
                    }
                } catch (JSONException e2) {
                    AFLogger.afErrorLogForExcManagerOnly("error at manageExtraReferrers", e2);
                }
            }
            break loop2;
        }
        if (str != null) {
            jSONObject.remove(str);
        }
    }

    public final void valueOf(Context context, String str) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        JSONObject jSONObject;
        AFVersionDeclaration = (afLogForce + 53) % 128;
        AFLogger.afDebugLog("received a new (extra) referrer: ".concat(String.valueOf(str)));
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strAFInAppEventType = values(context).AFInAppEventType("extraReferrers", (String) null);
            if (strAFInAppEventType == null) {
                jSONObject = new JSONObject();
                jSONArray2 = new JSONArray();
            } else {
                JSONObject jSONObject2 = new JSONObject(strAFInAppEventType);
                if (jSONObject2.has(str)) {
                    jSONArray = new JSONArray((String) jSONObject2.get(str));
                    AFVersionDeclaration = (afLogForce + 11) % 128;
                } else {
                    jSONArray = new JSONArray();
                }
                jSONArray2 = jSONArray;
                jSONObject = jSONObject2;
            }
            if (jSONArray2.length() < 5) {
                AFVersionDeclaration = (afLogForce + 125) % 128;
                jSONArray2.put(jCurrentTimeMillis);
            }
            if (jSONObject.length() >= 4) {
                values(jSONObject);
            }
            jSONObject.put(str, jSONArray2.toString());
            values(context).valueOf("extraReferrers", jSONObject.toString());
        } catch (JSONException e) {
            AFLogger.afErrorLogForExcManagerOnly("error at addReferrer", e);
        } catch (Throwable th) {
            StringBuilder sb = new StringBuilder("Couldn't save referrer - ");
            sb.append(str);
            sb.append(": ");
            AFLogger.afErrorLog(sb.toString(), th);
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void stop(boolean z, Context context) {
        AFd1xSDK aFd1xSDKValueOf;
        boolean z2;
        valueOf(context);
        final AFd1mSDK aFd1mSDKValues = values();
        aFd1mSDKValues.force().d = z;
        aFd1mSDKValues.AFInAppEventParameterName().submit(new Runnable() { // from class: com.appsflyer.internal.AFb1tSDK$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                AFb1tSDK.AFKeystoreWrapper(aFd1mSDKValues);
            }
        });
        if (z) {
            int i = AFVersionDeclaration + 37;
            afLogForce = i % 128;
            if (i % 2 == 0) {
                aFd1xSDKValueOf = aFd1mSDKValues.valueOf();
                z2 = false;
            } else {
                aFd1xSDKValueOf = aFd1mSDKValues.valueOf();
                z2 = true;
            }
            aFd1xSDKValueOf.AFInAppEventParameterName("is_stop_tracking_used", z2);
        }
        int i2 = AFVersionDeclaration + 91;
        afLogForce = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void AFKeystoreWrapper(AFd1mSDK aFd1mSDK) {
        AFVersionDeclaration = (afLogForce + 69) % 128;
        aFd1mSDK.afWarnLog().values();
        int i = afLogForce + 61;
        AFVersionDeclaration = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getSdkVersion() {
        int i = AFVersionDeclaration + 61;
        afLogForce = i % 128;
        if (i % 2 == 0) {
            values().afInfoLog().AFInAppEventType("getSdkVersion", new String[1]);
        } else {
            values().afInfoLog().AFInAppEventType("getSdkVersion", new String[0]);
        }
        return AFd1pSDK.valueOf();
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void onPause(Context context) {
        afLogForce = (AFVersionDeclaration + 15) % 128;
        values().afLogForce().valueOf();
        afLogForce = (AFVersionDeclaration + 71) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void updateServerUninstallToken(Context context, String str) {
        valueOf(context);
        AFf1bSDK aFf1bSDK = new AFf1bSDK(context);
        if (str == null || str.trim().isEmpty()) {
            AFLogger.INSTANCE.w(AFg1jSDK.UNINSTALL, "Firebase Token is either empty or null and was not registered.");
            return;
        }
        AFLogger.INSTANCE.i(AFg1jSDK.UNINSTALL, "Firebase Refreshed Token = ".concat(String.valueOf(str)));
        AFg1ySDK aFg1ySDKValueOf = aFf1bSDK.valueOf();
        if (aFg1ySDKValueOf == null || !str.equals(aFg1ySDKValueOf.AFInAppEventType)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z = aFg1ySDKValueOf == null || jCurrentTimeMillis - aFg1ySDKValueOf.values > TimeUnit.SECONDS.toMillis(2L);
            AFg1ySDK aFg1ySDK = new AFg1ySDK(str, jCurrentTimeMillis, !z);
            aFf1bSDK.AFKeystoreWrapper.valueOf("afUninstallToken", aFg1ySDK.AFInAppEventType);
            aFf1bSDK.AFKeystoreWrapper.AFInAppEventParameterName("afUninstallToken_received_time", aFg1ySDK.values);
            aFf1bSDK.AFKeystoreWrapper.AFInAppEventParameterName("afUninstallToken_queued", aFg1ySDK.AFInAppEventParameterName());
            if (z) {
                AFf1bSDK.AFInAppEventParameterName(str);
            }
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setDebugLog(boolean z) {
        AFLogger.LogLevel logLevel;
        int i = AFVersionDeclaration + 81;
        afLogForce = i % 128;
        if (i % 2 == 0) {
            throw new ArithmeticException();
        }
        if (z) {
            logLevel = AFLogger.LogLevel.DEBUG;
        } else {
            logLevel = AFLogger.LogLevel.NONE;
            AFVersionDeclaration = (afLogForce + 19) % 128;
        }
        setLogLevel(logLevel);
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOaidData(String str) {
        AFVersionDeclaration = (afLogForce + 69) % 128;
        values().afInfoLog().AFInAppEventType("setOaidData", str);
        AFb1qSDK.valueOf = str;
        AFVersionDeclaration = (afLogForce + 49) % 128;
    }

    private static void AFInAppEventParameterName(String str, String str2) {
        afLogForce = (AFVersionDeclaration + 39) % 128;
        AppsFlyerProperties.getInstance().set(str, str2);
        int i = AFVersionDeclaration + 23;
        afLogForce = i % 128;
        if (i % 2 == 0) {
            throw new ArithmeticException();
        }
    }

    private static void values(String str, boolean z) {
        int i = AFVersionDeclaration + 23;
        afLogForce = i % 128;
        if (i % 2 == 0) {
            AppsFlyerProperties.getInstance().set(str, z);
            throw new ArithmeticException();
        }
        AppsFlyerProperties.getInstance().set(str, z);
        int i2 = afLogForce + 85;
        AFVersionDeclaration = i2 % 128;
        if (i2 % 2 != 0) {
            throw new ArithmeticException();
        }
    }

    private static String AFInAppEventType(String str) {
        int i = AFVersionDeclaration + 101;
        afLogForce = i % 128;
        if (i % 2 == 0) {
            AppsFlyerProperties.getInstance().getString(str);
            throw null;
        }
        String string = AppsFlyerProperties.getInstance().getString(str);
        int i2 = AFVersionDeclaration + 103;
        afLogForce = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    private static boolean valueOf(String str) {
        afLogForce = (AFVersionDeclaration + 17) % 128;
        boolean z = AppsFlyerProperties.getInstance().getBoolean(str, false);
        int i = afLogForce + 17;
        AFVersionDeclaration = i % 128;
        if (i % 2 == 0) {
            return z;
        }
        throw new ArithmeticException();
    }

    public final boolean AFInAppEventParameterName() {
        if (valueOf(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID)) {
            afLogForce = (AFVersionDeclaration + 5) % 128;
            if (AFKeystoreWrapper() == null) {
                return true;
            }
        }
        int i = AFVersionDeclaration + 125;
        afLogForce = i % 128;
        if (i % 2 != 0) {
            return false;
        }
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void waitForCustomerUserId(boolean z) {
        AFVersionDeclaration = (afLogForce + 51) % 128;
        AFLogger.afInfoLog("initAfterCustomerUserID: ".concat(String.valueOf(z)), true);
        values(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, z);
        int i = afLogForce + 3;
        AFVersionDeclaration = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCustomerIdAndLogSession(String str, Context context) {
        if (context != null) {
            if (AFInAppEventParameterName()) {
                setCustomerUserId(str);
                StringBuilder sb = new StringBuilder("CustomerUserId set: ");
                sb.append(str);
                sb.append(" - Initializing AppsFlyer Tacking");
                AFLogger.afInfoLog(sb.toString(), true);
                String referrer = AppsFlyerProperties.getInstance().getReferrer(values().valueOf());
                AFKeystoreWrapper(context, AFg1hSDK.setCustomerIdAndLogSession);
                String str2 = values().force().unregisterClient;
                if (referrer == null) {
                    referrer = "";
                }
                if (!(!(context instanceof Activity))) {
                    int i = afLogForce + 15;
                    AFVersionDeclaration = i % 128;
                    if (i % 2 == 0) {
                        ((Activity) context).getIntent();
                        AFVersionDeclaration = (afLogForce + 11) % 128;
                    } else {
                        ((Activity) context).getIntent();
                        throw new ArithmeticException();
                    }
                }
                AFKeystoreWrapper(context, referrer);
                return;
            }
            setCustomerUserId(str);
            AFLogger.afInfoLog("waitForCustomerUserId is false; setting CustomerUserID: ".concat(String.valueOf(str)), true);
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getOutOfStore(Context context) {
        String string = AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.AF_STORE_FROM_API);
        if (string == null) {
            String strAFInAppEventParameterName = AFInAppEventParameterName(context, "AF_STORE");
            if (strAFInAppEventParameterName == null) {
                AFLogger.afInfoLog("No out-of-store value set");
                return null;
            }
            AFVersionDeclaration = (afLogForce + 89) % 128;
            return strAFInAppEventParameterName;
        }
        int i = (afLogForce + 89) % 128;
        AFVersionDeclaration = i;
        afLogForce = (i + 105) % 128;
        return string;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOutOfStore(String str) {
        int i = AFVersionDeclaration + 39;
        int i2 = i % 128;
        afLogForce = i2;
        if (i % 2 == 0) {
            throw new ArithmeticException();
        }
        if (str == null) {
            AFLogger.afWarnLog("Cannot set setOutOfStore with null", true);
            AFVersionDeclaration = (afLogForce + 35) % 128;
            return;
        }
        int i3 = i2 + 119;
        AFVersionDeclaration = i3 % 128;
        if (i3 % 2 != 0) {
            String lowerCase = str.toLowerCase(Locale.getDefault());
            AppsFlyerProperties.getInstance().set(AppsFlyerProperties.AF_STORE_FROM_API, lowerCase);
            AFLogger.afInfoLog("Store API set with value: ".concat(String.valueOf(lowerCase)), false);
        } else {
            String lowerCase2 = str.toLowerCase(Locale.getDefault());
            AppsFlyerProperties.getInstance().set(AppsFlyerProperties.AF_STORE_FROM_API, lowerCase2);
            AFLogger.afInfoLog("Store API set with value: ".concat(String.valueOf(lowerCase2)), true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x004a  */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setAppInviteOneLink(java.lang.String r5) {
        /*
            r4 = this;
            com.appsflyer.internal.AFd1mSDK r0 = r4.values()
            com.appsflyer.internal.AFb1bSDK r0 = r0.afInfoLog()
            java.lang.String[] r1 = new java.lang.String[]{r5}
            java.lang.String r2 = "setAppInviteOneLink"
            r0.AFInAppEventType(r2, r1)
            java.lang.String r0 = "setAppInviteOneLink = "
            java.lang.String r1 = java.lang.String.valueOf(r5)
            java.lang.String r0 = r0.concat(r1)
            com.appsflyer.AFLogger.afInfoLog(r0)
            r0 = 0
            java.lang.String r1 = "oneLinkSlug"
            if (r5 == 0) goto L4a
            int r2 = com.appsflyer.internal.AFb1tSDK.afLogForce
            int r2 = r2 + 9
            int r3 = r2 % 128
            com.appsflyer.internal.AFb1tSDK.AFVersionDeclaration = r3
            int r2 = r2 % 2
            if (r2 != 0) goto L3e
            com.appsflyer.AppsFlyerProperties r2 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r2 = r2.getString(r1)
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L6d
            goto L4a
        L3e:
            com.appsflyer.AppsFlyerProperties r2 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r1 = r2.getString(r1)
            r5.equals(r1)
            throw r0
        L4a:
            com.appsflyer.AppsFlyerProperties r2 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r3 = "onelinkDomain"
            r2.remove(r3)
            com.appsflyer.AppsFlyerProperties r2 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r3 = "onelinkVersion"
            r2.remove(r3)
            com.appsflyer.AppsFlyerProperties r2 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r3 = "onelinkScheme"
            r2.remove(r3)
            int r2 = com.appsflyer.internal.AFb1tSDK.afLogForce
            int r2 = r2 + 55
            int r2 = r2 % 128
            com.appsflyer.internal.AFb1tSDK.AFVersionDeclaration = r2
        L6d:
            AFInAppEventParameterName(r1, r5)
            int r5 = com.appsflyer.internal.AFb1tSDK.AFVersionDeclaration
            int r5 = r5 + 25
            int r1 = r5 % 128
            com.appsflyer.internal.AFb1tSDK.afLogForce = r1
            int r5 = r5 % 2
            if (r5 == 0) goto L7d
            return
        L7d:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1tSDK.setAppInviteOneLink(java.lang.String):void");
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAdditionalData(Map<String, Object> map) {
        int i = AFVersionDeclaration + 11;
        afLogForce = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
        if (map != null) {
            values().afInfoLog().AFInAppEventType("setAdditionalData", map.toString());
            AppsFlyerProperties.getInstance().setCustomData(new JSONObject(map).toString());
            AFVersionDeclaration = (afLogForce + 31) % 128;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendPushNotificationData(Activity activity) {
        long jLongValue;
        if (activity != null && activity.getIntent() != null) {
            AFb1bSDK aFb1bSDKAfInfoLog = values().afInfoLog();
            String localClassName = activity.getLocalClassName();
            StringBuilder sb = new StringBuilder("activity_intent_");
            sb.append(activity.getIntent().toString());
            aFb1bSDKAfInfoLog.AFInAppEventType("sendPushNotificationData", localClassName, sb.toString());
        } else if (activity != null) {
            int i = AFVersionDeclaration + 35;
            afLogForce = i % 128;
            if (i % 2 == 0) {
                AFb1bSDK aFb1bSDKAfInfoLog2 = values().afInfoLog();
                String[] strArr = new String[3];
                strArr[0] = activity.getLocalClassName();
                strArr[1] = "activity_intent_null";
                aFb1bSDKAfInfoLog2.AFInAppEventType("sendPushNotificationData", strArr);
            } else {
                values().afInfoLog().AFInAppEventType("sendPushNotificationData", activity.getLocalClassName(), "activity_intent_null");
            }
        } else {
            values().afInfoLog().AFInAppEventType("sendPushNotificationData", "activity_null");
        }
        AFd1qSDK aFd1qSDKAFLogger$LogLevel = values().AFLogger$LogLevel();
        aFd1qSDKAFLogger$LogLevel.AFInAppEventParameterName = AFKeystoreWrapper(activity);
        if (aFd1qSDKAFLogger$LogLevel.AFInAppEventParameterName != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.AFLogger == null) {
                AFLogger.afInfoLog("pushes: initializing pushes history..");
                this.AFLogger = new ConcurrentHashMap();
                jLongValue = jCurrentTimeMillis;
            } else {
                try {
                    long j = AppsFlyerProperties.getInstance().getLong("pushPayloadMaxAging", 1800000L);
                    jLongValue = jCurrentTimeMillis;
                    for (Long l : this.AFLogger.keySet()) {
                        try {
                            JSONObject jSONObject = new JSONObject(aFd1qSDKAFLogger$LogLevel.AFInAppEventParameterName);
                            JSONObject jSONObject2 = new JSONObject(this.AFLogger.get(l));
                            if (jSONObject.opt("pid").equals(jSONObject2.opt("pid"))) {
                                int i2 = afLogForce + 77;
                                AFVersionDeclaration = i2 % 128;
                                if (i2 % 2 != 0) {
                                    jSONObject.opt(c.c).equals(jSONObject2.opt(c.c));
                                    throw new NullPointerException();
                                }
                                if (jSONObject.opt(c.c).equals(jSONObject2.opt(c.c))) {
                                    StringBuilder sb2 = new StringBuilder("PushNotificationMeasurement: A previous payload with same PID and campaign was already acknowledged! (old: ");
                                    sb2.append(jSONObject2);
                                    sb2.append(", new: ");
                                    sb2.append(jSONObject);
                                    sb2.append(")");
                                    AFLogger.afInfoLog(sb2.toString());
                                    aFd1qSDKAFLogger$LogLevel.AFInAppEventParameterName = null;
                                    return;
                                }
                            }
                            if (jCurrentTimeMillis - l.longValue() > j) {
                                int i3 = AFVersionDeclaration + 21;
                                afLogForce = i3 % 128;
                                if (i3 % 2 == 0) {
                                    this.AFLogger.remove(l);
                                    throw new NullPointerException();
                                }
                                this.AFLogger.remove(l);
                            }
                            if (l.longValue() <= jLongValue) {
                                jLongValue = l.longValue();
                                AFVersionDeclaration = (afLogForce + 81) % 128;
                            }
                        } catch (Throwable th) {
                            th = th;
                            StringBuilder sb3 = new StringBuilder("Error while handling push notification measurement: ");
                            sb3.append(th.getClass().getSimpleName());
                            AFLogger.afErrorLog(sb3.toString(), th);
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    jLongValue = jCurrentTimeMillis;
                }
            }
            if (this.AFLogger.size() == AppsFlyerProperties.getInstance().getInt("pushPayloadHistorySize", 2)) {
                StringBuilder sb4 = new StringBuilder("pushes: removing oldest overflowing push (oldest push:");
                sb4.append(jLongValue);
                sb4.append(")");
                AFLogger.afInfoLog(sb4.toString());
                this.AFLogger.remove(Long.valueOf(jLongValue));
            }
            this.AFLogger.put(Long.valueOf(jCurrentTimeMillis), aFd1qSDKAFLogger$LogLevel.AFInAppEventParameterName);
            start(activity);
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setUserEmails(String... strArr) {
        afLogForce = (AFVersionDeclaration + 69) % 128;
        values().afInfoLog().AFInAppEventType("setUserEmails", strArr);
        setUserEmails(AppsFlyerProperties.EmailsCryptType.NONE, strArr);
        AFVersionDeclaration = (afLogForce + 3) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setUserEmails(AppsFlyerProperties.EmailsCryptType emailsCryptType, String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length + 1);
        arrayList.add(emailsCryptType.toString());
        arrayList.addAll(Arrays.asList(strArr));
        values().afInfoLog().AFInAppEventType("setUserEmails", (String[]) arrayList.toArray(new String[strArr.length + 1]));
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.EMAIL_CRYPT_TYPE, emailsCryptType.getValue());
        HashMap map = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        int length = strArr.length;
        AFVersionDeclaration = (afLogForce + 41) % 128;
        String str = null;
        for (int i = 0; i < length; i++) {
            int i2 = afLogForce + 83;
            AFVersionDeclaration = i2 % 128;
            if (i2 % 2 == 0) {
                String str2 = strArr[i];
                if (AnonymousClass5.values[emailsCryptType.ordinal()] != 2) {
                    arrayList2.add(AFb1lSDK.values(str2));
                    str = "sha256_el_arr";
                } else {
                    arrayList2.add(str2);
                    str = "plain_el_arr";
                }
            } else {
                String str3 = strArr[i];
                int i3 = AnonymousClass5.values[emailsCryptType.ordinal()];
                throw null;
            }
        }
        map.put(str, arrayList2);
        AppsFlyerProperties.getInstance().setUserEmails(new JSONObject(map).toString());
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFb1tSDK$5 */
    static final /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] values;

        static {
            int[] iArr = new int[AppsFlyerProperties.EmailsCryptType.values().length];
            values = iArr;
            try {
                iArr[AppsFlyerProperties.EmailsCryptType.SHA256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                values[AppsFlyerProperties.EmailsCryptType.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCollectAndroidID(boolean z) {
        afLogForce = (AFVersionDeclaration + 29) % 128;
        values().afInfoLog().AFInAppEventType("setCollectAndroidID", String.valueOf(z));
        AFInAppEventParameterName(AppsFlyerProperties.COLLECT_ANDROID_ID, Boolean.toString(z));
        AFInAppEventParameterName(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, Boolean.toString(z));
        int i = AFVersionDeclaration + 41;
        afLogForce = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCollectIMEI(boolean z) {
        AFVersionDeclaration = (afLogForce + 37) % 128;
        values().afInfoLog().AFInAppEventType("setCollectIMEI", String.valueOf(z));
        AFInAppEventParameterName(AppsFlyerProperties.COLLECT_IMEI, Boolean.toString(z));
        AFInAppEventParameterName(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, Boolean.toString(z));
        int i = afLogForce + 1;
        AFVersionDeclaration = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final void setCollectOaid(boolean z) {
        int i = afLogForce + 121;
        AFVersionDeclaration = i % 128;
        if (i % 2 != 0) {
            AFb1bSDK aFb1bSDKAfInfoLog = values().afInfoLog();
            String[] strArr = new String[0];
            strArr[1] = String.valueOf(z);
            aFb1bSDKAfInfoLog.AFInAppEventType("setCollectOaid", strArr);
        } else {
            values().afInfoLog().AFInAppEventType("setCollectOaid", String.valueOf(z));
        }
        AFInAppEventParameterName(AppsFlyerProperties.COLLECT_OAID, Boolean.toString(z));
    }

    public /* synthetic */ void AFInAppEventType(boolean z) {
        int i = afLogForce + 27;
        AFVersionDeclaration = i % 128;
        if (i % 2 != 0) {
            throw new ArithmeticException();
        }
        if (z) {
            values().afErrorLogForExcManagerOnly().AFKeystoreWrapper();
            return;
        }
        values().afErrorLogForExcManagerOnly().values();
        int i2 = afLogForce + 73;
        AFVersionDeclaration = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    public /* synthetic */ void unregisterClient() {
        valueOf(new AFg1aSDK());
        AFVersionDeclaration = (afLogForce + 111) % 128;
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x01d3  */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.appsflyer.AppsFlyerLib init(java.lang.String r11, com.appsflyer.AppsFlyerConversionListener r12, android.content.Context r13) {
        /*
            Method dump skipped, instruction units count: 555
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1tSDK.init(java.lang.String, com.appsflyer.AppsFlyerConversionListener, android.content.Context):com.appsflyer.AppsFlyerLib");
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void enableFacebookDeferredApplinks(boolean z) {
        int i = AFVersionDeclaration + 33;
        afLogForce = i % 128;
        if (i % 2 != 0) {
            values().afRDLog().AFInAppEventType(z);
        } else {
            values().afRDLog().AFInAppEventType(z);
            throw new ArithmeticException();
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(Context context) {
        int i = AFVersionDeclaration + 33;
        afLogForce = i % 128;
        start(context, null);
        if (i % 2 == 0) {
            throw null;
        }
        int i2 = afLogForce + 9;
        AFVersionDeclaration = i2 % 128;
        if (i2 % 2 != 0) {
            throw new ArithmeticException();
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(Context context, String str) {
        int i = AFVersionDeclaration + 125;
        afLogForce = i % 128;
        start(context, str, null);
        if (i % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void start(Context context, String str, AppsFlyerRequestListener appsFlyerRequestListener) {
        int i = afLogForce + 9;
        AFVersionDeclaration = i % 128;
        if (i % 2 != 0) {
            values().afLogForce().AFKeystoreWrapper();
            throw new ArithmeticException();
        }
        if (values().afLogForce().AFKeystoreWrapper()) {
            return;
        }
        if (!this.force) {
            int i2 = afLogForce + 123;
            AFVersionDeclaration = i2 % 128;
            if (i2 % 2 != 0) {
                AFLogger.afWarnLog("ERROR: AppsFlyer SDK is not initialized! The API call 'start()' must be called after the 'init(String, AppsFlyerConversionListener)' API method, which should be called on the Application's onCreate.");
                throw new ArithmeticException();
            }
            AFLogger.afWarnLog("ERROR: AppsFlyer SDK is not initialized! The API call 'start()' must be called after the 'init(String, AppsFlyerConversionListener)' API method, which should be called on the Application's onCreate.");
            if (str == null) {
                if (appsFlyerRequestListener != null) {
                    appsFlyerRequestListener.onError(41, "No dev key");
                    return;
                }
                return;
            }
        }
        valueOf(context);
        AFg1gSDK aFg1gSDKD = values().d();
        aFg1gSDKD.AFKeystoreWrapper(AFa1oSDK.AFInAppEventType(context));
        if (this.i == null) {
            Application applicationValues = AFb1rSDK.values(context);
            if (applicationValues == null) {
                afLogForce = (AFVersionDeclaration + 93) % 128;
                return;
            } else {
                this.i = applicationValues;
                AFVersionDeclaration = (afLogForce + 81) % 128;
            }
        }
        values().afInfoLog().AFInAppEventType("start", str);
        AFLogger aFLogger = AFLogger.INSTANCE;
        AFg1jSDK aFg1jSDK = AFg1jSDK.GENERAL;
        String str2 = AFInAppEventParameterName;
        aFLogger.i(aFg1jSDK, String.format("Starting AppsFlyer: (v%s.%s)", "6.12.6", str2));
        AFLogger aFLogger2 = AFLogger.INSTANCE;
        AFg1jSDK aFg1jSDK2 = AFg1jSDK.GENERAL;
        StringBuilder sb = new StringBuilder("Build Number: ");
        sb.append(str2);
        aFLogger2.i(aFg1jSDK2, sb.toString());
        AppsFlyerProperties.getInstance().loadProperties(values().valueOf());
        if (!TextUtils.isEmpty(str)) {
            values().force().unregisterClient = str;
            AFb1hSDK.AFKeystoreWrapper(str);
        } else if (TextUtils.isEmpty(values().force().unregisterClient)) {
            afLogForce = (AFVersionDeclaration + 53) % 128;
            AFLogger.afWarnLog("ERROR: AppsFlyer SDK is not initialized! You must provide AppsFlyer Dev-Key either in the 'init' API method (should be called on Application's onCreate),or in the start() API (should be called on Activity's onCreate).");
            if (appsFlyerRequestListener != null) {
                appsFlyerRequestListener.onError(41, "No dev key");
                return;
            }
            return;
        }
        values().registerClient().valueOf(AFLogger());
        e();
        AFInAppEventType(this.i.getBaseContext());
        values().afRDLog().AFInAppEventType();
        this.v.afLogForce().valueOf(context, new AFd1uSDK.AFa1tSDK() { // from class: com.appsflyer.internal.AFb1tSDK.2
            private /* synthetic */ AppsFlyerRequestListener AFKeystoreWrapper;
            private /* synthetic */ AFg1gSDK valueOf;

            AnonymousClass2(AFg1gSDK aFg1gSDKD2, AppsFlyerRequestListener appsFlyerRequestListener2) {
                aFg1gSDK = aFg1gSDKD2;
                appsFlyerRequestListener = appsFlyerRequestListener2;
            }

            @Override // com.appsflyer.internal.AFd1uSDK.AFa1tSDK
            public final void values(AFg1fSDK aFg1fSDK) {
                aFg1gSDK.AFInAppEventParameterName();
                AFd1mSDK aFd1mSDKValues = AFb1tSDK.this.values();
                aFd1mSDKValues.registerClient().valueOf(AFb1tSDK.valueOf(AFb1tSDK.this));
                AFb1tSDK.AFKeystoreWrapper(AFb1tSDK.this);
                int iAFKeystoreWrapper = aFd1mSDKValues.values().valueOf.AFKeystoreWrapper("appsFlyerCount", 0);
                AFLogger.afInfoLog("onBecameForeground");
                if (iAFKeystoreWrapper < 2) {
                    AFb1tSDK.this.values().e().valueOf();
                }
                AFh1xSDK aFh1xSDK = new AFh1xSDK();
                if (aFg1fSDK != null) {
                    AFb1tSDK.this.values().afVerboseLog().valueOf(AFc1kSDK.AFInAppEventParameterName(aFh1xSDK), aFg1fSDK.values, aFd1mSDKValues.v().AFKeystoreWrapper);
                }
                AFb1tSDK aFb1tSDK = AFb1tSDK.this;
                aFh1xSDK.valueOf = appsFlyerRequestListener;
                aFb1tSDK.valueOf(aFh1xSDK, aFg1fSDK);
            }

            @Override // com.appsflyer.internal.AFd1uSDK.AFa1tSDK
            public final void AFInAppEventParameterName() {
                Context context2 = AFb1tSDK.this.values().v().AFKeystoreWrapper;
                AFLogger.afInfoLog("onBecameBackground");
                AFg1gSDK aFg1gSDK = aFg1gSDK;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (aFg1gSDK.e != 0) {
                    long j = jCurrentTimeMillis - aFg1gSDK.e;
                    if (j > 0 && j < 1000) {
                        j = 1000;
                    }
                    aFg1gSDK.force = TimeUnit.MILLISECONDS.toSeconds(j);
                    aFg1gSDK.valueOf.AFInAppEventParameterName("prev_session_dur", aFg1gSDK.force);
                } else {
                    AFLogger.afInfoLog("Metrics: fg ts is missing");
                }
                AFLogger.afInfoLog("callStatsBackground background call");
                AFb1tSDK.this.values().onInstallConversionFailureNative().AFInAppEventParameterName();
                AFb1bSDK aFb1bSDKAfInfoLog = AFb1tSDK.this.values().afInfoLog();
                if (aFb1bSDKAfInfoLog.d()) {
                    aFb1bSDKAfInfoLog.AFInAppEventParameterName();
                    if (context2 != null && !AppsFlyerLib.getInstance().isStopped()) {
                        aFb1bSDKAfInfoLog.AFInAppEventType(context2.getPackageName(), context2.getPackageManager());
                    }
                    aFb1bSDKAfInfoLog.AFKeystoreWrapper();
                } else {
                    AFLogger.afDebugLog("RD status is OFF");
                }
                AFb1tSDK.this.values().e().AFInAppEventParameterName();
                AFb1tSDK.this.values().init().AFInAppEventType();
            }
        });
        int i3 = AFVersionDeclaration + 23;
        afLogForce = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFb1tSDK$2 */
    final class AnonymousClass2 implements AFd1uSDK.AFa1tSDK {
        private /* synthetic */ AppsFlyerRequestListener AFKeystoreWrapper;
        private /* synthetic */ AFg1gSDK valueOf;

        AnonymousClass2(AFg1gSDK aFg1gSDKD2, AppsFlyerRequestListener appsFlyerRequestListener2) {
            aFg1gSDK = aFg1gSDKD2;
            appsFlyerRequestListener = appsFlyerRequestListener2;
        }

        @Override // com.appsflyer.internal.AFd1uSDK.AFa1tSDK
        public final void values(AFg1fSDK aFg1fSDK) {
            aFg1gSDK.AFInAppEventParameterName();
            AFd1mSDK aFd1mSDKValues = AFb1tSDK.this.values();
            aFd1mSDKValues.registerClient().valueOf(AFb1tSDK.valueOf(AFb1tSDK.this));
            AFb1tSDK.AFKeystoreWrapper(AFb1tSDK.this);
            int iAFKeystoreWrapper = aFd1mSDKValues.values().valueOf.AFKeystoreWrapper("appsFlyerCount", 0);
            AFLogger.afInfoLog("onBecameForeground");
            if (iAFKeystoreWrapper < 2) {
                AFb1tSDK.this.values().e().valueOf();
            }
            AFh1xSDK aFh1xSDK = new AFh1xSDK();
            if (aFg1fSDK != null) {
                AFb1tSDK.this.values().afVerboseLog().valueOf(AFc1kSDK.AFInAppEventParameterName(aFh1xSDK), aFg1fSDK.values, aFd1mSDKValues.v().AFKeystoreWrapper);
            }
            AFb1tSDK aFb1tSDK = AFb1tSDK.this;
            aFh1xSDK.valueOf = appsFlyerRequestListener;
            aFb1tSDK.valueOf(aFh1xSDK, aFg1fSDK);
        }

        @Override // com.appsflyer.internal.AFd1uSDK.AFa1tSDK
        public final void AFInAppEventParameterName() {
            Context context2 = AFb1tSDK.this.values().v().AFKeystoreWrapper;
            AFLogger.afInfoLog("onBecameBackground");
            AFg1gSDK aFg1gSDK = aFg1gSDK;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (aFg1gSDK.e != 0) {
                long j = jCurrentTimeMillis - aFg1gSDK.e;
                if (j > 0 && j < 1000) {
                    j = 1000;
                }
                aFg1gSDK.force = TimeUnit.MILLISECONDS.toSeconds(j);
                aFg1gSDK.valueOf.AFInAppEventParameterName("prev_session_dur", aFg1gSDK.force);
            } else {
                AFLogger.afInfoLog("Metrics: fg ts is missing");
            }
            AFLogger.afInfoLog("callStatsBackground background call");
            AFb1tSDK.this.values().onInstallConversionFailureNative().AFInAppEventParameterName();
            AFb1bSDK aFb1bSDKAfInfoLog = AFb1tSDK.this.values().afInfoLog();
            if (aFb1bSDKAfInfoLog.d()) {
                aFb1bSDKAfInfoLog.AFInAppEventParameterName();
                if (context2 != null && !AppsFlyerLib.getInstance().isStopped()) {
                    aFb1bSDKAfInfoLog.AFInAppEventType(context2.getPackageName(), context2.getPackageManager());
                }
                aFb1bSDKAfInfoLog.AFKeystoreWrapper();
            } else {
                AFLogger.afDebugLog("RD status is OFF");
            }
            AFb1tSDK.this.values().e().AFInAppEventParameterName();
            AFb1tSDK.this.values().init().AFInAppEventType();
        }
    }

    private static void AFInAppEventType(Context context) {
        afLogForce = (AFVersionDeclaration + 95) % 128;
        try {
            if ((context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.flags & 32768) == 0) {
                AFVersionDeclaration = (afLogForce + 95) % 128;
            } else {
                afLogForce = (AFVersionDeclaration + 97) % 128;
                AFLogger.INSTANCE.i(AFg1jSDK.GENERAL, "appsflyer_backup_rules.xml detected, using AppsFlyer defined backup rules for AppsFlyer SDK data", true);
            }
        } catch (Exception e) {
            AFLogger.INSTANCE.e(AFg1jSDK.GENERAL, "checkBackupRules Exception", e, false, false);
            AFLogger.INSTANCE.v(AFg1jSDK.GENERAL, "checkBackupRules Exception: ".concat(String.valueOf(e)));
        }
    }

    public static String AFKeystoreWrapper() {
        afLogForce = (AFVersionDeclaration + 37) % 128;
        String strAFInAppEventType = AFInAppEventType(AppsFlyerProperties.APP_USER_ID);
        int i = AFVersionDeclaration + 109;
        afLogForce = i % 128;
        if (i % 2 != 0) {
            return strAFInAppEventType;
        }
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCustomerUserId(String str) {
        afLogForce = (AFVersionDeclaration + 119) % 128;
        values().afInfoLog().AFInAppEventType("setCustomerUserId", str);
        AFLogger.afInfoLog("setCustomerUserId = ".concat(String.valueOf(str)));
        AFInAppEventParameterName(AppsFlyerProperties.APP_USER_ID, str);
        values(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, false);
        int i = AFVersionDeclaration + 5;
        afLogForce = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAppId(String str) {
        afLogForce = (AFVersionDeclaration + 59) % 128;
        values().afInfoLog().AFInAppEventType("setAppId", str);
        AFInAppEventParameterName(AppsFlyerProperties.APP_ID, str);
        int i = AFVersionDeclaration + 61;
        afLogForce = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setExtension(String str) {
        afLogForce = (AFVersionDeclaration + 121) % 128;
        values().afInfoLog().AFInAppEventType("setExtension", str);
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.EXTENSION, str);
        int i = afLogForce + 91;
        AFVersionDeclaration = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setIsUpdate(boolean z) {
        int i = afLogForce + 73;
        AFVersionDeclaration = i % 128;
        if (i % 2 != 0) {
            AFb1bSDK aFb1bSDKAfInfoLog = values().afInfoLog();
            String[] strArr = new String[0];
            strArr[1] = String.valueOf(z);
            aFb1bSDKAfInfoLog.AFInAppEventType("setIsUpdate", strArr);
        } else {
            values().afInfoLog().AFInAppEventType("setIsUpdate", String.valueOf(z));
        }
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.IS_UPDATE, z);
        afLogForce = (AFVersionDeclaration + 59) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setCurrencyCode(String str) {
        int i = afLogForce + 87;
        AFVersionDeclaration = i % 128;
        if (i % 2 != 0) {
            AFb1bSDK aFb1bSDKAfInfoLog = values().afInfoLog();
            String[] strArr = new String[0];
            strArr[1] = str;
            aFb1bSDKAfInfoLog.AFInAppEventType("setCurrencyCode", strArr);
        } else {
            values().afInfoLog().AFInAppEventType("setCurrencyCode", str);
        }
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.CURRENCY_CODE, str);
        int i2 = AFVersionDeclaration + 3;
        afLogForce = i2 % 128;
        if (i2 % 2 == 0) {
            throw new ArithmeticException();
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logLocation(Context context, double d, double d2) {
        values().afInfoLog().AFInAppEventType("logLocation", String.valueOf(d), String.valueOf(d2));
        HashMap map = new HashMap();
        map.put(AFInAppEventParameterName.LONGITUDE, Double.toString(d2));
        map.put(AFInAppEventParameterName.LATITUDE, Double.toString(d));
        values(context, AFInAppEventType.LOCATION_COORDINATES, map);
        afLogForce = (AFVersionDeclaration + 21) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logSession(Context context) {
        afLogForce = (AFVersionDeclaration + 125) % 128;
        values().afInfoLog().AFInAppEventType("logSession", new String[0]);
        values().afInfoLog().AFInAppEventType();
        AFKeystoreWrapper(context, AFg1hSDK.logSession);
        values(context, null, null);
        afLogForce = (AFVersionDeclaration + 43) % 128;
    }

    private void AFKeystoreWrapper(Context context, AFg1hSDK aFg1hSDK) {
        valueOf(context);
        AFg1gSDK aFg1gSDKD = values().d();
        AFg1iSDK aFg1iSDKAFInAppEventType = AFa1oSDK.AFInAppEventType(context);
        if (!(!aFg1gSDKD.AFKeystoreWrapper())) {
            int i = afLogForce + 41;
            AFVersionDeclaration = i % 128;
            if (i % 2 == 0) {
                aFg1gSDKD.AFKeystoreWrapper.put("api_name", aFg1hSDK.toString());
                aFg1gSDKD.AFKeystoreWrapper(aFg1iSDKAFInAppEventType);
            } else {
                aFg1gSDKD.AFKeystoreWrapper.put("api_name", aFg1hSDK.toString());
                aFg1gSDKD.AFKeystoreWrapper(aFg1iSDKAFInAppEventType);
                throw null;
            }
        }
        aFg1gSDKD.AFInAppEventParameterName();
        AFVersionDeclaration = (afLogForce + 123) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendAdRevenue(Context context, Map<String, Object> map) {
        int iAFInAppEventParameterName = AFInAppEventParameterName(values(context));
        HashMap map2 = new HashMap();
        map2.put("ad_network", map);
        map2.put("adrevenue_counter", Integer.valueOf(iAFInAppEventParameterName));
        AFKeystoreWrapper(context, map2, new AFg1eSDK());
        int i = afLogForce + 119;
        AFVersionDeclaration = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendAdImpression(Context context, Map<String, Object> map) {
        int iValues = values(values(context));
        HashMap map2 = new HashMap();
        map2.put("ad_network", map);
        map2.put("adimpression_counter", Integer.valueOf(iValues));
        AFKeystoreWrapper(context, map2, new AFg1dSDK());
        afLogForce = (AFVersionDeclaration + 37) % 128;
    }

    private void AFKeystoreWrapper(Context context, Map<String, Object> map, AFa1rSDK aFa1rSDK) {
        AFVersionDeclaration = (afLogForce + 83) % 128;
        valueOf(context);
        aFa1rSDK.values((Map<String, ?>) map);
        valueOf(aFa1rSDK, d(context));
        int i = AFVersionDeclaration + 123;
        afLogForce = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logEvent(Context context, String str, Map<String, Object> map) {
        afLogForce = (AFVersionDeclaration + 55) % 128;
        logEvent(context, str, map, null);
        int i = afLogForce + 5;
        AFVersionDeclaration = i % 128;
        if (i % 2 != 0) {
            throw new ArithmeticException();
        }
    }

    private AFg1fSDK d(Context context) {
        int i = AFVersionDeclaration;
        afLogForce = (i + 49) % 128;
        if (context instanceof Activity) {
            return new AFg1fSDK((Activity) context, values().AFVersionDeclaration());
        }
        int i2 = i + 101;
        afLogForce = i2 % 128;
        if (i2 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private void values(Context context, String str, Map<String, Object> map) {
        AFh1ySDK aFh1ySDK = new AFh1ySDK();
        aFh1ySDK.e = str;
        aFh1ySDK.AFInAppEventType = map;
        valueOf(aFh1ySDK, d(context));
        afLogForce = (AFVersionDeclaration + 121) % 128;
    }

    final void valueOf(AFa1rSDK aFa1rSDK, AFg1fSDK aFg1fSDK) {
        AFInAppEventParameterName(aFa1rSDK, aFg1fSDK);
        if (values().force().unregisterClient != null) {
            String referrer = AppsFlyerProperties.getInstance().getReferrer(values().valueOf());
            if (referrer == null) {
                afLogForce = (AFVersionDeclaration + 25) % 128;
                referrer = "";
            }
            aFa1rSDK.d = referrer;
            values(aFa1rSDK);
            return;
        }
        AFLogger.afWarnLog("[LogEvent/Launch] AppsFlyer's SDK cannot send any event without providing DevKey.");
        AppsFlyerRequestListener appsFlyerRequestListener = aFa1rSDK.valueOf;
        if (appsFlyerRequestListener != null) {
            afLogForce = (AFVersionDeclaration + 115) % 128;
            appsFlyerRequestListener.onError(41, "No dev key");
            AFVersionDeclaration = (afLogForce + 29) % 128;
        }
        int i = afLogForce + 69;
        AFVersionDeclaration = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void anonymizeUser(boolean z) {
        int i = afLogForce + 81;
        AFVersionDeclaration = i % 128;
        if (i % 2 != 0) {
            AFb1bSDK aFb1bSDKAfInfoLog = values().afInfoLog();
            String[] strArr = new String[0];
            strArr[0] = String.valueOf(z);
            aFb1bSDKAfInfoLog.AFInAppEventType("anonymizeUser", strArr);
        } else {
            values().afInfoLog().AFInAppEventType("anonymizeUser", String.valueOf(z));
        }
        AppsFlyerProperties.getInstance().set(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, z);
        int i2 = afLogForce + 39;
        AFVersionDeclaration = i2 % 128;
        if (i2 % 2 != 0) {
            throw new ArithmeticException();
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void registerConversionListener(Context context, AppsFlyerConversionListener appsFlyerConversionListener) {
        afLogForce = (AFVersionDeclaration + 105) % 128;
        values().afInfoLog().AFInAppEventType("registerConversionListener", new String[0]);
        AFInAppEventType(appsFlyerConversionListener);
        int i = AFVersionDeclaration + 73;
        afLogForce = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private void AFInAppEventType(AppsFlyerConversionListener appsFlyerConversionListener) {
        int i = afLogForce + 83;
        AFVersionDeclaration = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
        if (appsFlyerConversionListener == null) {
            return;
        }
        this.valueOf = appsFlyerConversionListener;
        afLogForce = (AFVersionDeclaration + 35) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void unregisterConversionListener() {
        AFVersionDeclaration = (afLogForce + 89) % 128;
        values().afInfoLog().AFInAppEventType("unregisterConversionListener", new String[0]);
        this.valueOf = null;
        afLogForce = (AFVersionDeclaration + 15) % 128;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0021, code lost:
    
        if (r5 == null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0034, code lost:
    
        if (r5 == null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0036, code lost:
    
        com.appsflyer.AFLogger.afDebugLog("registerValidatorListener null listener");
        r4 = com.appsflyer.internal.AFb1tSDK.AFVersionDeclaration + 103;
        com.appsflyer.internal.AFb1tSDK.afLogForce = r4 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0045, code lost:
    
        if ((r4 % 2) == 0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0047, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0049, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x004a, code lost:
    
        com.appsflyer.internal.AFb1tSDK.AFKeystoreWrapper = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x004c, code lost:
    
        return;
     */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void registerValidatorListener(android.content.Context r4, com.appsflyer.AppsFlyerInAppPurchaseValidatorListener r5) {
        /*
            r3 = this;
            int r4 = com.appsflyer.internal.AFb1tSDK.AFVersionDeclaration
            int r4 = r4 + 1
            int r0 = r4 % 128
            com.appsflyer.internal.AFb1tSDK.afLogForce = r0
            int r4 = r4 % 2
            java.lang.String r0 = "registerValidatorListener called"
            r1 = 0
            java.lang.String r2 = "registerValidatorListener"
            if (r4 != 0) goto L24
            com.appsflyer.internal.AFd1mSDK r4 = r3.values()
            com.appsflyer.internal.AFb1bSDK r4 = r4.afInfoLog()
            java.lang.String[] r1 = new java.lang.String[r1]
            r4.AFInAppEventType(r2, r1)
            com.appsflyer.AFLogger.afDebugLog(r0)
            if (r5 != 0) goto L4a
            goto L36
        L24:
            com.appsflyer.internal.AFd1mSDK r4 = r3.values()
            com.appsflyer.internal.AFb1bSDK r4 = r4.afInfoLog()
            java.lang.String[] r1 = new java.lang.String[r1]
            r4.AFInAppEventType(r2, r1)
            com.appsflyer.AFLogger.afDebugLog(r0)
            if (r5 != 0) goto L4a
        L36:
            java.lang.String r4 = "registerValidatorListener null listener"
            com.appsflyer.AFLogger.afDebugLog(r4)
            int r4 = com.appsflyer.internal.AFb1tSDK.AFVersionDeclaration
            int r4 = r4 + 103
            int r5 = r4 % 128
            com.appsflyer.internal.AFb1tSDK.afLogForce = r5
            int r4 = r4 % 2
            if (r4 == 0) goto L48
            return
        L48:
            r4 = 0
            throw r4
        L4a:
            com.appsflyer.internal.AFb1tSDK.AFKeystoreWrapper = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1tSDK.registerValidatorListener(android.content.Context, com.appsflyer.AppsFlyerInAppPurchaseValidatorListener):void");
    }

    public static String valueOf(SimpleDateFormat simpleDateFormat, long j) {
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        String str = simpleDateFormat.format(new Date(j));
        int i = afLogForce + 105;
        AFVersionDeclaration = i % 128;
        if (i % 2 == 0) {
            return str;
        }
        throw null;
    }

    private void AFKeystoreWrapper(Context context, String str) {
        AFh1xSDK aFh1xSDK = new AFh1xSDK();
        valueOf(context);
        aFh1xSDK.e = null;
        aFh1xSDK.AFInAppEventType = null;
        aFh1xSDK.d = str;
        aFh1xSDK.values = null;
        values(aFh1xSDK);
        AFVersionDeclaration = (afLogForce + 37) % 128;
    }

    private void values(AFa1rSDK aFa1rSDK) {
        boolean z;
        int i = afLogForce + 105;
        AFVersionDeclaration = i % 128;
        if (i % 2 != 0) {
            String str = aFa1rSDK.e;
            throw null;
        }
        if (aFa1rSDK.e == null) {
            afLogForce = (AFVersionDeclaration + 37) % 128;
            z = true;
        } else {
            z = false;
        }
        if (AFInAppEventParameterName()) {
            AFLogger.afInfoLog("CustomerUserId not set, reporting is disabled", true);
            return;
        }
        if (z) {
            if (!AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.LAUNCH_PROTECT_ENABLED, true)) {
                AFLogger.afInfoLog("Allowing multiple launches within a 5 second time window.");
            } else if (registerClient()) {
                AppsFlyerRequestListener appsFlyerRequestListener = aFa1rSDK.valueOf;
                if (appsFlyerRequestListener != null) {
                    AFVersionDeclaration = (afLogForce + 85) % 128;
                    appsFlyerRequestListener.onError(10, "Event timeout. Check 'minTimeBetweenSessions' param");
                    return;
                }
                return;
            }
            this.registerClient = System.currentTimeMillis();
        }
        AFi1iSDK.AFInAppEventParameterName(values().AFInAppEventType(), new AFa1tSDK(this, aFa1rSDK, (byte) 0), 0L, TimeUnit.MILLISECONDS);
    }

    private boolean registerClient() {
        if (this.registerClient > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.registerClient;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss.SSS Z", Locale.US);
            String strValueOf = valueOf(simpleDateFormat, this.registerClient);
            String strValueOf2 = valueOf(simpleDateFormat, this.e);
            if (jCurrentTimeMillis < this.d && !isStopped()) {
                AFLogger.afInfoLog(String.format(Locale.US, "Last Launch attempt: %s;\nLast successful Launch event: %s;\nThis launch is blocked: %s ms < %s ms", strValueOf, strValueOf2, Long.valueOf(jCurrentTimeMillis), Long.valueOf(this.d)));
                return true;
            }
            if (!isStopped()) {
                AFLogger.afInfoLog(String.format(Locale.US, "Last Launch attempt: %s;\nLast successful Launch event: %s;\nSending launch (+%s ms)", strValueOf, strValueOf2, Long.valueOf(jCurrentTimeMillis)));
            }
        } else if (!isStopped()) {
            afLogForce = (AFVersionDeclaration + 97) % 128;
            AFLogger.afInfoLog("Sending first launch for this session!");
        }
        int i = afLogForce + 19;
        AFVersionDeclaration = i % 128;
        if (i % 2 == 0) {
            return false;
        }
        throw new ArithmeticException();
    }

    private void AFInAppEventParameterName(String str) {
        AFa1rSDK aFa1rSDKAFInAppEventParameterName = new AFg1bSDK().AFInAppEventParameterName(values().values().valueOf.AFKeystoreWrapper("appsFlyerCount", 0));
        aFa1rSDKAFInAppEventParameterName.d = str;
        if (str != null) {
            int i = AFVersionDeclaration + 113;
            afLogForce = i % 128;
            if (i % 2 != 0 ? str.length() > 5 : str.length() > 2) {
                int i2 = AFVersionDeclaration + 43;
                afLogForce = i2 % 128;
                if (i2 % 2 != 0) {
                    if (values().w().valueOf(aFa1rSDKAFInAppEventParameterName)) {
                        AFi1iSDK.AFInAppEventParameterName(values().AFInAppEventType(), new AFa1tSDK(this, aFa1rSDKAFInAppEventParameterName, (byte) 0), 5L, TimeUnit.MILLISECONDS);
                    }
                } else {
                    values().w().valueOf(aFa1rSDKAFInAppEventParameterName);
                    throw null;
                }
            }
        }
        afLogForce = (AFVersionDeclaration + 117) % 128;
    }

    private void valueOf(AFa1rSDK aFa1rSDK) {
        String strAFKeystoreWrapper;
        long j;
        Context context = values().v().AFKeystoreWrapper;
        if (context == null) {
            AFLogger.afDebugLog("sendWithEvent - got null context. skipping event/launch.");
            return;
        }
        String str = values().force().unregisterClient;
        if (str == null || str.length() == 0) {
            AFLogger.afInfoLog("AppsFlyer dev key is missing!!! Please use  AppsFlyerLib.getInstance().setAppsFlyerKey(...) to set it. ");
            AFLogger.afInfoLog("AppsFlyer will not track this event.");
            return;
        }
        AFd1xSDK aFd1xSDKValues = values(context);
        AppsFlyerProperties.getInstance().saveProperties(aFd1xSDKValues);
        if (!values().force().AFInAppEventType()) {
            StringBuilder sb = new StringBuilder("sendWithEvent from activity: ");
            sb.append(context.getClass().getName());
            AFLogger.afInfoLog(sb.toString());
        }
        boolean zAFInAppEventParameterName = aFa1rSDK.AFInAppEventParameterName();
        Map<String, ?> mapAFKeystoreWrapper = AFKeystoreWrapper(aFa1rSDK);
        AppsFlyerRequestListener appsFlyerRequestListener = aFa1rSDK.valueOf;
        String str2 = (String) mapAFKeystoreWrapper.get("appsflyerKey");
        if (str2 != null) {
            AFVersionDeclaration = (afLogForce + 35) % 128;
            if (str2.length() != 0) {
                if (!isStopped()) {
                    AFLogger.afInfoLog("AppsFlyerLib.sendWithEvent");
                }
                int i = 0;
                int iValueOf = valueOf(aFd1xSDKValues, false);
                AFi1fSDK aFi1fSDK = new AFi1fSDK(values().values());
                Intrinsics.checkNotNullParameter(aFa1rSDK, "");
                boolean zAFInAppEventParameterName2 = aFa1rSDK.AFInAppEventParameterName();
                boolean z = aFa1rSDK instanceof AFg1eSDK;
                boolean z2 = aFa1rSDK instanceof AFg1dSDK;
                boolean z3 = aFa1rSDK instanceof AFg1bSDK;
                if ((aFa1rSDK instanceof AFg1aSDK) || z3) {
                    strAFKeystoreWrapper = aFi1fSDK.AFKeystoreWrapper.AFKeystoreWrapper(AFi1fSDK.values);
                } else if (z2) {
                    strAFKeystoreWrapper = aFi1fSDK.AFKeystoreWrapper.AFKeystoreWrapper(AFi1fSDK.valueOf);
                } else if (z) {
                    AFVersionDeclaration = (afLogForce + 25) % 128;
                    strAFKeystoreWrapper = aFi1fSDK.AFKeystoreWrapper.AFKeystoreWrapper(AFi1fSDK.AFKeystoreWrapper);
                } else if (zAFInAppEventParameterName2) {
                    int i2 = AFVersionDeclaration + 73;
                    afLogForce = i2 % 128;
                    strAFKeystoreWrapper = (i2 % 2 != 0 ? aFi1fSDK.valueOf.valueOf.AFKeystoreWrapper("appsFlyerCount", 0) >= 2 : aFi1fSDK.valueOf.valueOf.AFKeystoreWrapper("appsFlyerCount", 1) >= 2) ? aFi1fSDK.AFKeystoreWrapper.AFKeystoreWrapper(AFi1fSDK.AFLogger) : aFi1fSDK.AFKeystoreWrapper.AFKeystoreWrapper(AFi1fSDK.unregisterClient);
                } else {
                    strAFKeystoreWrapper = aFi1fSDK.AFKeystoreWrapper.AFKeystoreWrapper(AFi1fSDK.d);
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strAFKeystoreWrapper);
                sb2.append(aFi1fSDK.valueOf.AFInAppEventParameterName.AFKeystoreWrapper.getPackageName());
                String strAFInAppEventType = aFi1fSDK.AFInAppEventType(AFi1fSDK.valueOf(sb2.toString(), z));
                valueOf(mapAFKeystoreWrapper);
                AFc1rSDK aFc1rSDK = new AFc1rSDK(values(), aFa1rSDK.values(strAFInAppEventType).values(mapAFKeystoreWrapper).AFInAppEventParameterName(iValueOf), values().afRDLog().valueOf());
                if (zAFInAppEventParameterName) {
                    AFi1pSDK[] aFi1pSDKArrD = d();
                    int length = aFi1pSDKArrD.length;
                    int i3 = 0;
                    while (i < length) {
                        int i4 = afLogForce + 7;
                        AFVersionDeclaration = i4 % 128;
                        if (i4 % 2 != 0) {
                            AFi1pSDK.AFa1tSDK aFa1tSDK = aFi1pSDKArrD[i].registerClient;
                            AFi1pSDK.AFa1tSDK aFa1tSDK2 = AFi1pSDK.AFa1tSDK.STARTED;
                            throw null;
                        }
                        AFi1pSDK aFi1pSDK = aFi1pSDKArrD[i];
                        if (aFi1pSDK.registerClient == AFi1pSDK.AFa1tSDK.STARTED) {
                            StringBuilder sb3 = new StringBuilder("Failed to get ");
                            sb3.append(aFi1pSDK.AFInAppEventType);
                            sb3.append(" referrer, wait ...");
                            AFLogger.afDebugLog(sb3.toString());
                            i3 = 1;
                        }
                        i++;
                    }
                    if (values().afRDLog().values()) {
                        AFLogger.afDebugLog("fetching Facebook deferred AppLink data, wait ...");
                        i = 1;
                    } else {
                        i = i3;
                    }
                    if (values().force().AFKeystoreWrapper()) {
                        afLogForce = (AFVersionDeclaration + 65) % 128;
                        i = 1;
                    }
                }
                ScheduledExecutorService scheduledExecutorServiceAFInAppEventType = values().AFInAppEventType();
                if (i != 0) {
                    int i5 = afLogForce + 73;
                    AFVersionDeclaration = i5 % 128;
                    if (i5 % 2 != 0) {
                        throw null;
                    }
                    j = 500;
                } else {
                    j = 0;
                }
                AFi1iSDK.AFInAppEventParameterName(scheduledExecutorServiceAFInAppEventType, aFc1rSDK, j, TimeUnit.MILLISECONDS);
                return;
            }
        }
        AFLogger.afDebugLog("Not sending data yet, waiting for dev key");
        if (appsFlyerRequestListener != null) {
            appsFlyerRequestListener.onError(41, "No dev key");
        }
    }

    private void valueOf(Map<String, Object> map) {
        if (!AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, false)) {
            int i = AFVersionDeclaration + 109;
            afLogForce = i % 128;
            if (i % 2 == 0) {
                if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, true)) {
                    return;
                }
            } else if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false)) {
                return;
            }
            if (map.get("advertiserId") != null) {
                int i2 = AFVersionDeclaration + 117;
                afLogForce = i2 % 128;
                try {
                    if (i2 % 2 == 0) {
                        AFc1vSDK.AFKeystoreWrapper(values().AFLogger$LogLevel().values);
                        throw null;
                    }
                    if (AFc1vSDK.AFKeystoreWrapper(values().AFLogger$LogLevel().values)) {
                        AFVersionDeclaration = (afLogForce + 93) % 128;
                        if (map.remove("android_id") != null) {
                            AFLogger.afInfoLog("validateGaidAndIMEI :: removing: android_id");
                        }
                    }
                    if (!AFc1vSDK.AFKeystoreWrapper(values().force().AFLogger) || map.remove("imei") == null) {
                        return;
                    }
                    AFLogger.afInfoLog("validateGaidAndIMEI :: removing: imei");
                } catch (Exception e) {
                    AFLogger.afErrorLog("failed to remove IMEI or AndroidID key from params; ", e);
                }
            }
        }
    }

    final Map<String, Object> AFKeystoreWrapper(AFa1rSDK aFa1rSDK) {
        final Context context = values().v().AFKeystoreWrapper;
        AFd1xSDK aFd1xSDKValues = values(context);
        AFg1sSDK aFg1sSDKUnregisterClient = values().unregisterClient();
        AFd1qSDK aFd1qSDKAFLogger$LogLevel = values().AFLogger$LogLevel();
        boolean zAFInAppEventParameterName = aFa1rSDK.AFInAppEventParameterName();
        Map<String, Object> map = aFa1rSDK.AFKeystoreWrapper;
        AFb1qSDK.values(context, map);
        Boolean bool = AFb1qSDK.AFKeystoreWrapper;
        if (bool != null) {
            int i = afLogForce + 93;
            AFVersionDeclaration = i % 128;
            if (i % 2 != 0) {
                throw new ArithmeticException();
            }
            if (!bool.booleanValue()) {
                AFInAppEventParameterName(map).put("ad_ids_disabled", Boolean.TRUE);
                afLogForce = (AFVersionDeclaration + 75) % 128;
            }
        }
        long time = new Date().getTime();
        boolean z = false;
        Object[] objArr = new Object[1];
        a("൦\u05cc③Ᏻ↳⏺\ud809椵台\ude9f㭵퇓", KeyEvent.normalizeMetaState(0) + 12, objArr);
        map.put(((String) objArr[0]).intern(), Long.toString(time));
        try {
            if (isStopped()) {
                AFLogger.afInfoLog("Reporting has been stopped");
            } else {
                StringBuilder sb = new StringBuilder("******* sendTrackingWithEvent: ");
                sb.append(zAFInAppEventParameterName ? "Launch" : aFa1rSDK.e);
                AFLogger.afInfoLog(sb.toString());
            }
            unregisterClient(context);
            aFg1sSDKUnregisterClient.valueOf(aFa1rSDK);
            aFg1sSDKUnregisterClient.values(map, isPreInstalledApp(context), new Function0() { // from class: com.appsflyer.internal.AFb1tSDK$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.f$0.e(context);
                }
            });
            if (!(!zAFInAppEventParameterName)) {
                aFg1sSDKUnregisterClient.values(map);
                aFd1qSDKAFLogger$LogLevel.AFInAppEventParameterName = null;
            }
            aFg1sSDKUnregisterClient.AFInAppEventType(map);
            int iValueOf = valueOf(aFd1xSDKValues, zAFInAppEventParameterName);
            if (aFa1rSDK.e != null) {
                AFVersionDeclaration = (afLogForce + 103) % 128;
                z = true;
            }
            int iValues = values(aFd1xSDKValues, z);
            if (zAFInAppEventParameterName && iValueOf == 1) {
                int i2 = AFVersionDeclaration + 47;
                afLogForce = i2 % 128;
                int i3 = i2 % 2;
                AppsFlyerProperties.getInstance().valueOf = true;
            }
            aFg1sSDKUnregisterClient.valueOf(map, iValueOf, iValues);
        } catch (Throwable th) {
            AFLogger.afErrorLog(th.getLocalizedMessage(), th, true);
        }
        return map;
    }

    public /* synthetic */ String e(Context context) {
        afLogForce = (AFVersionDeclaration + 3) % 128;
        String attributionId = getAttributionId(context);
        int i = AFVersionDeclaration + 121;
        afLogForce = i % 128;
        if (i % 2 != 0) {
            return attributionId;
        }
        throw new ArithmeticException();
    }

    private static void unregisterClient(Context context) {
        try {
            List listAsList = Arrays.asList(context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions);
            if (!listAsList.contains("android.permission.INTERNET")) {
                AFLogger.INSTANCE.w(AFg1jSDK.GENERAL, "Permission android.permission.INTERNET is missing in the AndroidManifest.xml");
            }
            if (!listAsList.contains("android.permission.ACCESS_NETWORK_STATE")) {
                AFLogger.INSTANCE.w(AFg1jSDK.GENERAL, "Permission android.permission.ACCESS_NETWORK_STATE is missing in the AndroidManifest.xml");
                AFVersionDeclaration = (afLogForce + 105) % 128;
            }
            if (Build.VERSION.SDK_INT > 32) {
                afLogForce = (AFVersionDeclaration + 59) % 128;
                if (listAsList.contains("com.google.android.gms.permission.AD_ID")) {
                    return;
                }
                afLogForce = (AFVersionDeclaration + 37) % 128;
                AFLogger.INSTANCE.w(AFg1jSDK.GENERAL, "Permission com.google.android.gms.permission.AD_ID is missing in the AndroidManifest.xml");
            }
        } catch (Exception e) {
            AFLogger.INSTANCE.e(AFg1jSDK.GENERAL, "Exception while validation permissions. ", e);
        }
    }

    public static Map<String, Object> AFInAppEventParameterName(Map<String, Object> map) {
        if (!map.containsKey("meta")) {
            HashMap map2 = new HashMap();
            map.put("meta", map2);
            return map2;
        }
        int i = afLogForce + 71;
        AFVersionDeclaration = i % 128;
        if (i % 2 == 0) {
            Map<String, Object> map3 = (Map) map.get("meta");
            afLogForce = (AFVersionDeclaration + 15) % 128;
            return map3;
        }
        throw null;
    }

    private static String AFKeystoreWrapper(Activity activity) {
        Intent intent;
        Throwable th;
        String string;
        String string2 = null;
        if (activity == null || (intent = activity.getIntent()) == null) {
            return null;
        }
        AFVersionDeclaration = (afLogForce + 11) % 128;
        try {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                int i = afLogForce + 25;
                AFVersionDeclaration = i % 128;
                if (i % 2 != 0) {
                    string = extras.getString("af");
                    try {
                        throw null;
                    } catch (Throwable th2) {
                        th = th2;
                        AFLogger.INSTANCE.e(AFg1jSDK.ENGAGEMENT, th.getMessage(), th);
                        return string;
                    }
                }
                string2 = extras.getString("af");
                if (string2 != null) {
                    AFLogger.INSTANCE.w(AFg1jSDK.ENGAGEMENT, "Push Notification received af payload = ".concat(String.valueOf(string2)));
                    extras.remove("af");
                    activity.setIntent(intent.putExtras(extras));
                    AFVersionDeclaration = (afLogForce + 39) % 128;
                }
            }
            afLogForce = (AFVersionDeclaration + 95) % 128;
            return string2;
        } catch (Throwable th3) {
            th = th3;
            string = null;
        }
    }

    private static int AFInAppEventParameterName(AFd1xSDK aFd1xSDK) {
        int i = afLogForce + 15;
        AFVersionDeclaration = i % 128;
        int iAFInAppEventType = AFInAppEventType(aFd1xSDK, "appsFlyerAdRevenueCount", i % 2 == 0);
        int i2 = afLogForce + 99;
        AFVersionDeclaration = i2 % 128;
        if (i2 % 2 == 0) {
            return iAFInAppEventType;
        }
        throw new ArithmeticException();
    }

    private static int values(AFd1xSDK aFd1xSDK) {
        afLogForce = (AFVersionDeclaration + 115) % 128;
        int iAFInAppEventType = AFInAppEventType(aFd1xSDK, "appsFlyerAdImpressionCount", true);
        afLogForce = (AFVersionDeclaration + 123) % 128;
        return iAFInAppEventType;
    }

    public final void AFKeystoreWrapper(Context context, AFc1kSDK aFc1kSDK, Uri uri, Uri uri2) {
        int i = AFVersionDeclaration + 31;
        afLogForce = i % 128;
        if (i % 2 == 0) {
            valueOf(context);
            aFc1kSDK.AFKeystoreWrapper("af_deeplink");
            throw null;
        }
        valueOf(context);
        if (!aFc1kSDK.AFKeystoreWrapper("af_deeplink")) {
            String strValues = values(uri.toString());
            AFc1pSDK aFc1pSDKAfVerboseLog = values().afVerboseLog();
            if (aFc1pSDKAfVerboseLog.values != null && aFc1pSDKAfVerboseLog.AFInAppEventType != null && strValues.contains(aFc1pSDKAfVerboseLog.values)) {
                Uri.Builder builderBuildUpon = Uri.parse(strValues).buildUpon();
                Uri.Builder builderBuildUpon2 = Uri.EMPTY.buildUpon();
                for (Map.Entry<String, String> entry : aFc1pSDKAfVerboseLog.AFInAppEventType.entrySet()) {
                    afLogForce = (AFVersionDeclaration + 19) % 128;
                    builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
                    builderBuildUpon2.appendQueryParameter(entry.getKey(), entry.getValue());
                }
                strValues = builderBuildUpon.build().toString();
                String encodedQuery = builderBuildUpon2.build().getEncodedQuery();
                Intrinsics.checkNotNullParameter("appended_query_params", "");
                aFc1kSDK.values.put("appended_query_params", encodedQuery);
                AFc1qSDK aFc1qSDK = aFc1kSDK.AFKeystoreWrapper;
                if (aFc1qSDK != null) {
                    int i2 = AFVersionDeclaration + 99;
                    afLogForce = i2 % 128;
                    if (i2 % 2 == 0) {
                        aFc1qSDK.AFInAppEventType(aFc1kSDK.values);
                        throw null;
                    }
                    aFc1qSDK.AFInAppEventType(aFc1kSDK.values);
                }
            }
            Intrinsics.checkNotNullParameter("af_deeplink", "");
            aFc1kSDK.values.put("af_deeplink", strValues);
            AFc1qSDK aFc1qSDK2 = aFc1kSDK.AFKeystoreWrapper;
            if (aFc1qSDK2 != null) {
                afLogForce = (AFVersionDeclaration + 21) % 128;
                aFc1qSDK2.AFInAppEventType(aFc1kSDK.values);
            }
        }
        HashMap map = new HashMap();
        map.put(DynamicLink.Builder.KEY_LINK, uri.toString());
        if (uri2 != null) {
            map.put("original_link", uri2.toString());
        }
        AFb1rSDK.AFInAppEventType(context, map, uri);
        AFf1oSDK aFf1oSDK = new AFf1oSDK(values(), UUID.randomUUID(), uri);
        if (aFf1oSDK.i()) {
            Boolean bool = Boolean.TRUE;
            Intrinsics.checkNotNullParameter("isBrandedDomain", "");
            aFc1kSDK.values.put("isBrandedDomain", bool);
            AFc1qSDK aFc1qSDK3 = aFc1kSDK.AFKeystoreWrapper;
            if (aFc1qSDK3 != null) {
                aFc1qSDK3.AFInAppEventType(aFc1kSDK.values);
            }
        }
        if (!aFf1oSDK.v()) {
            values().afVerboseLog().values(map);
            return;
        }
        aFf1oSDK.e = AFInAppEventType(map);
        AFe1cSDK aFe1cSDKI = values().i();
        aFe1cSDKI.AFInAppEventParameterName.execute(aFe1cSDKI.new AnonymousClass5(aFf1oSDK));
    }

    private static String values(String str) {
        if (str == null) {
            return null;
        }
        if (!str.matches("fb\\d*?://authorize.*") || !str.contains("access_token")) {
            return str;
        }
        String strAFKeystoreWrapper = AFKeystoreWrapper(str);
        if (strAFKeystoreWrapper.length() == 0) {
            return str;
        }
        ArrayList arrayList = new ArrayList();
        if (strAFKeystoreWrapper.contains("&")) {
            arrayList = new ArrayList(Arrays.asList(strAFKeystoreWrapper.split("&")));
        } else {
            arrayList.add(strAFKeystoreWrapper);
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int i = afLogForce + 39;
            AFVersionDeclaration = i % 128;
            if (i % 2 == 0) {
                String str2 = (String) it.next();
                if (!(!str2.contains("access_token"))) {
                    it.remove();
                } else {
                    if (sb.length() != 0) {
                        sb.append("&");
                    } else if (!str2.startsWith(Global.QUESTION)) {
                        int i2 = AFVersionDeclaration + 17;
                        afLogForce = i2 % 128;
                        if (i2 % 2 == 0) {
                            sb.append(Global.QUESTION);
                            throw null;
                        }
                        sb.append(Global.QUESTION);
                    }
                    sb.append(str2);
                    AFVersionDeclaration = (afLogForce + 53) % 128;
                }
            } else {
                ((String) it.next()).contains("access_token");
                throw null;
            }
        }
        return str.replace(strAFKeystoreWrapper, sb.toString());
    }

    private static String AFKeystoreWrapper(String str) {
        int iIndexOf = str.indexOf(63);
        if (iIndexOf != -1) {
            return str.substring(iIndexOf);
        }
        int i = afLogForce;
        AFVersionDeclaration = (i + 81) % 128;
        int i2 = i + 45;
        AFVersionDeclaration = i2 % 128;
        if (i2 % 2 == 0) {
            return "";
        }
        throw null;
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFb1tSDK$4 */
    final class AnonymousClass4 implements AFf1oSDK.AFa1tSDK {
        private /* synthetic */ Map values;

        AnonymousClass4(Map map) {
            map = map;
        }

        @Override // com.appsflyer.internal.AFf1oSDK.AFa1tSDK
        public final void AFKeystoreWrapper(String str) {
            AFb1tSDK.this.values().afVerboseLog().AFKeystoreWrapper(str, DeepLinkResult.Error.NETWORK);
        }

        @Override // com.appsflyer.internal.AFf1oSDK.AFa1tSDK
        public final void AFInAppEventParameterName(Map<String, String> map) {
            for (String str : map.keySet()) {
                map.put(str, map.get(str));
            }
            AFb1tSDK.this.values().afVerboseLog().values(map);
        }
    }

    private AFf1oSDK.AFa1tSDK AFInAppEventType(Map<String, String> map) {
        AnonymousClass4 anonymousClass4 = new AFf1oSDK.AFa1tSDK() { // from class: com.appsflyer.internal.AFb1tSDK.4
            private /* synthetic */ Map values;

            AnonymousClass4(Map map2) {
                map = map2;
            }

            @Override // com.appsflyer.internal.AFf1oSDK.AFa1tSDK
            public final void AFKeystoreWrapper(String str) {
                AFb1tSDK.this.values().afVerboseLog().AFKeystoreWrapper(str, DeepLinkResult.Error.NETWORK);
            }

            @Override // com.appsflyer.internal.AFf1oSDK.AFa1tSDK
            public final void AFInAppEventParameterName(Map<String, String> map2) {
                for (String str : map2.keySet()) {
                    map.put(str, map2.get(str));
                }
                AFb1tSDK.this.values().afVerboseLog().values(map);
            }
        };
        afLogForce = (AFVersionDeclaration + 97) % 128;
        return anonymousClass4;
    }

    public static boolean AFInAppEventParameterName(Context context) {
        int i;
        try {
        } catch (Throwable th) {
            AFLogger.afErrorLog("WARNING:  Google play services is unavailable. ", th);
        }
        if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context) == 0) {
            i = AFVersionDeclaration + 25;
        } else {
            try {
                context.getPackageManager().getPackageInfo("com.google.android.gms", 0);
                i = AFVersionDeclaration + 117;
            } catch (PackageManager.NameNotFoundException e) {
                AFLogger.INSTANCE.e(AFg1jSDK.GENERAL, "WARNING:  Google Play Services is unavailable. ", e);
                return false;
            }
        }
        afLogForce = i % 128;
        return true;
    }

    private String AFInAppEventParameterName(Context context, String str) {
        int i = afLogForce;
        int i2 = i + 5;
        AFVersionDeclaration = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (context == null) {
            int i3 = i + 1;
            AFVersionDeclaration = i3 % 128;
            if (i3 % 2 == 0) {
                return null;
            }
            throw new ArithmeticException();
        }
        valueOf(context);
        return values().values().AFInAppEventParameterName(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0035 A[Catch: JSONException -> 0x0012, TRY_ENTER, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0012, blocks: (B:66:0x000e, B:73:0x0024, B:74:0x0028, B:75:0x002b, B:76:0x0030, B:80:0x0035), top: B:92:0x000e }] */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setPreinstallAttribution(java.lang.String r4, java.lang.String r5, java.lang.String r6) {
        /*
            r3 = this;
            java.lang.String r0 = "setPreinstallAttribution API called"
            com.appsflyer.AFLogger.afDebugLog(r0)
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = "pid"
            if (r4 == 0) goto L14
            r0.put(r1, r4)     // Catch: org.json.JSONException -> L12
            goto L14
        L12:
            r4 = move-exception
            goto L3b
        L14:
            if (r5 == 0) goto L33
            int r4 = com.appsflyer.internal.AFb1tSDK.afLogForce
            int r4 = r4 + 115
            int r2 = r4 % 128
            com.appsflyer.internal.AFb1tSDK.AFVersionDeclaration = r2
            int r4 = r4 % 2
            java.lang.String r2 = "c"
            if (r4 != 0) goto L28
            r0.put(r2, r5)     // Catch: org.json.JSONException -> L12
            goto L33
        L28:
            r0.put(r2, r5)     // Catch: org.json.JSONException -> L12
            java.lang.NullPointerException r4 = new java.lang.NullPointerException     // Catch: org.json.JSONException -> L12 java.lang.Throwable -> L31
            r4.<init>()     // Catch: org.json.JSONException -> L12 java.lang.Throwable -> L31
            throw r4     // Catch: org.json.JSONException -> L12 java.lang.Throwable -> L31
        L31:
            r4 = move-exception
            throw r4
        L33:
            if (r6 == 0) goto L43
            java.lang.String r4 = "af_siteid"
            r0.put(r4, r6)     // Catch: org.json.JSONException -> L12
            goto L43
        L3b:
            java.lang.String r5 = r4.getMessage()
            com.appsflyer.AFLogger.afErrorLog(r5, r4)
            goto L4b
        L43:
            int r4 = com.appsflyer.internal.AFb1tSDK.AFVersionDeclaration
            int r4 = r4 + 119
            int r4 = r4 % 128
            com.appsflyer.internal.AFb1tSDK.afLogForce = r4
        L4b:
            boolean r4 = r0.has(r1)
            if (r4 == 0) goto L5b
            java.lang.String r4 = "preInstallName"
            java.lang.String r5 = r0.toString()
            AFInAppEventParameterName(r4, r5)
            return
        L5b:
            java.lang.String r4 = "Cannot set preinstall attribution data without a media source"
            com.appsflyer.AFLogger.afWarnLog(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1tSDK.setPreinstallAttribution(java.lang.String, java.lang.String, java.lang.String):void");
    }

    private static void d(String str) {
        try {
            if (!new JSONObject(str).has("pid")) {
                AFLogger.afWarnLog("Cannot set preinstall attribution data without a media source");
                return;
            }
            AFVersionDeclaration = (afLogForce + 17) % 128;
            AFInAppEventParameterName("preInstallName", str);
            int i = AFVersionDeclaration + 85;
            afLogForce = i % 128;
            if (i % 2 == 0) {
                throw new ArithmeticException();
            }
        } catch (JSONException e) {
            AFLogger.afErrorLog("Error parsing JSON for preinstall", e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x002f, code lost:
    
        if ((r4.getPackageManager().getApplicationInfo(r4.getPackageName(), 0).flags & 1) != 0) goto L48;
     */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean isPreInstalledApp(android.content.Context r4) {
        /*
            r3 = this;
            int r0 = com.appsflyer.internal.AFb1tSDK.AFVersionDeclaration
            int r0 = r0 + 51
            int r1 = r0 % 128
            com.appsflyer.internal.AFb1tSDK.afLogForce = r1
            int r0 = r0 % 2
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L20
            android.content.pm.PackageManager r0 = r4.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L40
            java.lang.String r4 = r4.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L40
            android.content.pm.ApplicationInfo r4 = r0.getApplicationInfo(r4, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L40
            int r4 = r4.flags     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L40
            r4 = r4 | r2
            if (r4 == 0) goto L46
            goto L31
        L20:
            android.content.pm.PackageManager r0 = r4.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L40
            java.lang.String r4 = r4.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L40
            android.content.pm.ApplicationInfo r4 = r0.getApplicationInfo(r4, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L40
            int r4 = r4.flags     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L40
            r4 = r4 & r2
            if (r4 == 0) goto L46
        L31:
            int r4 = com.appsflyer.internal.AFb1tSDK.afLogForce
            int r4 = r4 + 85
            int r0 = r4 % 128
            com.appsflyer.internal.AFb1tSDK.AFVersionDeclaration = r0
            int r4 = r4 % 2
            if (r4 != 0) goto L3e
            return r2
        L3e:
            r4 = 0
            throw r4
        L40:
            r4 = move-exception
            java.lang.String r0 = "Could not check if app is pre installed"
            com.appsflyer.AFLogger.afErrorLog(r0, r4)
        L46:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1tSDK.isPreInstalledApp(android.content.Context):boolean");
    }

    public static String AFInAppEventType(AFd1xSDK aFd1xSDK, String str) {
        int i = afLogForce + 7;
        AFVersionDeclaration = i % 128;
        if (i % 2 == 0) {
            String strAFInAppEventType = aFd1xSDK.AFInAppEventType("CACHED_CHANNEL", (String) null);
            if (strAFInAppEventType == null) {
                aFd1xSDK.valueOf("CACHED_CHANNEL", str);
                return str;
            }
            afLogForce = (AFVersionDeclaration + 21) % 128;
            return strAFInAppEventType;
        }
        aFd1xSDK.AFInAppEventType("CACHED_CHANNEL", (String) null);
        throw new ArithmeticException();
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getAttributionId(Context context) {
        try {
            String strAFKeystoreWrapper = new AFb1kSDK(context, values()).AFKeystoreWrapper();
            int i = AFVersionDeclaration + 73;
            afLogForce = i % 128;
            if (i % 2 != 0) {
                return strAFKeystoreWrapper;
            }
            throw null;
        } catch (Throwable th) {
            AFLogger.afErrorLog("Could not collect facebook attribution id. ", th);
            return null;
        }
    }

    public static SharedPreferences AFKeystoreWrapper(Context context) {
        SharedPreferences sharedPreferences;
        synchronized (AFb1tSDK.class) {
            int i = AFVersionDeclaration + 23;
            afLogForce = i % 128;
            if (i % 2 == 0) {
                SharedPreferences sharedPreferences2 = AFInAppEventType().w;
                throw null;
            }
            if (AFInAppEventType().w == null) {
                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                try {
                    AFInAppEventType().w = context.getApplicationContext().getSharedPreferences("appsflyer-data", 0);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                } catch (Throwable th) {
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    throw th;
                }
            }
            sharedPreferences = AFInAppEventType().w;
            AFVersionDeclaration = (afLogForce + 19) % 128;
        }
        return sharedPreferences;
    }

    public final AFd1xSDK values(Context context) {
        int i = AFVersionDeclaration + 63;
        afLogForce = i % 128;
        if (i % 2 != 0) {
            valueOf(context);
            AFd1xSDK aFd1xSDKValueOf = values().valueOf();
            int i2 = AFVersionDeclaration + 15;
            afLogForce = i2 % 128;
            if (i2 % 2 != 0) {
                return aFd1xSDKValueOf;
            }
            throw null;
        }
        valueOf(context);
        values().valueOf();
        throw new ArithmeticException();
    }

    public static int valueOf(AFd1xSDK aFd1xSDK, boolean z) {
        int i = AFVersionDeclaration + 61;
        afLogForce = i % 128;
        if (i % 2 == 0) {
            AFInAppEventType(aFd1xSDK, "appsFlyerCount", z);
            throw null;
        }
        int iAFInAppEventType = AFInAppEventType(aFd1xSDK, "appsFlyerCount", z);
        afLogForce = (AFVersionDeclaration + 69) % 128;
        return iAFInAppEventType;
    }

    private static int values(AFd1xSDK aFd1xSDK, boolean z) {
        AFVersionDeclaration = (afLogForce + 11) % 128;
        int iAFInAppEventType = AFInAppEventType(aFd1xSDK, "appsFlyerInAppEventCount", z);
        AFVersionDeclaration = (afLogForce + 5) % 128;
        return iAFInAppEventType;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x001a A[PHI: r0
      0x001a: PHI (r0v4 int) = (r0v3 int), (r0v7 int) binds: [B:38:0x0018, B:35:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int AFInAppEventType(com.appsflyer.internal.AFd1xSDK r2, java.lang.String r3, boolean r4) {
        /*
            int r0 = com.appsflyer.internal.AFb1tSDK.AFVersionDeclaration
            int r0 = r0 + 59
            int r1 = r0 % 128
            com.appsflyer.internal.AFb1tSDK.afLogForce = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 != 0) goto L14
            int r0 = r2.AFKeystoreWrapper(r3, r1)
            if (r4 == 0) goto L1f
            goto L1a
        L14:
            int r0 = r2.AFKeystoreWrapper(r3, r1)
            if (r4 == 0) goto L1f
        L1a:
            int r0 = r0 + 1
            r2.AFInAppEventParameterName(r3, r0)
        L1f:
            int r2 = com.appsflyer.internal.AFb1tSDK.afLogForce
            int r2 = r2 + 55
            int r3 = r2 % 128
            com.appsflyer.internal.AFb1tSDK.AFVersionDeclaration = r3
            int r2 = r2 % 2
            if (r2 != 0) goto L2c
            return r0
        L2c:
            java.lang.ArithmeticException r2 = new java.lang.ArithmeticException
            r2.<init>()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1tSDK.AFInAppEventType(com.appsflyer.internal.AFd1xSDK, java.lang.String, boolean):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0047 A[PHI: r0 r4 r9
      0x0047: PHI (r0v5 com.appsflyer.internal.AFb1bSDK) = (r0v4 com.appsflyer.internal.AFb1bSDK), (r0v28 com.appsflyer.internal.AFb1bSDK) binds: [B:70:0x0045, B:67:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x0047: PHI (r4v2 char) = (r4v1 char), (r4v0 char) binds: [B:70:0x0045, B:67:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x0047: PHI (r9v2 java.lang.String[]) = (r9v1 java.lang.String[]), (r9v7 java.lang.String[]) binds: [B:70:0x0045, B:67:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x004a A[PHI: r0 r4 r9
      0x004a: PHI (r0v26 com.appsflyer.internal.AFb1bSDK) = (r0v4 com.appsflyer.internal.AFb1bSDK), (r0v28 com.appsflyer.internal.AFb1bSDK) binds: [B:70:0x0045, B:67:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x004a: PHI (r4v7 char) = (r4v1 char), (r4v0 char) binds: [B:70:0x0045, B:67:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x004a: PHI (r9v5 java.lang.String[]) = (r9v1 java.lang.String[]), (r9v7 java.lang.String[]) binds: [B:70:0x0045, B:67:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void validateAndLogInAppPurchase(android.content.Context r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.util.Map<java.lang.String, java.lang.String> r19) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1tSDK.validateAndLogInAppPurchase(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.Map):void");
    }

    @Override // com.appsflyer.AppsFlyerLib
    @Deprecated
    public final boolean isStopped() {
        AFVersionDeclaration = (afLogForce + 11) % 128;
        boolean zAFInAppEventType = values().force().AFInAppEventType();
        int i = afLogForce + 37;
        AFVersionDeclaration = i % 128;
        if (i % 2 == 0) {
            return zAFInAppEventType;
        }
        throw new ArithmeticException();
    }

    /* JADX WARN: Removed duplicated region for block: B:210:0x00c6  */
    @java.lang.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String valueOf(java.net.HttpURLConnection r8) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1tSDK.valueOf(java.net.HttpURLConnection):java.lang.String");
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setLogLevel(AFLogger.LogLevel logLevel) {
        int i = afLogForce + 41;
        AFVersionDeclaration = i % 128;
        if (i % 2 == 0) {
            boolean z = logLevel.getCom.google.firebase.analytics.FirebaseAnalytics.Param.LEVEL java.lang.String() > AFLogger.LogLevel.NONE.getCom.google.firebase.analytics.FirebaseAnalytics.Param.LEVEL java.lang.String();
            values().afInfoLog().AFInAppEventType("log", String.valueOf(z));
            AppsFlyerProperties.getInstance().set("logLevel", logLevel.getCom.google.firebase.analytics.FirebaseAnalytics.Param.LEVEL java.lang.String());
            if (!z) {
                AFVersionDeclaration = (afLogForce + 21) % 128;
                values().afErrorLogForExcManagerOnly().valueOf();
                return;
            } else {
                values().afErrorLogForExcManagerOnly().registerClient();
                return;
            }
        }
        logLevel.getCom.google.firebase.analytics.FirebaseAnalytics.Param.LEVEL java.lang.String();
        AFLogger.LogLevel.NONE.getCom.google.firebase.analytics.FirebaseAnalytics.Param.LEVEL java.lang.String();
        throw new ArithmeticException();
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setHost(String str, String str2) {
        String strTrim;
        int i = afLogForce + 105;
        AFVersionDeclaration = i % 128;
        if (i % 2 != 0) {
            AFc1vSDK.values(str2);
            throw new ArithmeticException();
        }
        if (AFc1vSDK.values(str2)) {
            AFLogger.afWarnLog("hostname was empty or null - call for setHost is skipped");
            return;
        }
        if (str != null) {
            int i2 = afLogForce + 39;
            AFVersionDeclaration = i2 % 128;
            if (i2 % 2 != 0) {
                throw new ArithmeticException();
            }
            strTrim = str.trim();
        } else {
            strTrim = "";
        }
        AFe1gSDK.values(new AFe1hSDK(strTrim, str2.trim()));
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getHostName() {
        AFVersionDeclaration = (afLogForce + 9) % 128;
        String strAFKeystoreWrapper = values().afErrorLog().AFKeystoreWrapper();
        AFVersionDeclaration = (afLogForce + 19) % 128;
        return strAFKeystoreWrapper;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final String getHostPrefix() {
        afLogForce = (AFVersionDeclaration + 69) % 128;
        String strAFInAppEventParameterName = values().afErrorLog().AFInAppEventParameterName();
        int i = AFVersionDeclaration + 75;
        afLogForce = i % 128;
        if (i % 2 != 0) {
            return strAFInAppEventParameterName;
        }
        throw null;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setMinTimeBetweenSessions(int i) {
        afLogForce = (AFVersionDeclaration + 119) % 128;
        this.d = TimeUnit.SECONDS.toMillis(i);
        int i2 = AFVersionDeclaration + 65;
        afLogForce = i2 % 128;
        if (i2 % 2 == 0) {
            throw new ArithmeticException();
        }
    }

    private AFi1pSDK[] d() {
        afLogForce = (AFVersionDeclaration + 47) % 128;
        AFi1pSDK[] aFi1pSDKArrAFKeystoreWrapper = values().w().AFKeystoreWrapper();
        afLogForce = (AFVersionDeclaration + 89) % 128;
        return aFi1pSDKArrAFKeystoreWrapper;
    }

    final class AFa1tSDK implements Runnable {
        private final AFa1rSDK valueOf;

        /* synthetic */ AFa1tSDK(AFb1tSDK aFb1tSDK, AFa1rSDK aFa1rSDK, byte b) {
            this(aFa1rSDK);
        }

        private AFa1tSDK(AFa1rSDK aFa1rSDK) {
            this.valueOf = aFa1rSDK;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AFb1tSDK.AFKeystoreWrapper(AFb1tSDK.this, this.valueOf);
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPluginInfo(PluginInfo pluginInfo) {
        int i = afLogForce + 35;
        AFVersionDeclaration = i % 128;
        if (i % 2 == 0) {
            Objects.requireNonNull(pluginInfo);
            values().afDebugLog().values(pluginInfo);
            AFVersionDeclaration = (afLogForce + 43) % 128;
        } else {
            Objects.requireNonNull(pluginInfo);
            values().afDebugLog().values(pluginInfo);
            throw null;
        }
    }

    final class AFa1vSDK implements AFe1fSDK {
        @Override // com.appsflyer.internal.AFe1fSDK
        public final void valueOf(AFe1dSDK<?> aFe1dSDK) {
        }

        private AFa1vSDK() {
        }

        /* synthetic */ AFa1vSDK(AFb1tSDK aFb1tSDK, byte b) {
            this();
        }

        @Override // com.appsflyer.internal.AFe1fSDK
        public final void AFKeystoreWrapper(AFe1dSDK<?> aFe1dSDK) {
            if (aFe1dSDK instanceof AFf1iSDK) {
                AFb1tSDK.this.values().d().AFKeystoreWrapper(((AFf1nSDK) aFe1dSDK).e.AFLogger);
            }
        }

        @Override // com.appsflyer.internal.AFe1fSDK
        public final void valueOf(AFe1dSDK<?> aFe1dSDK, AFe1bSDK aFe1bSDK) {
            JSONObject jSONObjectValueOf;
            AFg1ySDK aFg1ySDKValueOf;
            if (aFe1dSDK instanceof AFf1nSDK) {
                AFf1nSDK aFf1nSDK = (AFf1nSDK) aFe1dSDK;
                boolean z = aFe1dSDK instanceof AFf1iSDK;
                if (z && valueOf()) {
                    AFf1iSDK aFf1iSDK = (AFf1iSDK) aFe1dSDK;
                    if (aFf1iSDK.AFKeystoreWrapper == AFe1bSDK.SUCCESS || aFf1iSDK.values == 1) {
                        AFg1rSDK aFg1rSDK = new AFg1rSDK(aFf1iSDK, AFb1tSDK.this.values().valueOf());
                        AFe1cSDK aFe1cSDKI = AFb1tSDK.this.values().i();
                        aFe1cSDKI.AFInAppEventParameterName.execute(aFe1cSDKI.new AnonymousClass5(aFg1rSDK));
                    }
                }
                if (aFe1bSDK == AFe1bSDK.SUCCESS) {
                    AFb1tSDK aFb1tSDK = AFb1tSDK.this;
                    aFb1tSDK.values(AFb1tSDK.AFInAppEventParameterName(aFb1tSDK)).valueOf("sentSuccessfully", "true");
                    if (!(aFe1dSDK instanceof AFf1hSDK) && (aFg1ySDKValueOf = new AFf1bSDK(AFb1tSDK.AFInAppEventParameterName(AFb1tSDK.this)).valueOf()) != null && aFg1ySDKValueOf.AFInAppEventParameterName()) {
                        String str = aFg1ySDKValueOf.AFInAppEventType;
                        AFLogger.INSTANCE.d(AFg1jSDK.UNINSTALL, "Resending Uninstall token to AF servers: ".concat(String.valueOf(str)));
                        AFf1bSDK.AFInAppEventParameterName(str);
                    }
                    ResponseNetwork responseNetwork = ((AFf1rSDK) aFf1nSDK).d;
                    if (responseNetwork != null && (jSONObjectValueOf = AFc1sSDK.valueOf((String) responseNetwork.getBody())) != null) {
                        AFb1tSDK.valueOf(AFb1tSDK.this, jSONObjectValueOf.optBoolean("send_background", false));
                    }
                    if (z) {
                        AFb1tSDK.valueOf(AFb1tSDK.this, System.currentTimeMillis());
                        return;
                    }
                    return;
                }
                return;
            }
            if (!(aFe1dSDK instanceof AFg1rSDK) || aFe1bSDK == AFe1bSDK.SUCCESS) {
                return;
            }
            AFg1tSDK aFg1tSDK = new AFg1tSDK(AFb1tSDK.this.values());
            AFe1cSDK aFe1cSDKI2 = AFb1tSDK.this.values().i();
            aFe1cSDKI2.AFInAppEventParameterName.execute(aFe1cSDKI2.new AnonymousClass5(aFg1tSDK));
        }

        private boolean valueOf() {
            return AFb1tSDK.this.valueOf != null;
        }
    }

    public final void valueOf(Context context) {
        AFd1kSDK aFd1kSDK = this.v;
        if (context != null) {
            int i = afLogForce + 123;
            AFVersionDeclaration = i % 128;
            if (i % 2 == 0) {
                AFd1nSDK aFd1nSDK = aFd1kSDK.values;
                if (context != null) {
                    aFd1nSDK.AFKeystoreWrapper = context.getApplicationContext();
                }
            } else {
                AFd1nSDK aFd1nSDK2 = aFd1kSDK.values;
                throw null;
            }
        }
        AFVersionDeclaration = (afLogForce + 51) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendPurchaseData(Context context, Map<String, Object> map, PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback) {
        AFVersionDeclaration = (afLogForce + 5) % 128;
        valueOf(context);
        PurchaseHandler purchaseHandlerAFLogger = values().AFLogger();
        if (purchaseHandlerAFLogger.valueOf(map, purchaseValidationCallback, "subscriptions")) {
            AFe1aSDK aFe1aSDK = new AFe1aSDK(map, purchaseValidationCallback, purchaseHandlerAFLogger.valueOf);
            AFe1cSDK aFe1cSDK = purchaseHandlerAFLogger.AFInAppEventParameterName;
            aFe1cSDK.AFInAppEventParameterName.execute(aFe1cSDK.new AnonymousClass5(aFe1aSDK));
            AFVersionDeclaration = (afLogForce + 17) % 128;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void sendInAppPurchaseData(Context context, Map<String, Object> map, PurchaseHandler.PurchaseValidationCallback purchaseValidationCallback) {
        AFVersionDeclaration = (afLogForce + 93) % 128;
        valueOf(context);
        PurchaseHandler purchaseHandlerAFLogger = values().AFLogger();
        if (purchaseHandlerAFLogger.valueOf(map, purchaseValidationCallback, "purchases")) {
            AFf1uSDK aFf1uSDK = new AFf1uSDK(map, purchaseValidationCallback, purchaseHandlerAFLogger.valueOf);
            AFe1cSDK aFe1cSDK = purchaseHandlerAFLogger.AFInAppEventParameterName;
            aFe1cSDK.AFInAppEventParameterName.execute(aFe1cSDK.new AnonymousClass5(aFf1uSDK));
            AFVersionDeclaration = (afLogForce + 15) % 128;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void subscribeForDeepLink(DeepLinkListener deepLinkListener, long j) {
        int i = afLogForce + 33;
        AFVersionDeclaration = i % 128;
        if (i % 2 == 0) {
            values().afVerboseLog().AFKeystoreWrapper = deepLinkListener;
            values().afVerboseLog().d = j;
        } else {
            values().afVerboseLog().AFKeystoreWrapper = deepLinkListener;
            values().afVerboseLog().d = j;
            throw null;
        }
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setImeiData(String str) {
        afLogForce = (AFVersionDeclaration + 97) % 128;
        values().afInfoLog().AFInAppEventType("setImeiData", str);
        values().force().AFLogger = str;
        afLogForce = (AFVersionDeclaration + 113) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setAndroidIdData(String str) {
        int i = AFVersionDeclaration + 55;
        afLogForce = i % 128;
        if (i % 2 == 0) {
            AFb1bSDK aFb1bSDKAfInfoLog = values().afInfoLog();
            String[] strArr = new String[1];
            strArr[1] = str;
            aFb1bSDKAfInfoLog.AFInAppEventType("setAndroidIdData", strArr);
        } else {
            values().afInfoLog().AFInAppEventType("setAndroidIdData", str);
        }
        values().AFLogger$LogLevel().values = str;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setResolveDeepLinkURLs(String... strArr) {
        afLogForce = (AFVersionDeclaration + 121) % 128;
        AFLogger.afDebugLog(String.format("setResolveDeepLinkURLs %s", Arrays.toString(strArr)));
        AFc1pSDK aFc1pSDKAfVerboseLog = values().afVerboseLog();
        aFc1pSDKAfVerboseLog.e.clear();
        aFc1pSDKAfVerboseLog.e.addAll(Arrays.asList(strArr));
        afLogForce = (AFVersionDeclaration + 113) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setOneLinkCustomDomain(String... strArr) {
        int i = afLogForce + 125;
        AFVersionDeclaration = i % 128;
        int i2 = i % 2;
        AFLogger.afDebugLog(String.format("setOneLinkCustomDomain %s", Arrays.toString(strArr)));
        values().afVerboseLog().AFLogger = strArr;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void setPhoneNumber(String str) {
        afLogForce = (AFVersionDeclaration + 31) % 128;
        values().AFLogger$LogLevel().AFKeystoreWrapper = AFb1lSDK.values(str);
        afLogForce = (AFVersionDeclaration + 63) % 128;
    }

    @Override // com.appsflyer.AppsFlyerLib
    public final void logEvent(Context context, String str, Map<String, Object> map, AppsFlyerRequestListener appsFlyerRequestListener) {
        HashMap map2 = map == null ? null : new HashMap(map);
        valueOf(context);
        AFh1ySDK aFh1ySDK = new AFh1ySDK();
        aFh1ySDK.e = str;
        aFh1ySDK.valueOf = appsFlyerRequestListener;
        if (map2 != null && map2.containsKey(AFInAppEventParameterName.TOUCH_OBJ)) {
            HashMap map3 = new HashMap();
            Object obj = map2.get(AFInAppEventParameterName.TOUCH_OBJ);
            if (obj instanceof MotionEvent) {
                MotionEvent motionEvent = (MotionEvent) obj;
                HashMap map4 = new HashMap();
                map4.put("x", Float.valueOf(motionEvent.getX()));
                map4.put("y", Float.valueOf(motionEvent.getY()));
                map3.put("loc", map4);
                map3.put("pf", Float.valueOf(motionEvent.getPressure()));
                map3.put("rad", Float.valueOf(motionEvent.getTouchMajor() / 2.0f));
            } else {
                map3.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Parsing failed due to invalid input in 'af_touch_obj'.");
                AFLogger.INSTANCE.w(AFg1jSDK.PREDICT, "Parsing failed due to invalid input in 'af_touch_obj'.", true);
            }
            Map<String, ?> mapSingletonMap = Collections.singletonMap("tch_data", map3);
            map2.remove(AFInAppEventParameterName.TOUCH_OBJ);
            aFh1ySDK.values(mapSingletonMap);
        }
        aFh1ySDK.AFInAppEventType = map2;
        AFb1bSDK aFb1bSDKAfInfoLog = values().afInfoLog();
        String[] strArr = new String[2];
        strArr[0] = str;
        strArr[1] = new JSONObject(aFh1ySDK.AFInAppEventType == null ? new HashMap() : aFh1ySDK.AFInAppEventType).toString();
        aFb1bSDKAfInfoLog.AFInAppEventType("logEvent", strArr);
        if (str == null) {
            AFKeystoreWrapper(context, AFg1hSDK.logEvent);
        }
        valueOf(aFh1ySDK, d(context));
    }

    private static void AFInAppEventParameterName(AFa1rSDK aFa1rSDK, AFg1fSDK aFg1fSDK) {
        AFVersionDeclaration = (afLogForce + 107) % 128;
        if (aFg1fSDK != null) {
            aFa1rSDK.values = aFg1fSDK.valueOf;
            aFa1rSDK.unregisterClient = aFg1fSDK.AFKeystoreWrapper;
            AFVersionDeclaration = (afLogForce + 41) % 128;
        }
    }

    private void e() {
        int i = afLogForce + 81;
        AFVersionDeclaration = i % 128;
        if (i % 2 == 0) {
            if (!AFf1sSDK.unregisterClient()) {
                AFd1mSDK aFd1mSDKValues = values();
                AFe1cSDK aFe1cSDKI = aFd1mSDKValues.i();
                aFe1cSDKI.AFInAppEventParameterName.execute(aFe1cSDKI.new AnonymousClass5(new AFf1sSDK(aFd1mSDKValues)));
                return;
            }
            AFVersionDeclaration = (afLogForce + 11) % 128;
            return;
        }
        AFf1sSDK.unregisterClient();
        throw new ArithmeticException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x001c, code lost:
    
        if (r4 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x002c, code lost:
    
        if (r4 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x002e, code lost:
    
        r4 = com.appsflyer.internal.AFb1tSDK.afLogForce + 105;
        com.appsflyer.internal.AFb1tSDK.AFVersionDeclaration = r4 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0039, code lost:
    
        if ((r4 % 2) != 0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x003b, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x003c, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x003d, code lost:
    
        valueOf(r4);
        r4 = values().values();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0050, code lost:
    
        return com.appsflyer.internal.AFb1iSDK.AFKeystoreWrapper(r4.AFInAppEventParameterName, r4.valueOf);
     */
    @Override // com.appsflyer.AppsFlyerLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String getAppsFlyerUID(android.content.Context r4) {
        /*
            r3 = this;
            int r0 = com.appsflyer.internal.AFb1tSDK.AFVersionDeclaration
            int r0 = r0 + 83
            int r1 = r0 % 128
            com.appsflyer.internal.AFb1tSDK.afLogForce = r1
            int r0 = r0 % 2
            r1 = 0
            java.lang.String r2 = "getAppsFlyerUID"
            if (r0 != 0) goto L1f
            com.appsflyer.internal.AFd1mSDK r0 = r3.values()
            com.appsflyer.internal.AFb1bSDK r0 = r0.afInfoLog()
            java.lang.String[] r1 = new java.lang.String[r1]
            r0.AFInAppEventType(r2, r1)
            if (r4 != 0) goto L3d
            goto L2e
        L1f:
            com.appsflyer.internal.AFd1mSDK r0 = r3.values()
            com.appsflyer.internal.AFb1bSDK r0 = r0.afInfoLog()
            java.lang.String[] r1 = new java.lang.String[r1]
            r0.AFInAppEventType(r2, r1)
            if (r4 != 0) goto L3d
        L2e:
            int r4 = com.appsflyer.internal.AFb1tSDK.afLogForce
            int r4 = r4 + 105
            int r0 = r4 % 128
            com.appsflyer.internal.AFb1tSDK.AFVersionDeclaration = r0
            int r4 = r4 % 2
            r0 = 0
            if (r4 != 0) goto L3c
            return r0
        L3c:
            throw r0
        L3d:
            r3.valueOf(r4)
            com.appsflyer.internal.AFd1mSDK r4 = r3.values()
            com.appsflyer.internal.AFd1pSDK r4 = r4.values()
            com.appsflyer.internal.AFd1nSDK r0 = r4.AFInAppEventParameterName
            com.appsflyer.internal.AFd1xSDK r4 = r4.valueOf
            java.lang.String r4 = com.appsflyer.internal.AFb1iSDK.AFKeystoreWrapper(r0, r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1tSDK.getAppsFlyerUID(android.content.Context):java.lang.String");
    }

    private static void a(String str, int i, Object[] objArr) {
        char[] charArray;
        int i2 = ($10 + 121) % 128;
        $11 = i2;
        if (str != null) {
            $10 = (i2 + 75) % 128;
            charArray = str.toCharArray();
            $10 = ($11 + 73) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        AFj1uSDK aFj1uSDK = new AFj1uSDK();
        char[] cArr2 = new char[cArr.length];
        aFj1uSDK.values = 0;
        char[] cArr3 = new char[2];
        while (aFj1uSDK.values < cArr.length) {
            cArr3[0] = cArr[aFj1uSDK.values];
            cArr3[1] = cArr[aFj1uSDK.values + 1];
            int i3 = 58224;
            for (int i4 = 0; i4 < 16; i4++) {
                char c = cArr3[1];
                char c2 = cArr3[0];
                char c3 = (char) (c - (((c2 + i3) ^ ((c2 << 4) + ((char) (((long) afWarnLog) ^ (-7551638670892174108L))))) ^ ((c2 >>> 5) + ((char) (((long) afVerboseLog) ^ (-7551638670892174108L))))));
                cArr3[1] = c3;
                cArr3[0] = (char) (c2 - ((((c3 << 4) + ((char) (((long) afRDLog) ^ (-7551638670892174108L)))) ^ (c3 + i3)) ^ ((c3 >>> 5) + ((char) (((long) afDebugLog) ^ (-7551638670892174108L))))));
                i3 -= 40503;
            }
            cArr2[aFj1uSDK.values] = cArr3[0];
            cArr2[aFj1uSDK.values + 1] = cArr3[1];
            aFj1uSDK.values += 2;
            $10 = ($11 + 17) % 128;
        }
        String str2 = new String(cArr2, 0, i);
        $11 = ($10 + 35) % 128;
        objArr[0] = str2;
    }

    static void valueOf() {
        afDebugLog = (char) 35002;
        afVerboseLog = (char) 15364;
        afRDLog = (char) 36697;
        afWarnLog = (char) 49990;
    }
}
