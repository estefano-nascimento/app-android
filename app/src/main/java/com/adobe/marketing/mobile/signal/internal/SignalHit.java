package com.adobe.marketing.mobile.signal.internal;

import com.adobe.marketing.mobile.services.DataEntity;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012"}, d2 = {"Lcom/adobe/marketing/mobile/signal/internal/SignalHit;", "", "", "url", "body", SignalHit.CONTENT_TYPE, "", "timeout", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "default", "timeout$signal_phoneRelease", "(I)I", "Lcom/adobe/marketing/mobile/services/DataEntity;", "toDataEntity$signal_phoneRelease", "()Lcom/adobe/marketing/mobile/services/DataEntity;", "Ljava/lang/String;", "getBody", "()Ljava/lang/String;", "getContentType", "I", "getUrl", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SignalHit {
    private static final String BODY = "body";
    private static final String CONTENT_TYPE = "contentType";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String EMPTY_JSON = "";
    private static final String TIME_OUT = "timeout";
    private static final String URL = "url";
    private final String body;
    private final String contentType;
    private final int timeout;
    private final String url;

    public SignalHit(String str, String str2, String str3, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.url = str;
        this.body = str2;
        this.contentType = str3;
        this.timeout = i;
    }

    public final DataEntity toDataEntity$signal_phoneRelease() {
        String string;
        try {
            string = new JSONObject(MapsKt.mapOf(TuplesKt.to("url", this.url), TuplesKt.to("body", this.body), TuplesKt.to(CONTENT_TYPE, this.contentType), TuplesKt.to("timeout", Integer.valueOf(this.timeout)))).toString();
        } catch (Exception unused) {
            string = "";
        }
        Intrinsics.checkNotNullExpressionValue(string, "");
        return new DataEntity(string);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/signal/internal/SignalHit$Companion;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/services/DataEntity;", "dataEntity", "Lcom/adobe/marketing/mobile/signal/internal/SignalHit;", "from$signal_phoneRelease", "(Lcom/adobe/marketing/mobile/services/DataEntity;)Lcom/adobe/marketing/mobile/signal/internal/SignalHit;", "", "BODY", "Ljava/lang/String;", "CONTENT_TYPE", "EMPTY_JSON", "TIME_OUT", "URL"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final SignalHit from$signal_phoneRelease(DataEntity dataEntity) {
            JSONObject jSONObject;
            Intrinsics.checkNotNullParameter(dataEntity, "");
            String data = dataEntity.getData();
            if (data == null) {
                data = "";
            }
            try {
                jSONObject = new JSONObject(data);
            } catch (Exception unused) {
                jSONObject = new JSONObject();
            }
            String strOptString = jSONObject.optString("url");
            Intrinsics.checkNotNullExpressionValue(strOptString, "");
            String strOptString2 = jSONObject.optString("body");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "");
            String strOptString3 = jSONObject.optString(SignalHit.CONTENT_TYPE);
            Intrinsics.checkNotNullExpressionValue(strOptString3, "");
            return new SignalHit(strOptString, strOptString2, strOptString3, jSONObject.optInt("timeout", 0));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final /* synthetic */ int timeout$signal_phoneRelease(int i) {
        int i2 = this.timeout;
        return i2 > 0 ? i2 : i;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final String getBody() {
        return this.body;
    }
}
