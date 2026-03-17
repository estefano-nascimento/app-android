package com.appsflyer.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.adobe.marketing.mobile.internal.configuration.MobileIdentitiesProvider;

/* JADX INFO: loaded from: classes4.dex */
final class AFb1kSDK extends AFc1aSDK<String> {
    AFb1kSDK(Context context, AFd1mSDK aFd1mSDK) {
        super(context, aFd1mSDK, "com.facebook.katana.provider.AttributionIdProvider", "E3F9E1E0CF99D0E56A055BA65E241B3399F7CEA524326B0CDD6EC1327ED0FDC1");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.appsflyer.internal.AFc1aSDK
    /* JADX INFO: renamed from: AFInAppEventType, reason: merged with bridge method [inline-methods] */
    public String valueOf() throws Throwable {
        Cursor cursor = null;
        try {
            ContentResolver contentResolver = this.AFInAppEventType.getContentResolver();
            StringBuilder sb = new StringBuilder("content://");
            sb.append(this.values);
            Cursor cursorQuery = contentResolver.query(Uri.parse(sb.toString()), new String[]{MobileIdentitiesProvider.SharedStateKeys.Analytics.ANALYTICS_ID}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(MobileIdentitiesProvider.SharedStateKeys.Analytics.ANALYTICS_ID));
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return string;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final String AFKeystoreWrapper() {
        this.AFInAppEventParameterName.AFInAppEventParameterName().execute(this.AFKeystoreWrapper);
        return (String) super.values();
    }

    @Override // com.appsflyer.internal.AFc1aSDK
    public final /* synthetic */ String values() {
        this.AFInAppEventParameterName.AFInAppEventParameterName().execute(this.AFKeystoreWrapper);
        return (String) super.values();
    }
}
