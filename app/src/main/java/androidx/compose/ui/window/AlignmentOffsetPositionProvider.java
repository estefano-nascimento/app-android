package androidx.compose.ui.window;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J2\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00048\u0006ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/window/AlignmentOffsetPositionProvider;", "Landroidx/compose/ui/window/PopupPositionProvider;", "Landroidx/compose/ui/Alignment;", "p0", "Landroidx/compose/ui/unit/IntOffset;", "p1", "<init>", "(Landroidx/compose/ui/Alignment;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/IntRect;", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/ui/unit/LayoutDirection;", "p2", "p3", "ColorUtils", "(Landroidx/compose/ui/unit/IntRect;JLandroidx/compose/ui/unit/LayoutDirection;J)J", "Landroidx/compose/ui/Alignment;", "ColorUtilsCompanion", "J", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AlignmentOffsetPositionProvider implements PopupPositionProvider {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Alignment ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final long FlutterError;

    private AlignmentOffsetPositionProvider(Alignment alignment, long j) {
        this.ColorUtilsCompanion = alignment;
        this.FlutterError = j;
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    public final long ColorUtils(IntRect p0, long p1, LayoutDirection p2, long p3) {
        Alignment alignment = this.ColorUtilsCompanion;
        IntSize.Companion companion = IntSize.INSTANCE;
        long jFlutterError = alignment.FlutterError(IntSize.Companion.IsEnabledMessage(), IntSizeKt.FlutterError(p0.IsEnabledMessage - p0.ColorUtilsCompanion, p0.IsEnabledMessageCompanion - p0.ColorUtils), p2);
        Alignment alignment2 = this.ColorUtilsCompanion;
        IntSize.Companion companion2 = IntSize.INSTANCE;
        long jFlutterError2 = alignment2.FlutterError(IntSize.Companion.IsEnabledMessage(), p3, p2);
        long jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion(-IntOffset.ColorUtilsCompanion(jFlutterError2), -IntOffset.ToggleMessageCompanion(jFlutterError2));
        long jColorUtilsCompanion2 = IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(this.FlutterError) * (p2 == LayoutDirection.Ltr ? 1 : -1), IntOffset.ToggleMessageCompanion(this.FlutterError));
        long jColorUtilsCompanion3 = IntOffsetKt.ColorUtilsCompanion(p0.ColorUtilsCompanion, p0.ColorUtils);
        long jColorUtilsCompanion4 = IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(jColorUtilsCompanion3) + IntOffset.ColorUtilsCompanion(jFlutterError), IntOffset.ToggleMessageCompanion(jColorUtilsCompanion3) + IntOffset.ToggleMessageCompanion(jFlutterError));
        long jColorUtilsCompanion5 = IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(jColorUtilsCompanion4) + IntOffset.ColorUtilsCompanion(jColorUtilsCompanion), IntOffset.ToggleMessageCompanion(jColorUtilsCompanion4) + IntOffset.ToggleMessageCompanion(jColorUtilsCompanion));
        return IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(jColorUtilsCompanion5) + IntOffset.ColorUtilsCompanion(jColorUtilsCompanion2), IntOffset.ToggleMessageCompanion(jColorUtilsCompanion5) + IntOffset.ToggleMessageCompanion(jColorUtilsCompanion2));
    }

    public /* synthetic */ AlignmentOffsetPositionProvider(Alignment alignment, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(alignment, j);
    }
}
