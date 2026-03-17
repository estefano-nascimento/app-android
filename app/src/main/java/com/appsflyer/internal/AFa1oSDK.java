package com.appsflyer.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class AFa1oSDK {
    public static JSONObject AFInAppEventParameterName(Map<String, ?> map) {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            try {
                jSONObject.put(entry.getKey(), values(entry.getValue()));
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }

    public static JSONObject valueOf(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    private static Object values(Object obj) {
        if (obj == null) {
            return JSONObject.NULL;
        }
        if ((obj instanceof JSONArray) || (obj instanceof JSONObject) || obj.equals(JSONObject.NULL)) {
            return obj;
        }
        try {
            if (obj instanceof Collection) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    jSONArray.put(values(it.next()));
                }
                return jSONArray;
            }
            if (obj.getClass().isArray()) {
                int length = Array.getLength(obj);
                JSONArray jSONArray2 = new JSONArray();
                for (int i = 0; i < length; i++) {
                    jSONArray2.put(values(Array.get(obj, i)));
                }
                return jSONArray2;
            }
            if (obj instanceof Map) {
                return AFInAppEventParameterName((Map<String, ?>) obj);
            }
            return ((obj instanceof Boolean) || (obj instanceof Byte) || (obj instanceof Character) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Short) || (obj instanceof String)) ? obj : obj.toString();
        } catch (Exception unused) {
            return JSONObject.NULL;
        }
    }

    public static Map<String, Object> AFInAppEventParameterName(JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objAFInAppEventParameterName = jSONObject.get(next);
            if (objAFInAppEventParameterName instanceof JSONArray) {
                objAFInAppEventParameterName = values((JSONArray) objAFInAppEventParameterName);
            } else if (objAFInAppEventParameterName instanceof JSONObject) {
                objAFInAppEventParameterName = AFInAppEventParameterName((JSONObject) objAFInAppEventParameterName);
            }
            map.put(next, objAFInAppEventParameterName);
        }
        return map;
    }

    private static List<Object> values(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object objAFInAppEventParameterName = jSONArray.get(i);
            if (objAFInAppEventParameterName instanceof JSONArray) {
                objAFInAppEventParameterName = values((JSONArray) objAFInAppEventParameterName);
            } else if (objAFInAppEventParameterName instanceof JSONObject) {
                objAFInAppEventParameterName = AFInAppEventParameterName((JSONObject) objAFInAppEventParameterName);
            }
            arrayList.add(objAFInAppEventParameterName);
        }
        return arrayList;
    }

    static AFg1iSDK AFInAppEventType(Context context) {
        if (context instanceof Activity) {
            return AFg1iSDK.activity;
        }
        if (context instanceof Application) {
            return AFg1iSDK.application;
        }
        return AFg1iSDK.other;
    }
}
