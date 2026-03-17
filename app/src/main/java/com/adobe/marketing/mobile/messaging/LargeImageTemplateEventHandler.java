package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.aepcomposeui.UIEvent;
import com.adobe.marketing.mobile.aepcomposeui.state.AepCardUIState;
import com.adobe.marketing.mobile.aepcomposeui.state.LargeImageCardUIState;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.LargeImageTemplate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\n\u001a\u00020\u00032\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\bH\u0010¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/LargeImageTemplateEventHandler;", "Lcom/adobe/marketing/mobile/messaging/MessagingEventHandler;", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/LargeImageTemplate;", "Lcom/adobe/marketing/mobile/aepcomposeui/state/LargeImageCardUIState;", "Lcom/adobe/marketing/mobile/messaging/ContentCardUIEventListener;", "callback", "<init>", "(Lcom/adobe/marketing/mobile/messaging/ContentCardUIEventListener;)V", "Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent;", "event", "getNewState$messaging_phoneRelease", "(Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent;)Lcom/adobe/marketing/mobile/aepcomposeui/state/LargeImageCardUIState;", "Lcom/adobe/marketing/mobile/messaging/ContentCardUIEventListener;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LargeImageTemplateEventHandler extends MessagingEventHandler<LargeImageTemplate, LargeImageCardUIState> {
    private final ContentCardUIEventListener callback;

    @Override // com.adobe.marketing.mobile.messaging.MessagingEventHandler
    public final /* bridge */ /* synthetic */ AepCardUIState getNewState$messaging_phoneRelease(UIEvent uIEvent) {
        return getNewState$messaging_phoneRelease((UIEvent<LargeImageTemplate, LargeImageCardUIState>) uIEvent);
    }

    public LargeImageTemplateEventHandler(ContentCardUIEventListener contentCardUIEventListener) {
        super(contentCardUIEventListener);
        this.callback = contentCardUIEventListener;
    }

    @Override // com.adobe.marketing.mobile.messaging.MessagingEventHandler
    public final LargeImageCardUIState getNewState$messaging_phoneRelease(UIEvent<LargeImageTemplate, LargeImageCardUIState> event) {
        Intrinsics.checkNotNullParameter(event, "");
        LargeImageCardUIState largeImageCardUIState = (LargeImageCardUIState) event.getAepUi().getState();
        return event instanceof UIEvent.Dismiss ? LargeImageCardUIState.copy$default(largeImageCardUIState, true, false, 2, null) : event instanceof UIEvent.Display ? LargeImageCardUIState.copy$default(largeImageCardUIState, false, true, 1, null) : largeImageCardUIState;
    }
}
