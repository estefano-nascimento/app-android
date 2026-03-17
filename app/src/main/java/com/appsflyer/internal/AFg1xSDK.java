package com.appsflyer.internal;

import android.content.Context;
import android.graphics.Color;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.AFg1zSDK;
import com.dynatrace.android.agent.Global;
import com.google.firebase.messaging.Constants;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class AFg1xSDK {
    public final AFg1zSDK AFInAppEventParameterName;
    public final AFd1nSDK AFKeystoreWrapper;
    public volatile String AFLogger;
    public volatile String unregisterClient;
    public long valueOf;
    Map<String, Object> values;
    public boolean AFInAppEventType = false;
    public volatile boolean d = false;

    public AFg1xSDK(AFd1nSDK aFd1nSDK, AFg1zSDK aFg1zSDK) {
        this.AFKeystoreWrapper = aFd1nSDK;
        this.AFInAppEventParameterName = aFg1zSDK;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String values(com.appsflyer.internal.AFd1xSDK r10) {
        /*
            r9 = this;
            java.lang.String r0 = "use cached IMEI: "
            com.appsflyer.AppsFlyerProperties r1 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r2 = "collectIMEI"
            r3 = 0
            boolean r1 = r1.getBoolean(r2, r3)
            java.lang.String r2 = "imeiCached"
            r4 = 0
            java.lang.String r5 = r10.AFInAppEventType(r2, r4)
            if (r1 == 0) goto La4
            java.lang.String r1 = r9.AFLogger
            boolean r1 = com.appsflyer.internal.AFc1vSDK.AFKeystoreWrapper(r1)
            if (r1 == 0) goto La4
            com.appsflyer.internal.AFd1nSDK r1 = r9.AFKeystoreWrapper
            android.content.Context r1 = r1.AFKeystoreWrapper
            if (r1 == 0) goto Lab
            boolean r6 = AFInAppEventType(r1)
            if (r6 == 0) goto Lab
            java.lang.String r6 = "phone"
            java.lang.Object r1 = r1.getSystemService(r6)     // Catch: java.lang.Exception -> L58 java.lang.reflect.InvocationTargetException -> L7e
            android.telephony.TelephonyManager r1 = (android.telephony.TelephonyManager) r1     // Catch: java.lang.Exception -> L58 java.lang.reflect.InvocationTargetException -> L7e
            java.lang.Class r6 = r1.getClass()     // Catch: java.lang.Exception -> L58 java.lang.reflect.InvocationTargetException -> L7e
            java.lang.String r7 = "getDeviceId"
            java.lang.Class[] r8 = new java.lang.Class[r3]     // Catch: java.lang.Exception -> L58 java.lang.reflect.InvocationTargetException -> L7e
            java.lang.reflect.Method r6 = r6.getMethod(r7, r8)     // Catch: java.lang.Exception -> L58 java.lang.reflect.InvocationTargetException -> L7e
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Exception -> L58 java.lang.reflect.InvocationTargetException -> L7e
            java.lang.Object r1 = r6.invoke(r1, r3)     // Catch: java.lang.Exception -> L58 java.lang.reflect.InvocationTargetException -> L7e
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L58 java.lang.reflect.InvocationTargetException -> L7e
            if (r1 == 0) goto L4a
            r5 = r1
            goto Lac
        L4a:
            if (r5 == 0) goto Lab
            java.lang.String r1 = java.lang.String.valueOf(r5)     // Catch: java.lang.Exception -> L58 java.lang.reflect.InvocationTargetException -> L7e
            java.lang.String r1 = r0.concat(r1)     // Catch: java.lang.Exception -> L58 java.lang.reflect.InvocationTargetException -> L7e
            com.appsflyer.AFLogger.afDebugLog(r1)     // Catch: java.lang.Exception -> L58 java.lang.reflect.InvocationTargetException -> L7e
            goto Lac
        L58:
            r1 = move-exception
            if (r5 == 0) goto L67
            java.lang.String r3 = java.lang.String.valueOf(r5)
            java.lang.String r0 = r0.concat(r3)
            com.appsflyer.AFLogger.afDebugLog(r0)
            goto L68
        L67:
            r5 = r4
        L68:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "WARNING: Can't collect IMEI: other reason: "
            r0.<init>(r3)
            java.lang.String r3 = r1.getMessage()
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.appsflyer.AFLogger.afErrorLog(r0, r1)
            goto Lac
        L7e:
            r1 = move-exception
            if (r5 == 0) goto L8d
            java.lang.String r3 = java.lang.String.valueOf(r5)
            java.lang.String r0 = r0.concat(r3)
            com.appsflyer.AFLogger.afDebugLog(r0)
            goto L8e
        L8d:
            r5 = r4
        L8e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "WARNING: Can't collect IMEI because of missing permissions: "
            r0.<init>(r3)
            java.lang.String r3 = r1.getMessage()
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.appsflyer.AFLogger.afErrorLog(r0, r1)
            goto Lac
        La4:
            java.lang.String r0 = r9.AFLogger
            if (r0 == 0) goto Lab
            java.lang.String r5 = r9.AFLogger
            goto Lac
        Lab:
            r5 = r4
        Lac:
            boolean r0 = com.appsflyer.internal.AFc1vSDK.AFKeystoreWrapper(r5)
            if (r0 != 0) goto Lb6
            r10.valueOf(r2, r5)
            return r5
        Lb6:
            java.lang.String r10 = "IMEI was not collected."
            com.appsflyer.AFLogger.afInfoLog(r10)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1xSDK.values(com.appsflyer.internal.AFd1xSDK):java.lang.String");
    }

    public final Map<String, Object> values() {
        HashMap map = new HashMap();
        if (valueOf()) {
            map.put("lvl", this.values);
        } else if (this.AFInAppEventType) {
            this.values = new HashMap();
            AFInAppEventParameterName();
            this.values.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, "pending LVL response");
            map.put("lvl", this.values);
        }
        return map;
    }

    private boolean valueOf() {
        Map<String, Object> map = this.values;
        return (map == null || map.isEmpty()) ? false : true;
    }

    public final boolean AFKeystoreWrapper() {
        return this.AFInAppEventType && !valueOf();
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFg1xSDK$3 */
    public final class AnonymousClass3 implements AFg1zSDK.AFa1ySDK {
        public AnonymousClass3() {
        }

        @Override // com.appsflyer.internal.AFg1zSDK.AFa1ySDK
        public final void AFKeystoreWrapper(String str, String str2) {
            AFg1xSDK.this.values = new ConcurrentHashMap();
            AFg1xSDK.this.values.put("signedData", str);
            AFg1xSDK.this.values.put("signature", str2);
            AFg1xSDK.this.AFInAppEventParameterName();
            AFLogger.afInfoLog("Successfully retrieved Google LVL data.");
        }

        @Override // com.appsflyer.internal.AFg1zSDK.AFa1ySDK
        public final void AFInAppEventType(String str, Exception exc) {
            AFg1xSDK.this.values = new ConcurrentHashMap();
            String message = exc.getMessage();
            if (message == null) {
                message = Global.UNKNOWN;
            }
            AFg1xSDK.this.AFInAppEventParameterName();
            AFg1xSDK.this.values.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, message);
            AFLogger.afErrorLog(str, exc, true, true, false);
        }
    }

    final void AFInAppEventParameterName() {
        this.values.put("ttr", Long.valueOf(System.currentTimeMillis() - this.valueOf));
        this.values.put("lvl_timestamp", Long.valueOf(this.valueOf));
    }

    private static boolean AFInAppEventType(Context context) {
        if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, false) || AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false)) {
            return true;
        }
        AFb1tSDK.AFInAppEventType();
        return !AFb1tSDK.AFInAppEventParameterName(context);
    }

    public final Map<String, Object> AFInAppEventType(Map<String, Object> map) throws Throwable {
        try {
            try {
                Object[] objArr = {map, this.AFKeystoreWrapper.AFKeystoreWrapper};
                Object declaredConstructor = AFc1gSDK.afErrorLog.get(-468878467);
                if (declaredConstructor == null) {
                    declaredConstructor = ((Class) AFc1gSDK.values(Color.argb(0, 0, 0, 0) + 126, 37 - (KeyEvent.getMaxKeyCode() >> 16), (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1))).getDeclaredConstructor(Map.class, Context.class);
                    AFc1gSDK.afErrorLog.put(-468878467, declaredConstructor);
                }
                return (Map) ((Constructor) declaredConstructor).newInstance(objArr);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        } catch (Exception e) {
            AFLogger.afErrorLogForExcManagerOnly("AFCksmV3: reflection init failed", e);
            return new HashMap();
        }
    }

    public final boolean AFInAppEventType() {
        return this.d;
    }
}
