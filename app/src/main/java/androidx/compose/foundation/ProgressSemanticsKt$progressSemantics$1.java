package androidx.compose.foundation;

import androidx.compose.ui.semantics.ProgressBarRangeInfo;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "", "FlutterError", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class ProgressSemanticsKt$progressSemantics$1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
    final /* synthetic */ float $ColorUtilsCompanion;
    final /* synthetic */ int $FlutterError;
    final /* synthetic */ ClosedFloatingPointRange<Float> $IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        FlutterError(semanticsPropertyReceiver);
        return Unit.INSTANCE;
    }

    public final void FlutterError(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        SemanticsPropertiesKt.ColorUtilsCompanion(semanticsPropertyReceiver, new ProgressBarRangeInfo(((Number) RangesKt.coerceIn(Float.valueOf(this.$ColorUtilsCompanion), this.$IsEnabledMessage)).floatValue(), this.$IsEnabledMessage, this.$FlutterError));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProgressSemanticsKt$progressSemantics$1(float f, ClosedFloatingPointRange<Float> closedFloatingPointRange, int i) {
        super(1);
        this.$ColorUtilsCompanion = f;
        this.$IsEnabledMessage = closedFloatingPointRange;
        this.$FlutterError = i;
    }
}
