package com.adobe.marketing.mobile.signal.internal;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import com.adobe.marketing.mobile.util.DataReader;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.ErrorBundle;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0002*\u00020\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0002*\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\u0002*\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\u0007\u001a!\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\n\u0010\u0005\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\u0000H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000e\u001a\u00020\u000b*\u00020\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\r\u001a\u0013\u0010\u000f\u001a\u00020\u000b*\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\r\u001a\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0002*\u00020\u0000H\u0000¢\u0006\u0004\b\u0010\u0010\u0007\u001a\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0002*\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0007\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0000H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0002*\u00020\u0000H\u0000¢\u0006\u0004\b\u0015\u0010\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/Event;", "", "", "", "consequence", "(Lcom/adobe/marketing/mobile/Event;)Ljava/util/Map;", "consequenceId", "(Lcom/adobe/marketing/mobile/Event;)Ljava/lang/String;", "consequenceType", "contentType", ErrorBundle.DETAIL_ENTRY, "", "isCollectPii", "(Lcom/adobe/marketing/mobile/Event;)Z", "isOpenUrl", "isPostback", "templateBody", "templateUrl", "", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "(Lcom/adobe/marketing/mobile/Event;)I", "urlToOpen"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class EventExtensionsKt {
    public static final /* synthetic */ boolean isPostback(Event event) {
        Intrinsics.checkNotNullParameter(event, "");
        return Intrinsics.areEqual(consequenceType(event), SignalConstants.EventDataKeys.Signal.RULES_RESPONSE_CONSEQUENCE_TYPE_POSTBACKS);
    }

    public static final /* synthetic */ boolean isOpenUrl(Event event) {
        Intrinsics.checkNotNullParameter(event, "");
        return Intrinsics.areEqual(consequenceType(event), "url");
    }

    public static final /* synthetic */ boolean isCollectPii(Event event) {
        Intrinsics.checkNotNullParameter(event, "");
        return Intrinsics.areEqual(consequenceType(event), SignalConstants.EventDataKeys.Signal.RULES_RESPONSE_CONSEQUENCE_TYPE_PII);
    }

    public static final /* synthetic */ String contentType(Event event) {
        Intrinsics.checkNotNullParameter(event, "");
        String strOptString = DataReader.optString(details(event), SignalConstants.EventDataKeys.RuleEngine.CONTENT_TYPE, "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "");
        return strOptString;
    }

    public static final /* synthetic */ String templateUrl(Event event) {
        Intrinsics.checkNotNullParameter(event, "");
        return DataReader.optString(details(event), SignalConstants.EventDataKeys.RuleEngine.TEMPLATE_URL, null);
    }

    public static final /* synthetic */ String templateBody(Event event) {
        Intrinsics.checkNotNullParameter(event, "");
        return DataReader.optString(details(event), SignalConstants.EventDataKeys.RuleEngine.TEMPLATE_BODY, null);
    }

    public static final /* synthetic */ String urlToOpen(Event event) {
        Intrinsics.checkNotNullParameter(event, "");
        return DataReader.optString(details(event), "url", null);
    }

    public static final /* synthetic */ int timeout(Event event) {
        Intrinsics.checkNotNullParameter(event, "");
        return DataReader.optInt(details(event), SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, 0);
    }

    private static final Map<String, Object> consequence(Event event) {
        if (event.getEventData() == null) {
            return null;
        }
        return DataReader.optTypedMap(Object.class, event.getEventData(), SignalConstants.EventDataKeys.RuleEngine.CONSEQUENCE_TRIGGERED, null);
    }

    private static final String consequenceId(Event event) {
        return DataReader.optString(consequence(event), "id", null);
    }

    private static final Map<String, Object> details(Event event) {
        return DataReader.optTypedMap(Object.class, consequence(event), "detail", null);
    }

    private static final String consequenceType(Event event) {
        return DataReader.optString(consequence(event), "type", null);
    }
}
