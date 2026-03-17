package androidx.compose.foundation;

import android.view.View;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "ColorUtils", "()V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class MagnifierNode$onObservedReadsChanged$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ MagnifierNode ColorUtils;

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        ColorUtils();
        return Unit.INSTANCE;
    }

    public final void ColorUtils() {
        View view = this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1;
        View view2 = (View) CompositionLocalConsumerModifierNodeKt.ColorUtils(this.ColorUtils, AndroidCompositionLocals_androidKt.ToggleMessage());
        this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1 = view2;
        Density density = this.ColorUtils.ColorUtils;
        Density density2 = (Density) CompositionLocalConsumerModifierNodeKt.ColorUtils(this.ColorUtils, CompositionLocalsKt.IsEnabledMessage());
        this.ColorUtils.ColorUtils = density2;
        if (this.ColorUtils.Messages_gKt == null || !Intrinsics.areEqual(view2, view) || !Intrinsics.areEqual(density2, density)) {
            this.ColorUtils.ColorUtils();
        }
        this.ColorUtils.WakelockPlusApiCompanion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MagnifierNode$onObservedReadsChanged$1(MagnifierNode magnifierNode) {
        super(0);
        this.ColorUtils = magnifierNode;
    }
}
