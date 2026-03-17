package androidx.compose.ui.node;

import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\ba\u0018\u0000 .2\u00020\u0001:\u0001.R\"\u0010\u0002\u001a\u00020\u00038&@&X§\u000e¢\u0006\u0012\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\u00020\u000bX¦\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u00020\u0011X¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u00020\u0017X¦\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001c\u001a\u00020\u001dX¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0018\u0010\"\u001a\u00020#X¦\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0018\u0010(\u001a\u00020)X¦\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006/À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/node/ComposeUiNode;", "", "compositeKeyHash", "", "getCompositeKeyHash$annotations", "()V", "getCompositeKeyHash", "()I", "setCompositeKeyHash", "(I)V", "compositionLocalMap", "Landroidx/compose/runtime/CompositionLocalMap;", "getCompositionLocalMap", "()Landroidx/compose/runtime/CompositionLocalMap;", "setCompositionLocalMap", "(Landroidx/compose/runtime/CompositionLocalMap;)V", "density", "Landroidx/compose/ui/unit/Density;", "getDensity", "()Landroidx/compose/ui/unit/Density;", "setDensity", "(Landroidx/compose/ui/unit/Density;)V", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "setLayoutDirection", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "measurePolicy", "Landroidx/compose/ui/layout/MeasurePolicy;", "getMeasurePolicy", "()Landroidx/compose/ui/layout/MeasurePolicy;", "setMeasurePolicy", "(Landroidx/compose/ui/layout/MeasurePolicy;)V", "modifier", "Landroidx/compose/ui/Modifier;", "getModifier", "()Landroidx/compose/ui/Modifier;", "setModifier", "(Landroidx/compose/ui/Modifier;)V", "viewConfiguration", "Landroidx/compose/ui/platform/ViewConfiguration;", "getViewConfiguration", "()Landroidx/compose/ui/platform/ViewConfiguration;", "setViewConfiguration", "(Landroidx/compose/ui/platform/ViewConfiguration;)V", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface ComposeUiNode {
    public static final Companion IsEnabledMessage = Companion.ColorUtils;

    void ColorUtils(ViewConfiguration viewConfiguration);

    void ColorUtilsCompanion(CompositionLocalMap compositionLocalMap);

    void ColorUtilsCompanion(Modifier modifier);

    void ColorUtilsCompanion(Density density);

    void FlutterError(int i);

    void FlutterError(LayoutDirection layoutDirection);

    void IsEnabledMessageCompanion(MeasurePolicy measurePolicy);

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR1\u0010\u0012\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e8GX\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R1\u0010\u0006\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0010\u001a\u0004\b\u0006\u0010\u0011R1\u0010\b\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0012\u0010\u0011R1\u0010\u000f\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\n\u0010\u0011R1\u0010\u001a\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0019\u0010\u0011R1\u0010\u0016\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u0018\u0010\u0011R1\u0010\u001d\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u001d\u0010\u0011R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0007\u001a\u0004\b\u0016\u0010\t"}, d2 = {"Landroidx/compose/ui/node/ComposeUiNode$Companion;", "", "<init>", "()V", "Lkotlin/Function0;", "Landroidx/compose/ui/node/ComposeUiNode;", "IsEnabledMessage", "Lkotlin/jvm/functions/Function0;", "IsEnabledMessageCompanion", "()Lkotlin/jvm/functions/Function0;", "ColorUtilsCompanion", "Lkotlin/Function2;", "", "", "Lkotlin/ExtensionFunctionType;", "FlutterError", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "ColorUtils", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/layout/MeasurePolicy;", "WakelockPlusApiCompanion", "Landroidx/compose/ui/Modifier;", "ToggleMessageCompanion", "WakelockPlusApi", "ToggleMessage", "Landroidx/compose/runtime/CompositionLocalMap;", "Landroidx/compose/ui/platform/ViewConfiguration;", "Messages_gKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion ColorUtils = new Companion();

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private static final Function2<ComposeUiNode, Density, Unit> IsEnabledMessage;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private static final Function2<ComposeUiNode, Integer, Unit> ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private static final Function0<ComposeUiNode> ColorUtilsCompanion;
        private static final Function2<ComposeUiNode, LayoutDirection, Unit> IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
        private static final Function0<ComposeUiNode> WakelockPlusApi;

        /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
        private static final Function2<ComposeUiNode, ViewConfiguration, Unit> Messages_gKt;

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
        private static final Function2<ComposeUiNode, Modifier, Unit> ToggleMessage;

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        private static final Function2<ComposeUiNode, CompositionLocalMap, Unit> WakelockPlusApiCompanion;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        private static final Function2<ComposeUiNode, MeasurePolicy, Unit> FlutterError;

        private Companion() {
        }

        static {
            LayoutNode.Companion companion = LayoutNode.ColorUtils;
            ColorUtilsCompanion = LayoutNode.Companion.ColorUtils();
            WakelockPlusApi = new Function0<LayoutNode>() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$VirtualConstructor$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
                public final LayoutNode invoke() {
                    return new LayoutNode(true, 0, 2, null);
                }
            };
            ToggleMessage = new Function2<ComposeUiNode, Modifier, Unit>() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1
                public final void IsEnabledMessageCompanion(ComposeUiNode composeUiNode, Modifier modifier) {
                    composeUiNode.ColorUtilsCompanion(modifier);
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(ComposeUiNode composeUiNode, Modifier modifier) {
                    IsEnabledMessageCompanion(composeUiNode, modifier);
                    return Unit.INSTANCE;
                }
            };
            IsEnabledMessage = new Function2<ComposeUiNode, Density, Unit>() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetDensity$1
                public final void IsEnabledMessage(ComposeUiNode composeUiNode, Density density) {
                    composeUiNode.ColorUtilsCompanion(density);
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(ComposeUiNode composeUiNode, Density density) {
                    IsEnabledMessage(composeUiNode, density);
                    return Unit.INSTANCE;
                }
            };
            WakelockPlusApiCompanion = new Function2<ComposeUiNode, CompositionLocalMap, Unit>() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetResolvedCompositionLocals$1
                public final void IsEnabledMessage(ComposeUiNode composeUiNode, CompositionLocalMap compositionLocalMap) {
                    composeUiNode.ColorUtilsCompanion(compositionLocalMap);
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(ComposeUiNode composeUiNode, CompositionLocalMap compositionLocalMap) {
                    IsEnabledMessage(composeUiNode, compositionLocalMap);
                    return Unit.INSTANCE;
                }
            };
            FlutterError = new Function2<ComposeUiNode, MeasurePolicy, Unit>() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetMeasurePolicy$1
                public final void FlutterError(ComposeUiNode composeUiNode, MeasurePolicy measurePolicy) {
                    composeUiNode.IsEnabledMessageCompanion(measurePolicy);
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(ComposeUiNode composeUiNode, MeasurePolicy measurePolicy) {
                    FlutterError(composeUiNode, measurePolicy);
                    return Unit.INSTANCE;
                }
            };
            IsEnabledMessageCompanion = new Function2<ComposeUiNode, LayoutDirection, Unit>() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetLayoutDirection$1
                public final void ColorUtils(ComposeUiNode composeUiNode, LayoutDirection layoutDirection) {
                    composeUiNode.FlutterError(layoutDirection);
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(ComposeUiNode composeUiNode, LayoutDirection layoutDirection) {
                    ColorUtils(composeUiNode, layoutDirection);
                    return Unit.INSTANCE;
                }
            };
            Messages_gKt = new Function2<ComposeUiNode, ViewConfiguration, Unit>() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetViewConfiguration$1
                public final void FlutterError(ComposeUiNode composeUiNode, ViewConfiguration viewConfiguration) {
                    composeUiNode.ColorUtils(viewConfiguration);
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(ComposeUiNode composeUiNode, ViewConfiguration viewConfiguration) {
                    FlutterError(composeUiNode, viewConfiguration);
                    return Unit.INSTANCE;
                }
            };
            ColorUtils = new Function2<ComposeUiNode, Integer, Unit>() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetCompositeKeyHash$1
                public final void IsEnabledMessageCompanion(ComposeUiNode composeUiNode, int i) {
                    composeUiNode.FlutterError(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(ComposeUiNode composeUiNode, Integer num) {
                    IsEnabledMessageCompanion(composeUiNode, num.intValue());
                    return Unit.INSTANCE;
                }
            };
        }

        public static Function0<ComposeUiNode> WakelockPlusApiCompanion() {
            return WakelockPlusApi;
        }

        public static Function2<ComposeUiNode, ViewConfiguration, Unit> Messages_gKt() {
            return Messages_gKt;
        }

        public static Function2<ComposeUiNode, CompositionLocalMap, Unit> ToggleMessageCompanion() {
            return WakelockPlusApiCompanion;
        }

        public static Function2<ComposeUiNode, Modifier, Unit> WakelockPlusApi() {
            return ToggleMessage;
        }

        public static Function2<ComposeUiNode, MeasurePolicy, Unit> ColorUtilsCompanion() {
            return FlutterError;
        }

        public static Function2<ComposeUiNode, LayoutDirection, Unit> ColorUtils() {
            return IsEnabledMessageCompanion;
        }

        public static Function2<ComposeUiNode, Density, Unit> IsEnabledMessage() {
            return IsEnabledMessage;
        }

        public static Function2<ComposeUiNode, Integer, Unit> FlutterError() {
            return ColorUtils;
        }

        public static Function0<ComposeUiNode> IsEnabledMessageCompanion() {
            return ColorUtilsCompanion;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.node.ComposeUiNode$-CC, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    public final /* synthetic */ class CC {
        static {
            Companion companion = ComposeUiNode.IsEnabledMessage;
        }
    }
}
