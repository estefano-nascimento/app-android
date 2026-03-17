package androidx.compose.material;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "", "IsEnabledMessageCompanion", "()V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class AnchoredDraggableState$trySnapTo$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ T $ColorUtilsCompanion;
    final /* synthetic */ AnchoredDraggableState<T> ColorUtils;

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        IsEnabledMessageCompanion();
        return Unit.INSTANCE;
    }

    public final void IsEnabledMessageCompanion() {
        AnchoredDragScope anchoredDragScope = ((AnchoredDraggableState) this.ColorUtils).IsEnabledMessageCompanion;
        AnchoredDraggableState<T> anchoredDraggableState = this.ColorUtils;
        T t = this.$ColorUtilsCompanion;
        float fIsEnabledMessage = anchoredDraggableState.FlutterError().IsEnabledMessage(t);
        if (!Float.isNaN(fIsEnabledMessage)) {
            anchoredDragScope.FlutterError(fIsEnabledMessage, 0.0f);
            anchoredDraggableState.FlutterError(null);
        }
        anchoredDraggableState.IsEnabledMessage(t);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnchoredDraggableState$trySnapTo$1(AnchoredDraggableState<T> anchoredDraggableState, T t) {
        super(0);
        this.ColorUtils = anchoredDraggableState;
        this.$ColorUtilsCompanion = t;
    }
}
