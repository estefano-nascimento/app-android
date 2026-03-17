package com.adobe.marketing.mobile.internal.eventhub;

import com.adobe.marketing.mobile.Extension;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/adobe/marketing/mobile/internal/eventhub/EventHubError;", "it", "", "invoke", "(Lcom/adobe/marketing/mobile/internal/eventhub/EventHubError;)V"}, k = 3, mv = {1, 5, 1}, xi = 48)
final class EventHub$registerExtensions$1$1 extends Lambda implements Function1<EventHubError, Unit> {
    final /* synthetic */ Function0<Unit> $completion;
    final /* synthetic */ Set<Class<? extends Extension>> $extensions;
    final /* synthetic */ AtomicInteger $registeredExtensions;
    final /* synthetic */ EventHub this$0;

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Unit invoke(EventHubError eventHubError) {
        invoke2(eventHubError);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(EventHubError eventHubError) {
        Intrinsics.checkNotNullParameter(eventHubError, "");
        if (this.$registeredExtensions.incrementAndGet() == this.$extensions.size()) {
            this.this$0.start();
            final Function0<Unit> function0 = this.$completion;
            if (function0 != null) {
                this.this$0.executeCompletionHandler(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$registerExtensions$1$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        EventHub$registerExtensions$1$1.invoke$lambda$1$lambda$0(function0);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$1$lambda$0(Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    EventHub$registerExtensions$1$1(AtomicInteger atomicInteger, Set<? extends Class<? extends Extension>> set, EventHub eventHub, Function0<Unit> function0) {
        super(1);
        this.$registeredExtensions = atomicInteger;
        this.$extensions = set;
        this.this$0 = eventHub;
        this.$completion = function0;
    }
}
