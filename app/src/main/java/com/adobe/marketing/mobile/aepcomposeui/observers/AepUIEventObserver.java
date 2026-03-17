package com.adobe.marketing.mobile.aepcomposeui.observers;

import com.adobe.marketing.mobile.aepcomposeui.UIEvent;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0003\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepUIEventObserver;", "", "Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent;", "event", "", "onEvent", "(Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent;)V"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface AepUIEventObserver {
    void onEvent(UIEvent<?, ?> event);
}
