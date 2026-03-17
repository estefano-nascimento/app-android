package com.adobe.marketing.mobile.edge.bridge;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCoreDataBridge;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import com.adobe.marketing.mobile.util.CloneFailedException;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.EventDataUtils;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import com.adobe.marketing.mobile.util.TimeUtils;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
class EdgeBridgeExtension extends Extension {
    private static final String LOG_SOURCE = "EdgeBridgeExtension";

    protected EdgeBridgeExtension(ExtensionApi extensionApi) {
        super(extensionApi);
    }

    @Override // com.adobe.marketing.mobile.Extension
    public void onRegistered() {
        getApi().registerEventListener(EventType.GENERIC_TRACK, EventSource.REQUEST_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.edge.bridge.EdgeBridgeExtension$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleTrackRequest(event);
            }
        });
        getApi().registerEventListener(EventType.RULES_ENGINE, EventSource.RESPONSE_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.edge.bridge.EdgeBridgeExtension$$ExternalSyntheticLambda1
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                this.f$0.handleRulesEngineResponse(event);
            }
        });
    }

    void handleTrackRequest(Event event) {
        Map<String, Object> eventData = event.getEventData();
        if (MapUtils.isNullOrEmpty(eventData)) {
            Log.trace("EdgeBridge", LOG_SOURCE, "Unable to handle track request event with id '%s': event data is missing or empty.", event.getUniqueIdentifier());
        } else {
            dispatchTrackRequest(eventData, event);
        }
    }

    void handleRulesEngineResponse(Event event) {
        Map<String, Object> eventData = event.getEventData();
        if (MapUtils.isNullOrEmpty(eventData)) {
            Log.trace("EdgeBridge", LOG_SOURCE, "Ignoring Rules Engine response event with id '%s': event data is missing or empty.", event.getUniqueIdentifier());
            return;
        }
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, eventData, SignalConstants.EventDataKeys.RuleEngine.CONSEQUENCE_TRIGGERED, null);
        if (MapUtils.isNullOrEmpty(mapOptTypedMap)) {
            Log.trace("EdgeBridge", LOG_SOURCE, "Ignoring Rule Engine response event with id '%s': consequence data is invalid or empty.", event.getUniqueIdentifier());
            return;
        }
        if ("an".equals(DataReader.optString(mapOptTypedMap, "type", null))) {
            if (StringUtils.isNullOrEmpty(DataReader.optString(mapOptTypedMap, "id", null))) {
                Log.trace("EdgeBridge", LOG_SOURCE, "Ignoring Rule Engine response event with id '%s': consequence id is invalid or empty.", event.getUniqueIdentifier());
                return;
            }
            Map<String, Object> mapOptTypedMap2 = DataReader.optTypedMap(Object.class, mapOptTypedMap, "detail", null);
            if (MapUtils.isNullOrEmpty(mapOptTypedMap2)) {
                Log.trace("EdgeBridge", LOG_SOURCE, "Ignoring Rule Engine response event with id '%s': consequence detail is invalid or empty.", event.getUniqueIdentifier());
            } else {
                dispatchTrackRequest(mapOptTypedMap2, event);
            }
        }
    }

    private void dispatchTrackRequest(Map<String, Object> map, Event event) {
        Map<String, Object> data = formatData(map);
        if (data == null) {
            StringBuilder sb = new StringBuilder("Event '");
            sb.append(event.getUniqueIdentifier());
            sb.append("' did not contain any mappable data. Experience event not dispatched.");
            Log.warning("EdgeBridge", LOG_SOURCE, sb.toString(), new Object[0]);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put(FlutterAEPCoreDataBridge.EVENT_TYPE_KEY, "analytics.track");
        map2.put(Constants.TIMESTAMP, TimeUtils.getISO8601UTCDateWithMilliseconds(new Date(event.getTimestamp())));
        HashMap map3 = new HashMap();
        map3.put("xdm", map2);
        map3.put("data", data);
        getApi().dispatch(new Event.Builder("Edge Bridge Request", EventType.EDGE, EventSource.REQUEST_CONTENT).chainToParentEvent(event).setEventData(map3).build());
    }

    Map<String, Object> formatData(Map<String, Object> map) {
        Map<String, Object> map2;
        try {
            Map<String, Object> mapClone = EventDataUtils.clone(map);
            if (MapUtils.isNullOrEmpty(mapClone)) {
                return null;
            }
            HashMap map3 = new HashMap();
            Map<String, Object> mapOptTypedMap = DataReader.optTypedMap(Object.class, mapClone, "contextdata", null);
            mapClone.remove("contextdata");
            String strOptString = DataReader.optString(mapClone, "action", null);
            mapClone.remove("action");
            String strOptString2 = DataReader.optString(mapClone, "state", null);
            mapClone.remove("state");
            boolean z = !StringUtils.isNullOrEmpty(strOptString);
            boolean z2 = !StringUtils.isNullOrEmpty(strOptString2);
            if (MapUtils.isNullOrEmpty(mapClone) && MapUtils.isNullOrEmpty(mapOptTypedMap) && !z && !z2) {
                return null;
            }
            if (MapUtils.isNullOrEmpty(mapOptTypedMap)) {
                map2 = mapClone;
            } else {
                Map<String, String> mapCleanContextData = cleanContextData(mapOptTypedMap);
                HashMap map4 = new HashMap();
                HashMap map5 = new HashMap();
                Iterator<Map.Entry<String, String>> it = mapCleanContextData.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<String, String> next = it.next();
                    String key = next.getKey();
                    String value = next.getValue();
                    Iterator<Map.Entry<String, String>> it2 = it;
                    Map<String, Object> map6 = mapClone;
                    if (StringUtils.isNullOrEmpty(key)) {
                        StringBuilder sb = new StringBuilder("formatData - Dropping Key(");
                        sb.append(key);
                        sb.append(") with Value(");
                        sb.append((Object) value);
                        sb.append("). Key must be a non-empty String.");
                        Log.debug("EdgeBridge", LOG_SOURCE, sb.toString(), new Object[0]);
                    } else if (key.startsWith("&&")) {
                        String strSubstring = key.substring(2);
                        if (StringUtils.isNullOrEmpty(strSubstring)) {
                            StringBuilder sb2 = new StringBuilder("formatData - Dropping Key(");
                            sb2.append(key);
                            sb2.append(" -> ");
                            sb2.append(strSubstring);
                            sb2.append(") with Value(");
                            sb2.append((Object) value);
                            sb2.append("). Key must be a non-empty String.");
                            Log.debug("EdgeBridge", LOG_SOURCE, sb2.toString(), new Object[0]);
                        } else {
                            map4.put(strSubstring, value);
                        }
                    } else {
                        map5.put(key, value);
                    }
                    it = it2;
                    mapClone = map6;
                }
                map2 = mapClone;
                if (!map4.isEmpty()) {
                    map3.putAll(map4);
                }
                if (!map5.isEmpty()) {
                    map3.put("contextData", map5);
                }
            }
            if (z) {
                map3.put("linkName", strOptString);
                map3.put("linkType", "other");
            }
            if (z2) {
                map3.put("pageName", strOptString2);
            }
            if (map3.isEmpty()) {
                return map2;
            }
            addAnalyticsProperties(map3);
            HashMap map7 = new HashMap();
            map7.put("analytics", map3);
            Map<String, Object> map8 = map2;
            map8.put("__adobe", map7);
            return map8;
        } catch (CloneFailedException e) {
            StringBuilder sb3 = new StringBuilder("Failed to format data due to map clone failure: ");
            sb3.append(e.getMessage());
            Log.warning("EdgeBridge", LOG_SOURCE, sb3.toString(), new Object[0]);
            return null;
        }
    }

    private Map<String, String> cleanContextData(Map<String, Object> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (entry.getValue() instanceof String) {
                map2.put(entry.getKey(), (String) entry.getValue());
            }
        }
        return map2;
    }

    void addAnalyticsProperties(Map<String, Object> map) {
        map.put("cp", EdgeBridgeProperties.getCustomerPerspective());
        String applicationIdentifier = EdgeBridgeProperties.getApplicationIdentifier();
        if (StringUtils.isNullOrEmpty(applicationIdentifier)) {
            return;
        }
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, map, "contextData", new HashMap());
        if (mapOptTypedMap.isEmpty()) {
            map.put("contextData", mapOptTypedMap);
        }
        mapOptTypedMap.put("a.AppID", applicationIdentifier);
    }

    @Override // com.adobe.marketing.mobile.Extension
    public String getVersion() {
        return "3.0.1";
    }

    @Override // com.adobe.marketing.mobile.Extension
    public String getName() {
        return "com.adobe.edge.bridge";
    }

    @Override // com.adobe.marketing.mobile.Extension
    public String getFriendlyName() {
        return "Edge Bridge";
    }
}
