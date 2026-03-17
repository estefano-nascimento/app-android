package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.IntrinsicMeasurable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/layout/IntrinsicMeasurable;", "", "p0", "p1", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/layout/IntrinsicMeasurable;II)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class FlowMeasurePolicy$minMainAxisIntrinsicItemSize$1 extends Lambda implements Function3<IntrinsicMeasurable, Integer, Integer, Integer> {
    public static final FlowMeasurePolicy$minMainAxisIntrinsicItemSize$1 IsEnabledMessage = new FlowMeasurePolicy$minMainAxisIntrinsicItemSize$1();

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num, Integer num2) {
        return IsEnabledMessageCompanion(intrinsicMeasurable, num.intValue(), num2.intValue());
    }

    public final Integer IsEnabledMessageCompanion(IntrinsicMeasurable intrinsicMeasurable, int i, int i2) {
        return Integer.valueOf(intrinsicMeasurable.IsEnabledMessageCompanion(i2));
    }

    FlowMeasurePolicy$minMainAxisIntrinsicItemSize$1() {
        super(3);
    }
}
