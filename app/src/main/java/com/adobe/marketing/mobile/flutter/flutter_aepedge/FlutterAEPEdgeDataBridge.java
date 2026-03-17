package com.adobe.marketing.mobile.flutter.flutter_aepedge;

import com.adobe.marketing.mobile.EdgeEventHandle;
import com.adobe.marketing.mobile.ExperienceEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
class FlutterAEPEdgeDataBridge {
    private static final String DATASET_IDENTIFIER_KEY = "datasetIdentifier";
    private static final String DATASTREAM_CONFIG_OVERRIDE_KEY = "datastreamConfigOverride";
    private static final String DATASTREAM_ID_OVERRIDE_KEY = "datastreamIdOverride";
    private static final String DATA_KEY = "data";
    private static final String PAYLOAD_KEY = "payload";
    private static final String TAG = "FlutterAEPEdgeDataBridge";
    private static final String TYPE_KEY = "type";
    private static final String XDM_DATA_KEY = "xdmData";

    FlutterAEPEdgeDataBridge() {
    }

    protected static ExperienceEvent eventFromMap(Map map) {
        Map<String, Object> nullableMap;
        if (map == null || (nullableMap = getNullableMap(map, XDM_DATA_KEY)) == null) {
            return null;
        }
        Map<String, Object> nullableMap2 = getNullableMap(map, "data");
        String nullableString = getNullableString(map, DATASET_IDENTIFIER_KEY);
        String nullableString2 = getNullableString(map, DATASTREAM_ID_OVERRIDE_KEY);
        Map<String, Object> nullableMap3 = getNullableMap(map, DATASTREAM_CONFIG_OVERRIDE_KEY);
        if (nullableString2 != null || nullableMap3 != null) {
            return new ExperienceEvent.Builder().setXdmSchema(nullableMap).setData(nullableMap2).setDatastreamIdOverride(nullableString2).setDatastreamConfigOverride(nullableMap3).build();
        }
        return new ExperienceEvent.Builder().setXdmSchema(nullableMap, nullableString).setData(nullableMap2).build();
    }

    protected static Map mapFromEdgeEventHandle(EdgeEventHandle edgeEventHandle) {
        if (edgeEventHandle == null) {
            return null;
        }
        HashMap map = new HashMap();
        if (edgeEventHandle.getType() != null) {
            map.put("type", edgeEventHandle.getType());
        }
        if (edgeEventHandle.getPayload() != null) {
            edgeEventHandle.getPayload().size();
            map.put(PAYLOAD_KEY, arrayUtil(edgeEventHandle.getPayload().toArray()));
        }
        return map;
    }

    private static String getNullableString(Map map, String str) {
        if (map.containsKey(str) && (map.get(str) instanceof String)) {
            return (String) map.get(str);
        }
        return null;
    }

    private static Map getNullableMap(Map map, String str) {
        if (map.containsKey(str) && (map.get(str) instanceof Map)) {
            return (Map) map.get(str);
        }
        return null;
    }

    private static List<?> arrayUtil(Object obj) {
        ArrayList arrayList = new ArrayList();
        if (obj.getClass().isArray()) {
            return Arrays.asList((Object[]) obj);
        }
        return obj instanceof Collection ? new ArrayList((Collection) obj) : arrayList;
    }
}
