package com.adobe.marketing.mobile.launch.rulesengine.json;

import com.adobe.marketing.mobile.launch.rulesengine.RuleMeta;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONMeta;", "", "", JSONMeta.KEY_REEVALUATE, "<init>", "(Z)V", "Lcom/adobe/marketing/mobile/launch/rulesengine/RuleMeta;", "toMeta$core_phoneRelease", "()Lcom/adobe/marketing/mobile/launch/rulesengine/RuleMeta;", "Z", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class JSONMeta {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String KEY_REEVALUATE = "reEvaluate";
    private final boolean reEvaluate;

    private JSONMeta(boolean z) {
        this.reEvaluate = z;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONMeta$Companion;", "", "<init>", "()V", "Lorg/json/JSONObject;", "jsonObject", "Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONMeta;", "invoke", "(Lorg/json/JSONObject;)Lcom/adobe/marketing/mobile/launch/rulesengine/json/JSONMeta;", "", "KEY_REEVALUATE", "Ljava/lang/String;"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final JSONMeta invoke(JSONObject jsonObject) {
            return new JSONMeta(jsonObject != null ? jsonObject.optBoolean(JSONMeta.KEY_REEVALUATE, false) : false, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final /* synthetic */ RuleMeta toMeta$core_phoneRelease() {
        return new RuleMeta(this.reEvaluate);
    }

    public /* synthetic */ JSONMeta(boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(z);
    }
}
