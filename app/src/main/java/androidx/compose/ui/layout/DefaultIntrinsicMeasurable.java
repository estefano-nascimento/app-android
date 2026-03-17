package androidx.compose.ui.layout;

import androidx.compose.ui.unit.Constraints;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u001a\u0010\u000b\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000eH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\fR\u0011\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00158WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/layout/DefaultIntrinsicMeasurable;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "p0", "Landroidx/compose/ui/layout/IntrinsicMinMax;", "p1", "Landroidx/compose/ui/layout/IntrinsicWidthHeight;", "p2", "<init>", "(Landroidx/compose/ui/layout/IntrinsicMeasurable;Landroidx/compose/ui/layout/IntrinsicMinMax;Landroidx/compose/ui/layout/IntrinsicWidthHeight;)V", "", "ColorUtilsCompanion", "(I)I", "ColorUtils", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/Placeable;", "(J)Landroidx/compose/ui/layout/Placeable;", "IsEnabledMessage", "IsEnabledMessageCompanion", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "Landroidx/compose/ui/layout/IntrinsicMinMax;", "", "FlutterError", "()Ljava/lang/Object;", "Landroidx/compose/ui/layout/IntrinsicWidthHeight;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DefaultIntrinsicMeasurable implements Measurable {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IntrinsicWidthHeight FlutterError;
    private final IntrinsicMeasurable ColorUtilsCompanion;
    private final IntrinsicMinMax IsEnabledMessage;

    public DefaultIntrinsicMeasurable(IntrinsicMeasurable intrinsicMeasurable, IntrinsicMinMax intrinsicMinMax, IntrinsicWidthHeight intrinsicWidthHeight) {
        this.ColorUtilsCompanion = intrinsicMeasurable;
        this.IsEnabledMessage = intrinsicMinMax;
        this.FlutterError = intrinsicWidthHeight;
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    /* JADX INFO: renamed from: FlutterError */
    public final Object getICustomTabsServiceDefault() {
        return this.ColorUtilsCompanion.getICustomTabsServiceDefault();
    }

    @Override // androidx.compose.ui.layout.Measurable
    public final Placeable ColorUtilsCompanion(long p0) {
        int iIsEnabledMessage;
        int iIsEnabledMessageCompanion;
        if (this.FlutterError == IntrinsicWidthHeight.Width) {
            if (this.IsEnabledMessage == IntrinsicMinMax.Max) {
                iIsEnabledMessageCompanion = this.ColorUtilsCompanion.ColorUtils(Constraints.Messages_gKt(p0));
            } else {
                iIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(Constraints.Messages_gKt(p0));
            }
            return new FixedSizeIntrinsicsPlaceable(iIsEnabledMessageCompanion, Constraints.Messages_gKt(p0));
        }
        if (this.IsEnabledMessage == IntrinsicMinMax.Max) {
            iIsEnabledMessage = this.ColorUtilsCompanion.ColorUtilsCompanion(Constraints.WakelockPlusApiCompanion(p0));
        } else {
            iIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage(Constraints.WakelockPlusApiCompanion(p0));
        }
        return new FixedSizeIntrinsicsPlaceable(Constraints.WakelockPlusApiCompanion(p0), iIsEnabledMessage);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int IsEnabledMessageCompanion(int p0) {
        return this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int ColorUtils(int p0) {
        return this.ColorUtilsCompanion.ColorUtils(p0);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int IsEnabledMessage(int p0) {
        return this.ColorUtilsCompanion.IsEnabledMessage(p0);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int ColorUtilsCompanion(int p0) {
        return this.ColorUtilsCompanion.ColorUtilsCompanion(p0);
    }
}
