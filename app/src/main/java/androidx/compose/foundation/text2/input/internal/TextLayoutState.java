package androidx.compose.foundation.text2.input.internal;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\"\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\b\b\u0002\u00101\u001a\u000202ø\u0001\u0000¢\u0006\u0004\b3\u00104J\u0018\u00105\u001a\u0002022\u0006\u00106\u001a\u000200ø\u0001\u0000¢\u0006\u0004\b7\u00108J0\u00109\u001a\u00020\u00132\u0006\u0010:\u001a\u00020!2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@ø\u0001\u0000¢\u0006\u0004\bA\u0010BJ&\u0010C\u001a\u00020#2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u0002022\u0006\u0010I\u001a\u000202J\u0016\u0010J\u001a\u000200*\u000200H\u0002ø\u0001\u0000¢\u0006\u0004\bK\u0010LR/\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR/\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\r\u0010\u0007\"\u0004\b\u000e\u0010\tR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u00138FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R1\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00188F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001e\u0010\u000b\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR;\u0010\u001f\u001a#\u0012\u0004\u0012\u00020!\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\"\u0012\u0004\u0012\u00020#\u0018\u00010 ¢\u0006\u0002\b$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R/\u0010)\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010\u000b\u001a\u0004\b*\u0010\u0007\"\u0004\b+\u0010\t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006M"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextLayoutState;", "", "()V", "<set-?>", "Landroidx/compose/ui/layout/LayoutCoordinates;", "coreNodeCoordinates", "getCoreNodeCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "setCoreNodeCoordinates", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "coreNodeCoordinates$delegate", "Landroidx/compose/runtime/MutableState;", "decoratorNodeCoordinates", "getDecoratorNodeCoordinates", "setDecoratorNodeCoordinates", "decoratorNodeCoordinates$delegate", "layoutCache", "Landroidx/compose/foundation/text2/input/internal/TextFieldLayoutStateCache;", "layoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "getLayoutResult", "()Landroidx/compose/ui/text/TextLayoutResult;", "layoutResult$delegate", "Landroidx/compose/foundation/text2/input/internal/TextFieldLayoutStateCache;", "Landroidx/compose/ui/unit/Dp;", "minHeightForSingleLineField", "getMinHeightForSingleLineField-D9Ej5fM", "()F", "setMinHeightForSingleLineField-0680j_4", "(F)V", "minHeightForSingleLineField$delegate", "onTextLayout", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/Density;", "Lkotlin/Function0;", "", "Lkotlin/ExtensionFunctionType;", "getOnTextLayout", "()Lkotlin/jvm/functions/Function2;", "setOnTextLayout", "(Lkotlin/jvm/functions/Function2;)V", "textLayoutNodeCoordinates", "getTextLayoutNodeCoordinates", "setTextLayoutNodeCoordinates", "textLayoutNodeCoordinates$delegate", "getOffsetForPosition", "", "position", "Landroidx/compose/ui/geometry/Offset;", "coerceInVisibleBounds", "", "getOffsetForPosition-3MmeM6k", "(JZ)I", "isPositionOnText", "offset", "isPositionOnText-k-4lQ0M", "(J)Z", "layoutWithNewMeasureInputs", "density", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "layoutWithNewMeasureInputs--hBUhpc", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/text/font/FontFamily$Resolver;J)Landroidx/compose/ui/text/TextLayoutResult;", "updateNonMeasureInputs", "textFieldState", "Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "singleLine", "softWrap", "coercedInVisibleBoundsOfInputText", "coercedInVisibleBoundsOfInputText-MK-Hz9U", "(J)J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextLayoutState {
    TextFieldLayoutStateCache ColorUtils;
    Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> ColorUtilsCompanion;
    private final MutableState FlutterError;
    private final MutableState IsEnabledMessage;
    private final TextFieldLayoutStateCache IsEnabledMessageCompanion;
    private final MutableState Messages_gKt;
    private final MutableState ToggleMessageCompanion;

    public TextLayoutState() {
        TextFieldLayoutStateCache textFieldLayoutStateCache = new TextFieldLayoutStateCache();
        this.ColorUtils = textFieldLayoutStateCache;
        this.IsEnabledMessageCompanion = textFieldLayoutStateCache;
        this.Messages_gKt = SnapshotStateKt.IsEnabledMessageCompanion((Object) null, (SnapshotMutationPolicy<Object>) SnapshotStateKt.IsEnabledMessageCompanion());
        this.FlutterError = SnapshotStateKt.IsEnabledMessageCompanion((Object) null, (SnapshotMutationPolicy<Object>) SnapshotStateKt.IsEnabledMessageCompanion());
        this.IsEnabledMessage = SnapshotStateKt.IsEnabledMessageCompanion((Object) null, (SnapshotMutationPolicy<Object>) SnapshotStateKt.IsEnabledMessageCompanion());
        this.ToggleMessageCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Dp.IsEnabledMessageCompanion(Dp.FlutterError(0.0f)), null, 2, null);
    }

    public final TextLayoutResult IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion.getIsEnabledMessage();
    }

    public final LayoutCoordinates IsEnabledMessage() {
        return (LayoutCoordinates) this.Messages_gKt.getIsEnabledMessage();
    }

    public final LayoutCoordinates ColorUtils() {
        return (LayoutCoordinates) this.FlutterError.getIsEnabledMessage();
    }

    public final LayoutCoordinates FlutterError() {
        return (LayoutCoordinates) this.IsEnabledMessage.getIsEnabledMessage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float ColorUtilsCompanion() {
        return ((Dp) this.ToggleMessageCompanion.getIsEnabledMessage()).FlutterError;
    }

    public final void FlutterError(float f) {
        this.ToggleMessageCompanion.IsEnabledMessage(Dp.IsEnabledMessageCompanion(f));
    }

    public final int IsEnabledMessage(long j, boolean z) {
        TextLayoutResult textLayoutResultIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (textLayoutResultIsEnabledMessageCompanion == null) {
            return -1;
        }
        if (z) {
            j = IsEnabledMessageCompanion(j);
        }
        return textLayoutResultIsEnabledMessageCompanion.FlutterError.FlutterError(TextLayoutStateKt.IsEnabledMessageCompanion(this, j));
    }

    public final boolean ColorUtils(long j) {
        TextLayoutResult textLayoutResultIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (textLayoutResultIsEnabledMessageCompanion == null) {
            return false;
        }
        long jIsEnabledMessageCompanion = TextLayoutStateKt.IsEnabledMessageCompanion(this, IsEnabledMessageCompanion(j));
        int iColorUtils = textLayoutResultIsEnabledMessageCompanion.FlutterError.ColorUtils(Offset.Messages_gKt(jIsEnabledMessageCompanion));
        return Offset.ToggleMessage(jIsEnabledMessageCompanion) >= textLayoutResultIsEnabledMessageCompanion.FlutterError.WakelockPlusApi(iColorUtils) && Offset.ToggleMessage(jIsEnabledMessageCompanion) <= textLayoutResultIsEnabledMessageCompanion.FlutterError.ToggleMessage(iColorUtils);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final long IsEnabledMessageCompanion(long r3) {
        /*
            r2 = this;
            androidx.compose.ui.layout.LayoutCoordinates r0 = r2.IsEnabledMessage()
            if (r0 == 0) goto L21
            boolean r1 = r0.Messages_gKt()
            if (r1 == 0) goto L19
            androidx.compose.ui.layout.LayoutCoordinates r1 = r2.FlutterError()
            if (r1 == 0) goto L17
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.layout.LayoutCoordinates.CC.ColorUtils(r1, r0)
            goto L1f
        L17:
            r0 = 0
            goto L1f
        L19:
            androidx.compose.ui.geometry.Rect$Companion r0 = androidx.compose.ui.geometry.Rect.INSTANCE
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.geometry.Rect.Companion.ColorUtilsCompanion()
        L1f:
            if (r0 != 0) goto L27
        L21:
            androidx.compose.ui.geometry.Rect$Companion r0 = androidx.compose.ui.geometry.Rect.INSTANCE
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.geometry.Rect.Companion.ColorUtilsCompanion()
        L27:
            long r3 = androidx.compose.foundation.text2.input.internal.TextLayoutStateKt.ColorUtils(r3, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text2.input.internal.TextLayoutState.IsEnabledMessageCompanion(long):long");
    }

    public final void IsEnabledMessage(LayoutCoordinates layoutCoordinates) {
        this.Messages_gKt.IsEnabledMessage(layoutCoordinates);
    }

    public final void IsEnabledMessageCompanion(LayoutCoordinates layoutCoordinates) {
        this.FlutterError.IsEnabledMessage(layoutCoordinates);
    }

    public final void ColorUtilsCompanion(LayoutCoordinates layoutCoordinates) {
        this.IsEnabledMessage.IsEnabledMessage(layoutCoordinates);
    }
}
