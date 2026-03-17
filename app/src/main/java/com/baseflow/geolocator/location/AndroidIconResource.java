package com.baseflow.geolocator.location;

import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class AndroidIconResource {
    final String IsEnabledMessage;
    final String IsEnabledMessageCompanion;

    public static AndroidIconResource ColorUtilsCompanion(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        return new AndroidIconResource((String) map.get("name"), (String) map.get("defType"));
    }

    private AndroidIconResource(String str, String str2) {
        this.IsEnabledMessageCompanion = str;
        this.IsEnabledMessage = str2;
    }
}
