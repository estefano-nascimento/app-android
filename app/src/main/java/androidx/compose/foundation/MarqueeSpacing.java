package androidx.compose.foundation;

import androidx.compose.ui.unit.Density;
import kotlin.Metadata;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bæ\u0080\u0001\u0018\u0000 \b2\u00020\u0001:\u0001\bJ#\u0010\u0006\u001a\u00020\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/MarqueeSpacing;", "", "Landroidx/compose/ui/unit/Density;", "", "p0", "p1", "ColorUtilsCompanion", "(Landroidx/compose/ui/unit/Density;II)I", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface MarqueeSpacing {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.ColorUtilsCompanion;

    int ColorUtilsCompanion(Density density, int i, int i2);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/foundation/MarqueeSpacing$Companion;", "", "<init>", "()V", "", "p0", "Landroidx/compose/foundation/MarqueeSpacing;", "IsEnabledMessageCompanion", "()Landroidx/compose/foundation/MarqueeSpacing;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion ColorUtilsCompanion = new Companion();

        private Companion() {
        }

        public static MarqueeSpacing IsEnabledMessageCompanion() {
            final float f = 0.33333334f;
            return new MarqueeSpacing(f) { // from class: androidx.compose.foundation.MarqueeSpacing$Companion$$ExternalSyntheticLambda0
                public final /* synthetic */ float FlutterError = 0.33333334f;

                @Override // androidx.compose.foundation.MarqueeSpacing
                public final int ColorUtilsCompanion(Density density, int i, int i2) {
                    return MathKt.roundToInt(this.FlutterError * i2);
                }
            };
        }
    }
}
