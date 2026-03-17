package com.adobe.marketing.mobile.launch.rulesengine.json;

import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.internal.util.JSONExtensionsKt;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRule;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngineConstants;
import com.adobe.marketing.mobile.services.Log;
import com.dynatrace.android.agent.AdkSettings;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONRuleRoot;", "", "", "version", "Lorg/json/JSONArray;", "jsonArray", "<init>", "(Ljava/lang/String;Lorg/json/JSONArray;)V", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "", "Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRule;", "toLaunchRules", "(Lcom/adobe/marketing/mobile/ExtensionApi;)Ljava/util/List;", "Lorg/json/JSONArray;", "getJsonArray", "()Lorg/json/JSONArray;", "Ljava/lang/String;", "getVersion", "()Ljava/lang/String;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class JSONRuleRoot {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String KEY_RULES = "rules";
    private static final String KEY_VERSION = "version";
    private static final String LOG_TAG = "JSONRuleRoot";
    private final JSONArray jsonArray;
    private final String version;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONRuleRoot$Companion;", "", "<init>", "()V", "Lorg/json/JSONObject;", "jsonObject", "Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONRuleRoot;", "invoke", "(Lorg/json/JSONObject;)Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONRuleRoot;", "", "KEY_RULES", "Ljava/lang/String;", "KEY_VERSION", "LOG_TAG"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final JSONRuleRoot invoke(JSONObject jsonObject) {
            Intrinsics.checkNotNullParameter(jsonObject, "");
            String strOptString = jsonObject.optString("version", AdkSettings.PLATFORM_TYPE_MOBILE);
            JSONArray jSONArrayOptJSONArray = jsonObject.optJSONArray(JSONRuleRoot.KEY_RULES);
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (jSONArrayOptJSONArray == null) {
                Log.error(LaunchRulesEngineConstants.LOG_TAG, JSONRuleRoot.LOG_TAG, "Failed to extract [launch_json.rules]", new Object[0]);
                return null;
            }
            Intrinsics.checkNotNullExpressionValue(strOptString, "");
            return new JSONRuleRoot(strOptString, jSONArrayOptJSONArray, defaultConstructorMarker);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private JSONRuleRoot(String str, JSONArray jSONArray) {
        this.version = str;
        this.jsonArray = jSONArray;
    }

    public final /* synthetic */ List toLaunchRules(final ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(extensionApi, "");
        return JSONExtensionsKt.map(this.jsonArray, new Function1<Object, LaunchRule>() { // from class: com.adobe.marketing.mobile.launch.rulesengine.json.JSONRuleRoot.toLaunchRules.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            public final LaunchRule invoke(Object obj) throws Exception {
                LaunchRule launchRule$core_phoneRelease;
                Intrinsics.checkNotNullParameter(obj, "");
                JSONRule jSONRuleInvoke = JSONRule.INSTANCE.invoke(obj instanceof JSONObject ? (JSONObject) obj : null);
                if (jSONRuleInvoke == null || (launchRule$core_phoneRelease = jSONRuleInvoke.toLaunchRule$core_phoneRelease(extensionApi)) == null) {
                    throw new Exception();
                }
                return launchRule$core_phoneRelease;
            }

            {
                super(1);
            }
        });
    }

    public final String getVersion() {
        return this.version;
    }

    public final JSONArray getJsonArray() {
        return this.jsonArray;
    }

    public /* synthetic */ JSONRuleRoot(String str, JSONArray jSONArray, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, jSONArray);
    }
}
