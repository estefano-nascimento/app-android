package com.adobe.marketing.mobile.launch.rulesengine;

import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventHistoryRequest;
import com.adobe.marketing.mobile.EventHistoryResult;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.LoggingMode;
import com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCoreDataBridge;
import com.adobe.marketing.mobile.internal.util.EventDataMerger;
import com.adobe.marketing.mobile.internal.util.EventExtensionKt;
import com.adobe.marketing.mobile.internal.util.MapExtensionsKt;
import com.adobe.marketing.mobile.rulesengine.DelimiterPair;
import com.adobe.marketing.mobile.rulesengine.Template;
import com.adobe.marketing.mobile.rulesengine.TokenFinder;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.EventDataUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u0000 82\u00020\u0001:\u00018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0015\u0010\u0014J#\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0016\u0010\u0017J?\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00182\u0006\u0010\u000e\u001a\u00020\u000b2\u0016\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001d\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0011J\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010 J?\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00182\u0006\u0010\u000e\u001a\u00020\u000b2\u0016\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0018H\u0002¢\u0006\u0004\b!\u0010\u001cJ\u001f\u0010\"\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010 J\u001f\u0010%\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J#\u0010%\u001a\u0004\u0018\u00010\u00012\b\u0010'\u001a\u0004\u0018\u00010\u00012\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010(J\u001f\u0010%\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\u00192\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010)J/\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b2\u000e\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010*J;\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00182\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00182\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010,R\"\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020.0-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101R\u0014\u00102\u001a\u00020\u00198\u0002X\u0082D¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00107\u001a\u000204*\u00020\t8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u00106"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRulesConsequence;", "", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "<init>", "(Lcom/adobe/marketing/mobile/ExtensionApi;)V", "Lcom/adobe/marketing/mobile/Event;", "event", "", "Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRule;", "matchedRules", "Lcom/adobe/marketing/mobile/launch/rulesengine/RuleConsequence;", "evaluate", "(Lcom/adobe/marketing/mobile/Event;Ljava/util/List;)Ljava/util/List;", "consequence", "parentEvent", "generateConsequenceEvent", "(Lcom/adobe/marketing/mobile/launch/rulesengine/RuleConsequence;Lcom/adobe/marketing/mobile/Event;)Lcom/adobe/marketing/mobile/Event;", "rules", "getReevaluableRules", "(Ljava/util/List;)Ljava/util/List;", "getRulesToHoldForReevaluation", "process", "(Lcom/adobe/marketing/mobile/Event;Ljava/util/List;)Lcom/adobe/marketing/mobile/Event;", "", "", FlutterAEPCoreDataBridge.EVENT_DATA_KEY, "processAttachDataConsequence", "(Lcom/adobe/marketing/mobile/launch/rulesengine/RuleConsequence;Ljava/util/Map;)Ljava/util/Map;", "processDispatchConsequence", "", "processEventHistoryOperation", "(Lcom/adobe/marketing/mobile/launch/rulesengine/RuleConsequence;Lcom/adobe/marketing/mobile/Event;)V", "processModifyDataConsequence", "processSchemaConsequence", "Lcom/adobe/marketing/mobile/rulesengine/TokenFinder;", "tokenFinder", "replaceToken", "(Lcom/adobe/marketing/mobile/launch/rulesengine/RuleConsequence;Lcom/adobe/marketing/mobile/rulesengine/TokenFinder;)Lcom/adobe/marketing/mobile/launch/rulesengine/RuleConsequence;", "value", "(Ljava/lang/Object;Lcom/adobe/marketing/mobile/rulesengine/TokenFinder;)Ljava/lang/Object;", "(Ljava/lang/String;Lcom/adobe/marketing/mobile/rulesengine/TokenFinder;)Ljava/lang/String;", "(Ljava/util/List;Lcom/adobe/marketing/mobile/rulesengine/TokenFinder;)Ljava/util/List;", "detail", "(Ljava/util/Map;Lcom/adobe/marketing/mobile/rulesengine/TokenFinder;)Ljava/util/Map;", "", "", "dispatchChainedEventsCount", "Ljava/util/Map;", "Lcom/adobe/marketing/mobile/ExtensionApi;", "logTag", "Ljava/lang/String;", "", "getHasReevaluableSupportedConsequence", "(Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRule;)Z", "hasReevaluableSupportedConsequence", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LaunchRulesConsequence {
    private static final long ASYNC_TIMEOUT = 1000;
    private static final String CONSEQUENCE_DETAIL_ACTION_COPY = "copy";
    private static final String CONSEQUENCE_DETAIL_ACTION_NEW = "new";
    private static final String CONSEQUENCE_DISPATCH_EVENT_NAME = "Dispatch Consequence Result";
    private static final String CONSEQUENCE_EVENT_DATA_KEY_CONSEQUENCE = "triggeredconsequence";
    private static final String CONSEQUENCE_EVENT_DATA_KEY_DETAIL = "detail";
    private static final String CONSEQUENCE_EVENT_DATA_KEY_ID = "id";
    private static final String CONSEQUENCE_EVENT_DATA_KEY_TYPE = "type";
    private static final String CONSEQUENCE_EVENT_HISTORY_OPERATION_INSERT = "insert";
    private static final String CONSEQUENCE_EVENT_HISTORY_OPERATION_INSERT_IF_NOT_EXISTS = "insertIfNotExists";
    private static final String CONSEQUENCE_EVENT_NAME = "Rules Consequence Event";
    private static final String CONSEQUENCE_SCHEMA_EVENT_HISTORY = "https://ns.adobe.com/personalization/eventHistoryOperation";
    private static final String CONSEQUENCE_TYPE_ADD = "add";
    private static final String CONSEQUENCE_TYPE_DISPATCH = "dispatch";
    private static final String CONSEQUENCE_TYPE_MOD = "mod";
    private static final String EVENT_HISTORY_CONTENT_KEY = "content";
    private static final String EVENT_HISTORY_OPERATION_KEY = "operation";
    private static final String LAUNCH_RULE_TOKEN_LEFT_DELIMITER = "{%";
    private static final String LAUNCH_RULE_TOKEN_RIGHT_DELIMITER = "%}";
    private static final int MAX_CHAINED_CONSEQUENCE_COUNT = 1;
    private Map<String, Integer> dispatchChainedEventsCount;
    private final ExtensionApi extensionApi;
    private final String logTag;
    private static final String CONSEQUENCE_TYPE_SCHEMA = "schema";
    private static final Set<String> REEVALUABLE_CONSEQUENCE_TYPES = SetsKt.setOf(CONSEQUENCE_TYPE_SCHEMA);

    public LaunchRulesConsequence(ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(extensionApi, "");
        this.extensionApi = extensionApi;
        this.logTag = "LaunchRulesConsequence";
        this.dispatchChainedEventsCount = new LinkedHashMap();
    }

    public final Event process(Event event, List<LaunchRule> matchedRules) {
        Intrinsics.checkNotNullParameter(event, "");
        Intrinsics.checkNotNullParameter(matchedRules, "");
        Integer numRemove = this.dispatchChainedEventsCount.remove(event.getUniqueIdentifier());
        int iIntValue = numRemove != null ? numRemove.intValue() : 0;
        LaunchTokenFinder launchTokenFinder = new LaunchTokenFinder(event, this.extensionApi);
        Iterator<LaunchRule> it = matchedRules.iterator();
        Event eventCloneWithEventData = event;
        while (it.hasNext()) {
            Iterator<RuleConsequence> it2 = it.next().getConsequenceList().iterator();
            while (it2.hasNext()) {
                RuleConsequence ruleConsequenceReplaceToken = replaceToken(it2.next(), (TokenFinder) launchTokenFinder);
                String type = ruleConsequenceReplaceToken.getType();
                switch (type.hashCode()) {
                    case -907987551:
                        if (!type.equals(CONSEQUENCE_TYPE_SCHEMA)) {
                            Event eventGenerateConsequenceEvent = generateConsequenceEvent(ruleConsequenceReplaceToken, eventCloneWithEventData);
                            String str = this.logTag;
                            StringBuilder sb = new StringBuilder("evaluateRulesConsequence - Dispatching consequence event ");
                            sb.append(eventGenerateConsequenceEvent.getUniqueIdentifier());
                            Log.trace(LaunchRulesEngineConstants.LOG_TAG, str, sb.toString(), new Object[0]);
                            this.extensionApi.dispatch(eventGenerateConsequenceEvent);
                        } else {
                            processSchemaConsequence(ruleConsequenceReplaceToken, eventCloneWithEventData);
                        }
                        break;
                    case 96417:
                        if (!type.equals("add")) {
                            Event eventGenerateConsequenceEvent2 = generateConsequenceEvent(ruleConsequenceReplaceToken, eventCloneWithEventData);
                            String str2 = this.logTag;
                            StringBuilder sb2 = new StringBuilder("evaluateRulesConsequence - Dispatching consequence event ");
                            sb2.append(eventGenerateConsequenceEvent2.getUniqueIdentifier());
                            Log.trace(LaunchRulesEngineConstants.LOG_TAG, str2, sb2.toString(), new Object[0]);
                            this.extensionApi.dispatch(eventGenerateConsequenceEvent2);
                        } else {
                            Map<String, Object> mapProcessAttachDataConsequence = processAttachDataConsequence(ruleConsequenceReplaceToken, eventCloneWithEventData.getEventData());
                            if (mapProcessAttachDataConsequence != null) {
                                eventCloneWithEventData = eventCloneWithEventData.cloneWithEventData(mapProcessAttachDataConsequence);
                                Intrinsics.checkNotNullExpressionValue(eventCloneWithEventData, "");
                            }
                        }
                        break;
                    case 108290:
                        if (!type.equals(CONSEQUENCE_TYPE_MOD)) {
                            Event eventGenerateConsequenceEvent22 = generateConsequenceEvent(ruleConsequenceReplaceToken, eventCloneWithEventData);
                            String str22 = this.logTag;
                            StringBuilder sb22 = new StringBuilder("evaluateRulesConsequence - Dispatching consequence event ");
                            sb22.append(eventGenerateConsequenceEvent22.getUniqueIdentifier());
                            Log.trace(LaunchRulesEngineConstants.LOG_TAG, str22, sb22.toString(), new Object[0]);
                            this.extensionApi.dispatch(eventGenerateConsequenceEvent22);
                        } else {
                            Map<String, Object> mapProcessModifyDataConsequence = processModifyDataConsequence(ruleConsequenceReplaceToken, eventCloneWithEventData.getEventData());
                            if (mapProcessModifyDataConsequence != null) {
                                eventCloneWithEventData = eventCloneWithEventData.cloneWithEventData(mapProcessModifyDataConsequence);
                                Intrinsics.checkNotNullExpressionValue(eventCloneWithEventData, "");
                            }
                        }
                        break;
                    case 284771450:
                        if (!type.equals(CONSEQUENCE_TYPE_DISPATCH)) {
                            Event eventGenerateConsequenceEvent222 = generateConsequenceEvent(ruleConsequenceReplaceToken, eventCloneWithEventData);
                            String str222 = this.logTag;
                            StringBuilder sb222 = new StringBuilder("evaluateRulesConsequence - Dispatching consequence event ");
                            sb222.append(eventGenerateConsequenceEvent222.getUniqueIdentifier());
                            Log.trace(LaunchRulesEngineConstants.LOG_TAG, str222, sb222.toString(), new Object[0]);
                            this.extensionApi.dispatch(eventGenerateConsequenceEvent222);
                        } else if (iIntValue <= 0) {
                            Event eventProcessDispatchConsequence = processDispatchConsequence(ruleConsequenceReplaceToken, eventCloneWithEventData);
                            if (eventProcessDispatchConsequence != null) {
                                String str3 = this.logTag;
                                StringBuilder sb3 = new StringBuilder("processDispatchConsequence - Dispatching event - ");
                                sb3.append(eventProcessDispatchConsequence.getUniqueIdentifier());
                                Log.trace(LaunchRulesEngineConstants.LOG_TAG, str3, sb3.toString(), new Object[0]);
                                this.extensionApi.dispatch(eventProcessDispatchConsequence);
                                Map<String, Integer> map = this.dispatchChainedEventsCount;
                                String uniqueIdentifier = eventProcessDispatchConsequence.getUniqueIdentifier();
                                Intrinsics.checkNotNullExpressionValue(uniqueIdentifier, "");
                                map.put(uniqueIdentifier, Integer.valueOf(iIntValue + 1));
                            }
                        } else {
                            String str4 = this.logTag;
                            StringBuilder sb4 = new StringBuilder("Unable to process dispatch consequence, max chained dispatch consequences limit of 1met for this event uuid ");
                            sb4.append(event.getUniqueIdentifier());
                            Log.warning(LaunchRulesEngineConstants.LOG_TAG, str4, sb4.toString(), new Object[0]);
                        }
                        break;
                    default:
                        Event eventGenerateConsequenceEvent2222 = generateConsequenceEvent(ruleConsequenceReplaceToken, eventCloneWithEventData);
                        String str2222 = this.logTag;
                        StringBuilder sb2222 = new StringBuilder("evaluateRulesConsequence - Dispatching consequence event ");
                        sb2222.append(eventGenerateConsequenceEvent2222.getUniqueIdentifier());
                        Log.trace(LaunchRulesEngineConstants.LOG_TAG, str2222, sb2222.toString(), new Object[0]);
                        this.extensionApi.dispatch(eventGenerateConsequenceEvent2222);
                        break;
                }
            }
        }
        return eventCloneWithEventData;
    }

    public final List<RuleConsequence> evaluate(Event event, List<LaunchRule> matchedRules) {
        Intrinsics.checkNotNullParameter(event, "");
        Intrinsics.checkNotNullParameter(matchedRules, "");
        ArrayList arrayList = new ArrayList();
        LaunchTokenFinder launchTokenFinder = new LaunchTokenFinder(event, this.extensionApi);
        Iterator<T> it = matchedRules.iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = ((LaunchRule) it.next()).getConsequenceList().iterator();
            while (it2.hasNext()) {
                arrayList.add(replaceToken((RuleConsequence) it2.next(), (TokenFinder) launchTokenFinder));
            }
        }
        return arrayList;
    }

    public final List<LaunchRule> getReevaluableRules(List<LaunchRule> rules) {
        Intrinsics.checkNotNullParameter(rules, "");
        ArrayList arrayList = new ArrayList();
        for (Object obj : rules) {
            LaunchRule launchRule = (LaunchRule) obj;
            if (launchRule.getMeta().getReEvaluate() && getHasReevaluableSupportedConsequence(launchRule)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List<LaunchRule> getRulesToHoldForReevaluation(List<LaunchRule> rules) {
        Intrinsics.checkNotNullParameter(rules, "");
        ArrayList arrayList = new ArrayList();
        for (Object obj : rules) {
            if (getHasReevaluableSupportedConsequence((LaunchRule) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final boolean getHasReevaluableSupportedConsequence(LaunchRule launchRule) {
        List<RuleConsequence> consequenceList = launchRule.getConsequenceList();
        if ((consequenceList instanceof Collection) && consequenceList.isEmpty()) {
            return false;
        }
        Iterator<T> it = consequenceList.iterator();
        while (it.hasNext()) {
            if (REEVALUABLE_CONSEQUENCE_TYPES.contains(((RuleConsequence) it.next()).getType())) {
                return true;
            }
        }
        return false;
    }

    private final RuleConsequence replaceToken(RuleConsequence consequence, TokenFinder tokenFinder) {
        return new RuleConsequence(consequence.getId(), consequence.getType(), replaceToken((Map<String, ? extends Object>) consequence.getDetail(), tokenFinder));
    }

    private final Object replaceToken(Object value, TokenFinder tokenFinder) {
        if (value instanceof String) {
            return replaceToken((String) value, tokenFinder);
        }
        if (!(value instanceof Map)) {
            return value instanceof List ? replaceToken((List<? extends Object>) value, tokenFinder) : value;
        }
        Map<String, ? extends Object> mapCastFromGenericType = EventDataUtils.castFromGenericType((Map) value);
        Intrinsics.checkNotNullExpressionValue(mapCastFromGenericType, "");
        return replaceToken(mapCastFromGenericType, tokenFinder);
    }

    private final Map<String, Object> replaceToken(Map<String, ? extends Object> detail, TokenFinder tokenFinder) {
        Map<String, Object> mutableMap = MapsKt.toMutableMap(detail);
        for (Map.Entry<String, ? extends Object> entry : detail.entrySet()) {
            mutableMap.put(entry.getKey(), replaceToken(entry.getValue(), tokenFinder));
        }
        return mutableMap;
    }

    private final List<Object> replaceToken(List<? extends Object> value, TokenFinder tokenFinder) {
        List<? extends Object> list = value;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(replaceToken(it.next(), tokenFinder));
        }
        return arrayList;
    }

    private final String replaceToken(String value, TokenFinder tokenFinder) {
        String strRender = new Template(value, new DelimiterPair(LAUNCH_RULE_TOKEN_LEFT_DELIMITER, LAUNCH_RULE_TOKEN_RIGHT_DELIMITER)).render(tokenFinder, LaunchRuleTransformer.INSTANCE.createTransforming());
        Intrinsics.checkNotNullExpressionValue(strRender, "");
        return strRender;
    }

    private final Map<String, Object> processAttachDataConsequence(RuleConsequence consequence, Map<String, ? extends Object> eventData) {
        Map<String, Object> mapCastFromGenericType = EventDataUtils.castFromGenericType(LaunchRulesConsequenceKt.getEventData(consequence));
        if (mapCastFromGenericType == null) {
            Log.error(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Unable to process an AttachDataConsequence Event, 'eventData' is missing from 'details'", new Object[0]);
            return null;
        }
        if (eventData == null) {
            Log.error(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Unable to process an AttachDataConsequence Event, 'eventData' is missing from original event", new Object[0]);
            return null;
        }
        if (Log.getLogLevel() == LoggingMode.VERBOSE) {
            String str = this.logTag;
            StringBuilder sb = new StringBuilder("Attaching event data with ");
            sb.append(MapExtensionsKt.prettify(mapCastFromGenericType));
            Log.trace(LaunchRulesEngineConstants.LOG_TAG, str, sb.toString(), new Object[0]);
        }
        return EventDataMerger.merge(mapCastFromGenericType, eventData, false);
    }

    private final Map<String, Object> processModifyDataConsequence(RuleConsequence consequence, Map<String, ? extends Object> eventData) {
        Map<String, Object> mapCastFromGenericType = EventDataUtils.castFromGenericType(LaunchRulesConsequenceKt.getEventData(consequence));
        if (mapCastFromGenericType == null) {
            Log.error(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Unable to process a ModifyDataConsequence Event, 'eventData' is missing from 'details'", new Object[0]);
            return null;
        }
        if (eventData == null) {
            Log.error(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Unable to process a ModifyDataConsequence Event, 'eventData' is missing from original event", new Object[0]);
            return null;
        }
        if (Log.getLogLevel() == LoggingMode.VERBOSE) {
            String str = this.logTag;
            StringBuilder sb = new StringBuilder("Modifying event data with ");
            sb.append(MapExtensionsKt.prettify(mapCastFromGenericType));
            Log.trace(LaunchRulesEngineConstants.LOG_TAG, str, sb.toString(), new Object[0]);
        }
        return EventDataMerger.merge(mapCastFromGenericType, eventData, true);
    }

    private final Event processDispatchConsequence(RuleConsequence consequence, Event parentEvent) {
        String eventType = LaunchRulesConsequenceKt.getEventType(consequence);
        LinkedHashMap eventData = null;
        if (eventType != null) {
            String eventSource = LaunchRulesConsequenceKt.getEventSource(consequence);
            if (eventSource != null) {
                String eventDataAction = LaunchRulesConsequenceKt.getEventDataAction(consequence);
                if (eventDataAction == null) {
                    Log.error(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Unable to process a DispatchConsequence Event, 'eventdataaction' is missing from 'details'", new Object[0]);
                    return null;
                }
                if (Intrinsics.areEqual(eventDataAction, CONSEQUENCE_DETAIL_ACTION_COPY)) {
                    eventData = parentEvent.getEventData();
                } else if (Intrinsics.areEqual(eventDataAction, CONSEQUENCE_DETAIL_ACTION_NEW)) {
                    Map<String, Object> mapCastFromGenericType = EventDataUtils.castFromGenericType(LaunchRulesConsequenceKt.getEventData(consequence));
                    if (mapCastFromGenericType != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry<String, Object> entry : mapCastFromGenericType.entrySet()) {
                            if (entry.getValue() != null) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        eventData = linkedHashMap;
                    }
                } else {
                    Log.error(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Unable to process a DispatchConsequence Event, unsupported 'eventdataaction', expected values copy/new", new Object[0]);
                    return null;
                }
                return new Event.Builder(CONSEQUENCE_DISPATCH_EVENT_NAME, eventType, eventSource).setEventData(eventData).chainToParentEvent(parentEvent).build();
            }
            Log.error(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Unable to process a DispatchConsequence Event, 'source' is missing from 'details'", new Object[0]);
            return null;
        }
        Log.error(LaunchRulesEngineConstants.LOG_TAG, this.logTag, "Unable to process a DispatchConsequence Event, 'type' is missing from 'details'", new Object[0]);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Event generateConsequenceEvent(RuleConsequence consequence, Event parentEvent) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("detail", consequence.getDetail());
        linkedHashMap.put("id", consequence.getId());
        linkedHashMap.put("type", consequence.getType());
        Event eventBuild = new Event.Builder(CONSEQUENCE_EVENT_NAME, EventType.RULES_ENGINE, EventSource.RESPONSE_CONTENT).setEventData(MapsKt.mapOf(TuplesKt.to("triggeredconsequence", linkedHashMap))).chainToParentEvent(parentEvent).build();
        Intrinsics.checkNotNullExpressionValue(eventBuild, "");
        return eventBuild;
    }

    private final void processSchemaConsequence(RuleConsequence consequence, Event parentEvent) {
        if (LaunchRulesConsequenceKt.getDetailId(consequence) != null && LaunchRulesConsequenceKt.getSchema(consequence) != null && LaunchRulesConsequenceKt.getDetailData(consequence) != null) {
            if (Intrinsics.areEqual(LaunchRulesConsequenceKt.getSchema(consequence), CONSEQUENCE_SCHEMA_EVENT_HISTORY)) {
                processEventHistoryOperation(consequence, parentEvent);
                return;
            }
            Event eventGenerateConsequenceEvent = generateConsequenceEvent(consequence, parentEvent);
            String str = this.logTag;
            StringBuilder sb = new StringBuilder("evaluateRulesConsequence - Dispatching consequence event ");
            sb.append(eventGenerateConsequenceEvent.getUniqueIdentifier());
            Log.trace(LaunchRulesEngineConstants.LOG_TAG, str, sb.toString(), new Object[0]);
            this.extensionApi.dispatch(eventGenerateConsequenceEvent);
            return;
        }
        String str2 = this.logTag;
        StringBuilder sb2 = new StringBuilder("Unable to process Schema Consequence for consequence ");
        sb2.append(consequence.getId());
        sb2.append(", 'id', 'schema' or 'data' is missing from 'details'");
        Log.warning(LaunchRulesEngineConstants.LOG_TAG, str2, sb2.toString(), new Object[0]);
    }

    private final void processEventHistoryOperation(final RuleConsequence consequence, final Event parentEvent) {
        String str;
        String str2;
        Map detailData = LaunchRulesConsequenceKt.getDetailData(consequence);
        if (detailData == null || detailData.isEmpty()) {
            String str3 = this.logTag;
            StringBuilder sb = new StringBuilder("Unable to process eventHistoryOperation operation for consequence ");
            sb.append(consequence.getId());
            sb.append(", 'data' is missing from 'details'");
            Log.warning(LaunchRulesEngineConstants.LOG_TAG, str3, sb.toString(), new Object[0]);
            return;
        }
        final String strOptString = DataReader.optString(detailData, EVENT_HISTORY_OPERATION_KEY, "");
        String str4 = strOptString;
        if (str4 == null || StringsKt.isBlank(str4)) {
            String str5 = this.logTag;
            StringBuilder sb2 = new StringBuilder("Unable to process eventHistoryOperation operation for consequence ");
            sb2.append(consequence.getId());
            sb2.append(", 'operation' is missing from 'details.data'");
            Log.warning(LaunchRulesEngineConstants.LOG_TAG, str5, sb2.toString(), new Object[0]);
            return;
        }
        Map<String, Object> mapOptTypedMap = DataReader.optTypedMap(Object.class, detailData, "content", null);
        if (mapOptTypedMap == null || mapOptTypedMap.isEmpty()) {
            String str6 = this.logTag;
            StringBuilder sb3 = new StringBuilder("Unable to process eventHistoryOperation operation for consequence ");
            sb3.append(consequence.getId());
            sb3.append(", 'content' is either missing or improperly formatted in 'details.data'");
            Log.warning(LaunchRulesEngineConstants.LOG_TAG, str6, sb3.toString(), new Object[0]);
            return;
        }
        Event eventBuild = new Event.Builder(CONSEQUENCE_DISPATCH_EVENT_NAME, EventType.RULES_ENGINE, EventSource.RESPONSE_CONTENT).setEventData(mapOptTypedMap).chainToParentEvent(parentEvent).build();
        if (!Intrinsics.areEqual(strOptString, CONSEQUENCE_EVENT_HISTORY_OPERATION_INSERT) && !Intrinsics.areEqual(strOptString, CONSEQUENCE_EVENT_HISTORY_OPERATION_INSERT_IF_NOT_EXISTS)) {
            String str7 = this.logTag;
            StringBuilder sb4 = new StringBuilder("Event History operation for id ");
            sb4.append(consequence.getId());
            sb4.append(" - Unsupported history operation '");
            sb4.append(strOptString);
            sb4.append('\'');
            Log.warning(LaunchRulesEngineConstants.LOG_TAG, str7, sb4.toString(), new Object[0]);
            return;
        }
        Map<String, Object> eventData = eventBuild.getEventData();
        Intrinsics.checkNotNullExpressionValue(eventData, "");
        if (MapExtensionsKt.fnv1a32$default(eventData, null, 1, null) == 0) {
            String str8 = this.logTag;
            StringBuilder sb5 = new StringBuilder("Event History operation for id ");
            sb5.append(consequence.getId());
            sb5.append(" - event hash is 0");
            Log.warning(LaunchRulesEngineConstants.LOG_TAG, str8, sb5.toString(), new Object[0]);
            return;
        }
        if (Intrinsics.areEqual(strOptString, CONSEQUENCE_EVENT_HISTORY_OPERATION_INSERT_IF_NOT_EXISTS)) {
            final Ref.IntRef intRef = new Ref.IntRef();
            try {
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                ExtensionApi extensionApi = this.extensionApi;
                EventHistoryRequest[] eventHistoryRequestArr = new EventHistoryRequest[1];
                Intrinsics.checkNotNullExpressionValue(eventBuild, "");
                try {
                    eventHistoryRequestArr[0] = EventExtensionKt.toEventHistoryRequest$default(eventBuild, 0L, 0L, 3, null);
                    extensionApi.getHistoricalEvents(eventHistoryRequestArr, false, new AdobeCallbackWithError<EventHistoryResult[]>() { // from class: com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesConsequence.processEventHistoryOperation.1
                        @Override // com.adobe.marketing.mobile.AdobeCallback
                        public final void call(EventHistoryResult[] results) {
                            Intrinsics.checkNotNullParameter(results, "");
                            intRef.element = (results.length == 0) ^ true ? results[0].count : -1;
                            countDownLatch.countDown();
                        }

                        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
                        public final void fail(AdobeError error) {
                            Intrinsics.checkNotNullParameter(error, "");
                            intRef.element = -1;
                            countDownLatch.countDown();
                        }
                    });
                    countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                    if (intRef.element == -1) {
                        String str9 = this.logTag;
                        StringBuilder sb6 = new StringBuilder("Event History operation for id ");
                        sb6.append(consequence.getId());
                        sb6.append(" - Unable to retrieve historical events due to database error, skipping 'insertIfNotExists' operation");
                        Log.trace(LaunchRulesEngineConstants.LOG_TAG, str9, sb6.toString(), new Object[0]);
                        return;
                    }
                    str = "Event History operation for id ";
                    if (intRef.element > 0) {
                        String str10 = this.logTag;
                        StringBuilder sb7 = new StringBuilder(str);
                        sb7.append(consequence.getId());
                        sb7.append(" - Event already exists in history, skipping 'insertIfNotExists' operation");
                        Log.trace(LaunchRulesEngineConstants.LOG_TAG, str10, sb7.toString(), new Object[0]);
                        return;
                    }
                } catch (Exception e) {
                    e = e;
                    str2 = "Event History operation for id ";
                    String str11 = this.logTag;
                    StringBuilder sb8 = new StringBuilder(str2);
                    sb8.append(consequence.getId());
                    sb8.append(" - Unable to retrieve historical events, caused by the exception: ");
                    sb8.append(e.getLocalizedMessage());
                    Log.warning(LaunchRulesEngineConstants.LOG_TAG, str11, sb8.toString(), new Object[0]);
                    return;
                }
            } catch (Exception e2) {
                e = e2;
                str2 = "Event History operation for id ";
            }
        } else {
            str = "Event History operation for id ";
        }
        String str12 = this.logTag;
        StringBuilder sb9 = new StringBuilder(str);
        sb9.append(consequence.getId());
        sb9.append(" - Recording event in history with operation '");
        sb9.append(strOptString);
        sb9.append('\'');
        Log.trace(LaunchRulesEngineConstants.LOG_TAG, str12, sb9.toString(), new Object[0]);
        this.extensionApi.recordHistoricalEvent(eventBuild, new AdobeCallbackWithError<Boolean>() { // from class: com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesConsequence.processEventHistoryOperation.2
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public final /* synthetic */ void call(Object obj) {
                call(((Boolean) obj).booleanValue());
            }

            public final void call(boolean result) {
                if (result) {
                    LaunchRulesConsequence.this.extensionApi.dispatch(LaunchRulesConsequence.this.generateConsequenceEvent(consequence, parentEvent));
                    return;
                }
                String str13 = LaunchRulesConsequence.this.logTag;
                StringBuilder sb10 = new StringBuilder("Event History operation for id ");
                sb10.append(consequence.getId());
                sb10.append(" - Failed to record event in history for '");
                sb10.append(strOptString);
                sb10.append('\'');
                Log.warning(LaunchRulesEngineConstants.LOG_TAG, str13, sb10.toString(), new Object[0]);
            }

            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public final void fail(AdobeError error) {
                Intrinsics.checkNotNullParameter(error, "");
                String str13 = LaunchRulesConsequence.this.logTag;
                StringBuilder sb10 = new StringBuilder("Event History operation for id ");
                sb10.append(consequence.getId());
                sb10.append(" - Failed to record event in history for '");
                sb10.append(strOptString);
                sb10.append("', caused by the error: ");
                sb10.append(error.getErrorName());
                Log.warning(LaunchRulesEngineConstants.LOG_TAG, str13, sb10.toString(), new Object[0]);
            }
        });
    }
}
