package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "restartable", ColorUtilsCompanion = "AnchoredDraggable.kt", FlutterError = "androidx.compose.foundation.gestures.AnchoredDraggableKt", IsEnabledMessage = {}, IsEnabledMessageCompanion = {708}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class AnchoredDraggableKt$restartable$1<I> extends ContinuationImpl {
    int IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return AnchoredDraggableKt.FlutterError(null, null, this);
    }

    AnchoredDraggableKt$restartable$1(Continuation<? super AnchoredDraggableKt$restartable$1> continuation) {
        super(continuation);
    }
}
