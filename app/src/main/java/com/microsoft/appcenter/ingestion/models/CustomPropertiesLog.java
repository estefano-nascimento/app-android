package com.microsoft.appcenter.ingestion.models;

import com.microsoft.appcenter.ingestion.models.json.JSONDateUtils;
import com.microsoft.appcenter.ingestion.models.json.JSONUtils;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes10.dex */
public class CustomPropertiesLog extends AbstractLog {
    private static final String PROPERTIES = "properties";
    private static final String PROPERTY_NAME = "name";
    private static final String PROPERTY_TYPE = "type";
    private static final String PROPERTY_TYPE_BOOLEAN = "boolean";
    private static final String PROPERTY_TYPE_CLEAR = "clear";
    private static final String PROPERTY_TYPE_DATETIME = "dateTime";
    private static final String PROPERTY_TYPE_NUMBER = "number";
    private static final String PROPERTY_TYPE_STRING = "string";
    private static final String PROPERTY_VALUE = "value";
    public static final String TYPE = "customProperties";
    private Map<String, Object> properties;

    private static Map<String, Object> readProperties(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONArray(PROPERTIES);
        HashMap map = new HashMap();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            map.put(jSONObject2.getString("name"), readPropertyValue(jSONObject2));
        }
        return map;
    }

    private static Object readPropertyValue(JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString("type");
        if (string.equals(PROPERTY_TYPE_CLEAR)) {
            return null;
        }
        if (string.equals(PROPERTY_TYPE_BOOLEAN)) {
            return Boolean.valueOf(jSONObject.getBoolean("value"));
        }
        if (string.equals(PROPERTY_TYPE_NUMBER)) {
            Object obj = jSONObject.get("value");
            if (obj instanceof Number) {
                return obj;
            }
            throw new JSONException("Invalid value type");
        }
        if (string.equals(PROPERTY_TYPE_DATETIME)) {
            return JSONDateUtils.toDate(jSONObject.getString("value"));
        }
        if (string.equals("string")) {
            return jSONObject.getString("value");
        }
        throw new JSONException("Invalid value type");
    }

    private static void writeProperties(JSONStringer jSONStringer, Map<String, Object> map) throws JSONException {
        if (map != null) {
            jSONStringer.key(PROPERTIES).array();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                jSONStringer.object();
                JSONUtils.ColorUtilsCompanion(jSONStringer, "name", entry.getKey());
                writePropertyValue(jSONStringer, entry.getValue());
                jSONStringer.endObject();
            }
            jSONStringer.endArray();
            return;
        }
        throw new JSONException("Properties cannot be null");
    }

    private static void writePropertyValue(JSONStringer jSONStringer, Object obj) throws JSONException {
        if (obj == null) {
            JSONUtils.ColorUtilsCompanion(jSONStringer, "type", PROPERTY_TYPE_CLEAR);
            return;
        }
        if (obj instanceof Boolean) {
            JSONUtils.ColorUtilsCompanion(jSONStringer, "type", PROPERTY_TYPE_BOOLEAN);
            JSONUtils.ColorUtilsCompanion(jSONStringer, "value", obj);
            return;
        }
        if (obj instanceof Number) {
            JSONUtils.ColorUtilsCompanion(jSONStringer, "type", PROPERTY_TYPE_NUMBER);
            JSONUtils.ColorUtilsCompanion(jSONStringer, "value", obj);
        } else if (obj instanceof Date) {
            JSONUtils.ColorUtilsCompanion(jSONStringer, "type", PROPERTY_TYPE_DATETIME);
            JSONUtils.ColorUtilsCompanion(jSONStringer, "value", JSONDateUtils.toString((Date) obj));
        } else {
            if (obj instanceof String) {
                JSONUtils.ColorUtilsCompanion(jSONStringer, "type", "string");
                JSONUtils.ColorUtilsCompanion(jSONStringer, "value", obj);
                return;
            }
            throw new JSONException("Invalid value type");
        }
    }

    @Override // com.microsoft.appcenter.ingestion.models.AbstractLog, com.microsoft.appcenter.ingestion.models.Model
    public void read(JSONObject jSONObject) throws JSONException {
        super.read(jSONObject);
        setProperties(readProperties(jSONObject));
    }

    @Override // com.microsoft.appcenter.ingestion.models.AbstractLog, com.microsoft.appcenter.ingestion.models.Model
    public void write(JSONStringer jSONStringer) throws JSONException {
        super.write(jSONStringer);
        writeProperties(jSONStringer, getProperties());
    }

    @Override // com.microsoft.appcenter.ingestion.models.AbstractLog
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        Map<String, Object> map = this.properties;
        Map<String, Object> map2 = ((CustomPropertiesLog) obj).properties;
        return map != null ? map.equals(map2) : map2 == null;
    }

    @Override // com.microsoft.appcenter.ingestion.models.AbstractLog
    public int hashCode() {
        int iHashCode = super.hashCode();
        Map<String, Object> map = this.properties;
        return (iHashCode * 31) + (map != null ? map.hashCode() : 0);
    }

    public void setProperties(Map<String, Object> map) {
        this.properties = map;
    }

    @Override // com.microsoft.appcenter.ingestion.models.Log
    public String getType() {
        return TYPE;
    }

    public Map<String, Object> getProperties() {
        return this.properties;
    }
}
