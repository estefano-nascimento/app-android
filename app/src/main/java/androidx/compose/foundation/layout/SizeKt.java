package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.WrapContentElement;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElement;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpSize;
import io.ktor.http.ContentDisposition;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a*\u0010\u000b\u001a\u00020\f*\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0016\u0010\u0012\u001a\u00020\f*\u00020\f2\b\b\u0003\u0010\u0013\u001a\u00020\u0014H\u0007\u001a\u0016\u0010\u0015\u001a\u00020\f*\u00020\f2\b\b\u0003\u0010\u0013\u001a\u00020\u0014H\u0007\u001a\u0016\u0010\u0016\u001a\u00020\f*\u00020\f2\b\b\u0003\u0010\u0013\u001a\u00020\u0014H\u0007\u001a\u001e\u0010\u0017\u001a\u00020\f*\u00020\f2\u0006\u0010\u0017\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a*\u0010\u001a\u001a\u00020\f*\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\u000e2\b\b\u0002\u0010\u001c\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u0011\u001a\u001e\u0010\u001e\u001a\u00020\f*\u00020\f2\u0006\u0010\u0017\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u0019\u001a*\u0010 \u001a\u00020\f*\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\u000e2\b\b\u0002\u0010\u001c\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b!\u0010\u0011\u001a\u001e\u0010\"\u001a\u00020\f*\u00020\f2\u0006\u0010#\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b$\u0010\u0019\u001a&\u0010\"\u001a\u00020\f*\u00020\f2\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b&\u0010\u0011\u001a\u001e\u0010\"\u001a\u00020\f*\u00020\f2\u0006\u0010#\u001a\u00020'H\u0007ø\u0001\u0000¢\u0006\u0004\b(\u0010)\u001a>\u0010*\u001a\u00020\f*\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010+\u001a\u00020\u000e2\b\b\u0002\u0010,\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b-\u0010.\u001a\u001e\u0010/\u001a\u00020\f*\u00020\f2\u0006\u0010%\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b0\u0010\u0019\u001a*\u00101\u001a\u00020\f*\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\u000e2\b\b\u0002\u0010\u001c\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b2\u0010\u0011\u001a\u001e\u0010#\u001a\u00020\f*\u00020\f2\u0006\u0010#\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b3\u0010\u0019\u001a&\u0010#\u001a\u00020\f*\u00020\f2\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b4\u0010\u0011\u001a\u001e\u0010#\u001a\u00020\f*\u00020\f2\u0006\u0010#\u001a\u00020'H\u0007ø\u0001\u0000¢\u0006\u0004\b5\u0010)\u001a>\u00106\u001a\u00020\f*\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010+\u001a\u00020\u000e2\b\b\u0002\u0010,\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b7\u0010.\u001a\u001e\u0010%\u001a\u00020\f*\u00020\f2\u0006\u0010%\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b8\u0010\u0019\u001a*\u00109\u001a\u00020\f*\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\u000e2\b\b\u0002\u0010\u001c\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b:\u0010\u0011\u001a \u0010;\u001a\u00020\f*\u00020\f2\b\b\u0002\u0010<\u001a\u00020=2\b\b\u0002\u0010>\u001a\u00020?H\u0007\u001a \u0010@\u001a\u00020\f*\u00020\f2\b\b\u0002\u0010<\u001a\u00020A2\b\b\u0002\u0010>\u001a\u00020?H\u0007\u001a \u0010B\u001a\u00020\f*\u00020\f2\b\b\u0002\u0010<\u001a\u00020C2\b\b\u0002\u0010>\u001a\u00020?H\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006D"}, d2 = {"FillWholeMaxHeight", "Landroidx/compose/foundation/layout/FillElement;", "FillWholeMaxSize", "FillWholeMaxWidth", "WrapContentHeightCenter", "Landroidx/compose/foundation/layout/WrapContentElement;", "WrapContentHeightTop", "WrapContentSizeCenter", "WrapContentSizeTopStart", "WrapContentWidthCenter", "WrapContentWidthStart", "defaultMinSize", "Landroidx/compose/ui/Modifier;", "minWidth", "Landroidx/compose/ui/unit/Dp;", "minHeight", "defaultMinSize-VpY3zN4", "(Landroidx/compose/ui/Modifier;FF)Landroidx/compose/ui/Modifier;", "fillMaxHeight", "fraction", "", "fillMaxSize", "fillMaxWidth", "height", "height-3ABfNKs", "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", "heightIn", "min", "max", "heightIn-VpY3zN4", "requiredHeight", "requiredHeight-3ABfNKs", "requiredHeightIn", "requiredHeightIn-VpY3zN4", "requiredSize", ContentDisposition.Parameters.Size, "requiredSize-3ABfNKs", "width", "requiredSize-VpY3zN4", "Landroidx/compose/ui/unit/DpSize;", "requiredSize-6HolHcs", "(Landroidx/compose/ui/Modifier;J)Landroidx/compose/ui/Modifier;", "requiredSizeIn", "maxWidth", "maxHeight", "requiredSizeIn-qDBjuR0", "(Landroidx/compose/ui/Modifier;FFFF)Landroidx/compose/ui/Modifier;", "requiredWidth", "requiredWidth-3ABfNKs", "requiredWidthIn", "requiredWidthIn-VpY3zN4", "size-3ABfNKs", "size-VpY3zN4", "size-6HolHcs", "sizeIn", "sizeIn-qDBjuR0", "width-3ABfNKs", "widthIn", "widthIn-VpY3zN4", "wrapContentHeight", "align", "Landroidx/compose/ui/Alignment$Vertical;", "unbounded", "", "wrapContentSize", "Landroidx/compose/ui/Alignment;", "wrapContentWidth", "Landroidx/compose/ui/Alignment$Horizontal;", "foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SizeKt {
    private static final FillElement ColorUtils;
    private static final FillElement ColorUtilsCompanion;
    private static final WrapContentElement FlutterError;
    private static final WrapContentElement IsEnabledMessage;
    private static final FillElement IsEnabledMessageCompanion;
    private static final WrapContentElement Messages_gKt;
    private static final WrapContentElement ToggleMessage;
    private static final WrapContentElement WakelockPlusApi;
    private static final WrapContentElement WakelockPlusApiCompanion;

    public static final Modifier FlutterError(Modifier modifier, long j) {
        return IsEnabledMessage(modifier, DpSize.ColorUtils(j), DpSize.IsEnabledMessage(j));
    }

    public static /* synthetic */ Modifier IsEnabledMessage(Modifier modifier, float f, float f2, int i) {
        if ((i & 1) != 0) {
            Dp.Companion companion = Dp.INSTANCE;
            f = Dp.Companion.ColorUtils();
        }
        final float f3 = f;
        if ((i & 2) != 0) {
            Dp.Companion companion2 = Dp.INSTANCE;
            f2 = Dp.Companion.ColorUtils();
        }
        final float f4 = f2;
        return modifier.FlutterError(new SizeElement(f3, 0.0f, f4, 0.0f, true, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$widthIn-VpY3zN4$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                ColorUtilsCompanion(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "widthIn";
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("min", Dp.IsEnabledMessageCompanion(f3)));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("max", Dp.IsEnabledMessageCompanion(f4)));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        } : InspectableValueKt.IsEnabledMessageCompanion(), 10, null));
    }

    public static /* synthetic */ Modifier FlutterError(Modifier modifier, float f, float f2, int i) {
        if ((i & 1) != 0) {
            Dp.Companion companion = Dp.INSTANCE;
            f = Dp.Companion.ColorUtils();
        }
        if ((i & 2) != 0) {
            Dp.Companion companion2 = Dp.INSTANCE;
            f2 = Dp.Companion.ColorUtils();
        }
        return ColorUtils(modifier, f, f2);
    }

    public static /* synthetic */ Modifier IsEnabledMessageCompanion(Modifier modifier, float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            Dp.Companion companion = Dp.INSTANCE;
            f = Dp.Companion.ColorUtils();
        }
        if ((i & 2) != 0) {
            Dp.Companion companion2 = Dp.INSTANCE;
            f2 = Dp.Companion.ColorUtils();
        }
        if ((i & 4) != 0) {
            Dp.Companion companion3 = Dp.INSTANCE;
            f3 = Dp.Companion.ColorUtils();
        }
        if ((i & 8) != 0) {
            Dp.Companion companion4 = Dp.INSTANCE;
            f4 = Dp.Companion.ColorUtils();
        }
        return ColorUtilsCompanion(modifier, f, f2, f3, f4);
    }

    public static /* synthetic */ Modifier ColorUtils(Modifier modifier, final float f) {
        Dp.Companion companion = Dp.INSTANCE;
        final float fColorUtils = Dp.Companion.ColorUtils();
        return modifier.FlutterError(new SizeElement(0.0f, f, 0.0f, fColorUtils, false, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$requiredHeightIn-VpY3zN4$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                ColorUtilsCompanion(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "requiredHeightIn";
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("min", Dp.IsEnabledMessageCompanion(f)));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("max", Dp.IsEnabledMessageCompanion(fColorUtils)));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        } : InspectableValueKt.IsEnabledMessageCompanion(), 5, null));
    }

    public static /* synthetic */ Modifier FlutterError(Modifier modifier, final float f, final float f2) {
        Dp.Companion companion = Dp.INSTANCE;
        final float fColorUtils = Dp.Companion.ColorUtils();
        Dp.Companion companion2 = Dp.INSTANCE;
        final float fColorUtils2 = Dp.Companion.ColorUtils();
        return modifier.FlutterError(new SizeElement(f, f2, fColorUtils, fColorUtils2, false, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$requiredSizeIn-qDBjuR0$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                IsEnabledMessageCompanion(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "requiredSizeIn";
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("minWidth", Dp.IsEnabledMessageCompanion(f)));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("minHeight", Dp.IsEnabledMessageCompanion(f2)));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("maxWidth", Dp.IsEnabledMessageCompanion(fColorUtils)));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("maxHeight", Dp.IsEnabledMessageCompanion(fColorUtils2)));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        } : InspectableValueKt.IsEnabledMessageCompanion(), null));
    }

    static {
        FillElement.Companion companion = FillElement.INSTANCE;
        ColorUtils = FillElement.Companion.ColorUtils(1.0f);
        FillElement.Companion companion2 = FillElement.INSTANCE;
        ColorUtilsCompanion = FillElement.Companion.FlutterError(1.0f);
        FillElement.Companion companion3 = FillElement.INSTANCE;
        IsEnabledMessageCompanion = FillElement.Companion.ColorUtilsCompanion(1.0f);
        WrapContentElement.Companion companion4 = WrapContentElement.INSTANCE;
        Alignment.Companion companion5 = Alignment.INSTANCE;
        WakelockPlusApi = WrapContentElement.Companion.IsEnabledMessage(Alignment.Companion.WakelockPlusApiCompanion());
        WrapContentElement.Companion companion6 = WrapContentElement.INSTANCE;
        Alignment.Companion companion7 = Alignment.INSTANCE;
        ToggleMessage = WrapContentElement.Companion.IsEnabledMessage(Alignment.Companion.ArtificialStackFrames());
        WrapContentElement.Companion companion8 = WrapContentElement.INSTANCE;
        Alignment.Companion companion9 = Alignment.INSTANCE;
        IsEnabledMessage = WrapContentElement.Companion.ColorUtils(Alignment.Companion.ToggleMessage(), false);
        WrapContentElement.Companion companion10 = WrapContentElement.INSTANCE;
        Alignment.Companion companion11 = Alignment.INSTANCE;
        FlutterError = WrapContentElement.Companion.ColorUtils(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda1(), false);
        WrapContentElement.Companion companion12 = WrapContentElement.INSTANCE;
        Alignment.Companion companion13 = Alignment.INSTANCE;
        Messages_gKt = WrapContentElement.Companion.FlutterError(Alignment.Companion.IsEnabledMessageCompanion(), false);
        WrapContentElement.Companion companion14 = WrapContentElement.INSTANCE;
        Alignment.Companion companion15 = Alignment.INSTANCE;
        WakelockPlusApiCompanion = WrapContentElement.Companion.FlutterError(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false);
    }

    public static /* synthetic */ Modifier ColorUtilsCompanion(Modifier modifier) {
        WrapContentElement wrapContentElementColorUtils;
        Alignment.Companion companion = Alignment.INSTANCE;
        Alignment.Vertical verticalToggleMessage = Alignment.Companion.ToggleMessage();
        Alignment.Companion companion2 = Alignment.INSTANCE;
        if (Intrinsics.areEqual(verticalToggleMessage, Alignment.Companion.ToggleMessage())) {
            wrapContentElementColorUtils = IsEnabledMessage;
        } else {
            Alignment.Companion companion3 = Alignment.INSTANCE;
            if (Intrinsics.areEqual(verticalToggleMessage, Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda1())) {
                wrapContentElementColorUtils = FlutterError;
            } else {
                WrapContentElement.Companion companion4 = WrapContentElement.INSTANCE;
                wrapContentElementColorUtils = WrapContentElement.Companion.ColorUtils(verticalToggleMessage, false);
            }
        }
        return modifier.FlutterError(wrapContentElementColorUtils);
    }

    public static /* synthetic */ Modifier FlutterError(Modifier modifier, Alignment alignment, int i) {
        WrapContentElement wrapContentElementFlutterError;
        if ((i & 1) != 0) {
            Alignment.Companion companion = Alignment.INSTANCE;
            alignment = Alignment.Companion.IsEnabledMessageCompanion();
        }
        Alignment.Companion companion2 = Alignment.INSTANCE;
        if (Intrinsics.areEqual(alignment, Alignment.Companion.IsEnabledMessageCompanion())) {
            wrapContentElementFlutterError = Messages_gKt;
        } else {
            Alignment.Companion companion3 = Alignment.INSTANCE;
            if (Intrinsics.areEqual(alignment, Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0())) {
                wrapContentElementFlutterError = WakelockPlusApiCompanion;
            } else {
                WrapContentElement.Companion companion4 = WrapContentElement.INSTANCE;
                wrapContentElementFlutterError = WrapContentElement.Companion.FlutterError(alignment, false);
            }
        }
        return modifier.FlutterError(wrapContentElementFlutterError);
    }

    public static /* synthetic */ Modifier IsEnabledMessageCompanion(Modifier modifier, float f, float f2, int i) {
        if ((i & 1) != 0) {
            Dp.Companion companion = Dp.INSTANCE;
            f = Dp.Companion.ColorUtils();
        }
        if ((i & 2) != 0) {
            Dp.Companion companion2 = Dp.INSTANCE;
            f2 = Dp.Companion.ColorUtils();
        }
        return modifier.FlutterError(new UnspecifiedConstraintsElement(f, f2, null));
    }

    public static final Modifier ColorUtilsCompanion(Modifier modifier, float f, float f2) {
        return modifier.FlutterError(new UnspecifiedConstraintsElement(f, f2, null));
    }

    public static final Modifier WakelockPlusApiCompanion(Modifier modifier, final float f) {
        return modifier.FlutterError(new SizeElement(f, 0.0f, f, 0.0f, true, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$width-3ABfNKs$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                IsEnabledMessage(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "width";
                inspectorInfo.IsEnabledMessage = Dp.IsEnabledMessageCompanion(f);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        } : InspectableValueKt.IsEnabledMessageCompanion(), 10, null));
    }

    public static final Modifier IsEnabledMessageCompanion(Modifier modifier, final float f) {
        return modifier.FlutterError(new SizeElement(0.0f, f, 0.0f, f, true, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$height-3ABfNKs$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                FlutterError(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void FlutterError(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "height";
                inspectorInfo.IsEnabledMessage = Dp.IsEnabledMessageCompanion(f);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        } : InspectableValueKt.IsEnabledMessageCompanion(), 5, null));
    }

    public static final Modifier ToggleMessageCompanion(Modifier modifier, final float f) {
        return modifier.FlutterError(new SizeElement(f, f, f, f, true, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$size-3ABfNKs$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                IsEnabledMessage(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = ContentDisposition.Parameters.Size;
                inspectorInfo.IsEnabledMessage = Dp.IsEnabledMessageCompanion(f);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        } : InspectableValueKt.IsEnabledMessageCompanion(), null));
    }

    public static final Modifier IsEnabledMessage(Modifier modifier, final float f, final float f2) {
        return modifier.FlutterError(new SizeElement(f, f2, f, f2, true, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$size-VpY3zN4$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                ColorUtils(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void ColorUtils(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = ContentDisposition.Parameters.Size;
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("width", Dp.IsEnabledMessageCompanion(f)));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("height", Dp.IsEnabledMessageCompanion(f2)));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        } : InspectableValueKt.IsEnabledMessageCompanion(), null));
    }

    public static final Modifier ColorUtils(Modifier modifier, final float f, final float f2) {
        return modifier.FlutterError(new SizeElement(0.0f, f, 0.0f, f2, true, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$heightIn-VpY3zN4$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                FlutterError(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void FlutterError(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "heightIn";
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("min", Dp.IsEnabledMessageCompanion(f)));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("max", Dp.IsEnabledMessageCompanion(f2)));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        } : InspectableValueKt.IsEnabledMessageCompanion(), 5, null));
    }

    public static final Modifier ColorUtilsCompanion(Modifier modifier, final float f, final float f2, final float f3, final float f4) {
        return modifier.FlutterError(new SizeElement(f, f2, f3, f4, true, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$sizeIn-qDBjuR0$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                FlutterError(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void FlutterError(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "sizeIn";
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("minWidth", Dp.IsEnabledMessageCompanion(f)));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("minHeight", Dp.IsEnabledMessageCompanion(f2)));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("maxWidth", Dp.IsEnabledMessageCompanion(f3)));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("maxHeight", Dp.IsEnabledMessageCompanion(f4)));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        } : InspectableValueKt.IsEnabledMessageCompanion(), null));
    }

    public static final Modifier FlutterError(Modifier modifier, final float f) {
        return modifier.FlutterError(new SizeElement(f, 0.0f, f, 0.0f, false, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$requiredWidth-3ABfNKs$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                IsEnabledMessage(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "requiredWidth";
                inspectorInfo.IsEnabledMessage = Dp.IsEnabledMessageCompanion(f);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        } : InspectableValueKt.IsEnabledMessageCompanion(), 10, null));
    }

    public static final Modifier ColorUtilsCompanion(Modifier modifier, final float f) {
        return modifier.FlutterError(new SizeElement(0.0f, f, 0.0f, f, false, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$requiredHeight-3ABfNKs$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                FlutterError(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void FlutterError(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "requiredHeight";
                inspectorInfo.IsEnabledMessage = Dp.IsEnabledMessageCompanion(f);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        } : InspectableValueKt.IsEnabledMessageCompanion(), 5, null));
    }

    public static final Modifier IsEnabledMessage(Modifier modifier, final float f) {
        return modifier.FlutterError(new SizeElement(f, f, f, f, false, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$requiredSize-3ABfNKs$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                ColorUtils(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void ColorUtils(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "requiredSize";
                inspectorInfo.IsEnabledMessage = Dp.IsEnabledMessageCompanion(f);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        } : InspectableValueKt.IsEnabledMessageCompanion(), null));
    }

    public static final Modifier IsEnabledMessageCompanion(Modifier modifier, final float f, final float f2) {
        return modifier.FlutterError(new SizeElement(f, f2, f, f2, false, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$requiredSize-VpY3zN4$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                FlutterError(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void FlutterError(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "requiredSize";
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("width", Dp.IsEnabledMessageCompanion(f)));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("height", Dp.IsEnabledMessageCompanion(f2)));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        } : InspectableValueKt.IsEnabledMessageCompanion(), null));
    }
}
