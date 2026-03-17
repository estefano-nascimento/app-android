package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.aepcomposeui.UIEvent;
import com.adobe.marketing.mobile.aepcomposeui.observers.AepUIEventObserver;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.ImageOnlyTemplate;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.LargeImageTemplate;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.SmallImageTemplate;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\f8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00128CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00178CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0019\u0010\u001a"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/ContentCardEventObserver;", "Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepUIEventObserver;", "Lcom/adobe/marketing/mobile/messaging/ContentCardUIEventListener;", "callback", "<init>", "(Lcom/adobe/marketing/mobile/messaging/ContentCardUIEventListener;)V", "Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent;", "event", "", "onEvent", "(Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent;)V", "Lcom/adobe/marketing/mobile/messaging/ContentCardUIEventListener;", "Lcom/adobe/marketing/mobile/messaging/ImageOnlyTemplateEventHandler;", "imageOnlyEventHandler$delegate", "Lkotlin/Lazy;", "getImageOnlyEventHandler", "()Lcom/adobe/marketing/mobile/messaging/ImageOnlyTemplateEventHandler;", "imageOnlyEventHandler", "Lcom/adobe/marketing/mobile/messaging/LargeImageTemplateEventHandler;", "largeImageEventHandler$delegate", "getLargeImageEventHandler", "()Lcom/adobe/marketing/mobile/messaging/LargeImageTemplateEventHandler;", "largeImageEventHandler", "Lcom/adobe/marketing/mobile/messaging/SmallImageTemplateEventHandler;", "smallImageEventHandler$delegate", "getSmallImageEventHandler", "()Lcom/adobe/marketing/mobile/messaging/SmallImageTemplateEventHandler;", "smallImageEventHandler"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ContentCardEventObserver implements AepUIEventObserver {
    public static final int $stable = 8;
    private final ContentCardUIEventListener callback;

    /* JADX INFO: renamed from: smallImageEventHandler$delegate, reason: from kotlin metadata */
    private final Lazy smallImageEventHandler = LazyKt.lazy(new Function0<SmallImageTemplateEventHandler>() { // from class: com.adobe.marketing.mobile.messaging.ContentCardEventObserver$smallImageEventHandler$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final SmallImageTemplateEventHandler invoke() {
            return new SmallImageTemplateEventHandler(this.this$0.callback);
        }

        {
            super(0);
        }
    });

    /* JADX INFO: renamed from: largeImageEventHandler$delegate, reason: from kotlin metadata */
    private final Lazy largeImageEventHandler = LazyKt.lazy(new Function0<LargeImageTemplateEventHandler>() { // from class: com.adobe.marketing.mobile.messaging.ContentCardEventObserver$largeImageEventHandler$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final LargeImageTemplateEventHandler invoke() {
            return new LargeImageTemplateEventHandler(this.this$0.callback);
        }

        {
            super(0);
        }
    });

    /* JADX INFO: renamed from: imageOnlyEventHandler$delegate, reason: from kotlin metadata */
    private final Lazy imageOnlyEventHandler = LazyKt.lazy(new Function0<ImageOnlyTemplateEventHandler>() { // from class: com.adobe.marketing.mobile.messaging.ContentCardEventObserver$imageOnlyEventHandler$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ImageOnlyTemplateEventHandler invoke() {
            return new ImageOnlyTemplateEventHandler(this.this$0.callback);
        }

        {
            super(0);
        }
    });

    public ContentCardEventObserver(ContentCardUIEventListener contentCardUIEventListener) {
        this.callback = contentCardUIEventListener;
    }

    private final SmallImageTemplateEventHandler getSmallImageEventHandler() {
        return (SmallImageTemplateEventHandler) this.smallImageEventHandler.getValue();
    }

    private final LargeImageTemplateEventHandler getLargeImageEventHandler() {
        return (LargeImageTemplateEventHandler) this.largeImageEventHandler.getValue();
    }

    private final ImageOnlyTemplateEventHandler getImageOnlyEventHandler() {
        return (ImageOnlyTemplateEventHandler) this.imageOnlyEventHandler.getValue();
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.observers.AepUIEventObserver
    public final void onEvent(UIEvent<?, ?> event) {
        Intrinsics.checkNotNullParameter(event, "");
        AepUITemplate template = event.getAepUi().getTemplate();
        if (template instanceof SmallImageTemplate) {
            getSmallImageEventHandler().onEvent$messaging_phoneRelease(event, ((SmallImageTemplate) template).getId());
        } else if (template instanceof LargeImageTemplate) {
            getLargeImageEventHandler().onEvent$messaging_phoneRelease(event, ((LargeImageTemplate) template).getId());
        } else if (template instanceof ImageOnlyTemplate) {
            getImageOnlyEventHandler().onEvent$messaging_phoneRelease(event, ((ImageOnlyTemplate) template).getId());
        }
    }
}
