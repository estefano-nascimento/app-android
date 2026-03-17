package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aJ\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0000ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\f\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\u0012\u001a\u001f\u0010\u0014\u001a\u00020\b*\u0004\u0018\u00010\u00132\b\u0010\u0001\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u000f\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/text/TextLayoutResult;", "p0", "", "p1", "p2", "p3", "Landroidx/compose/ui/text/TextRange;", "p4", "", "p5", "p6", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "FlutterError", "(Landroidx/compose/ui/text/TextLayoutResult;IIIJZZ)Landroidx/compose/foundation/text/selection/SelectionLayout;", "Landroidx/compose/foundation/text/selection/Direction;", "ColorUtils", "(Landroidx/compose/foundation/text/selection/Direction;Landroidx/compose/foundation/text/selection/Direction;)Landroidx/compose/foundation/text/selection/Direction;", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "(Landroidx/compose/ui/text/TextLayoutResult;I)Landroidx/compose/ui/text/style/ResolvedTextDirection;", "Landroidx/compose/foundation/text/selection/Selection;", "IsEnabledMessage", "(Landroidx/compose/foundation/text/selection/Selection;Landroidx/compose/foundation/text/selection/SelectionLayout;)Z", "(Landroidx/compose/ui/text/TextLayoutResult;I)Z"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SelectionLayoutKt {
    public static final SelectionLayout FlutterError(TextLayoutResult textLayoutResult, int i, int i2, int i3, long j, boolean z, boolean z2) {
        return new SingleSelectionLayout(z2, 1, 1, z ? null : new Selection(new Selection.AnchorInfo(FlutterError(textLayoutResult, TextRange.Messages_gKt(j)), TextRange.Messages_gKt(j), 1L), new Selection.AnchorInfo(FlutterError(textLayoutResult, TextRange.IsEnabledMessage(j)), TextRange.IsEnabledMessage(j), 1L), TextRange.WakelockPlusApi(j)), new SelectableInfo(1L, 1, i, i2, i3, textLayoutResult));
    }

    public static final Direction ColorUtils(Direction direction, Direction direction2) {
        int i = WhenMappings.$EnumSwitchMapping$0[direction2.ordinal()];
        if (i == 1) {
            return Direction.BEFORE;
        }
        if (i != 2) {
            if (i == 3) {
                return Direction.AFTER;
            }
            throw new NoWhenBranchMatchedException();
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[direction.ordinal()];
        if (i2 == 1) {
            return Direction.BEFORE;
        }
        if (i2 == 2) {
            return Direction.ON;
        }
        if (i2 == 3) {
            return Direction.AFTER;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final ResolvedTextDirection FlutterError(TextLayoutResult textLayoutResult, int i) {
        if (ColorUtils(textLayoutResult, i)) {
            return textLayoutResult.FlutterError.WakelockPlusApiCompanioncodec2(i);
        }
        return textLayoutResult.FlutterError.ColorUtilsCompanion(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final boolean ColorUtils(androidx.compose.ui.text.TextLayoutResult r4, int r5) {
        /*
            androidx.compose.ui.text.TextLayoutInput r0 = r4.getIsEnabledMessageCompanion()
            androidx.compose.ui.text.AnnotatedString r0 = r0.getWakelockPlusApiCodec()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            r1 = 1
            if (r0 != 0) goto L12
            goto L3d
        L12:
            androidx.compose.ui.text.MultiParagraph r0 = r4.FlutterError
            int r0 = r0.WakelockPlusApiCompanion(r5)
            if (r5 == 0) goto L24
            int r2 = r5 + (-1)
            androidx.compose.ui.text.MultiParagraph r3 = r4.FlutterError
            int r2 = r3.WakelockPlusApiCompanion(r2)
            if (r0 == r2) goto L3c
        L24:
            androidx.compose.ui.text.TextLayoutInput r2 = r4.getIsEnabledMessageCompanion()
            androidx.compose.ui.text.AnnotatedString r2 = r2.getWakelockPlusApiCodec()
            int r2 = r2.length()
            if (r5 == r2) goto L3d
            int r5 = r5 + r1
            androidx.compose.ui.text.MultiParagraph r4 = r4.FlutterError
            int r4 = r4.WakelockPlusApiCompanion(r5)
            if (r0 == r4) goto L3c
            goto L3d
        L3c:
            r1 = 0
        L3d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.SelectionLayoutKt.ColorUtils(androidx.compose.ui.text.TextLayoutResult, int):boolean");
    }

    public static final boolean IsEnabledMessage(Selection selection, SelectionLayout selectionLayout) {
        if (selection == null || selectionLayout == null) {
            return true;
        }
        if (selection.getFlutterError().getIsEnabledMessage() == selection.getColorUtilsCompanion().getIsEnabledMessage()) {
            return selection.getFlutterError().getColorUtilsCompanion() == selection.getColorUtilsCompanion().getColorUtilsCompanion();
        }
        if ((selection.getIsEnabledMessageCompanion() ? selection.getFlutterError() : selection.getColorUtilsCompanion()).getColorUtilsCompanion() != 0) {
            return false;
        }
        if (selectionLayout.FlutterError().ToggleMessageCompanion.getIsEnabledMessageCompanion().getWakelockPlusApiCodec().getColorUtils().length() != (selection.getIsEnabledMessageCompanion() ? selection.getColorUtilsCompanion() : selection.getFlutterError()).getColorUtilsCompanion()) {
            return false;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        selectionLayout.ColorUtilsCompanion(new Function1<SelectableInfo, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionLayoutKt$isCollapsed$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(SelectableInfo selectableInfo) {
                ColorUtilsCompanion(selectableInfo);
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion(SelectableInfo selectableInfo) {
                if (selectableInfo.ToggleMessageCompanion.getIsEnabledMessageCompanion().getWakelockPlusApiCodec().getColorUtils().length() > 0) {
                    booleanRef.element = false;
                }
            }

            {
                super(1);
            }
        });
        return booleanRef.element;
    }

    public static final /* synthetic */ ResolvedTextDirection IsEnabledMessage(TextLayoutResult textLayoutResult, int i) {
        if (ColorUtils(textLayoutResult, i)) {
            return textLayoutResult.FlutterError.WakelockPlusApiCompanioncodec2(i);
        }
        return textLayoutResult.FlutterError.ColorUtilsCompanion(i);
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Direction.values().length];
            try {
                iArr[Direction.BEFORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Direction.ON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Direction.AFTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
