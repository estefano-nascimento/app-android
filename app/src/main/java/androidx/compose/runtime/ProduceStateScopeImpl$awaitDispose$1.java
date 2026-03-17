package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "awaitDispose", ColorUtilsCompanion = "ProduceState.kt", FlutterError = "androidx.compose.runtime.ProduceStateScopeImpl", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {224}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"onDispose"})
final class ProduceStateScopeImpl$awaitDispose$1 extends ContinuationImpl {
    int ColorUtils;
    Object ColorUtilsCompanion;
    final /* synthetic */ ProduceStateScopeImpl<T> FlutterError;
    /* synthetic */ Object IsEnabledMessageCompanion;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return this.FlutterError.FlutterError(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProduceStateScopeImpl$awaitDispose$1(ProduceStateScopeImpl<T> produceStateScopeImpl, Continuation<? super ProduceStateScopeImpl$awaitDispose$1> continuation) {
        super(continuation);
        this.FlutterError = produceStateScopeImpl;
    }
}
