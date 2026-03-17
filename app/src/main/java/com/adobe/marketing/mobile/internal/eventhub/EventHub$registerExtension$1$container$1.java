package com.adobe.marketing.mobile.internal.eventhub;

import com.adobe.marketing.mobile.Extension;
import com.google.firebase.messaging.Constants;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/adobe/marketing/mobile/internal/eventhub/EventHubError;", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "invoke", "(Lcom/adobe/marketing/mobile/internal/eventhub/EventHubError;)V"}, k = 3, mv = {1, 5, 1}, xi = 48)
final class EventHub$registerExtension$1$container$1 extends Lambda implements Function1<EventHubError, Unit> {
    final /* synthetic */ Function1<EventHubError, Unit> $completion;
    final /* synthetic */ Class<? extends Extension> $extensionClass;
    final /* synthetic */ EventHub this$0;

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Unit invoke(EventHubError eventHubError) {
        invoke2(eventHubError);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final EventHubError eventHubError) {
        Intrinsics.checkNotNullParameter(eventHubError, "");
        ExecutorService eventHubExecutor = this.this$0.getEventHubExecutor();
        final Function1<EventHubError, Unit> function1 = this.$completion;
        final EventHub eventHub = this.this$0;
        final Class<? extends Extension> cls = this.$extensionClass;
        eventHubExecutor.submit(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$registerExtension$1$container$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                EventHub$registerExtension$1$container$1.invoke$lambda$2(function1, eventHub, cls, eventHubError);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$2(final Function1 function1, EventHub eventHub, Class cls, final EventHubError eventHubError) {
        Intrinsics.checkNotNullParameter(eventHub, "");
        Intrinsics.checkNotNullParameter(cls, "");
        Intrinsics.checkNotNullParameter(eventHubError, "");
        if (function1 != null) {
            eventHub.executeCompletionHandler(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$registerExtension$1$container$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    EventHub$registerExtension$1$container$1.invoke$lambda$2$lambda$1$lambda$0(function1, eventHubError);
                }
            });
        }
        eventHub.extensionPostRegistration(cls, eventHubError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$2$lambda$1$lambda$0(Function1 function1, EventHubError eventHubError) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(eventHubError, "");
        function1.invoke(eventHubError);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    EventHub$registerExtension$1$container$1(EventHub eventHub, Function1<? super EventHubError, Unit> function1, Class<? extends Extension> cls) {
        super(1);
        this.this$0 = eventHub;
        this.$completion = function1;
        this.$extensionClass = cls;
    }
}
