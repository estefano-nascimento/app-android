package androidx.compose.foundation.text.selection;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J2\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text/selection/HandlePositionProvider;", "Landroidx/compose/ui/window/PopupPositionProvider;", "Landroidx/compose/foundation/text/selection/HandleReferencePoint;", "p0", "Landroidx/compose/foundation/text/selection/OffsetProvider;", "p1", "<init>", "(Landroidx/compose/foundation/text/selection/HandleReferencePoint;Landroidx/compose/foundation/text/selection/OffsetProvider;)V", "Landroidx/compose/ui/unit/IntRect;", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/ui/unit/LayoutDirection;", "p2", "p3", "Landroidx/compose/ui/unit/IntOffset;", "ColorUtils", "(Landroidx/compose/ui/unit/IntRect;JLandroidx/compose/ui/unit/LayoutDirection;J)J", "IsEnabledMessage", "Landroidx/compose/foundation/text/selection/HandleReferencePoint;", "FlutterError", "ColorUtilsCompanion", "Landroidx/compose/foundation/text/selection/OffsetProvider;", "Landroidx/compose/ui/geometry/Offset;", "IsEnabledMessageCompanion", "J"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class HandlePositionProvider implements PopupPositionProvider {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final OffsetProvider ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final HandleReferencePoint FlutterError;
    private long IsEnabledMessageCompanion;

    public HandlePositionProvider(HandleReferencePoint handleReferencePoint, OffsetProvider offsetProvider) {
        this.FlutterError = handleReferencePoint;
        this.ColorUtils = offsetProvider;
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        this.IsEnabledMessageCompanion = Offset.Companion.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    public final long ColorUtils(IntRect p0, long p1, LayoutDirection p2, long p3) {
        int iColorUtilsCompanion;
        long jFlutterError = this.ColorUtils.FlutterError();
        if (!OffsetKt.IsEnabledMessage(jFlutterError)) {
            jFlutterError = this.IsEnabledMessageCompanion;
        }
        this.IsEnabledMessageCompanion = jFlutterError;
        int i = WhenMappings.$EnumSwitchMapping$0[this.FlutterError.ordinal()];
        if (i == 1) {
            iColorUtilsCompanion = 0;
        } else if (i == 2) {
            iColorUtilsCompanion = IntSize.ColorUtilsCompanion(p3) / 2;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            iColorUtilsCompanion = IntSize.ColorUtilsCompanion(p3);
        }
        long jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion(MathKt.roundToInt(Offset.ToggleMessage(jFlutterError)), MathKt.roundToInt(Offset.Messages_gKt(jFlutterError)));
        return IntOffsetKt.ColorUtilsCompanion((p0.getColorUtilsCompanion() + IntOffset.ColorUtilsCompanion(jColorUtilsCompanion)) - iColorUtilsCompanion, p0.getColorUtils() + IntOffset.ToggleMessageCompanion(jColorUtilsCompanion));
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HandleReferencePoint.values().length];
            try {
                iArr[HandleReferencePoint.TopLeft.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HandleReferencePoint.TopMiddle.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HandleReferencePoint.TopRight.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
