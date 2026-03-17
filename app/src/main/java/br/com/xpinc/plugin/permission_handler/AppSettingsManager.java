package br.com.xpinc.plugin.permission_handler;

/* JADX INFO: loaded from: classes8.dex */
final class AppSettingsManager {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    @FunctionalInterface
    interface OpenAppSettingsSuccessCallback {
        void IsEnabledMessageCompanion(boolean z);
    }

    AppSettingsManager() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        r5 = new android.content.Intent();
        r5.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        r5.addCategory("android.intent.category.DEFAULT");
        r0 = new java.lang.StringBuilder("package:");
        r0.append(r3.getPackageName());
        r5.setData(android.net.Uri.parse(r0.toString()));
        r5.addFlags(268435456);
        r5.addFlags(1073741824);
        r5.addFlags(8388608);
        r3.startActivity(r5);
        r4.IsEnabledMessageCompanion(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0066, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0067, code lost:
    
        r4.IsEnabledMessageCompanion(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x006a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r3 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r3 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        r5.IsEnabledMessageCompanion("PermissionHandler.AppSettingsManager", "Android context cannot be null.");
        r3 = br.com.xpinc.plugin.permission_handler.AppSettingsManager.FlutterError + 79;
        br.com.xpinc.plugin.permission_handler.AppSettingsManager.IsEnabledMessage = r3 % 128;
        r3 = r3 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void ColorUtilsCompanion(android.content.Context r3, br.com.xpinc.plugin.permission_handler.AppSettingsManager.OpenAppSettingsSuccessCallback r4, br.com.xpinc.plugin.permission_handler.ErrorCallback r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.plugin.permission_handler.AppSettingsManager.FlutterError
            int r1 = r1 + 123
            int r2 = r1 % 128
            br.com.xpinc.plugin.permission_handler.AppSettingsManager.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L15
            r1 = 55
            int r1 = r1 / r2
            if (r3 != 0) goto L28
            goto L17
        L15:
            if (r3 != 0) goto L28
        L17:
            java.lang.String r3 = "PermissionHandler.AppSettingsManager"
            java.lang.String r4 = "Android context cannot be null."
            r5.IsEnabledMessageCompanion(r3, r4)
            int r3 = br.com.xpinc.plugin.permission_handler.AppSettingsManager.FlutterError
            int r3 = r3 + 79
            int r4 = r3 % 128
            br.com.xpinc.plugin.permission_handler.AppSettingsManager.IsEnabledMessage = r4
            int r3 = r3 % r0
            return
        L28:
            android.content.Intent r5 = new android.content.Intent     // Catch: java.lang.Exception -> L67
            r5.<init>()     // Catch: java.lang.Exception -> L67
            java.lang.String r0 = "android.settings.APPLICATION_DETAILS_SETTINGS"
            r5.setAction(r0)     // Catch: java.lang.Exception -> L67
            java.lang.String r0 = "android.intent.category.DEFAULT"
            r5.addCategory(r0)     // Catch: java.lang.Exception -> L67
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L67
            java.lang.String r1 = "package:"
            r0.<init>(r1)     // Catch: java.lang.Exception -> L67
            java.lang.String r1 = r3.getPackageName()     // Catch: java.lang.Exception -> L67
            r0.append(r1)     // Catch: java.lang.Exception -> L67
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L67
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L67
            r5.setData(r0)     // Catch: java.lang.Exception -> L67
            r0 = 268435456(0x10000000, float:2.524355E-29)
            r5.addFlags(r0)     // Catch: java.lang.Exception -> L67
            r0 = 1073741824(0x40000000, float:2.0)
            r5.addFlags(r0)     // Catch: java.lang.Exception -> L67
            r0 = 8388608(0x800000, float:1.1754944E-38)
            r5.addFlags(r0)     // Catch: java.lang.Exception -> L67
            r3.startActivity(r5)     // Catch: java.lang.Exception -> L67
            r3 = 1
            r4.IsEnabledMessageCompanion(r3)     // Catch: java.lang.Exception -> L67
            return
        L67:
            r4.IsEnabledMessageCompanion(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.permission_handler.AppSettingsManager.ColorUtilsCompanion(android.content.Context, br.com.xpinc.plugin.permission_handler.AppSettingsManager$OpenAppSettingsSuccessCallback, br.com.xpinc.plugin.permission_handler.ErrorCallback):void");
    }
}
