package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "anchoredDrag", ColorUtilsCompanion = "AnchoredDraggable.kt", FlutterError = "androidx.compose.foundation.gestures.AnchoredDraggableState", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {520}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class AnchoredDraggableState$anchoredDrag$1 extends ContinuationImpl {
    /* synthetic */ Object ColorUtils;
    Object ColorUtilsCompanion;
    int FlutterError;
    final /* synthetic */ AnchoredDraggableState<T> IsEnabledMessageCompanion;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtils = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return this.IsEnabledMessageCompanion.FlutterError((MutatePriority) null, (Function3) null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnchoredDraggableState$anchoredDrag$1(AnchoredDraggableState<T> anchoredDraggableState, Continuation<? super AnchoredDraggableState$anchoredDrag$1> continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = anchoredDraggableState;
    }
}
