package com.adobe.marketing.mobile.launch.rulesengine.json;

import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRule;
import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngineConstants;
import com.adobe.marketing.mobile.services.Log;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONRulesParser;", "", "<init>", "()V", "", "jsonString", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "", "Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRule;", "parse", "(Ljava/lang/String;Lcom/adobe/marketing/mobile/ExtensionApi;)Ljava/util/List;", "LOG_TAG", "Ljava/lang/String;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class JSONRulesParser {
    public static final int $stable = 0;
    public static final JSONRulesParser INSTANCE = new JSONRulesParser();
    private static final String LOG_TAG = "JSONRulesParser";

    private JSONRulesParser() {
    }

    @JvmStatic
    public static final List<LaunchRule> parse(String jsonString, ExtensionApi extensionApi) {
        JSONRuleRoot jSONRuleRootInvoke;
        Intrinsics.checkNotNullParameter(jsonString, "");
        Intrinsics.checkNotNullParameter(extensionApi, "");
        try {
            Object objNextValue = new JSONTokener(jsonString).nextValue();
            if (!(objNextValue instanceof JSONObject) || (jSONRuleRootInvoke = JSONRuleRoot.INSTANCE.invoke((JSONObject) objNextValue)) == null) {
                return null;
            }
            return jSONRuleRootInvoke.toLaunchRules(extensionApi);
        } catch (Exception unused) {
            StringBuilder sb = new StringBuilder("Failed to parse launch rules JSON: \n ");
            sb.append(jsonString);
            Log.error(LaunchRulesEngineConstants.LOG_TAG, LOG_TAG, sb.toString(), new Object[0]);
        }
        return null;
    }
}
