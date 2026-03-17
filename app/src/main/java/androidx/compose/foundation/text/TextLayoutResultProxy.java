package androidx.compose.foundation.text;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.TextLayoutResult;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017J\"\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u0014ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001aø\u0001\u0000¢\u0006\u0004\b \u0010!J\u001a\u0010\"\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001aH\u0000ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u001a\u0010%\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001aH\u0000ø\u0001\u0000¢\u0006\u0004\b&\u0010$J\u0016\u0010'\u001a\u00020\u001a*\u00020\u001aH\u0002ø\u0001\u0000¢\u0006\u0004\b(\u0010$R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006)"}, d2 = {"Landroidx/compose/foundation/text/TextLayoutResultProxy;", "", "value", "Landroidx/compose/ui/text/TextLayoutResult;", "(Landroidx/compose/ui/text/TextLayoutResult;)V", "decorationBoxCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "getDecorationBoxCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "setDecorationBoxCoordinates", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "innerTextFieldCoordinates", "getInnerTextFieldCoordinates", "setInnerTextFieldCoordinates", "getValue", "()Landroidx/compose/ui/text/TextLayoutResult;", "getLineEnd", "", "lineIndex", "visibleEnd", "", "getLineForVerticalPosition", "vertical", "", "getOffsetForPosition", "position", "Landroidx/compose/ui/geometry/Offset;", "coerceInVisibleBounds", "getOffsetForPosition-3MmeM6k", "(JZ)I", "isPositionOnText", "offset", "isPositionOnText-k-4lQ0M", "(J)Z", "translateDecorationToInnerCoordinates", "translateDecorationToInnerCoordinates-MK-Hz9U$foundation_release", "(J)J", "translateInnerToDecorationCoordinates", "translateInnerToDecorationCoordinates-MK-Hz9U$foundation_release", "coercedInVisibleBoundsOfInputText", "coercedInVisibleBoundsOfInputText-MK-Hz9U", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextLayoutResultProxy {
    private final TextLayoutResult ColorUtilsCompanion;
    public LayoutCoordinates FlutterError;
    public LayoutCoordinates IsEnabledMessageCompanion;

    public TextLayoutResultProxy(TextLayoutResult textLayoutResult) {
        this.ColorUtilsCompanion = textLayoutResult;
    }

    public final int IsEnabledMessage(long j, boolean z) {
        if (z) {
            j = ColorUtils(j);
        }
        return this.ColorUtilsCompanion.FlutterError.FlutterError(IsEnabledMessage(j));
    }

    public final boolean IsEnabledMessageCompanion(long j) {
        long jIsEnabledMessage = IsEnabledMessage(ColorUtils(j));
        int iColorUtils = this.ColorUtilsCompanion.FlutterError.ColorUtils(Offset.Messages_gKt(jIsEnabledMessage));
        return Offset.ToggleMessage(jIsEnabledMessage) >= this.ColorUtilsCompanion.FlutterError.WakelockPlusApi(iColorUtils) && Offset.ToggleMessage(jIsEnabledMessage) <= this.ColorUtilsCompanion.FlutterError.ToggleMessage(iColorUtils);
    }

    public final long IsEnabledMessage(long j) {
        LayoutCoordinates layoutCoordinates;
        LayoutCoordinates layoutCoordinates2 = this.FlutterError;
        if (layoutCoordinates2 == null) {
            return j;
        }
        if (!layoutCoordinates2.Messages_gKt()) {
            layoutCoordinates2 = null;
        }
        if (layoutCoordinates2 == null || (layoutCoordinates = this.IsEnabledMessageCompanion) == null) {
            return j;
        }
        LayoutCoordinates layoutCoordinates3 = layoutCoordinates.Messages_gKt() ? layoutCoordinates : null;
        return layoutCoordinates3 == null ? j : layoutCoordinates2.IsEnabledMessage(layoutCoordinates3, j);
    }

    public final long ColorUtilsCompanion(long j) {
        LayoutCoordinates layoutCoordinates;
        LayoutCoordinates layoutCoordinates2 = this.FlutterError;
        if (layoutCoordinates2 == null) {
            return j;
        }
        if (!layoutCoordinates2.Messages_gKt()) {
            layoutCoordinates2 = null;
        }
        if (layoutCoordinates2 == null || (layoutCoordinates = this.IsEnabledMessageCompanion) == null) {
            return j;
        }
        LayoutCoordinates layoutCoordinates3 = layoutCoordinates.Messages_gKt() ? layoutCoordinates : null;
        return layoutCoordinates3 == null ? j : layoutCoordinates3.IsEnabledMessage(layoutCoordinates2, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final long ColorUtils(long r3) {
        /*
            r2 = this;
            androidx.compose.ui.layout.LayoutCoordinates r0 = r2.FlutterError
            if (r0 == 0) goto L1d
            boolean r1 = r0.Messages_gKt()
            if (r1 == 0) goto L15
            androidx.compose.ui.layout.LayoutCoordinates r1 = r2.IsEnabledMessageCompanion
            if (r1 == 0) goto L13
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.layout.LayoutCoordinates.CC.ColorUtils(r1, r0)
            goto L1b
        L13:
            r0 = 0
            goto L1b
        L15:
            androidx.compose.ui.geometry.Rect$Companion r0 = androidx.compose.ui.geometry.Rect.INSTANCE
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.geometry.Rect.Companion.ColorUtilsCompanion()
        L1b:
            if (r0 != 0) goto L23
        L1d:
            androidx.compose.ui.geometry.Rect$Companion r0 = androidx.compose.ui.geometry.Rect.INSTANCE
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.geometry.Rect.Companion.ColorUtilsCompanion()
        L23:
            long r3 = androidx.compose.foundation.text.TextLayoutResultProxyKt.ColorUtilsCompanion(r3, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.TextLayoutResultProxy.ColorUtils(long):long");
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final TextLayoutResult getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
