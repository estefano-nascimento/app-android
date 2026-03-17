package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElement;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a>\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a2\u0010\u0012\u001a\u00020\u0013*\u00020\u00132\u0006\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a2\u0010\u0012\u001a\u00020\u0013*\u00020\u00132\u0006\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00162\b\b\u0002\u0010\u000b\u001a\u00020\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a*\u0010\u0019\u001a\u00020\u0013*\u00020\u00132\b\b\u0002\u0010\u001a\u001a\u00020\n2\b\b\u0002\u0010\u001b\u001a\u00020\nH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a*\u0010\u0019\u001a\u00020\u0013*\u00020\u00132\b\b\u0002\u0010\u001a\u001a\u00020\u00162\b\b\u0002\u0010\u001b\u001a\u00020\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006 "}, d2 = {"horizontal", "", "Landroidx/compose/ui/layout/AlignmentLine;", "getHorizontal", "(Landroidx/compose/ui/layout/AlignmentLine;)Z", "alignmentLineOffsetMeasure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "alignmentLine", TtmlNode.ANNOTATION_POSITION_BEFORE, "Landroidx/compose/ui/unit/Dp;", TtmlNode.ANNOTATION_POSITION_AFTER, "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "alignmentLineOffsetMeasure-tjqqzMA", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/AlignmentLine;FFLandroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "paddingFrom", "Landroidx/compose/ui/Modifier;", "paddingFrom-4j6BHR0", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/layout/AlignmentLine;FF)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/unit/TextUnit;", "paddingFrom-Y_r0B1c", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/layout/AlignmentLine;JJ)Landroidx/compose/ui/Modifier;", "paddingFromBaseline", "top", "bottom", "paddingFromBaseline-VpY3zN4", "(Landroidx/compose/ui/Modifier;FF)Landroidx/compose/ui/Modifier;", "paddingFromBaseline-wCyjxdI", "(Landroidx/compose/ui/Modifier;JJ)Landroidx/compose/ui/Modifier;", "foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AlignmentLineKt {
    private static /* synthetic */ Modifier ColorUtils(Modifier modifier, final AlignmentLine alignmentLine, float f, float f2, int i) {
        if ((i & 2) != 0) {
            Dp.Companion companion = Dp.INSTANCE;
            f = Dp.Companion.ColorUtils();
        }
        final float f3 = f;
        if ((i & 4) != 0) {
            Dp.Companion companion2 = Dp.INSTANCE;
            f2 = Dp.Companion.ColorUtils();
        }
        final float f4 = f2;
        return modifier.FlutterError(new AlignmentLineOffsetDpElement(alignmentLine, f3, f4, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.AlignmentLineKt$paddingFrom-4j6BHR0$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                ColorUtils(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void ColorUtils(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "paddingFrom";
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("alignmentLine", alignmentLine));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement(TtmlNode.ANNOTATION_POSITION_BEFORE, Dp.IsEnabledMessageCompanion(f3)));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement(TtmlNode.ANNOTATION_POSITION_AFTER, Dp.IsEnabledMessageCompanion(f4)));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        } : InspectableValueKt.IsEnabledMessageCompanion(), null));
    }

    public static /* synthetic */ Modifier IsEnabledMessage(Modifier modifier, float f) {
        Dp.Companion companion = Dp.INSTANCE;
        return IsEnabledMessage(modifier, f, Dp.Companion.ColorUtils());
    }

    public static final Modifier IsEnabledMessage(Modifier modifier, float f, float f2) {
        Modifier.Companion companionColorUtils;
        Modifier.Companion companionColorUtils2;
        Dp.Companion companion = Dp.INSTANCE;
        if (!Dp.ColorUtils(f, Dp.Companion.ColorUtils())) {
            companionColorUtils = ColorUtils(Modifier.INSTANCE, androidx.compose.ui.layout.AlignmentLineKt.IsEnabledMessage(), f, 0.0f, 4);
        } else {
            companionColorUtils = Modifier.INSTANCE;
        }
        Modifier modifierFlutterError = modifier.FlutterError(companionColorUtils);
        Dp.Companion companion2 = Dp.INSTANCE;
        if (!Dp.ColorUtils(f2, Dp.Companion.ColorUtils())) {
            companionColorUtils2 = ColorUtils(Modifier.INSTANCE, androidx.compose.ui.layout.AlignmentLineKt.ColorUtilsCompanion(), 0.0f, f2, 2);
        } else {
            companionColorUtils2 = Modifier.INSTANCE;
        }
        return modifierFlutterError.FlutterError(companionColorUtils2);
    }

    public static final /* synthetic */ MeasureResult IsEnabledMessage(MeasureScope measureScope, final AlignmentLine alignmentLine, final float f, float f2, Measurable measurable, long j) {
        long jIsEnabledMessageCompanion;
        int i;
        int iMax;
        int iMax2;
        boolean z = alignmentLine instanceof HorizontalAlignmentLine;
        if (z) {
            jIsEnabledMessageCompanion = Constraints.IsEnabledMessageCompanion(j, 0, 0, 0, 0, 11);
        } else {
            jIsEnabledMessageCompanion = Constraints.IsEnabledMessageCompanion(j, 0, 0, 0, 0, 14);
        }
        final Placeable placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(jIsEnabledMessageCompanion);
        int iIsEnabledMessageCompanion = placeableColorUtilsCompanion.IsEnabledMessageCompanion(alignmentLine);
        if (iIsEnabledMessageCompanion == Integer.MIN_VALUE) {
            iIsEnabledMessageCompanion = 0;
        }
        if (z) {
            i = placeableColorUtilsCompanion.IsEnabledMessage;
        } else {
            i = placeableColorUtilsCompanion.Messages_gKt;
        }
        int iMessages_gKt = z ? Constraints.Messages_gKt(j) : Constraints.WakelockPlusApiCompanion(j);
        Dp.Companion companion = Dp.INSTANCE;
        int i2 = iMessages_gKt - i;
        final int iCoerceIn = RangesKt.coerceIn((!Dp.ColorUtils(f, Dp.Companion.ColorUtils()) ? measureScope.ColorUtils(f) : 0) - iIsEnabledMessageCompanion, 0, i2);
        Dp.Companion companion2 = Dp.INSTANCE;
        final int iCoerceIn2 = RangesKt.coerceIn(((!Dp.ColorUtils(f2, Dp.Companion.ColorUtils()) ? measureScope.ColorUtils(f2) : 0) - i) + iIsEnabledMessageCompanion, 0, i2 - iCoerceIn);
        if (!z) {
            iMax = Math.max(placeableColorUtilsCompanion.Messages_gKt + iCoerceIn + iCoerceIn2, Constraints.WakelockPlusApi(j));
        } else {
            iMax = placeableColorUtilsCompanion.Messages_gKt;
        }
        final int i3 = iMax;
        if (z) {
            iMax2 = Math.max(placeableColorUtilsCompanion.IsEnabledMessage + iCoerceIn + iCoerceIn2, Constraints.ToggleMessage(j));
        } else {
            iMax2 = placeableColorUtilsCompanion.IsEnabledMessage;
        }
        final int i4 = iMax2;
        return measureScope.IsEnabledMessage(i3, i4, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.AlignmentLineKt$alignmentLineOffsetMeasure$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                ColorUtils(placementScope);
                return Unit.INSTANCE;
            }

            public final void ColorUtils(Placeable.PlacementScope placementScope) {
                int i5;
                int i6 = 0;
                if (AlignmentLineKt.IsEnabledMessage(alignmentLine)) {
                    i5 = 0;
                } else {
                    float f3 = f;
                    Dp.Companion companion3 = Dp.INSTANCE;
                    if (Dp.ColorUtils(f3, Dp.Companion.ColorUtils())) {
                        i5 = (i3 - iCoerceIn2) - placeableColorUtilsCompanion.Messages_gKt;
                    } else {
                        i5 = iCoerceIn;
                    }
                }
                if (AlignmentLineKt.IsEnabledMessage(alignmentLine)) {
                    float f4 = f;
                    Dp.Companion companion4 = Dp.INSTANCE;
                    if (Dp.ColorUtils(f4, Dp.Companion.ColorUtils())) {
                        i6 = (i4 - iCoerceIn2) - placeableColorUtilsCompanion.IsEnabledMessage;
                    } else {
                        i6 = iCoerceIn;
                    }
                }
                Placeable.PlacementScope.IsEnabledMessage(placementScope, placeableColorUtilsCompanion, i5, i6);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
    }

    public static final /* synthetic */ boolean IsEnabledMessage(AlignmentLine alignmentLine) {
        return alignmentLine instanceof HorizontalAlignmentLine;
    }
}
