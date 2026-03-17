package com.appsflyer.internal;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class AFi1vSDK extends AFh1aSDK {
    private final AFd1mSDK valueOf;

    public AFi1vSDK(Runnable runnable, AFd1mSDK aFd1mSDK) {
        super("store", "huawei", runnable);
        this.valueOf = aFd1mSDK;
    }

    @Override // com.appsflyer.internal.AFi1pSDK
    public final void AFInAppEventType(Context context) {
        AFInAppEventParameterName(this.valueOf.valueOf(), new AFc1aSDK<Map<String, Object>>(context, this.valueOf, "com.huawei.appmarket.commondata", "FFE391E0EA186D0734ED601E4E70E3224B7309D48E2075BAC46D8C667EAE7212", "3BAF59A2E5331C30675FAB35FF5FFF0D116142D3D4664F1C3CB804068B40614F") { // from class: com.appsflyer.internal.AFi1vSDK.2
            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Removed duplicated region for block: B:22:0x010e A[PHI: r4
              0x010e: PHI (r4v7 android.database.Cursor) = (r4v6 android.database.Cursor), (r4v8 android.database.Cursor) binds: [B:21:0x010c, B:15:0x00f8] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.appsflyer.internal.AFc1aSDK
            /* JADX INFO: renamed from: AFInAppEventType, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.util.Map<java.lang.String, java.lang.Object> valueOf() {
                /*
                    Method dump skipped, instruction units count: 289
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFi1vSDK.AnonymousClass2.valueOf():java.util.Map");
            }
        });
    }
}
