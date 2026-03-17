package com.adobe.marketing.mobile.launch.rulesengine.json;

import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.internal.util.JSONExtensionsKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0080\b\u0018\u0000 92\u00020\u0001:\u00019B\u008d\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0004\u0012\u001c\u0010\u000b\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0018\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0014J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0014J\u001a\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0017J&\u0010\u001b\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0017J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b \u0010\u001fJª\u0001\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\u0012\b\u0002\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00042\u001e\b\u0002\u0010\u000b\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b*\u0010\u0014R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0007¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b,\u0010\u0017R0\u0010\u000b\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b-\u0010\u0017R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010.\u001a\u0004\b/\u0010\u001fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00100\u001a\u0004\b1\u0010\u0014R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00100\u001a\u0004\b2\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b3\u0010\u0014R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00100\u001a\u0004\b4\u0010\u0014R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010.\u001a\u0004\b5\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00018\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00106\u001a\u0004\b7\u0010\u001dR$\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b8\u0010\u0017"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONDefinition;", "", "", JSONDefinition.DEFINITION_KEY_LOGIC, "", "Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONCondition;", JSONDefinition.DEFINITION_KEY_CONDITIONS, "key", JSONDefinition.DEFINITION_KEY_MATCHER, JSONDefinition.DEFINITION_KEY_VALUES, "", JSONDefinition.DEFINITION_KEY_EVENTS, "value", "", "from", JSONDefinition.DEFINITION_KEY_TO, JSONDefinition.DEFINITION_KEY_SEARCH_TYPE, "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component10", "component2", "()Ljava/util/List;", "component3", "component4", "component5", "component6", "component7", "()Ljava/lang/Object;", "component8", "()Ljava/lang/Long;", "component9", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONDefinition;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/util/List;", "getConditions", "getEvents", "Ljava/lang/Long;", "getFrom", "Ljava/lang/String;", "getKey", "getLogic", "getMatcher", "getSearchType", "getTo", "Ljava/lang/Object;", "getValue", "getValues", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class JSONDefinition {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DEFINITION_KEY_CONDITIONS = "conditions";
    private static final String DEFINITION_KEY_EVENTS = "events";
    private static final String DEFINITION_KEY_FROM = "from";
    private static final String DEFINITION_KEY_KEY = "key";
    private static final String DEFINITION_KEY_LOGIC = "logic";
    private static final String DEFINITION_KEY_MATCHER = "matcher";
    private static final String DEFINITION_KEY_SEARCH_TYPE = "searchType";
    private static final String DEFINITION_KEY_TO = "to";
    private static final String DEFINITION_KEY_VALUE = "value";
    private static final String DEFINITION_KEY_VALUES = "values";
    private final List<JSONCondition> conditions;
    private final List<Map<String, Object>> events;
    private final Long from;
    private final String key;
    private final String logic;
    private final String matcher;
    private final String searchType;
    private final Long to;
    private final Object value;
    private final List<Object> values;

    /* JADX WARN: Multi-variable type inference failed */
    public JSONDefinition(String str, List<? extends JSONCondition> list, String str2, String str3, List<? extends Object> list2, List<? extends Map<String, ? extends Object>> list3, Object obj, Long l, Long l2, String str4) {
        this.logic = str;
        this.conditions = list;
        this.key = str2;
        this.matcher = str3;
        this.values = list2;
        this.events = list3;
        this.value = obj;
        this.from = l;
        this.to = l2;
        this.searchType = str4;
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0015\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0017R\u0014\u0010\u001d\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017R\u0014\u0010\u001e\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017R\u0014\u0010\u001f\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017R\u0014\u0010 \u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u0017"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONDefinition$Companion;", "", "<init>", "()V", "Lorg/json/JSONArray;", "jsonArray", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "", "Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONCondition;", "buildConditionList", "(Lorg/json/JSONArray;Lcom/adobe/marketing/mobile/ExtensionApi;)Ljava/util/List;", "Lorg/json/JSONObject;", "jsonObject", "Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONDefinition;", "buildDefinitionFromJSON$core_phoneRelease", "(Lorg/json/JSONObject;Lcom/adobe/marketing/mobile/ExtensionApi;)Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONDefinition;", "buildValueList", "(Lorg/json/JSONArray;)Ljava/util/List;", "", "", "buildValueMapList", "DEFINITION_KEY_CONDITIONS", "Ljava/lang/String;", "DEFINITION_KEY_EVENTS", "DEFINITION_KEY_FROM", "DEFINITION_KEY_KEY", "DEFINITION_KEY_LOGIC", "DEFINITION_KEY_MATCHER", "DEFINITION_KEY_SEARCH_TYPE", "DEFINITION_KEY_TO", "DEFINITION_KEY_VALUE", "DEFINITION_KEY_VALUES"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final /* synthetic */ JSONDefinition buildDefinitionFromJSON$core_phoneRelease(JSONObject jsonObject, ExtensionApi extensionApi) {
            Intrinsics.checkNotNullParameter(jsonObject, "");
            Intrinsics.checkNotNullParameter(extensionApi, "");
            Object objOpt = jsonObject.opt(JSONDefinition.DEFINITION_KEY_LOGIC);
            String str = objOpt instanceof String ? (String) objOpt : null;
            List<JSONCondition> listBuildConditionList = buildConditionList(jsonObject.optJSONArray(JSONDefinition.DEFINITION_KEY_CONDITIONS), extensionApi);
            Object objOpt2 = jsonObject.opt("key");
            String str2 = objOpt2 instanceof String ? (String) objOpt2 : null;
            Object objOpt3 = jsonObject.opt(JSONDefinition.DEFINITION_KEY_MATCHER);
            String str3 = objOpt3 instanceof String ? (String) objOpt3 : null;
            List<Object> listBuildValueList = buildValueList(jsonObject.optJSONArray(JSONDefinition.DEFINITION_KEY_VALUES));
            List<Map<String, Object>> listBuildValueMapList = buildValueMapList(jsonObject.optJSONArray(JSONDefinition.DEFINITION_KEY_EVENTS));
            Object objOpt4 = jsonObject.opt("value");
            Object objOpt5 = jsonObject.opt("from");
            Long l = objOpt5 instanceof Long ? (Long) objOpt5 : null;
            Object objOpt6 = jsonObject.opt(JSONDefinition.DEFINITION_KEY_TO);
            Long l2 = objOpt6 instanceof Long ? (Long) objOpt6 : null;
            Object objOpt7 = jsonObject.opt(JSONDefinition.DEFINITION_KEY_SEARCH_TYPE);
            return new JSONDefinition(str, listBuildConditionList, str2, str3, listBuildValueList, listBuildValueMapList, objOpt4, l, l2, objOpt7 instanceof String ? (String) objOpt7 : null);
        }

        private final List<JSONCondition> buildConditionList(JSONArray jsonArray, final ExtensionApi extensionApi) {
            if (jsonArray != null) {
                return JSONExtensionsKt.map(jsonArray, new Function1<Object, JSONCondition>() { // from class: com.adobe.marketing.mobile.launch.rulesengine.json.JSONDefinition$Companion$buildConditionList$1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function1
                    public final JSONCondition invoke(Object obj) throws JSONException {
                        Intrinsics.checkNotNullParameter(obj, "");
                        JSONCondition jSONConditionBuild$core_phoneRelease = JSONCondition.INSTANCE.build$core_phoneRelease(obj instanceof JSONObject ? (JSONObject) obj : null, extensionApi);
                        if (jSONConditionBuild$core_phoneRelease != null) {
                            return jSONConditionBuild$core_phoneRelease;
                        }
                        StringBuilder sb = new StringBuilder("Unsupported [rule.condition] JSON format: ");
                        sb.append(obj);
                        sb.append(' ');
                        throw new JSONException(sb.toString());
                    }

                    {
                        super(1);
                    }
                });
            }
            return null;
        }

        private final List<Object> buildValueList(JSONArray jsonArray) {
            if (jsonArray != null) {
                return JSONExtensionsKt.map(jsonArray, new Function1<Object, Object>() { // from class: com.adobe.marketing.mobile.launch.rulesengine.json.JSONDefinition$Companion$buildValueList$1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Intrinsics.checkNotNullParameter(obj, "");
                        return obj;
                    }
                });
            }
            return null;
        }

        private final List<Map<String, Object>> buildValueMapList(JSONArray jsonArray) {
            if (jsonArray != null) {
                return JSONExtensionsKt.map(jsonArray, new Function1<Object, Map<String, ? extends Object>>() { // from class: com.adobe.marketing.mobile.launch.rulesengine.json.JSONDefinition$Companion$buildValueMapList$1
                    @Override // kotlin.jvm.functions.Function1
                    public final Map<String, ? extends Object> invoke(Object obj) throws JSONException {
                        Map<String, ? extends Object> map;
                        Intrinsics.checkNotNullParameter(obj, "");
                        JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                        if (jSONObject != null && (map = JSONExtensionsKt.toMap(jSONObject)) != null) {
                            return map;
                        }
                        StringBuilder sb = new StringBuilder("Unsupported [rule.condition.historical.events] JSON format: ");
                        sb.append(obj);
                        sb.append(' ');
                        throw new JSONException(sb.toString());
                    }
                });
            }
            return null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JSONDefinition(logic=");
        sb.append(this.logic);
        sb.append(", conditions=");
        sb.append(this.conditions);
        sb.append(", key=");
        sb.append(this.key);
        sb.append(", matcher=");
        sb.append(this.matcher);
        sb.append(", values=");
        sb.append(this.values);
        sb.append(", events=");
        sb.append(this.events);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(", from=");
        sb.append(this.from);
        sb.append(", to=");
        sb.append(this.to);
        sb.append(", searchType=");
        sb.append(this.searchType);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        String str = this.logic;
        int iHashCode = str == null ? 0 : str.hashCode();
        List<JSONCondition> list = this.conditions;
        int iHashCode2 = list == null ? 0 : list.hashCode();
        String str2 = this.key;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.matcher;
        int iHashCode4 = str3 == null ? 0 : str3.hashCode();
        List<Object> list2 = this.values;
        int iHashCode5 = list2 == null ? 0 : list2.hashCode();
        List<Map<String, Object>> list3 = this.events;
        int iHashCode6 = list3 == null ? 0 : list3.hashCode();
        Object obj = this.value;
        int iHashCode7 = obj == null ? 0 : obj.hashCode();
        Long l = this.from;
        int iHashCode8 = l == null ? 0 : l.hashCode();
        Long l2 = this.to;
        int iHashCode9 = l2 == null ? 0 : l2.hashCode();
        String str4 = this.searchType;
        return (((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + (str4 != null ? str4.hashCode() : 0);
    }

    public final List<Object> getValues() {
        return this.values;
    }

    public final Object getValue() {
        return this.value;
    }

    public final Long getTo() {
        return this.to;
    }

    public final String getSearchType() {
        return this.searchType;
    }

    public final String getMatcher() {
        return this.matcher;
    }

    public final String getLogic() {
        return this.logic;
    }

    public final String getKey() {
        return this.key;
    }

    public final Long getFrom() {
        return this.from;
    }

    public final List<Map<String, Object>> getEvents() {
        return this.events;
    }

    public final List<JSONCondition> getConditions() {
        return this.conditions;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JSONDefinition)) {
            return false;
        }
        JSONDefinition jSONDefinition = (JSONDefinition) other;
        return Intrinsics.areEqual(this.logic, jSONDefinition.logic) && Intrinsics.areEqual(this.conditions, jSONDefinition.conditions) && Intrinsics.areEqual(this.key, jSONDefinition.key) && Intrinsics.areEqual(this.matcher, jSONDefinition.matcher) && Intrinsics.areEqual(this.values, jSONDefinition.values) && Intrinsics.areEqual(this.events, jSONDefinition.events) && Intrinsics.areEqual(this.value, jSONDefinition.value) && Intrinsics.areEqual(this.from, jSONDefinition.from) && Intrinsics.areEqual(this.to, jSONDefinition.to) && Intrinsics.areEqual(this.searchType, jSONDefinition.searchType);
    }

    public final JSONDefinition copy(String logic, List<? extends JSONCondition> conditions, String key, String matcher, List<? extends Object> values, List<? extends Map<String, ? extends Object>> events, Object value, Long from, Long to, String searchType) {
        return new JSONDefinition(logic, conditions, key, matcher, values, events, value, from, to, searchType);
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getTo() {
        return this.to;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getFrom() {
        return this.from;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Object getValue() {
        return this.value;
    }

    public final List<Map<String, Object>> component6() {
        return this.events;
    }

    public final List<Object> component5() {
        return this.values;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMatcher() {
        return this.matcher;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    public final List<JSONCondition> component2() {
        return this.conditions;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSearchType() {
        return this.searchType;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLogic() {
        return this.logic;
    }
}
