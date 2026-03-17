package kotlinx.coroutines.reactive;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "send", ColorUtilsCompanion = "Publish.kt", FlutterError = "kotlinx.coroutines.reactive.PublisherCoroutine", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {131}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"this", "element"})
final class PublisherCoroutine$send$1 extends ContinuationImpl {
    int ColorUtils;
    Object ColorUtilsCompanion;
    /* synthetic */ Object FlutterError;
    final /* synthetic */ PublisherCoroutine<T> IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return this.IsEnabledMessage.IsEnabledMessage((Object) null, (Continuation<? super Unit>) this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    PublisherCoroutine$send$1(PublisherCoroutine<? super T> publisherCoroutine, Continuation<? super PublisherCoroutine$send$1> continuation) {
        super(continuation);
        this.IsEnabledMessage = publisherCoroutine;
    }
}
