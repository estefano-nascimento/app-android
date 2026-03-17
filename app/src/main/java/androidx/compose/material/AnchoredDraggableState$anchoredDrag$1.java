package androidx.compose.material;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "anchoredDrag", ColorUtilsCompanion = "AnchoredDraggable.kt", FlutterError = "androidx.compose.material.AnchoredDraggableState", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {529}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class AnchoredDraggableState$anchoredDrag$1 extends ContinuationImpl {
    final /* synthetic */ AnchoredDraggableState<T> ColorUtils;
    Object ColorUtilsCompanion;
    int IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.ColorUtils.IsEnabledMessage(null, null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnchoredDraggableState$anchoredDrag$1(AnchoredDraggableState<T> anchoredDraggableState, Continuation<? super AnchoredDraggableState$anchoredDrag$1> continuation) {
        super(continuation);
        this.ColorUtils = anchoredDraggableState;
    }
}
