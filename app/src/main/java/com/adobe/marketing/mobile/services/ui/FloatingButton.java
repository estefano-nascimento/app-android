package com.adobe.marketing.mobile.services.ui;

import com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonEventHandler;
import com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonEventListener;
import com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonSettings;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R*\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8\u0007@AX\u0086.¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/FloatingButton;", "Lcom/adobe/marketing/mobile/services/ui/Presentation;", "Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonSettings;", "settings", "Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonEventListener;", "eventListener", "<init>", "(Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonSettings;Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonEventListener;)V", "Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonEventHandler;", "<set-?>", "eventHandler", "Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonEventHandler;", "getEventHandler", "()Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonEventHandler;", "setEventHandler$core_phoneRelease", "(Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonEventHandler;)V", "Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonEventListener;", "getEventListener", "()Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonEventListener;", "Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonSettings;", "getSettings", "()Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonSettings;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class FloatingButton extends Presentation<FloatingButton> {
    public static final int $stable = 8;
    public FloatingButtonEventHandler eventHandler;
    private final FloatingButtonEventListener eventListener;
    private final FloatingButtonSettings settings;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingButton(FloatingButtonSettings floatingButtonSettings, FloatingButtonEventListener floatingButtonEventListener) {
        super(floatingButtonEventListener, null);
        Intrinsics.checkNotNullParameter(floatingButtonSettings, "");
        Intrinsics.checkNotNullParameter(floatingButtonEventListener, "");
        this.settings = floatingButtonSettings;
        this.eventListener = floatingButtonEventListener;
    }

    public final FloatingButtonEventHandler getEventHandler() {
        FloatingButtonEventHandler floatingButtonEventHandler = this.eventHandler;
        if (floatingButtonEventHandler != null) {
            return floatingButtonEventHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final void setEventHandler$core_phoneRelease(FloatingButtonEventHandler floatingButtonEventHandler) {
        Intrinsics.checkNotNullParameter(floatingButtonEventHandler, "");
        this.eventHandler = floatingButtonEventHandler;
    }

    public final FloatingButtonSettings getSettings() {
        return this.settings;
    }

    public final FloatingButtonEventListener getEventListener() {
        return this.eventListener;
    }
}
