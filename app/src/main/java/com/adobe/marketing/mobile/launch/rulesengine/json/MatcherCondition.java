package com.adobe.marketing.mobile.launch.rulesengine.json;

import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngineConstants;
import com.adobe.marketing.mobile.rulesengine.ComparisonExpression;
import com.adobe.marketing.mobile.rulesengine.Evaluable;
import com.adobe.marketing.mobile.rulesengine.LogicalExpression;
import com.adobe.marketing.mobile.rulesengine.OperandLiteral;
import com.adobe.marketing.mobile.rulesengine.OperandMustacheToken;
import com.adobe.marketing.mobile.rulesengine.UnaryExpression;
import com.adobe.marketing.mobile.services.Log;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/MatcherCondition;", "Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONCondition;", "Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONDefinition;", "definition", "<init>", "(Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONDefinition;)V", "", Constants.KEY, "matcher", "", "value", "Lcom/adobe/marketing/mobile/rulesengine/Evaluable;", "convert", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lcom/adobe/marketing/mobile/rulesengine/Evaluable;", "toEvaluable", "()Lcom/adobe/marketing/mobile/rulesengine/Evaluable;", "Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONDefinition;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MatcherCondition extends JSONCondition {
    private static final String LOG_TAG = "MatcherCondition";
    private static final String OPERATION_NAME_AND = "and";
    private static final String OPERATION_NAME_OR = "or";
    private final JSONDefinition definition;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Map<String, String> MATCHER_MAPPING = MapsKt.mapOf(TuplesKt.to("eq", "equals"), TuplesKt.to("ne", "notEquals"), TuplesKt.to("gt", "greaterThan"), TuplesKt.to("ge", "greaterEqual"), TuplesKt.to("lt", "lessThan"), TuplesKt.to("le", "lessEqual"), TuplesKt.to("co", "contains"), TuplesKt.to("nc", "notContains"), TuplesKt.to("sw", "startsWith"), TuplesKt.to("ew", "endsWith"), TuplesKt.to("ex", "exists"), TuplesKt.to("nx", "notExist"));
    private static final Set<String> NEGATIVE_MATCHERS = SetsKt.setOf((Object[]) new String[]{"ne", "nc"});

    public MatcherCondition(JSONDefinition jSONDefinition) {
        Intrinsics.checkNotNullParameter(jSONDefinition, "");
        this.definition = jSONDefinition;
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00078\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0083T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0083T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/MatcherCondition$Companion;", "", "<init>", "()V", "", "LOG_TAG", "Ljava/lang/String;", "", "MATCHER_MAPPING", "Ljava/util/Map;", "getMATCHER_MAPPING$core_phoneRelease", "()Ljava/util/Map;", "", "NEGATIVE_MATCHERS", "Ljava/util/Set;", "OPERATION_NAME_AND", "OPERATION_NAME_OR"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final Map<String, String> getMATCHER_MAPPING$core_phoneRelease() {
            return MatcherCondition.MATCHER_MAPPING;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.adobe.marketing.mobile.launch.rulesengine.json.JSONCondition
    public final /* synthetic */ Evaluable toEvaluable() {
        LogicalExpression logicalExpression = null;
        if (this.definition.getMatcher() == null || this.definition.getKey() == null) {
            StringBuilder sb = new StringBuilder("[key] or [matcher] is not String, failed to build Evaluable from definition JSON: \n ");
            sb.append(this.definition);
            Log.error(LaunchRulesEngineConstants.LOG_TAG, LOG_TAG, sb.toString(), new Object[0]);
            return null;
        }
        List<Object> values = this.definition.getValues();
        if (values == null) {
            values = CollectionsKt.emptyList();
        }
        int size = values.size();
        if (size == 0) {
            return convert(this.definition.getKey(), this.definition.getMatcher(), null);
        }
        if (size == 1) {
            return convert(this.definition.getKey(), this.definition.getMatcher(), values.get(0));
        }
        if (2 > size || size > Integer.MAX_VALUE) {
            return null;
        }
        List<Object> list = values;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(convert(this.definition.getKey(), this.definition.getMatcher(), it.next()));
        }
        ArrayList arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            logicalExpression = new LogicalExpression(arrayList2, NEGATIVE_MATCHERS.contains(this.definition.getMatcher()) ? OPERATION_NAME_AND : OPERATION_NAME_OR);
        }
        return logicalExpression;
    }

    private final Evaluable convert(String key, String matcher, Object value) {
        Pair pair;
        String str = MATCHER_MAPPING.get(matcher);
        if (str == null) {
            StringBuilder sb = new StringBuilder("Failed to build Evaluable from [type:matcher] json, [definition.matcher = ");
            sb.append(matcher);
            sb.append("] is not supported.");
            Log.error(LaunchRulesEngineConstants.LOG_TAG, LOG_TAG, sb.toString(), new Object[0]);
            return null;
        }
        if (value == null) {
            StringBuilder sb2 = new StringBuilder("{{");
            sb2.append(key);
            sb2.append("}}");
            return new UnaryExpression(new OperandMustacheToken(sb2.toString(), Object.class), str);
        }
        if (value instanceof String) {
            StringBuilder sb3 = new StringBuilder("{{string(");
            sb3.append(key);
            sb3.append(")}}");
            pair = new Pair(String.class, sb3.toString());
        } else if (value instanceof Integer) {
            StringBuilder sb4 = new StringBuilder("{{int(");
            sb4.append(key);
            sb4.append(")}}");
            pair = new Pair(Number.class, sb4.toString());
        } else if (value instanceof Double) {
            StringBuilder sb5 = new StringBuilder("{{double(");
            sb5.append(key);
            sb5.append(")}}");
            pair = new Pair(Number.class, sb5.toString());
        } else if (value instanceof Boolean) {
            StringBuilder sb6 = new StringBuilder("{{bool(");
            sb6.append(key);
            sb6.append(")}}");
            pair = new Pair(Boolean.class, sb6.toString());
        } else if (value instanceof Float) {
            StringBuilder sb7 = new StringBuilder("{{double(");
            sb7.append(key);
            sb7.append(")}}");
            pair = new Pair(Number.class, sb7.toString());
        } else {
            StringBuilder sb8 = new StringBuilder("{{");
            sb8.append(key);
            sb8.append("}}");
            pair = new Pair(Object.class, sb8.toString());
        }
        Class cls = (Class) pair.component1();
        String str2 = (String) pair.component2();
        Intrinsics.checkNotNull(cls, "");
        return new ComparisonExpression(new OperandMustacheToken(str2, cls), str, new OperandLiteral(value));
    }
}
