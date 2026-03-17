package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "", "IsEnabledMessage", "()V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class AnchoredDraggableState$trySnapTo$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ T $IsEnabledMessage;
    final /* synthetic */ AnchoredDraggableState<T> IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        IsEnabledMessage();
        return Unit.INSTANCE;
    }

    public final void IsEnabledMessage() {
        AnchoredDragScope anchoredDragScope = ((AnchoredDraggableState) this.IsEnabledMessageCompanion).FlutterError;
        AnchoredDraggableState<T> anchoredDraggableState = this.IsEnabledMessageCompanion;
        T t = this.$IsEnabledMessage;
        float fColorUtilsCompanion = anchoredDraggableState.ColorUtilsCompanion().ColorUtilsCompanion(t);
        if (!Float.isNaN(fColorUtilsCompanion)) {
            anchoredDragScope.IsEnabledMessage(fColorUtilsCompanion, 0.0f);
            anchoredDraggableState.IsEnabledMessageCompanion((Object) null);
        }
        anchoredDraggableState.ColorUtils(t);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnchoredDraggableState$trySnapTo$1(AnchoredDraggableState<T> anchoredDraggableState, T t) {
        super(0);
        this.IsEnabledMessageCompanion = anchoredDraggableState;
        this.$IsEnabledMessage = t;
    }
}
