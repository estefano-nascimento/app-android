package com.appsflyer.internal;

import android.content.Context;
import android.database.Cursor;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class AFi1tSDK extends AFh1aSDK {
    private final AFd1mSDK valueOf;

    public AFi1tSDK(Runnable runnable, AFd1mSDK aFd1mSDK) {
        super("store", "samsung", runnable);
        this.valueOf = aFd1mSDK;
    }

    @Override // com.appsflyer.internal.AFi1pSDK
    public final void AFInAppEventType(Context context) {
        AFInAppEventParameterName(this.valueOf.valueOf(), new AFc1aSDK<Map<String, Object>>(context, this.valueOf, "com.sec.android.app.samsungapps.referrer", "FBA3AF4E7757D9016E953FB3EE4671CA2BD9AF725F9A53D52ED4A38EAAA08901") { // from class: com.appsflyer.internal.AFi1tSDK.1
            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Removed duplicated region for block: B:24:0x00d5 A[PHI: r3
              0x00d5: PHI (r3v1 android.database.Cursor) = (r3v0 android.database.Cursor), (r3v3 android.database.Cursor) binds: [B:23:0x00d3, B:17:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.appsflyer.internal.AFc1aSDK
            /* JADX INFO: renamed from: AFKeystoreWrapper, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.util.Map<java.lang.String, java.lang.Object> valueOf() {
                /*
                    Method dump skipped, instruction units count: 282
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFi1tSDK.AnonymousClass1.valueOf():java.util.Map");
            }

            private static void AFInAppEventType(String str, Map<String, Object> map, Cursor cursor) {
                int columnIndex = cursor.getColumnIndex(str);
                if (columnIndex == -1) {
                    return;
                }
                long j = cursor.getLong(columnIndex);
                if (j == 0) {
                    return;
                }
                map.put(str, Long.valueOf(j));
            }

            private static void AFKeystoreWrapper(String str, Map<String, Object> map, Cursor cursor) {
                String string;
                int columnIndex = cursor.getColumnIndex(str);
                if (columnIndex == -1 || (string = cursor.getString(columnIndex)) == null) {
                    return;
                }
                map.put(str, string);
            }
        });
    }
}
