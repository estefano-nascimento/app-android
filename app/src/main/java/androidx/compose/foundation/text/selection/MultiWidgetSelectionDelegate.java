package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\r\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\r\u0010\u0014J\"\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0016H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0014J\u0017\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001c\u0010\u0014J\u001a\u0010\u001a\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001fJ\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010 J\u000f\u0010\r\u001a\u00020!H\u0016¢\u0006\u0004\b\r\u0010\"R\u0016\u0010\u0011\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010#R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010$R\u001c\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010%R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010%R\u001a\u0010\u001c\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010&\u001a\u0004\b\u0011\u0010'R\u0018\u0010)\u001a\u00020\u000f*\u00020\u00078CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010(\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/text/selection/MultiWidgetSelectionDelegate;", "Landroidx/compose/foundation/text/selection/Selectable;", "", "p0", "Lkotlin/Function0;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "p1", "Landroidx/compose/ui/text/TextLayoutResult;", "p2", "<init>", "(JLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/foundation/text/selection/SelectionLayoutBuilder;", "", "IsEnabledMessageCompanion", "(Landroidx/compose/foundation/text/selection/SelectionLayoutBuilder;)V", "", "Landroidx/compose/ui/geometry/Rect;", "IsEnabledMessage", "(I)Landroidx/compose/ui/geometry/Rect;", "", "(I)F", "Landroidx/compose/foundation/text/selection/Selection;", "", "Landroidx/compose/ui/geometry/Offset;", "ColorUtils", "(Landroidx/compose/foundation/text/selection/Selection;Z)J", "FlutterError", "()I", "ColorUtilsCompanion", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/text/TextRange;", "(I)J", "()Landroidx/compose/foundation/text/selection/Selection;", "Landroidx/compose/ui/text/AnnotatedString;", "()Landroidx/compose/ui/text/AnnotatedString;", "I", "Landroidx/compose/ui/text/TextLayoutResult;", "Lkotlin/jvm/functions/Function0;", "J", "()J", "(Landroidx/compose/ui/text/TextLayoutResult;)I", "ToggleMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MultiWidgetSelectionDelegate implements Selectable {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final long ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function0<LayoutCoordinates> ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private TextLayoutResult IsEnabledMessageCompanion;
    private int IsEnabledMessage = -1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function0<TextLayoutResult> FlutterError;

    /* JADX WARN: Multi-variable type inference failed */
    public MultiWidgetSelectionDelegate(long j, Function0<? extends LayoutCoordinates> function0, Function0<TextLayoutResult> function02) {
        this.ColorUtilsCompanion = j;
        this.ColorUtils = function0;
        this.FlutterError = function02;
    }

    private final int ColorUtils(TextLayoutResult textLayoutResult) {
        int i;
        int flutterError;
        synchronized (this) {
            if (this.IsEnabledMessageCompanion != textLayoutResult) {
                if (textLayoutResult.IsEnabledMessage() && !textLayoutResult.getFlutterError().getIsEnabledMessageCompanion()) {
                    int iCoerceAtMost = RangesKt.coerceAtMost(textLayoutResult.FlutterError.ColorUtils(IntSize.IsEnabledMessageCompanion(textLayoutResult.getToggleMessageCompanion())), textLayoutResult.FlutterError.getFlutterError() - 1);
                    while (iCoerceAtMost >= 0 && textLayoutResult.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0(iCoerceAtMost) >= IntSize.IsEnabledMessageCompanion(textLayoutResult.getToggleMessageCompanion())) {
                        iCoerceAtMost--;
                    }
                    flutterError = RangesKt.coerceAtLeast(iCoerceAtMost, 0);
                } else {
                    flutterError = textLayoutResult.FlutterError.getFlutterError() - 1;
                }
                this.IsEnabledMessage = textLayoutResult.FlutterError.FlutterError(flutterError, true);
                this.IsEnabledMessageCompanion = textLayoutResult;
            }
            i = this.IsEnabledMessage;
        }
        return i;
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public final void IsEnabledMessageCompanion(SelectionLayoutBuilder p0) {
        TextLayoutResult textLayoutResultInvoke;
        long jColorUtilsCompanion;
        LayoutCoordinates layoutCoordinatesInvoke = this.ColorUtils.invoke();
        if (layoutCoordinatesInvoke == null || !layoutCoordinatesInvoke.Messages_gKt()) {
            layoutCoordinatesInvoke = null;
        }
        if (layoutCoordinatesInvoke == null || (textLayoutResultInvoke = this.FlutterError.invoke()) == null) {
            return;
        }
        LayoutCoordinates isEnabledMessage = p0.getIsEnabledMessage();
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        long jIsEnabledMessage = isEnabledMessage.IsEnabledMessage(layoutCoordinatesInvoke, Offset.Companion.IsEnabledMessageCompanion());
        long jColorUtilsCompanion2 = Offset.ColorUtilsCompanion(p0.getColorUtilsCompanion(), jIsEnabledMessage);
        if (OffsetKt.ColorUtilsCompanion(p0.getWakelockPlusApiCompanion())) {
            Offset.Companion companion2 = Offset.ColorUtilsCompanion;
            jColorUtilsCompanion = Offset.Companion.ColorUtilsCompanion();
        } else {
            jColorUtilsCompanion = Offset.ColorUtilsCompanion(p0.getWakelockPlusApiCompanion(), jIsEnabledMessage);
        }
        MultiWidgetSelectionDelegateKt.ColorUtils(p0, textLayoutResultInvoke, jColorUtilsCompanion2, jColorUtilsCompanion, getColorUtilsCompanion());
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public final Selection ColorUtils() {
        TextLayoutResult textLayoutResultInvoke = this.FlutterError.invoke();
        if (textLayoutResultInvoke == null) {
            return null;
        }
        int length = textLayoutResultInvoke.getIsEnabledMessageCompanion().getWakelockPlusApiCodec().length();
        return new Selection(new Selection.AnchorInfo(textLayoutResultInvoke.FlutterError.ColorUtilsCompanion(0), 0, getColorUtilsCompanion()), new Selection.AnchorInfo(textLayoutResultInvoke.FlutterError.ColorUtilsCompanion(Math.max(length - 1, 0)), length, getColorUtilsCompanion()), false);
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public final long ColorUtils(Selection p0, boolean p1) {
        if ((p1 && p0.getFlutterError().getIsEnabledMessage() != getColorUtilsCompanion()) || (!p1 && p0.getColorUtilsCompanion().getIsEnabledMessage() != getColorUtilsCompanion())) {
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            return Offset.Companion.ColorUtilsCompanion();
        }
        LayoutCoordinates layoutCoordinatesInvoke = this.ColorUtils.invoke();
        if (layoutCoordinatesInvoke == null || !layoutCoordinatesInvoke.Messages_gKt()) {
            layoutCoordinatesInvoke = null;
        }
        if (layoutCoordinatesInvoke == null) {
            Offset.Companion companion2 = Offset.ColorUtilsCompanion;
            return Offset.Companion.ColorUtilsCompanion();
        }
        TextLayoutResult textLayoutResultInvoke = this.FlutterError.invoke();
        if (textLayoutResultInvoke != null) {
            return TextSelectionDelegateKt.IsEnabledMessageCompanion(textLayoutResultInvoke, RangesKt.coerceIn((p1 ? p0.getFlutterError() : p0.getColorUtilsCompanion()).getColorUtilsCompanion(), 0, ColorUtils(textLayoutResultInvoke)), p1, p0.getIsEnabledMessageCompanion());
        }
        Offset.Companion companion3 = Offset.ColorUtilsCompanion;
        return Offset.Companion.ColorUtilsCompanion();
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public final LayoutCoordinates ColorUtilsCompanion() {
        LayoutCoordinates layoutCoordinatesInvoke = this.ColorUtils.invoke();
        if (layoutCoordinatesInvoke == null || !layoutCoordinatesInvoke.Messages_gKt()) {
            return null;
        }
        return layoutCoordinatesInvoke;
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public final AnnotatedString IsEnabledMessageCompanion() {
        TextLayoutResult textLayoutResultInvoke = this.FlutterError.invoke();
        return textLayoutResultInvoke == null ? new AnnotatedString("", null, null, 6, null) : textLayoutResultInvoke.getIsEnabledMessageCompanion().getWakelockPlusApiCodec();
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public final Rect IsEnabledMessage(int p0) {
        TextLayoutResult textLayoutResultInvoke = this.FlutterError.invoke();
        if (textLayoutResultInvoke == null) {
            Rect.Companion companion = Rect.INSTANCE;
            return Rect.Companion.ColorUtilsCompanion();
        }
        int length = textLayoutResultInvoke.getIsEnabledMessageCompanion().getWakelockPlusApiCodec().length();
        if (length <= 0) {
            Rect.Companion companion2 = Rect.INSTANCE;
            return Rect.Companion.ColorUtilsCompanion();
        }
        return textLayoutResultInvoke.FlutterError.FlutterError(RangesKt.coerceIn(p0, 0, length - 1));
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public final float ColorUtils(int p0) {
        int iWakelockPlusApiCompanion;
        TextLayoutResult textLayoutResultInvoke = this.FlutterError.invoke();
        if (textLayoutResultInvoke != null && (iWakelockPlusApiCompanion = textLayoutResultInvoke.FlutterError.WakelockPlusApiCompanion(p0)) < textLayoutResultInvoke.FlutterError.getFlutterError()) {
            return textLayoutResultInvoke.FlutterError.WakelockPlusApi(iWakelockPlusApiCompanion);
        }
        return -1.0f;
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public final float ColorUtilsCompanion(int p0) {
        int iWakelockPlusApiCompanion;
        TextLayoutResult textLayoutResultInvoke = this.FlutterError.invoke();
        if (textLayoutResultInvoke != null && (iWakelockPlusApiCompanion = textLayoutResultInvoke.FlutterError.WakelockPlusApiCompanion(p0)) < textLayoutResultInvoke.FlutterError.getFlutterError()) {
            return textLayoutResultInvoke.FlutterError.ToggleMessage(iWakelockPlusApiCompanion);
        }
        return -1.0f;
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public final float IsEnabledMessageCompanion(int p0) {
        int iWakelockPlusApiCompanion;
        TextLayoutResult textLayoutResultInvoke = this.FlutterError.invoke();
        if (textLayoutResultInvoke == null || (iWakelockPlusApiCompanion = textLayoutResultInvoke.FlutterError.WakelockPlusApiCompanion(p0)) >= textLayoutResultInvoke.FlutterError.getFlutterError()) {
            return -1.0f;
        }
        float fWakelockPlusApiCompanionExternalSyntheticLambda0 = textLayoutResultInvoke.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0(iWakelockPlusApiCompanion);
        return ((textLayoutResultInvoke.FlutterError.ToggleMessageCompanion(iWakelockPlusApiCompanion) - fWakelockPlusApiCompanionExternalSyntheticLambda0) / 2.0f) + fWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public final long FlutterError(int p0) {
        TextLayoutResult textLayoutResultInvoke = this.FlutterError.invoke();
        if (textLayoutResultInvoke == null) {
            TextRange.Companion companion = TextRange.INSTANCE;
            return TextRange.Companion.FlutterError();
        }
        int iColorUtils = ColorUtils(textLayoutResultInvoke);
        if (iColorUtils <= 0) {
            TextRange.Companion companion2 = TextRange.INSTANCE;
            return TextRange.Companion.FlutterError();
        }
        int iWakelockPlusApiCompanion = textLayoutResultInvoke.FlutterError.WakelockPlusApiCompanion(RangesKt.coerceIn(p0, 0, iColorUtils - 1));
        return TextRangeKt.FlutterError(textLayoutResultInvoke.FlutterError.Messages_gKt(iWakelockPlusApiCompanion), textLayoutResultInvoke.FlutterError.FlutterError(iWakelockPlusApiCompanion, true));
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    public final int FlutterError() {
        TextLayoutResult textLayoutResultInvoke = this.FlutterError.invoke();
        if (textLayoutResultInvoke == null) {
            return 0;
        }
        return ColorUtils(textLayoutResultInvoke);
    }

    @Override // androidx.compose.foundation.text.selection.Selectable
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final long getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
