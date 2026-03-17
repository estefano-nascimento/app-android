package androidx.compose.material;

import androidx.compose.foundation.MutatePriority;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function4;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "anchoredDrag", ColorUtilsCompanion = "AnchoredDraggable.kt", FlutterError = "androidx.compose.material.AnchoredDraggableState", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {575}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class AnchoredDraggableState$anchoredDrag$3 extends ContinuationImpl {
    /* synthetic */ Object ColorUtilsCompanion;
    Object FlutterError;
    int IsEnabledMessage;
    final /* synthetic */ AnchoredDraggableState<T> IsEnabledMessageCompanion;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.IsEnabledMessageCompanion.ColorUtilsCompanion((Object) null, (MutatePriority) null, (Function4<? super AnchoredDragScope, ? super DraggableAnchors<Object>, ? super Object, ? super Continuation<? super Unit>, ? extends Object>) null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnchoredDraggableState$anchoredDrag$3(AnchoredDraggableState<T> anchoredDraggableState, Continuation<? super AnchoredDraggableState$anchoredDrag$3> continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = anchoredDraggableState;
    }
}
