package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.services.DataEntity;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.JSONUtils;
import java.util.Collections;
import java.util.Date;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
final class EdgeDataEntity {
    private static final String CONFIGURATION_KEY = "configuration";
    private static final String EVENT_KEY = "event";
    private static final String IDENTITY_MAP_KEY = "identityMap";
    private static final String LOG_SOURCE = "EdgeDataEntity";
    private final Map<String, Object> configuration;
    private final Event event;
    private final Map<String, Object> identityMap;

    EdgeDataEntity(Event event, Map<String, Object> map, Map<String, Object> map2) {
        if (event == null) {
            throw new IllegalArgumentException();
        }
        this.event = event;
        this.configuration = map == null ? Collections.emptyMap() : Utils.deepCopy(map);
        this.identityMap = map2 == null ? Collections.emptyMap() : Utils.deepCopy(map2);
    }

    EdgeDataEntity(Event event) {
        this(event, null, null);
    }

    final Map<String, Object> getConfiguration() {
        return Collections.unmodifiableMap(this.configuration);
    }

    final Map<String, Object> getIdentityMap() {
        return Collections.unmodifiableMap(this.identityMap);
    }

    final DataEntity toDataEntity() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event", new JSONObject(EventCoder.encode(this.event)));
            jSONObject.put(CONFIGURATION_KEY, new JSONObject(this.configuration));
            jSONObject.put(IDENTITY_MAP_KEY, new JSONObject(this.identityMap));
            return new DataEntity(this.event.getUniqueIdentifier(), new Date(this.event.getTimestamp()), jSONObject.toString());
        } catch (JSONException e) {
            StringBuilder sb = new StringBuilder("Failed to serialize EdgeDataEntity to DataEntity: ");
            sb.append(e.getLocalizedMessage());
            Log.debug("Edge", LOG_SOURCE, sb.toString(), new Object[0]);
            return null;
        }
    }

    static EdgeDataEntity fromDataEntity(DataEntity dataEntity) {
        String data = dataEntity.getData();
        if (data != null && !data.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(data);
                return new EdgeDataEntity(EventCoder.decode(jSONObject.getJSONObject("event").toString()), jSONObject.has(CONFIGURATION_KEY) ? JSONUtils.toMap(jSONObject.getJSONObject(CONFIGURATION_KEY)) : null, jSONObject.has(IDENTITY_MAP_KEY) ? JSONUtils.toMap(jSONObject.getJSONObject(IDENTITY_MAP_KEY)) : null);
            } catch (IllegalArgumentException | JSONException e) {
                StringBuilder sb = new StringBuilder("Failed to deserialize DataEntity to EdgeDataEntity: ");
                sb.append(e.getLocalizedMessage());
                Log.debug("Edge", LOG_SOURCE, sb.toString(), new Object[0]);
            }
        }
        return null;
    }

    final Event getEvent() {
        return this.event;
    }
}
