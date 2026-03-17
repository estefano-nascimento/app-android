package com.adobe.marketing.mobile.launch.rulesengine.json;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.internal.util.JSONExtensionsKt;
import com.adobe.marketing.mobile.launch.rulesengine.RuleConsequence;
import com.adobe.marketing.mobile.services.Log;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB1\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\n\u0010\u000bR$\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\r"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONConsequence;", "", "", "id", "type", "", "detail", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Lcom/adobe/marketing/mobile/launch/rulesengine/RuleConsequence;", "toRuleConsequence$core_phoneRelease", "()Lcom/adobe/marketing/mobile/launch/rulesengine/RuleConsequence;", "Ljava/util/Map;", "Ljava/lang/String;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class JSONConsequence {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String KEY_DETAIL = "detail";
    private static final String KEY_ID = "id";
    private static final String KEY_TYPE = "type";
    private final Map<String, Object> detail;
    private final String id;
    private final String type;

    private JSONConsequence(String str, String str2, Map<String, ? extends Object> map) {
        this.id = str;
        this.type = str2;
        this.detail = map;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONConsequence$Companion;", "", "<init>", "()V", "Lorg/json/JSONObject;", "jsonObject", "Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONConsequence;", "invoke", "(Lorg/json/JSONObject;)Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONConsequence;", "", "KEY_DETAIL", "Ljava/lang/String;", "KEY_ID", "KEY_TYPE"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final JSONConsequence invoke(JSONObject jsonObject) {
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (jsonObject == null) {
                return null;
            }
            String strOptString = jsonObject.optString("id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "");
            String strOptString2 = jsonObject.optString("type");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "");
            JSONObject jSONObjectOptJSONObject = jsonObject.optJSONObject("detail");
            return new JSONConsequence(strOptString, strOptString2, jSONObjectOptJSONObject != null ? JSONExtensionsKt.toMap(jSONObjectOptJSONObject) : null, defaultConstructorMarker);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final /* synthetic */ RuleConsequence toRuleConsequence$core_phoneRelease() {
        if (this.id.length() == 0) {
            Log.warning(CoreConstants.LOG_TAG, "JSONConsequence", "Unable to find required field \"id\" in rules consequence.", new Object[0]);
            return null;
        }
        if (this.type.length() == 0) {
            Log.warning(CoreConstants.LOG_TAG, "JSONConsequence", "Unable to find required field \"type\" in rules consequence.", new Object[0]);
            return null;
        }
        Map<String, Object> map = this.detail;
        if (map == null || map.isEmpty()) {
            Log.warning(CoreConstants.LOG_TAG, "JSONConsequence", "Unable to find required field \"detail\" in rules consequence.", new Object[0]);
            return null;
        }
        return new RuleConsequence(this.id, this.type, this.detail);
    }

    public /* synthetic */ JSONConsequence(String str, String str2, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, map);
    }
}
