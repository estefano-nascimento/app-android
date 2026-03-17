package com.adobe.marketing.mobile.internal.eventhub;

import com.adobe.marketing.mobile.Event;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/adobe/marketing/mobile/internal/eventhub/EventPreprocessor;", "", "Lcom/adobe/marketing/mobile/Event;", "event", "process", "(Lcom/adobe/marketing/mobile/Event;)Lcom/adobe/marketing/mobile/Event;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface EventPreprocessor {
    Event process(Event event);
}
