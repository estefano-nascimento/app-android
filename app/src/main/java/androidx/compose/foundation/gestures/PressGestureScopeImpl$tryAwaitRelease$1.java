package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "tryAwaitRelease", ColorUtilsCompanion = "TapGestureDetector.kt", FlutterError = "androidx.compose.foundation.gestures.PressGestureScopeImpl", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {370}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class PressGestureScopeImpl$tryAwaitRelease$1 extends ContinuationImpl {
    /* synthetic */ Object ColorUtils;
    final /* synthetic */ PressGestureScopeImpl ColorUtilsCompanion;
    int FlutterError;
    Object IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtils = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return this.ColorUtilsCompanion.IsEnabledMessage(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PressGestureScopeImpl$tryAwaitRelease$1(PressGestureScopeImpl pressGestureScopeImpl, Continuation<? super PressGestureScopeImpl$tryAwaitRelease$1> continuation) {
        super(continuation);
        this.ColorUtilsCompanion = pressGestureScopeImpl;
    }
}
