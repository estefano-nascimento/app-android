package androidx.compose.ui.layout;

import androidx.compose.ui.node.MeasureScopeWithLayoutNodeKt;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "p0", "Landroidx/compose/ui/layout/MeasurePolicy;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/layout/MultiContentMeasurePolicy;)Landroidx/compose/ui/layout/MeasurePolicy;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MultiContentMeasurePolicyKt {
    public static final MeasurePolicy IsEnabledMessageCompanion(final MultiContentMeasurePolicy multiContentMeasurePolicy) {
        return new MeasurePolicy() { // from class: androidx.compose.ui.layout.MultiContentMeasurePolicyKt$createMeasurePolicy$1$1
            @Override // androidx.compose.ui.layout.MeasurePolicy
            public final MeasureResult IsEnabledMessage(MeasureScope measureScope, List<? extends Measurable> list, long j) {
                return multiContentMeasurePolicy.FlutterError(measureScope, MeasureScopeWithLayoutNodeKt.ColorUtilsCompanion(measureScope), j);
            }

            @Override // androidx.compose.ui.layout.MeasurePolicy
            public final int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
                return multiContentMeasurePolicy.ColorUtilsCompanion(intrinsicMeasureScope, MeasureScopeWithLayoutNodeKt.ColorUtilsCompanion(intrinsicMeasureScope), i);
            }

            @Override // androidx.compose.ui.layout.MeasurePolicy
            public final int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
                return multiContentMeasurePolicy.IsEnabledMessageCompanion(intrinsicMeasureScope, MeasureScopeWithLayoutNodeKt.ColorUtilsCompanion(intrinsicMeasureScope), i);
            }

            @Override // androidx.compose.ui.layout.MeasurePolicy
            public final int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
                return multiContentMeasurePolicy.FlutterError(intrinsicMeasureScope, MeasureScopeWithLayoutNodeKt.ColorUtilsCompanion(intrinsicMeasureScope), i);
            }

            @Override // androidx.compose.ui.layout.MeasurePolicy
            public final int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
                return multiContentMeasurePolicy.IsEnabledMessage(intrinsicMeasureScope, MeasureScopeWithLayoutNodeKt.ColorUtilsCompanion(intrinsicMeasureScope), i);
            }
        };
    }
}
