package androidx.compose.animation;

import androidx.compose.runtime.State;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"S", "", "p0", "IsEnabledMessageCompanion", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class AnimatedContentTransitionScopeImpl$slideOutOfContainer$3 extends Lambda implements Function1<Integer, Integer> {
    final /* synthetic */ Function1<Integer, Integer> $IsEnabledMessage;
    final /* synthetic */ AnimatedContentTransitionScopeImpl<S> ColorUtils;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Integer invoke(Integer num) {
        return IsEnabledMessageCompanion(num.intValue());
    }

    public final Integer IsEnabledMessageCompanion(int i) {
        long jIsEnabledMessage;
        State<IntSize> state = this.ColorUtils.IsEnabledMessageCompanion.get(this.ColorUtils.WakelockPlusApi.IsEnabledMessageCompanion());
        if (state == null) {
            IntSize.Companion companion = IntSize.INSTANCE;
            jIsEnabledMessage = IntSize.Companion.IsEnabledMessage();
        } else {
            jIsEnabledMessage = state.getIsEnabledMessage().ColorUtils;
        }
        return this.$IsEnabledMessage.invoke(Integer.valueOf((-IntOffset.ToggleMessageCompanion(this.ColorUtils.FlutterError.FlutterError(IntSizeKt.FlutterError(i, i), jIsEnabledMessage, LayoutDirection.Ltr))) - i));
    }
}
