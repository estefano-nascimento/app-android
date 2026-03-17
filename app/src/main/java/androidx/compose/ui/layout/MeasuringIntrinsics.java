package androidx.compose.ui.layout;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\bÂ\u0002\u0018\u00002\u00020\u0001:\u0004\u0011\u0012\u0013\u0014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ-\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\rJ-\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\rJ-\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\r"}, d2 = {"Landroidx/compose/ui/layout/MeasuringIntrinsics;", "", "<init>", "()V", "Landroidx/compose/ui/layout/LayoutModifier;", "p0", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "p1", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "p2", "", "p3", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/layout/LayoutModifier;Landroidx/compose/ui/layout/IntrinsicMeasureScope;Landroidx/compose/ui/layout/IntrinsicMeasurable;I)I", "ColorUtilsCompanion", "IsEnabledMessage", "ColorUtils", "DefaultIntrinsicMeasurable", "EmptyPlaceable", "IntrinsicMinMax", "IntrinsicWidthHeight"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class MeasuringIntrinsics {
    public static final MeasuringIntrinsics INSTANCE = new MeasuringIntrinsics();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Landroidx/compose/ui/layout/MeasuringIntrinsics$IntrinsicMinMax;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessage", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    enum IntrinsicMinMax {
        Min,
        Max
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Landroidx/compose/ui/layout/MeasuringIntrinsics$IntrinsicWidthHeight;", "", "<init>", "(Ljava/lang/String;I)V", "FlutterError", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    enum IntrinsicWidthHeight {
        Width,
        Height
    }

    private MeasuringIntrinsics() {
    }

    public static int ColorUtils(LayoutModifier p0, IntrinsicMeasureScope p1, IntrinsicMeasurable p2, int p3) {
        return p0.ColorUtilsCompanion(new IntrinsicsMeasureScope(p1, p1.getColorUtilsCompanion()), new DefaultIntrinsicMeasurable(p2, IntrinsicMinMax.Min, IntrinsicWidthHeight.Width), ConstraintsKt.IsEnabledMessage(0, p3, 7)).getColorUtilsCompanion();
    }

    public static int IsEnabledMessage(LayoutModifier p0, IntrinsicMeasureScope p1, IntrinsicMeasurable p2, int p3) {
        return p0.ColorUtilsCompanion(new IntrinsicsMeasureScope(p1, p1.getColorUtilsCompanion()), new DefaultIntrinsicMeasurable(p2, IntrinsicMinMax.Min, IntrinsicWidthHeight.Height), ConstraintsKt.IsEnabledMessage(p3, 0, 13)).getIsEnabledMessage();
    }

    public static int ColorUtilsCompanion(LayoutModifier p0, IntrinsicMeasureScope p1, IntrinsicMeasurable p2, int p3) {
        return p0.ColorUtilsCompanion(new IntrinsicsMeasureScope(p1, p1.getColorUtilsCompanion()), new DefaultIntrinsicMeasurable(p2, IntrinsicMinMax.Max, IntrinsicWidthHeight.Width), ConstraintsKt.IsEnabledMessage(0, p3, 7)).getColorUtilsCompanion();
    }

    public static int IsEnabledMessageCompanion(LayoutModifier p0, IntrinsicMeasureScope p1, IntrinsicMeasurable p2, int p3) {
        return p0.ColorUtilsCompanion(new IntrinsicsMeasureScope(p1, p1.getColorUtilsCompanion()), new DefaultIntrinsicMeasurable(p2, IntrinsicMinMax.Max, IntrinsicWidthHeight.Height), ConstraintsKt.IsEnabledMessage(p3, 0, 13)).getIsEnabledMessage();
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u001a\u0010\u000b\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000eH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\fR\u0011\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00168WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0017R\u0014\u0010\r\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/layout/MeasuringIntrinsics$DefaultIntrinsicMeasurable;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "p0", "Landroidx/compose/ui/layout/MeasuringIntrinsics$IntrinsicMinMax;", "p1", "Landroidx/compose/ui/layout/MeasuringIntrinsics$IntrinsicWidthHeight;", "p2", "<init>", "(Landroidx/compose/ui/layout/IntrinsicMeasurable;Landroidx/compose/ui/layout/MeasuringIntrinsics$IntrinsicMinMax;Landroidx/compose/ui/layout/MeasuringIntrinsics$IntrinsicWidthHeight;)V", "", "ColorUtilsCompanion", "(I)I", "ColorUtils", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/Placeable;", "(J)Landroidx/compose/ui/layout/Placeable;", "IsEnabledMessage", "IsEnabledMessageCompanion", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "FlutterError", "Landroidx/compose/ui/layout/MeasuringIntrinsics$IntrinsicMinMax;", "", "()Ljava/lang/Object;", "Landroidx/compose/ui/layout/MeasuringIntrinsics$IntrinsicWidthHeight;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class DefaultIntrinsicMeasurable implements Measurable {
        private final IntrinsicWidthHeight ColorUtils;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final IntrinsicMeasurable FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final IntrinsicMinMax ColorUtilsCompanion;

        public DefaultIntrinsicMeasurable(IntrinsicMeasurable intrinsicMeasurable, IntrinsicMinMax intrinsicMinMax, IntrinsicWidthHeight intrinsicWidthHeight) {
            this.FlutterError = intrinsicMeasurable;
            this.ColorUtilsCompanion = intrinsicMinMax;
            this.ColorUtils = intrinsicWidthHeight;
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        /* JADX INFO: renamed from: FlutterError */
        public final Object getICustomTabsServiceDefault() {
            return this.FlutterError.getICustomTabsServiceDefault();
        }

        @Override // androidx.compose.ui.layout.Measurable
        public final Placeable ColorUtilsCompanion(long p0) {
            int iIsEnabledMessage;
            int iIsEnabledMessageCompanion;
            if (this.ColorUtils == IntrinsicWidthHeight.Width) {
                if (this.ColorUtilsCompanion == IntrinsicMinMax.Max) {
                    iIsEnabledMessageCompanion = this.FlutterError.ColorUtils(Constraints.Messages_gKt(p0));
                } else {
                    iIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion(Constraints.Messages_gKt(p0));
                }
                return new EmptyPlaceable(iIsEnabledMessageCompanion, Constraints.Messages_gKt(p0));
            }
            if (this.ColorUtilsCompanion == IntrinsicMinMax.Max) {
                iIsEnabledMessage = this.FlutterError.ColorUtilsCompanion(Constraints.WakelockPlusApiCompanion(p0));
            } else {
                iIsEnabledMessage = this.FlutterError.IsEnabledMessage(Constraints.WakelockPlusApiCompanion(p0));
            }
            return new EmptyPlaceable(Constraints.WakelockPlusApiCompanion(p0), iIsEnabledMessage);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int IsEnabledMessageCompanion(int p0) {
            return this.FlutterError.IsEnabledMessageCompanion(p0);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int ColorUtils(int p0) {
            return this.FlutterError.ColorUtils(p0);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int IsEnabledMessage(int p0) {
            return this.FlutterError.IsEnabledMessage(p0);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int ColorUtilsCompanion(int p0) {
            return this.FlutterError.ColorUtilsCompanion(p0);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ=\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000b2\u0019\u0010\u0010\u001a\u0015\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f¢\u0006\u0002\b\u000fH\u0014ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/layout/MeasuringIntrinsics$EmptyPlaceable;", "Landroidx/compose/ui/layout/Placeable;", "", "p0", "p1", "<init>", "(II)V", "Landroidx/compose/ui/layout/AlignmentLine;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/layout/AlignmentLine;)I", "Landroidx/compose/ui/unit/IntOffset;", "", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "", "Lkotlin/ExtensionFunctionType;", "p2", "FlutterError", "(JFLkotlin/jvm/functions/Function1;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class EmptyPlaceable extends Placeable {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.compose.ui.layout.Placeable
        public final void FlutterError(long p0, float p1, Function1<? super GraphicsLayerScope, Unit> p2) {
        }

        @Override // androidx.compose.ui.layout.Measured
        public final int IsEnabledMessageCompanion(AlignmentLine p0) {
            return Integer.MIN_VALUE;
        }

        public EmptyPlaceable(int i, int i2) {
            WakelockPlusApiCompanion(IntSizeKt.FlutterError(i, i2));
        }
    }
}
