package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "p0", "Landroidx/compose/ui/unit/LayoutDirection;", "p1", "IsEnabledMessageCompanion", "(ILandroidx/compose/ui/unit/LayoutDirection;)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class Arrangement$aligned$1 extends Lambda implements Function2<Integer, LayoutDirection, Integer> {
    final /* synthetic */ Alignment.Horizontal $FlutterError;

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Integer invoke(Integer num, LayoutDirection layoutDirection) {
        return IsEnabledMessageCompanion(num.intValue(), layoutDirection);
    }

    public final Integer IsEnabledMessageCompanion(int i, LayoutDirection layoutDirection) {
        return Integer.valueOf(this.$FlutterError.IsEnabledMessage(0, i, layoutDirection));
    }
}
