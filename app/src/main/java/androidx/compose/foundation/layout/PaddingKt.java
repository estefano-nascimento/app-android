package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElement;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u001a\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a&\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a:\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a>\u0010\u0010\u001a\u00020\u0011*\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0016\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0018H\u0007¢\u0006\u0002\u0010\u0019\u001a\u0019\u0010\u001a\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0018H\u0007¢\u0006\u0002\u0010\u0019\u001a\u0014\u0010\u001b\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u0001H\u0007\u001a\u001e\u0010\u001b\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a*\u0010\u001b\u001a\u00020\u0011*\u00020\u00112\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u001a>\u0010\u001b\u001a\u00020\u0011*\u00020\u00112\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b!\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\""}, d2 = {"PaddingValues", "Landroidx/compose/foundation/layout/PaddingValues;", TtmlNode.COMBINE_ALL, "Landroidx/compose/ui/unit/Dp;", "PaddingValues-0680j_4", "(F)Landroidx/compose/foundation/layout/PaddingValues;", "horizontal", "vertical", "PaddingValues-YgX7TsA", "(FF)Landroidx/compose/foundation/layout/PaddingValues;", "start", "top", TtmlNode.END, "bottom", "PaddingValues-a9UjIt4", "(FFFF)Landroidx/compose/foundation/layout/PaddingValues;", "absolutePadding", "Landroidx/compose/ui/Modifier;", TtmlNode.LEFT, TtmlNode.RIGHT, "absolutePadding-qDBjuR0", "(Landroidx/compose/ui/Modifier;FFFF)Landroidx/compose/ui/Modifier;", "calculateEndPadding", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "(Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/ui/unit/LayoutDirection;)F", "calculateStartPadding", "padding", "paddingValues", "padding-3ABfNKs", "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", "padding-VpY3zN4", "(Landroidx/compose/ui/Modifier;FF)Landroidx/compose/ui/Modifier;", "padding-qDBjuR0", "foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PaddingKt {
    public static final Modifier IsEnabledMessageCompanion(Modifier modifier, final float f, final float f2) {
        return modifier.FlutterError(new PaddingElement(f, f2, f, f2, true, new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.PaddingKt$padding$2
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                IsEnabledMessage(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "padding";
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("horizontal", Dp.IsEnabledMessageCompanion(f)));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("vertical", Dp.IsEnabledMessageCompanion(f2)));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        }, null));
    }

    public static final Modifier IsEnabledMessage(Modifier modifier, final float f) {
        return modifier.FlutterError(new PaddingElement(f, f, f, f, true, new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.PaddingKt$padding$3
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                IsEnabledMessageCompanion(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "padding";
                inspectorInfo.IsEnabledMessage = Dp.IsEnabledMessageCompanion(f);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        }, null));
    }

    public static final Modifier IsEnabledMessage(Modifier modifier, final PaddingValues paddingValues) {
        return modifier.FlutterError(new PaddingValuesElement(paddingValues, new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.PaddingKt$padding$4
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                FlutterError(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void FlutterError(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "padding";
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("paddingValues", paddingValues));
            }

            {
                super(1);
            }
        }));
    }

    public static final float FlutterError(PaddingValues paddingValues, LayoutDirection layoutDirection) {
        if (layoutDirection == LayoutDirection.Ltr) {
            return paddingValues.ColorUtilsCompanion(layoutDirection);
        }
        return paddingValues.IsEnabledMessageCompanion(layoutDirection);
    }

    public static final float IsEnabledMessage(PaddingValues paddingValues, LayoutDirection layoutDirection) {
        if (layoutDirection == LayoutDirection.Ltr) {
            return paddingValues.IsEnabledMessageCompanion(layoutDirection);
        }
        return paddingValues.ColorUtilsCompanion(layoutDirection);
    }

    public static final PaddingValues IsEnabledMessageCompanion(float f) {
        return new PaddingValuesImpl(f, f, f, f, null);
    }

    public static final PaddingValues IsEnabledMessage(float f, float f2) {
        return new PaddingValuesImpl(f, f2, f, f2, null);
    }

    public static final PaddingValues IsEnabledMessageCompanion(float f, float f2, float f3, float f4) {
        return new PaddingValuesImpl(f, f2, f3, f4, null);
    }

    public static /* synthetic */ Modifier IsEnabledMessage(Modifier modifier, float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = Dp.FlutterError(0.0f);
        }
        final float f5 = f;
        if ((i & 2) != 0) {
            f2 = Dp.FlutterError(0.0f);
        }
        final float f6 = f2;
        if ((i & 4) != 0) {
            f3 = Dp.FlutterError(0.0f);
        }
        final float f7 = f3;
        if ((i & 8) != 0) {
            f4 = Dp.FlutterError(0.0f);
        }
        final float f8 = f4;
        return modifier.FlutterError(new PaddingElement(f5, f6, f7, f8, true, new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.PaddingKt$padding$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                IsEnabledMessageCompanion(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "padding";
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("start", Dp.IsEnabledMessageCompanion(f5)));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("top", Dp.IsEnabledMessageCompanion(f6)));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement(TtmlNode.END, Dp.IsEnabledMessageCompanion(f7)));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("bottom", Dp.IsEnabledMessageCompanion(f8)));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        }, null));
    }

    public static /* synthetic */ Modifier IsEnabledMessageCompanion(Modifier modifier, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = Dp.FlutterError(0.0f);
        }
        if ((i & 2) != 0) {
            f2 = Dp.FlutterError(0.0f);
        }
        return IsEnabledMessageCompanion(modifier, f, f2);
    }

    public static /* synthetic */ PaddingValues IsEnabledMessage(float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = Dp.FlutterError(0.0f);
        }
        float f3 = f;
        if ((i & 2) != 0) {
            f2 = Dp.FlutterError(0.0f);
        }
        float f4 = f2;
        return new PaddingValuesImpl(f3, f4, f3, f4, null);
    }

    public static /* synthetic */ PaddingValues ColorUtils(float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = Dp.FlutterError(0.0f);
        }
        float f5 = f;
        if ((i & 2) != 0) {
            f2 = Dp.FlutterError(0.0f);
        }
        float f6 = f2;
        if ((i & 4) != 0) {
            f3 = Dp.FlutterError(0.0f);
        }
        float f7 = f3;
        if ((i & 8) != 0) {
            f4 = Dp.FlutterError(0.0f);
        }
        return new PaddingValuesImpl(f5, f6, f7, f4, null);
    }
}
