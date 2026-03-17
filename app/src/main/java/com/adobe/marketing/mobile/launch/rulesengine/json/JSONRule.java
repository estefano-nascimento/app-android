package com.adobe.marketing.mobile.launch.rulesengine.json;

import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.internal.util.JSONExtensionsKt;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRule;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngineConstants;
import com.adobe.marketing.mobile.launch.rulesengine.RuleConsequence;
import com.adobe.marketing.mobile.rulesengine.Evaluable;
import com.adobe.marketing.mobile.services.Log;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B#\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONRule;", "", "Lorg/json/JSONObject;", JSONRule.KEY_CONDITION, "Lorg/json/JSONArray;", JSONRule.KEY_CONSEQUENCES, JSONRule.KEY_META, "<init>", "(Lorg/json/JSONObject;Lorg/json/JSONArray;Lorg/json/JSONObject;)V", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRule;", "toLaunchRule$core_phoneRelease", "(Lcom/adobe/marketing/mobile/ExtensionApi;)Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRule;", "Lorg/json/JSONObject;", "getCondition", "()Lorg/json/JSONObject;", "Lorg/json/JSONArray;", "getConsequences", "()Lorg/json/JSONArray;", "getMeta", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class JSONRule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String KEY_CONDITION = "condition";
    private static final String KEY_CONSEQUENCES = "consequences";
    private static final String KEY_META = "meta";
    private static final String LOG_TAG = "JSONRule";
    private final JSONObject condition;
    private final JSONArray consequences;
    private final JSONObject meta;

    private JSONRule(JSONObject jSONObject, JSONArray jSONArray, JSONObject jSONObject2) {
        this.condition = jSONObject;
        this.consequences = jSONArray;
        this.meta = jSONObject2;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONRule$Companion;", "", "<init>", "()V", "Lorg/json/JSONObject;", "jsonObject", "Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONRule;", "invoke", "(Lorg/json/JSONObject;)Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONRule;", "", "KEY_CONDITION", "Ljava/lang/String;", "KEY_CONSEQUENCES", "KEY_META", "LOG_TAG"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final JSONRule invoke(JSONObject jsonObject) throws JSONException {
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (jsonObject == null) {
                return null;
            }
            JSONObject jSONObject = jsonObject.getJSONObject(JSONRule.KEY_CONDITION);
            JSONArray jSONArray = jsonObject.getJSONArray(JSONRule.KEY_CONSEQUENCES);
            JSONObject jSONObjectOptJSONObject = jsonObject.optJSONObject(JSONRule.KEY_META);
            if (jSONObject == null || jSONArray == null) {
                Log.error(LaunchRulesEngineConstants.LOG_TAG, JSONRule.LOG_TAG, "Failed to extract [rule.condition] or [rule.consequences].", new Object[0]);
                return null;
            }
            return new JSONRule(jSONObject, jSONArray, jSONObjectOptJSONObject, defaultConstructorMarker);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final /* synthetic */ LaunchRule toLaunchRule$core_phoneRelease(ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(extensionApi, "");
        JSONCondition jSONConditionBuild$core_phoneRelease = JSONCondition.INSTANCE.build$core_phoneRelease(this.condition, extensionApi);
        Evaluable evaluable = jSONConditionBuild$core_phoneRelease != null ? jSONConditionBuild$core_phoneRelease.toEvaluable() : null;
        if (evaluable == null) {
            Log.error(LaunchRulesEngineConstants.LOG_TAG, LOG_TAG, "Failed to build LaunchRule from JSON, the [rule.condition] can't be parsed to Evaluable.", new Object[0]);
            return null;
        }
        return new LaunchRule(evaluable, JSONExtensionsKt.map(this.consequences, new Function1<Object, RuleConsequence>() { // from class: com.adobe.marketing.mobile.launch.rulesengine.json.JSONRule$toLaunchRule$consequenceList$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            public final RuleConsequence invoke(Object obj) throws Exception {
                RuleConsequence ruleConsequence$core_phoneRelease;
                Intrinsics.checkNotNullParameter(obj, "");
                JSONConsequence jSONConsequenceInvoke = JSONConsequence.INSTANCE.invoke(obj instanceof JSONObject ? (JSONObject) obj : null);
                if (jSONConsequenceInvoke == null || (ruleConsequence$core_phoneRelease = jSONConsequenceInvoke.toRuleConsequence$core_phoneRelease()) == null) {
                    throw new Exception();
                }
                return ruleConsequence$core_phoneRelease;
            }
        }), JSONMeta.INSTANCE.invoke(this.meta).toMeta$core_phoneRelease());
    }

    public final JSONObject getMeta() {
        return this.meta;
    }

    public final JSONArray getConsequences() {
        return this.consequences;
    }

    public final JSONObject getCondition() {
        return this.condition;
    }

    public /* synthetic */ JSONRule(JSONObject jSONObject, JSONArray jSONArray, JSONObject jSONObject2, DefaultConstructorMarker defaultConstructorMarker) {
        this(jSONObject, jSONArray, jSONObject2);
    }
}
