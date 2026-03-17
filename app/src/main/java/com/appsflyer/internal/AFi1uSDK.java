package com.appsflyer.internal;

import android.content.Context;
import com.appsflyer.internal.AFi1wSDK;
import java.util.concurrent.ExecutorService;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class AFi1uSDK extends AFi1zSDK {
    private static final byte[] $$a = {97, 113, 109, -41, -8, 7};
    private static final int $$b = 75;
    private final ExecutorService AFKeystoreWrapper;
    private final Runnable d;
    private final AFi1ySDK e;
    private String force;
    private final AFd1pSDK valueOf;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0029 -> B:11:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, int r7, byte r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 4
            int r6 = 4 - r6
            int r7 = r7 * 2
            int r0 = 3 - r7
            byte[] r1 = com.appsflyer.internal.AFi1uSDK.$$a
            int r8 = r8 * 3
            int r8 = 97 - r8
            byte[] r0 = new byte[r0]
            int r7 = 2 - r7
            r2 = 0
            if (r1 != 0) goto L19
            r3 = r8
            r4 = r2
            r8 = r6
            goto L2f
        L19:
            r3 = r2
        L1a:
            byte r4 = (byte) r8
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L29
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L29:
            r3 = r1[r6]
            r5 = r8
            r8 = r6
            r6 = r3
            r3 = r5
        L2f:
            int r6 = -r6
            int r3 = r3 + r6
            int r6 = r3 + 7
            int r8 = r8 + 1
            r3 = r4
            r5 = r8
            r8 = r6
            r6 = r5
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFi1uSDK.a(byte, int, byte, java.lang.Object[]):void");
    }

    @Override // com.appsflyer.internal.AFi1pSDK
    public final void AFInAppEventType(final Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        if (!AFKeystoreWrapper(context)) {
            this.d.run();
        } else {
            this.AFKeystoreWrapper.execute(new Runnable() { // from class: com.appsflyer.internal.AFi1uSDK$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AFi1uSDK.AFInAppEventType(this.f$0, context);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0060 A[PHI: r0
      0x0060: PHI (r0v6 java.lang.String) = (r0v5 java.lang.String), (r0v11 java.lang.String), (r0v16 java.lang.String) binds: [B:11:0x0027, B:17:0x0042, B:23:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean AFKeystoreWrapper(android.content.Context r5) {
        /*
            r4 = this;
            boolean r0 = r4.AFInAppEventParameterName()
            r1 = 0
            if (r0 != 0) goto Ld
            java.lang.String r5 = "[MetaReferrer]: Referrer collection disallowed by counter."
            com.appsflyer.AFLogger.afDebugLog(r5)
            return r1
        Ld:
            com.appsflyer.internal.AFd1pSDK r0 = r4.valueOf
            java.lang.String r2 = "com.facebook.sdk.ApplicationId"
            java.lang.String r0 = r0.AFInAppEventParameterName(r2)
            r2 = r0
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r3 = 0
            if (r2 == 0) goto L21
            int r2 = r2.length()
            if (r2 != 0) goto L27
        L21:
            java.lang.String r0 = "[MetaReferrer]: Facebook app id Manifest metadata is not found."
            com.appsflyer.AFLogger.afDebugLog(r0)
            r0 = r3
        L27:
            if (r0 != 0) goto L60
            com.appsflyer.internal.AFd1pSDK r0 = r4.valueOf
            java.lang.String r2 = "facebook_application_id"
            java.lang.String r0 = r0.valueOf(r2)
            r2 = r0
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            if (r2 == 0) goto L3c
            int r2 = r2.length()
            if (r2 != 0) goto L42
        L3c:
            java.lang.String r0 = "[MetaReferrer]: Facebook app id string resource is not found."
            com.appsflyer.AFLogger.afDebugLog(r0)
            r0 = r3
        L42:
            if (r0 != 0) goto L60
            com.appsflyer.internal.AFd1pSDK r0 = r4.valueOf
            java.lang.String r2 = "com.appsflyer.FacebookApplicationId"
            java.lang.String r0 = r0.AFInAppEventParameterName(r2)
            r2 = r0
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            if (r2 == 0) goto L57
            int r2 = r2.length()
            if (r2 != 0) goto L5d
        L57:
            java.lang.String r0 = "[MetaReferrer]: AF Facebook app id Manifest metadata is not found."
            com.appsflyer.AFLogger.afDebugLog(r0)
            r0 = r3
        L5d:
            if (r0 != 0) goto L60
            goto L61
        L60:
            r3 = r0
        L61:
            r4.force = r3
            if (r3 != 0) goto L6b
            java.lang.String r5 = "[MetaReferrer]: Referrer collection disallowed by missing Facebook app id."
            com.appsflyer.AFLogger.afDebugLog(r5)
            return r1
        L6b:
            boolean r5 = r4.valueOf(r5)
            if (r5 != 0) goto L77
            java.lang.String r5 = "[MetaReferrer]: Referrer collection disallowed by missing content providers."
            com.appsflyer.AFLogger.afDebugLog(r5)
            return r1
        L77:
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFi1uSDK.AFKeystoreWrapper(android.content.Context):boolean");
    }

    private final boolean valueOf(Context context) {
        int i = AFa1uSDK.AFInAppEventType[this.e.ordinal()];
        if (i == 1) {
            return values(context);
        }
        if (i == 2) {
            return AFInAppEventParameterName(context);
        }
        throw new NoWhenBranchMatchedException();
    }

    private static boolean values(Context context) {
        return context.getPackageManager().resolveContentProvider("com.facebook.katana.provider.InstallReferrerProvider", 0) != null;
    }

    private static boolean AFInAppEventParameterName(Context context) {
        return context.getPackageManager().resolveContentProvider("com.instagram.contentprovider.InstallReferrerProvider", 0) != null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AFi1uSDK(AFd1pSDK aFd1pSDK, ExecutorService executorService, AFi1ySDK aFi1ySDK, Runnable runnable, Runnable runnable2) {
        String str;
        Intrinsics.checkNotNullParameter(aFd1pSDK, "");
        Intrinsics.checkNotNullParameter(executorService, "");
        Intrinsics.checkNotNullParameter(aFi1ySDK, "");
        Intrinsics.checkNotNullParameter(runnable, "");
        Intrinsics.checkNotNullParameter(runnable2, "");
        int i = AFi1wSDK.AFa1vSDK.AFInAppEventParameterName[aFi1ySDK.ordinal()];
        if (i == 1) {
            str = "facebook";
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = "instagram";
        }
        byte b = (byte) 0;
        byte b2 = b;
        Object[] objArr = new Object[1];
        a(b, b2, b2, objArr);
        super((String) objArr[0], str, aFd1pSDK, runnable);
        this.valueOf = aFd1pSDK;
        this.AFKeystoreWrapper = executorService;
        this.e = aFi1ySDK;
        this.d = runnable2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01c1 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01c8 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ca A[DONT_GENERATE, PHI: r6
      0x01ca: PHI (r6v8 android.content.ContentProviderClient) = 
      (r6v6 android.content.ContentProviderClient)
      (r6v14 android.content.ContentProviderClient)
      (r6v14 android.content.ContentProviderClient)
     binds: [B:83:0x01c8, B:57:0x0195, B:66:0x01a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ce A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01d0 A[DONT_GENERATE, PHI: r6
      0x01d0: PHI (r6v7 android.content.ContentProviderClient) = 
      (r6v6 android.content.ContentProviderClient)
      (r6v14 android.content.ContentProviderClient)
      (r6v14 android.content.ContentProviderClient)
     binds: [B:85:0x01ce, B:59:0x0198, B:68:0x01ac] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void AFInAppEventType(com.appsflyer.internal.AFi1uSDK r18, android.content.Context r19) {
        /*
            Method dump skipped, instruction units count: 501
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFi1uSDK.AFInAppEventType(com.appsflyer.internal.AFi1uSDK, android.content.Context):void");
    }

    public final /* synthetic */ class AFa1uSDK {
        public static final /* synthetic */ int[] AFInAppEventType;

        static {
            int[] iArr = new int[AFi1ySDK.values().length];
            iArr[AFi1ySDK.FACEBOOK.ordinal()] = 1;
            iArr[AFi1ySDK.INSTAGRAM.ordinal()] = 2;
            AFInAppEventType = iArr;
        }
    }
}
