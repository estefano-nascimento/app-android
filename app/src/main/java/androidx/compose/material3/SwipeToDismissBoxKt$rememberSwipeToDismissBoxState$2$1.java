package androidx.compose.material3;

import androidx.compose.ui.unit.Density;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/material3/SwipeToDismissBoxState;", "ColorUtils", "()Landroidx/compose/material3/SwipeToDismissBoxState;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class SwipeToDismissBoxKt$rememberSwipeToDismissBoxState$2$1 extends Lambda implements Function0<SwipeToDismissBoxState> {
    final /* synthetic */ SwipeToDismissBoxValue $ColorUtils;
    final /* synthetic */ Density $ColorUtilsCompanion;
    final /* synthetic */ Function1<Float, Float> $FlutterError;
    final /* synthetic */ Function1<SwipeToDismissBoxValue, Boolean> $IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
    public final SwipeToDismissBoxState invoke() {
        return new SwipeToDismissBoxState(this.$ColorUtils, this.$ColorUtilsCompanion, this.$IsEnabledMessage, this.$FlutterError);
    }
}
