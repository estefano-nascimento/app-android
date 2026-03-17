package com.adobe.marketing.mobile.flutter.flutter_aepedgeidentity;

import com.adobe.marketing.mobile.edge.identity.AuthenticatedState;
import com.adobe.marketing.mobile.edge.identity.IdentityItem;
import com.adobe.marketing.mobile.edge.identity.IdentityMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
class FlutterAEPEdgeIdentityDataBridge {
    private static final String AEP_AUTH_STATE_KEY = "authenticatedState";
    private static final String IDENTITY_MAP_KEY = "identityMap";
    private static final String ID_KEY = "id";
    private static final String IS_PRIMARY_KEY = "primary";

    FlutterAEPEdgeIdentityDataBridge() {
    }

    static Map mapFromIdentityMap(IdentityMap identityMap) {
        if (identityMap == null || identityMap.isEmpty()) {
            return null;
        }
        HashMap map = new HashMap();
        for (String str : identityMap.getNamespaces()) {
            List<IdentityItem> identityItemsForNamespace = identityMap.getIdentityItemsForNamespace(str);
            ArrayList arrayList = new ArrayList();
            for (IdentityItem identityItem : identityItemsForNamespace) {
                HashMap map2 = new HashMap();
                map2.put("primary", Boolean.valueOf(identityItem.isPrimary()));
                map2.put(AEP_AUTH_STATE_KEY, identityItem.getAuthenticatedState().getName());
                map2.put("id", identityItem.getId());
                arrayList.add(map2);
            }
            if (!arrayList.isEmpty()) {
                map.put(str, arrayList);
            }
        }
        return map;
    }

    static IdentityMap mapToIdentityMap(Map<String, Map<String, List<Map<String, Object>>>> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        IdentityMap identityMap = new IdentityMap();
        for (Map.Entry<String, List<Map<String, Object>>> entry : map.get(IDENTITY_MAP_KEY).entrySet()) {
            String key = entry.getKey();
            List<Map<String, Object>> value = entry.getValue();
            if (value != null) {
                for (int i = 0; i < value.size(); i++) {
                    IdentityItem identityItemMapToIdentityItem = mapToIdentityItem(value.get(i));
                    if (identityItemMapToIdentityItem != null) {
                        identityMap.addItem(identityItemMapToIdentityItem, key);
                    }
                }
            }
        }
        return identityMap;
    }

    static IdentityItem mapToIdentityItem(Map map) {
        String nullableString;
        if (map == null || map.isEmpty() || (nullableString = getNullableString(map, "id")) == null) {
            return null;
        }
        return new IdentityItem(nullableString, getAuthenticatedState(map, AEP_AUTH_STATE_KEY), getBoolean(map, "primary").booleanValue());
    }

    private static AuthenticatedState getAuthenticatedState(Map map, String str) {
        return AuthenticatedState.fromString(getNullableString(map, str));
    }

    private static String getNullableString(Map map, String str) {
        if (map.containsKey(str) && (map.get(str) instanceof String)) {
            return (String) map.get(str);
        }
        return null;
    }

    private static Boolean getBoolean(Map map, String str) {
        if (map.containsKey(str) && (map.get(str) instanceof Boolean)) {
            return (Boolean) map.get(str);
        }
        return null;
    }
}
