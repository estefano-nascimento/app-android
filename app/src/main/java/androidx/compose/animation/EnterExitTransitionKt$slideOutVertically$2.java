package androidx.compose.animation;

import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/unit/IntSize;", "p0", "Landroidx/compose/ui/unit/IntOffset;", "IsEnabledMessageCompanion", "(J)J"}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class EnterExitTransitionKt$slideOutVertically$2 extends Lambda implements Function1<IntSize, IntOffset> {
    final /* synthetic */ Function1<Integer, Integer> $ColorUtilsCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ IntOffset invoke(IntSize intSize) {
        return IntOffset.IsEnabledMessage(IsEnabledMessageCompanion(intSize.ColorUtils));
    }

    public final long IsEnabledMessageCompanion(long j) {
        return IntOffsetKt.ColorUtilsCompanion(0, this.$ColorUtilsCompanion.invoke(Integer.valueOf(IntSize.IsEnabledMessageCompanion(j))).intValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    EnterExitTransitionKt$slideOutVertically$2(Function1<? super Integer, Integer> function1) {
        super(1);
        this.$ColorUtilsCompanion = function1;
    }
}
