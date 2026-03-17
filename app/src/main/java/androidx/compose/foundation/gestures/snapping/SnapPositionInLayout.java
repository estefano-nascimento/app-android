package androidx.compose.foundation.gestures.snapping;

import androidx.compose.foundation.gestures.snapping.SnapPositionInLayout;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\bæ\u0080\u0001\u0018\u0000 \n2\u00020\u0001:\u0001\nJ7\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/gestures/snapping/SnapPositionInLayout;", "", "", "p0", "p1", "p2", "p3", "p4", "ColorUtils", "(IIIII)I", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface SnapPositionInLayout {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.IsEnabledMessage;

    int ColorUtils(int p0, int p1, int p2, int p3, int p4);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/foundation/gestures/snapping/SnapPositionInLayout$Companion;", "", "<init>", "()V", "Landroidx/compose/foundation/gestures/snapping/SnapPositionInLayout;", "ColorUtilsCompanion", "Landroidx/compose/foundation/gestures/snapping/SnapPositionInLayout;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion IsEnabledMessage = new Companion();

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private static final SnapPositionInLayout IsEnabledMessage = new SnapPositionInLayout() { // from class: androidx.compose.foundation.gestures.snapping.SnapPositionInLayout$Companion$$ExternalSyntheticLambda0
            @Override // androidx.compose.foundation.gestures.snapping.SnapPositionInLayout
            public final int ColorUtils(int i, int i2, int i3, int i4, int i5) {
                return SnapPositionInLayout.Companion.FlutterError(i, i2, i3, i4);
            }
        };

        private Companion() {
        }

        public static /* synthetic */ int FlutterError(int i, int i2, int i3, int i4) {
            return (((i - i3) - i4) / 2) - (i2 / 2);
        }
    }
}
