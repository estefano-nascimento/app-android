package com.adobe.marketing.mobile.internal;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.adobe.marketing.mobile.services.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\fH\u0000¢\u0006\u0004\b\u0011\u0010\u0010J;\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0014\u0010!\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0014\u0010\"\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u001fR \u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010\u001fR\u0014\u0010&\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\u001fR\u0014\u0010'\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010\u001fR\u0014\u0010(\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010\u001fR\u0014\u0010)\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010\u001fR$\u0010,\u001a\u0012\u0012\u0004\u0012\u00020\u00070*j\b\u0012\u0004\u0012\u00020\u0007`+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-"}, d2 = {"Lcom/adobe/marketing/mobile/internal/DataMarshaller;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "", "marshal", "(Landroid/app/Activity;)Ljava/util/Map;", "Landroid/content/Intent;", "intent", "", "marshalledData", "", "marshalIntentData", "(Landroid/content/Intent;Ljava/util/Map;)V", "marshalIntentExtras$core_phoneRelease", "Landroid/os/Bundle;", "bundle", "originalKey", "transformedKey", "processAndRemoveKnownKey", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Landroid/net/Uri;", "cleanAdobeQueryKeys", "(Landroid/net/Uri;)Landroid/net/Uri;", "", "containAdobeQueryKeys", "(Landroid/net/Uri;)Z", "ADOBE_QUERY_KEYS_DEEPLINK_ID", "Ljava/lang/String;", "ADOBE_QUERY_KEYS_PREVIEW_TOKEN", "ADOBE_QUERY_KEYS_PREVIEW_URL", "DEEPLINK_KEY", "KNOWN_KEYS_MAP", "Ljava/util/Map;", "LEGACY_PUSH_MESSAGE_ID", "LOCAL_NOTIFICATION_ID_KEY", "LOG_TAG", "NOTIFICATION_IDENTIFIER_KEY", "PUSH_MESSAGE_ID_KEY", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "adobeQueryKeys", "Ljava/util/ArrayList;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DataMarshaller {
    private static final String DEEPLINK_KEY = "deeplink";
    private static final String LOG_TAG = "DataMarshaller";
    public static final DataMarshaller INSTANCE = new DataMarshaller();
    private static final String LEGACY_PUSH_MESSAGE_ID = "adb_m_id";
    private static final String PUSH_MESSAGE_ID_KEY = "pushmessageid";
    private static final String NOTIFICATION_IDENTIFIER_KEY = "NOTIFICATION_IDENTIFIER";
    private static final String LOCAL_NOTIFICATION_ID_KEY = "notificationid";
    private static final Map<String, String> KNOWN_KEYS_MAP = MapsKt.mapOf(TuplesKt.to(LEGACY_PUSH_MESSAGE_ID, PUSH_MESSAGE_ID_KEY), TuplesKt.to(NOTIFICATION_IDENTIFIER_KEY, LOCAL_NOTIFICATION_ID_KEY));
    private static final String ADOBE_QUERY_KEYS_DEEPLINK_ID = "a.deeplink.id";
    private static final String ADOBE_QUERY_KEYS_PREVIEW_TOKEN = "at_preview_token";
    private static final String ADOBE_QUERY_KEYS_PREVIEW_URL = "at_preview_endpoint";
    private static final ArrayList<String> adobeQueryKeys = CollectionsKt.arrayListOf(ADOBE_QUERY_KEYS_DEEPLINK_ID, ADOBE_QUERY_KEYS_PREVIEW_TOKEN, ADOBE_QUERY_KEYS_PREVIEW_URL);

    private DataMarshaller() {
    }

    @JvmStatic
    public static final Map<String, Object> marshal(Activity activity) {
        Intent intent;
        if (activity == null || (intent = activity.getIntent()) == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DataMarshaller dataMarshaller = INSTANCE;
        dataMarshaller.marshalIntentExtras$core_phoneRelease(intent, linkedHashMap);
        dataMarshaller.marshalIntentData(intent, linkedHashMap);
        return linkedHashMap;
    }

    public final void marshalIntentExtras$core_phoneRelease(Intent intent, Map<String, Object> marshalledData) {
        Object obj;
        String string;
        Intrinsics.checkNotNullParameter(intent, "");
        Intrinsics.checkNotNullParameter(marshalledData, "");
        Bundle extras = intent.getExtras();
        if (extras == null) {
            return;
        }
        for (Map.Entry<String, String> entry : KNOWN_KEYS_MAP.entrySet()) {
            INSTANCE.processAndRemoveKnownKey(extras, entry.getKey(), entry.getValue(), marshalledData);
        }
        try {
            Set<String> setKeySet = extras.keySet();
            if (setKeySet != null) {
                for (String str : setKeySet) {
                    try {
                        if (!KNOWN_KEYS_MAP.containsKey(str) && (obj = extras.get(str)) != null && (string = obj.toString()) != null && string.length() > 0) {
                            Intrinsics.checkNotNullExpressionValue(str, "");
                            marshalledData.put(str, obj);
                        }
                    } catch (Exception e) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Failed to retrieve data (key = ");
                        sb.append(str);
                        sb.append(") from Activity, error is: ");
                        sb.append(e.getMessage());
                        Log.error(CoreConstants.LOG_TAG, LOG_TAG, sb.toString(), new Object[0]);
                    }
                }
            }
        } catch (Exception e2) {
            StringBuilder sb2 = new StringBuilder("Failed to retrieve data from Activity, error is: ");
            sb2.append(e2.getMessage());
            Log.error(CoreConstants.LOG_TAG, LOG_TAG, sb2.toString(), new Object[0]);
        }
    }

    private final void processAndRemoveKnownKey(Bundle bundle, String originalKey, String transformedKey, Map<String, Object> marshalledData) {
        try {
            String string = bundle.getString(originalKey);
            if (string != null) {
                if (string.length() <= 0) {
                    string = null;
                }
                if (string != null) {
                    marshalledData.put(transformedKey, string);
                }
            }
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("Failed to retrieve data (key = ");
            sb.append(originalKey);
            sb.append(") from Activity, error is: ");
            sb.append(e.getMessage());
            Log.error(CoreConstants.LOG_TAG, LOG_TAG, sb.toString(), new Object[0]);
        }
        try {
            bundle.remove(originalKey);
        } catch (Exception e2) {
            StringBuilder sb2 = new StringBuilder("Failed to remove known key (");
            sb2.append(originalKey);
            sb2.append(") from bundle, error is: ");
            sb2.append(e2.getMessage());
            Log.error(CoreConstants.LOG_TAG, LOG_TAG, sb2.toString(), new Object[0]);
        }
    }

    private final void marshalIntentData(Intent intent, Map<String, Object> marshalledData) {
        Uri data = intent.getData();
        if (data == null) {
            return;
        }
        String string = data.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        if (string.length() == 0) {
            return;
        }
        StringBuilder sb = new StringBuilder("Receiving the Activity Uri ");
        sb.append(data);
        Log.trace(CoreConstants.LOG_TAG, LOG_TAG, sb.toString(), new Object[0]);
        String string2 = data.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "");
        marshalledData.put(DEEPLINK_KEY, string2);
        if (containAdobeQueryKeys(data)) {
            intent.setData(cleanAdobeQueryKeys(data));
        }
    }

    private final boolean containAdobeQueryKeys(Uri uri) {
        Set<String> queryParameterNames;
        if (!uri.isHierarchical() || (queryParameterNames = uri.getQueryParameterNames()) == null) {
            return false;
        }
        ArrayList<String> arrayList = adobeQueryKeys;
        if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
            return false;
        }
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            if (queryParameterNames.contains((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    private final Uri cleanAdobeQueryKeys(Uri uri) {
        List<String> queryParameters;
        if (!uri.isHierarchical()) {
            return uri;
        }
        try {
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            if (queryParameterNames == null || queryParameterNames.isEmpty()) {
                return uri;
            }
            Uri.Builder builderBuildUpon = uri.buildUpon();
            builderBuildUpon.clearQuery();
            for (String str : queryParameterNames) {
                if (!adobeQueryKeys.contains(str) && (queryParameters = uri.getQueryParameters(str)) != null) {
                    Iterator<T> it = queryParameters.iterator();
                    while (it.hasNext()) {
                        builderBuildUpon.appendQueryParameter(str, (String) it.next());
                    }
                }
            }
            Uri uriBuild = builderBuildUpon.build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "");
            return uriBuild;
        } catch (UnsupportedOperationException unused) {
            return uri;
        }
    }
}
