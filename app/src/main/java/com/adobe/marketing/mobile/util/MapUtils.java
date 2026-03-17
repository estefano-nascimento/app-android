package com.adobe.marketing.mobile.util;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class MapUtils {
    private MapUtils() {
    }

    public static boolean isNullOrEmpty(Map<?, ?> map) {
        return map == null || map.isEmpty();
    }

    public static void putIfNotEmpty(Map<String, Object> map, String str, Object obj) {
        boolean zIsEmpty;
        if (map == null || str == null || obj == null) {
            return;
        }
        if (obj instanceof String) {
            zIsEmpty = ((String) obj).isEmpty();
        } else if (obj instanceof Map) {
            zIsEmpty = ((Map) obj).isEmpty();
        } else {
            if (obj instanceof Collection) {
                zIsEmpty = ((Collection) obj).isEmpty();
            }
            map.put(str, obj);
        }
        if (zIsEmpty) {
            return;
        }
        map.put(str, obj);
    }
}
