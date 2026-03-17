package androidx.compose.material;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "restartable", ColorUtilsCompanion = "AnchoredDraggable.kt", FlutterError = "androidx.compose.material.AnchoredDraggableKt", IsEnabledMessage = {}, IsEnabledMessageCompanion = {732}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class AnchoredDraggableKt$restartable$1<I> extends ContinuationImpl {
    /* synthetic */ Object ColorUtilsCompanion;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return AnchoredDraggableKt.IsEnabledMessage(null, null, this);
    }

    AnchoredDraggableKt$restartable$1(Continuation<? super AnchoredDraggableKt$restartable$1> continuation) {
        super(continuation);
    }
}
