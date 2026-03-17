package com.adobe.marketing.mobile.launch.rulesengine.json;

import com.adobe.marketing.mobile.EventHistoryRequest;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.launch.rulesengine.HistoricalEventsQueryingKt;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngineConstants;
import com.adobe.marketing.mobile.rulesengine.ComparisonExpression;
import com.adobe.marketing.mobile.rulesengine.Evaluable;
import com.adobe.marketing.mobile.rulesengine.FunctionBlock;
import com.adobe.marketing.mobile.rulesengine.OperandFunction;
import com.adobe.marketing.mobile.rulesengine.OperandLiteral;
import com.adobe.marketing.mobile.services.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/HistoricalCondition;", "Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONCondition;", "Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONDefinition;", "definition", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "<init>", "(Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONDefinition;Lcom/adobe/marketing/mobile/ExtensionApi;)V", "Lcom/adobe/marketing/mobile/rulesengine/Evaluable;", "toEvaluable", "()Lcom/adobe/marketing/mobile/rulesengine/Evaluable;", "Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONDefinition;", "Lcom/adobe/marketing/mobile/ExtensionApi;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class HistoricalCondition extends JSONCondition {
    private static final String LOG_TAG = "HistoricalCondition";
    private final JSONDefinition definition;
    private final ExtensionApi extensionApi;

    public HistoricalCondition(JSONDefinition jSONDefinition, ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(jSONDefinition, "");
        Intrinsics.checkNotNullParameter(extensionApi, "");
        this.definition = jSONDefinition;
        this.extensionApi = extensionApi;
    }

    @Override // com.adobe.marketing.mobile.launch.rulesengine.json.JSONCondition
    public final Evaluable toEvaluable() {
        Object value = this.definition.getValue();
        String str = MatcherCondition.INSTANCE.getMATCHER_MAPPING$core_phoneRelease().get(this.definition.getMatcher());
        if (this.definition.getEvents() == null || str == null || !(value instanceof Integer)) {
            StringBuilder sb = new StringBuilder("Failed to build Evaluable from definition JSON: \n ");
            sb.append(this.definition);
            Log.error(LaunchRulesEngineConstants.LOG_TAG, LOG_TAG, sb.toString(), new Object[0]);
            return null;
        }
        Long from = this.definition.getFrom();
        long jLongValue = from != null ? from.longValue() : 0L;
        Long to = this.definition.getTo();
        long jLongValue2 = to != null ? to.longValue() : 0L;
        String searchType = this.definition.getSearchType();
        if (searchType == null) {
            searchType = "any";
        }
        List<Map<String, Object>> events = this.definition.getEvents();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(events, 10));
        Iterator<T> it = events.iterator();
        while (it.hasNext()) {
            arrayList.add(new EventHistoryRequest((Map) it.next(), jLongValue, jLongValue2));
        }
        ArrayList arrayList2 = arrayList;
        if (Intrinsics.areEqual(searchType, HistoricalEventsQueryingKt.SEARCH_TYPE_MOST_RECENT)) {
            return new ComparisonExpression(new OperandFunction(new FunctionBlock() { // from class: com.adobe.marketing.mobile.launch.rulesengine.json.HistoricalCondition$$ExternalSyntheticLambda0
                @Override // com.adobe.marketing.mobile.rulesengine.FunctionBlock
                public final Object execute(Object[] objArr) {
                    return HistoricalCondition.toEvaluable$lambda$1(this.f$0, objArr);
                }
            }, arrayList2), str, new OperandLiteral(value));
        }
        return new ComparisonExpression(new OperandFunction(new FunctionBlock() { // from class: com.adobe.marketing.mobile.launch.rulesengine.json.HistoricalCondition$$ExternalSyntheticLambda1
            @Override // com.adobe.marketing.mobile.rulesengine.FunctionBlock
            public final Object execute(Object[] objArr) {
                return HistoricalCondition.toEvaluable$lambda$2(this.f$0, objArr);
            }
        }, arrayList2, searchType), str, new OperandLiteral(value));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer toEvaluable$lambda$1(HistoricalCondition historicalCondition, Object[] objArr) {
        Intrinsics.checkNotNullParameter(historicalCondition, "");
        int mostRecentHistoricalEvent = 0;
        try {
            Object obj = objArr[0];
            Intrinsics.checkNotNull(obj, "");
            mostRecentHistoricalEvent = HistoricalEventsQueryingKt.getMostRecentHistoricalEvent((List) obj, historicalCondition.extensionApi);
        } catch (Exception unused) {
        }
        return Integer.valueOf(mostRecentHistoricalEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer toEvaluable$lambda$2(HistoricalCondition historicalCondition, Object[] objArr) {
        Intrinsics.checkNotNullParameter(historicalCondition, "");
        int historicalEventCount = 0;
        try {
            Object obj = objArr[0];
            Intrinsics.checkNotNull(obj, "");
            Object obj2 = objArr[1];
            Intrinsics.checkNotNull(obj2, "");
            historicalEventCount = HistoricalEventsQueryingKt.getHistoricalEventCount((List) obj, (String) obj2, historicalCondition.extensionApi);
        } catch (Exception unused) {
        }
        return Integer.valueOf(historicalEventCount);
    }
}
