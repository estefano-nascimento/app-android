package com.adobe.marketing.mobile.launch.rulesengine.json;

import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngineConstants;
import com.adobe.marketing.mobile.rulesengine.Evaluable;
import com.adobe.marketing.mobile.rulesengine.LogicalExpression;
import com.adobe.marketing.mobile.services.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/GroupCondition;", "Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONCondition;", "Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONDefinition;", "definition", "<init>", "(Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONDefinition;)V", "Lcom/adobe/marketing/mobile/rulesengine/Evaluable;", "toEvaluable", "()Lcom/adobe/marketing/mobile/rulesengine/Evaluable;", "Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONDefinition;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GroupCondition extends JSONCondition {
    private static final List<String> LOGICAL_OPERATORS = CollectionsKt.listOf((Object[]) new String[]{"or", "and"});
    private static final String LOG_TAG = "GroupCondition";
    private final JSONDefinition definition;

    public GroupCondition(JSONDefinition jSONDefinition) {
        Intrinsics.checkNotNullParameter(jSONDefinition, "");
        this.definition = jSONDefinition;
    }

    @Override // com.adobe.marketing.mobile.launch.rulesengine.json.JSONCondition
    public final /* synthetic */ Evaluable toEvaluable() {
        if (this.definition.getLogic() == null || this.definition.getConditions() == null || this.definition.getConditions().isEmpty()) {
            return null;
        }
        String logic = this.definition.getLogic();
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "");
        String lowerCase = logic.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        if (!LOGICAL_OPERATORS.contains(lowerCase)) {
            StringBuilder sb = new StringBuilder("Unsupported logical operator: ");
            sb.append(lowerCase);
            Log.error(LaunchRulesEngineConstants.LOG_TAG, LOG_TAG, sb.toString(), new Object[0]);
            return null;
        }
        List<JSONCondition> conditions = this.definition.getConditions();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(conditions, 10));
        Iterator<T> it = conditions.iterator();
        while (it.hasNext()) {
            arrayList.add(((JSONCondition) it.next()).toEvaluable());
        }
        return new LogicalExpression(arrayList, lowerCase);
    }
}
