package com.auth0.android.provider;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
abstract class CallbackHelper {
    CallbackHelper() {
    }

    static Map<String, String> IsEnabledMessage(Uri uri) {
        if (uri == null) {
            return Collections.emptyMap();
        }
        String query = uri.getQuery() != null ? uri.getQuery() : uri.getFragment();
        if (query == null) {
            return new HashMap();
        }
        String[] strArrSplit = query.length() > 0 ? query.split("&") : new String[0];
        HashMap map = new HashMap(strArrSplit.length);
        for (String str : strArrSplit) {
            String[] strArrSplit2 = str.split("=");
            if (strArrSplit2.length == 2) {
                map.put(strArrSplit2[0], strArrSplit2[1]);
            }
        }
        return map;
    }
}
