package com.adobe.marketing.mobile.launch.rulesengine;

import com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCoreDataBridge;
import com.adobe.marketing.mobile.util.DataReader;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0010\"&\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001*\u00020\u00008CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\"\u001a\u0010\t\u001a\u0004\u0018\u00010\u0002*\u00020\u00008CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\"\u0010\u000b\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0001*\u00020\u00008CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0005\"\u001a\u0010\r\u001a\u0004\u0018\u00010\u0002*\u00020\u00008CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\b\"\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u0002*\u00020\u00008CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\b\"\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u0002*\u00020\u00008CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\b\"\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u0002*\u00020\u00008CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\b"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/RuleConsequence;", "", "", "", "getDetailData", "(Lcom/adobe/marketing/mobile/launch/rulesengine/RuleConsequence;)Ljava/util/Map;", "detailData", "getDetailId", "(Lcom/adobe/marketing/mobile/launch/rulesengine/RuleConsequence;)Ljava/lang/String;", "detailId", "getEventData", FlutterAEPCoreDataBridge.EVENT_DATA_KEY, "getEventDataAction", "eventDataAction", "getEventSource", FlutterAEPCoreDataBridge.EVENT_SOURCE_KEY, "getEventType", FlutterAEPCoreDataBridge.EVENT_TYPE_KEY, "getSchema", "schema"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class LaunchRulesConsequenceKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<?, ?> getEventData(RuleConsequence ruleConsequence) {
        Object obj = ruleConsequence.getDetail().get("eventdata");
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getEventSource(RuleConsequence ruleConsequence) {
        Object obj = ruleConsequence.getDetail().get("source");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getEventType(RuleConsequence ruleConsequence) {
        Object obj = ruleConsequence.getDetail().get("type");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getEventDataAction(RuleConsequence ruleConsequence) {
        Object obj = ruleConsequence.getDetail().get("eventdataaction");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getDetailId(RuleConsequence ruleConsequence) {
        Object obj = ruleConsequence.getDetail().get("id");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getSchema(RuleConsequence ruleConsequence) {
        Object obj = ruleConsequence.getDetail().get("schema");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, Object> getDetailData(RuleConsequence ruleConsequence) {
        return DataReader.optTypedMap(Object.class, ruleConsequence.getDetail(), "data", null);
    }
}
