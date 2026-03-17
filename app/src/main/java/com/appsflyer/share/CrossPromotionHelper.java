package com.appsflyer.share;

import android.content.Context;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.AFb1tSDK;
import com.appsflyer.internal.AFd1mSDK;
import com.appsflyer.internal.AFe1cSDK;
import com.appsflyer.internal.AFe1cSDK.AnonymousClass5;
import com.appsflyer.internal.AFf1vSDK;
import com.appsflyer.internal.AFg1jSDK;
import com.appsflyer.internal.AFi1aSDK;
import com.appsflyer.internal.AFi1bSDK;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class CrossPromotionHelper {
    private static final byte[] $$a = {1, -118, ByteSourceJsonBootstrapper.UTF8_BOM_1, Ascii.DC4, -8, 7};
    private static final int $$b = 60;
    private static String AFKeystoreWrapper = "https://%simpression.%s";

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r5, int r6, int r7, java.lang.Object[] r8) {
        /*
            byte[] r0 = com.appsflyer.share.CrossPromotionHelper.$$a
            int r5 = r5 * 4
            int r5 = r5 + 97
            int r6 = r6 * 3
            int r1 = 3 - r6
            int r7 = r7 * 3
            int r7 = r7 + 4
            byte[] r1 = new byte[r1]
            int r6 = 2 - r6
            r2 = 0
            if (r0 != 0) goto L19
            r4 = r6
            r5 = r7
            r3 = r2
            goto L2b
        L19:
            r3 = r2
        L1a:
            byte r4 = (byte) r5
            r1[r3] = r4
            if (r3 != r6) goto L27
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L27:
            int r3 = r3 + 1
            r4 = r0[r7]
        L2b:
            int r4 = -r4
            int r7 = r7 + 1
            int r5 = r5 + r4
            int r5 = r5 + 7
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.share.CrossPromotionHelper.a(byte, int, int, java.lang.Object[]):void");
    }

    public static void logAndOpenStore(Context context, String str, String str2) {
        logAndOpenStore(context, str, str2, null);
    }

    public static void logAndOpenStore(Context context, String str, String str2, Map<String, String> map) {
        LinkGenerator linkGeneratorAFInAppEventParameterName = AFInAppEventParameterName(context, str, str2, map, String.format(AFi1bSDK.AFKeystoreWrapper, AppsFlyerLib.getInstance().getHostPrefix(), AFb1tSDK.AFInAppEventType().getHostName()));
        if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, false)) {
            AFLogger.INSTANCE.i(AFg1jSDK.CROSS_PROMOTION, "CustomerUserId not set, track And Open Store is disabled", true);
            return;
        }
        if (AppsFlyerLib.getInstance().isStopped()) {
            AFLogger.INSTANCE.i(AFg1jSDK.CROSS_PROMOTION, "SDK is stopped, track And Open Store is disabled", true);
            return;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("af_campaign", str2);
        AppsFlyerLib.getInstance().logEvent(context, "af_cross_promotion", map);
        valueOf(linkGeneratorAFInAppEventParameterName.generateLink(), context, new AFi1aSDK(context));
    }

    public static void logCrossPromoteImpression(Context context, String str, String str2) {
        logCrossPromoteImpression(context, str, str2, null);
    }

    public static void logCrossPromoteImpression(Context context, String str, String str2, Map<String, String> map) {
        if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, false)) {
            AFLogger.INSTANCE.i(AFg1jSDK.CROSS_PROMOTION, "CustomerUserId not set, Promote Impression is disabled", true);
        } else if (AppsFlyerLib.getInstance().isStopped()) {
            AFLogger.INSTANCE.i(AFg1jSDK.CROSS_PROMOTION, "SDK is stopped, Promote Impression is disabled", true);
        } else {
            valueOf(AFInAppEventParameterName(context, str, str2, map, String.format(AFKeystoreWrapper, AppsFlyerLib.getInstance().getHostPrefix(), AFb1tSDK.AFInAppEventType().getHostName())).generateLink(), context, null);
        }
    }

    private static void valueOf(String str, Context context, AFi1aSDK aFi1aSDK) {
        AFb1tSDK aFb1tSDKAFInAppEventType = AFb1tSDK.AFInAppEventType();
        aFb1tSDKAFInAppEventType.valueOf(context);
        AFd1mSDK aFd1mSDKValues = aFb1tSDKAFInAppEventType.values();
        AFf1vSDK aFf1vSDK = new AFf1vSDK(aFd1mSDKValues, str, aFi1aSDK);
        AFe1cSDK aFe1cSDKI = aFd1mSDKValues.i();
        aFe1cSDKI.AFInAppEventParameterName.execute(aFe1cSDKI.new AnonymousClass5(aFf1vSDK));
    }

    private static LinkGenerator AFInAppEventParameterName(Context context, String str, String str2, Map<String, String> map, String str3) {
        LinkGenerator linkGenerator = new LinkGenerator("af_cross_promotion");
        linkGenerator.AFInAppEventParameterName = str3;
        linkGenerator.values = str;
        linkGenerator.addParameter("af_siteid", context.getPackageName());
        if (str2 != null) {
            linkGenerator.setCampaign(str2);
        }
        if (map != null) {
            linkGenerator.addParameters(map);
        }
        String string = AppsFlyerProperties.getInstance().getString("advertiserId");
        if (string != null) {
            linkGenerator.addParameter("advertising_id", string);
        }
        return linkGenerator;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void setUrl(java.util.Map<java.lang.String, java.lang.String> r8) {
        /*
            java.util.Set r8 = r8.entrySet()
            java.util.Iterator r8 = r8.iterator()
        L8:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L5d
            java.lang.Object r0 = r8.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getValue()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getKey()
            java.lang.String r0 = (java.lang.String) r0
            int r2 = r0.hashCode()
            r3 = 96801(0x17a21, float:1.35647E-40)
            r4 = 1
            if (r2 == r3) goto L39
            r3 = 120623625(0x7309209, float:1.3283684E-34)
            if (r2 != r3) goto L52
            java.lang.String r2 = "impression"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L52
            r3 = r4
            goto L53
        L39:
            byte[] r2 = com.appsflyer.share.CrossPromotionHelper.$$a
            r3 = 0
            r2 = r2[r3]
            int r2 = r2 - r4
            byte r2 = (byte) r2
            byte r5 = (byte) r2
            byte r6 = (byte) r5
            java.lang.Object[] r7 = new java.lang.Object[r4]
            a(r2, r5, r6, r7)
            r2 = r7[r3]
            java.lang.String r2 = (java.lang.String) r2
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L52
            goto L53
        L52:
            r3 = -1
        L53:
            if (r3 == 0) goto L5a
            if (r3 != r4) goto L8
            com.appsflyer.share.CrossPromotionHelper.AFKeystoreWrapper = r1
            goto L8
        L5a:
            com.appsflyer.internal.AFi1bSDK.AFKeystoreWrapper = r1
            goto L8
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.share.CrossPromotionHelper.setUrl(java.util.Map):void");
    }
}
