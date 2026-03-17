package androidx.compose.material3;

import android.view.View;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/layout/LayoutCoordinates;", "p0", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$menuAnchor$1 extends Lambda implements Function1<LayoutCoordinates, Unit> {
    final /* synthetic */ View $ColorUtils;
    final /* synthetic */ MutableState<LayoutCoordinates> $ColorUtilsCompanion;
    final /* synthetic */ int $FlutterError;
    final /* synthetic */ MutableIntState $IsEnabledMessage;
    final /* synthetic */ MutableIntState $IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
        ColorUtilsCompanion(layoutCoordinates);
        return Unit.INSTANCE;
    }

    public final void ColorUtilsCompanion(LayoutCoordinates layoutCoordinates) {
        this.$ColorUtilsCompanion.IsEnabledMessage(layoutCoordinates);
        this.$IsEnabledMessage.IsEnabledMessageCompanion(IntSize.ColorUtilsCompanion(layoutCoordinates.ToggleMessageCompanion()));
        this.$IsEnabledMessageCompanion.IsEnabledMessageCompanion(ExposedDropdownMenu_androidKt.ColorUtils(ExposedDropdownMenu_androidKt.IsEnabledMessage(this.$ColorUtils.getRootView()), ExposedDropdownMenu_androidKt.IsEnabledMessage(ExposedDropdownMenu_androidKt.ColorUtils(this.$ColorUtilsCompanion)), this.$FlutterError));
    }
}
