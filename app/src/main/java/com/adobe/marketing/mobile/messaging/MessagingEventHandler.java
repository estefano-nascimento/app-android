package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.MessagingEdgeEventType;
import com.adobe.marketing.mobile.aepcomposeui.AepUI;
import com.adobe.marketing.mobile.aepcomposeui.UIAction;
import com.adobe.marketing.mobile.aepcomposeui.UIEvent;
import com.adobe.marketing.mobile.aepcomposeui.state.AepCardUIState;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplateType;
import com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCoreDataBridge;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b \u0018\u0000 \u001c*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u0005:\u0001\u001cB\u0011\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\f\u001a\u00028\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\nH ¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0014\u001a\u00020\u00102\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0010¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001b"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/MessagingEventHandler;", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;", "T", "Lcom/adobe/marketing/mobile/aepcomposeui/state/AepCardUIState;", "S", "", "Lcom/adobe/marketing/mobile/messaging/ContentCardUIEventListener;", "callback", "<init>", "(Lcom/adobe/marketing/mobile/messaging/ContentCardUIEventListener;)V", "Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent;", "event", "getNewState$messaging_phoneRelease", "(Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent;)Lcom/adobe/marketing/mobile/aepcomposeui/state/AepCardUIState;", "", "propositionId", "", "onEvent$messaging_phoneRelease", "(Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent;Ljava/lang/String;)V", "Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent$Interact;", "onInteractEvent$messaging_phoneRelease", "(Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent$Interact;Ljava/lang/String;)V", "interaction", "Lcom/adobe/marketing/mobile/MessagingEdgeEventType;", FlutterAEPCoreDataBridge.EVENT_TYPE_KEY, "track$messaging_phoneRelease", "(Ljava/lang/String;Ljava/lang/String;Lcom/adobe/marketing/mobile/MessagingEdgeEventType;)V", "Lcom/adobe/marketing/mobile/messaging/ContentCardUIEventListener;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class MessagingEventHandler<T extends AepUITemplate, S extends AepCardUIState> {
    private static final String SELF_TAG = "MessagingEventHandler";
    private final ContentCardUIEventListener callback;

    public abstract S getNewState$messaging_phoneRelease(UIEvent<T, S> event);

    public MessagingEventHandler(ContentCardUIEventListener contentCardUIEventListener) {
        this.callback = contentCardUIEventListener;
    }

    public final void onEvent$messaging_phoneRelease(UIEvent<T, S> event, String propositionId) {
        Intrinsics.checkNotNullParameter(event, "");
        Intrinsics.checkNotNullParameter(propositionId, "");
        AepUI<T, S> aepUi = event.getAepUi();
        if (event instanceof UIEvent.Display) {
            StringBuilder sb = new StringBuilder();
            sb.append(event.getAepUi().getTemplate().getType());
            sb.append(" with id ");
            sb.append(propositionId);
            sb.append(" is displayed");
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, sb.toString(), new Object[0]);
            if (event.getAepUi().getState().getDisplayed()) {
                Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "UI already displayed, skipping handling display event", new Object[0]);
                return;
            }
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "UI displayed for the first time, sending display tracking event", new Object[0]);
            aepUi.updateState(getNewState$messaging_phoneRelease(event));
            track$messaging_phoneRelease(propositionId, null, MessagingEdgeEventType.DISPLAY);
            ContentCardUIEventListener contentCardUIEventListener = this.callback;
            if (contentCardUIEventListener != null) {
                contentCardUIEventListener.onDisplay(event.getAepUi());
                return;
            }
            return;
        }
        if (event instanceof UIEvent.Dismiss) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(event.getAepUi().getTemplate().getType());
            sb2.append(" with id ");
            sb2.append(propositionId);
            sb2.append(" is dismissed");
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, sb2.toString(), new Object[0]);
            if (event.getAepUi().getState().getDismissed()) {
                Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "UI already dismissed, skipping handling dismiss tracking event", new Object[0]);
                return;
            }
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "UI dismissed for the first time, sending dismiss tracking event", new Object[0]);
            aepUi.updateState(getNewState$messaging_phoneRelease(event));
            track$messaging_phoneRelease(propositionId, null, MessagingEdgeEventType.DISMISS);
            ContentCardUIEventListener contentCardUIEventListener2 = this.callback;
            if (contentCardUIEventListener2 != null) {
                contentCardUIEventListener2.onDismiss(event.getAepUi());
                return;
            }
            return;
        }
        if (event instanceof UIEvent.Interact) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(event.getAepUi().getTemplate().getType());
            sb3.append(" with id ");
            sb3.append(propositionId);
            sb3.append(" is interacted");
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, sb3.toString(), new Object[0]);
            onInteractEvent$messaging_phoneRelease((UIEvent.Interact) event, propositionId);
        }
    }

    public void onInteractEvent$messaging_phoneRelease(UIEvent.Interact<T, S> event, String propositionId) {
        String actionUrl;
        Intrinsics.checkNotNullParameter(event, "");
        Intrinsics.checkNotNullParameter(propositionId, "");
        AepUITemplateType type = event.getAepUi().getTemplate().getType();
        if (event.getAction() instanceof UIAction.Click) {
            ContentCardUIEventListener contentCardUIEventListener = this.callback;
            if (!Intrinsics.areEqual(contentCardUIEventListener != null ? Boolean.valueOf(contentCardUIEventListener.onInteract(event.getAepUi(), ((UIAction.Click) event.getAction()).getId(), ((UIAction.Click) event.getAction()).getActionUrl())) : null, Boolean.TRUE) && (actionUrl = ((UIAction.Click) event.getAction()).getActionUrl()) != null && actionUrl.length() != 0) {
                StringBuilder sb = new StringBuilder();
                sb.append(type);
                sb.append(" opening URL: ");
                sb.append(((UIAction.Click) event.getAction()).getActionUrl());
                Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, sb.toString(), new Object[0]);
                ServiceProvider.getInstance().getUriService().openUri(((UIAction.Click) event.getAction()).getActionUrl());
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(type);
            sb2.append(' ');
            sb2.append(((UIAction.Click) event.getAction()).getId());
            sb2.append(" clicked");
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, sb2.toString(), new Object[0]);
            track$messaging_phoneRelease(propositionId, ((UIAction.Click) event.getAction()).getId(), MessagingEdgeEventType.INTERACT);
        }
    }

    public final void track$messaging_phoneRelease(String propositionId, String interaction, MessagingEdgeEventType eventType) {
        Intrinsics.checkNotNullParameter(propositionId, "");
        ContentCardSchemaData contentCardSchemaData = ContentCardMapper.INSTANCE.getInstance().getContentCardSchemaData(propositionId);
        if (contentCardSchemaData != null) {
            contentCardSchemaData.track(interaction, eventType);
        }
    }
}
