package com.adobe.marketing.mobile.launch.rulesengine.json;

import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngineConstants;
import com.adobe.marketing.mobile.launch.rulesengine.json.JSONDefinition;
import com.adobe.marketing.mobile.rulesengine.Evaluable;
import com.adobe.marketing.mobile.services.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONCondition;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/rulesengine/Evaluable;", "toEvaluable", "()Lcom/adobe/marketing/mobile/rulesengine/Evaluable;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class JSONCondition {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String KEY_DEFINITION = "definition";
    private static final String KEY_TYPE = "type";
    private static final String LOG_TAG = "JSONCondition";
    private static final String TYPE_VALUE_GROUP = "group";
    private static final String TYPE_VALUE_HISTORICAL = "historical";
    private static final String TYPE_VALUE_MATCHER = "matcher";

    public abstract /* synthetic */ Evaluable toEvaluable();

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\r"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONCondition$Companion;", "", "<init>", "()V", "Lorg/json/JSONObject;", "jsonCondition", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONCondition;", "build$core_phoneRelease", "(Lorg/json/JSONObject;Lcom/adobe/marketing/mobile/ExtensionApi;)Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONCondition;", "", "KEY_DEFINITION", "Ljava/lang/String;", "KEY_TYPE", "LOG_TAG", "TYPE_VALUE_GROUP", "TYPE_VALUE_HISTORICAL", "TYPE_VALUE_MATCHER"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final /* synthetic */ JSONCondition build$core_phoneRelease(JSONObject jsonCondition, ExtensionApi extensionApi) {
            GroupCondition groupCondition;
            Intrinsics.checkNotNullParameter(extensionApi, "");
            if (jsonCondition == null) {
                return null;
            }
            try {
                String string = jsonCondition.getString("type");
                if (string != null) {
                    int iHashCode = string.hashCode();
                    if (iHashCode != 98629247) {
                        if (iHashCode != 840862002) {
                            if (iHashCode == 1950555338 && string.equals(JSONCondition.TYPE_VALUE_HISTORICAL)) {
                                JSONDefinition.Companion companion = JSONDefinition.INSTANCE;
                                JSONObject jSONObject = jsonCondition.getJSONObject(JSONCondition.KEY_DEFINITION);
                                Intrinsics.checkNotNullExpressionValue(jSONObject, "");
                                groupCondition = new HistoricalCondition(companion.buildDefinitionFromJSON$core_phoneRelease(jSONObject, extensionApi), extensionApi);
                                return groupCondition;
                            }
                        } else if (string.equals(JSONCondition.TYPE_VALUE_MATCHER)) {
                            JSONDefinition.Companion companion2 = JSONDefinition.INSTANCE;
                            JSONObject jSONObject2 = jsonCondition.getJSONObject(JSONCondition.KEY_DEFINITION);
                            Intrinsics.checkNotNullExpressionValue(jSONObject2, "");
                            groupCondition = new MatcherCondition(companion2.buildDefinitionFromJSON$core_phoneRelease(jSONObject2, extensionApi));
                            return groupCondition;
                        }
                    } else if (string.equals("group")) {
                        JSONDefinition.Companion companion3 = JSONDefinition.INSTANCE;
                        JSONObject jSONObject3 = jsonCondition.getJSONObject(JSONCondition.KEY_DEFINITION);
                        Intrinsics.checkNotNullExpressionValue(jSONObject3, "");
                        groupCondition = new GroupCondition(companion3.buildDefinitionFromJSON$core_phoneRelease(jSONObject3, extensionApi));
                        return groupCondition;
                    }
                }
                StringBuilder sb = new StringBuilder("Unsupported condition type - ");
                sb.append(string);
                Log.error(LaunchRulesEngineConstants.LOG_TAG, JSONCondition.LOG_TAG, sb.toString(), new Object[0]);
                return null;
            } catch (Exception e) {
                StringBuilder sb2 = new StringBuilder("Failed to parse [rule.condition] JSON, the error is: ");
                sb2.append(e.getMessage());
                Log.error(LaunchRulesEngineConstants.LOG_TAG, JSONCondition.LOG_TAG, sb2.toString(), new Object[0]);
                return null;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
