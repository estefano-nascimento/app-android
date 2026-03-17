package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "awaitRelease", ColorUtilsCompanion = "TapGestureDetector.kt", FlutterError = "androidx.compose.foundation.gestures.PressGestureScopeImpl", IsEnabledMessage = {}, IsEnabledMessageCompanion = {363}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class PressGestureScopeImpl$awaitRelease$1 extends ContinuationImpl {
    int ColorUtils;
    /* synthetic */ Object FlutterError;
    final /* synthetic */ PressGestureScopeImpl IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PressGestureScopeImpl$awaitRelease$1(PressGestureScopeImpl pressGestureScopeImpl, Continuation<? super PressGestureScopeImpl$awaitRelease$1> continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = pressGestureScopeImpl;
    }
}
