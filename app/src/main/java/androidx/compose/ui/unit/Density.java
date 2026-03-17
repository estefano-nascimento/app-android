package androidx.compose.ui.unit;

import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.TextUnitType;
import kotlin.Metadata;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0007\u001a\u00020\u0003*\u00020\u0006H&ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\n\u001a\u00020\u0002*\u00020\tH&ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0007\u001a\u00020\u0002*\u00020\u0003H&ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\fJ\u0016\u0010\u000f\u001a\u00020\u000e*\u00020\rH&ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\t*\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u000bJ\u0016\u0010\u0004\u001a\u00020\t*\u00020\u0006H&ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\r*\u00020\u000eH&ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0010J\u0016\u0010\u0014\u001a\u00020\u0006*\u00020\tH&ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\t8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0016ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/unit/FontScaling;", "Landroidx/compose/ui/unit/Dp;", "", "ColorUtils", "(F)I", "Landroidx/compose/ui/unit/TextUnit;", "a_", "(J)I", "", "ColorUtilsCompanion", "(F)F", "(I)F", "Landroidx/compose/ui/geometry/Size;", "Landroidx/compose/ui/unit/DpSize;", "c_", "(J)J", "IsEnabledMessageCompanion", "(J)F", "d_", "IsEnabledMessage", "(F)J", "()F", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface Density extends FontScaling {

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    float ColorUtils();

    float ColorUtils(long j);

    int ColorUtils(float f);

    float ColorUtilsCompanion(float f);

    long IsEnabledMessage(float f);

    float IsEnabledMessageCompanion(float f);

    float a_(int i);

    int a_(long j);

    long c_(long j);

    long d_(long j);

    /* JADX INFO: renamed from: androidx.compose.ui.unit.Density$-CC, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    public final /* synthetic */ class CC {
        public static float IsEnabledMessageCompanion(Density density, float f) {
            return f * density.ColorUtils();
        }

        public static int IsEnabledMessage(Density density, float f) {
            float fIsEnabledMessageCompanion = density.IsEnabledMessageCompanion(f);
            if (Float.isInfinite(fIsEnabledMessageCompanion)) {
                return Integer.MAX_VALUE;
            }
            return MathKt.roundToInt(fIsEnabledMessageCompanion);
        }

        public static float IsEnabledMessage(Density density, long j) {
            long jColorUtilsCompanion = TextUnit.ColorUtilsCompanion(j);
            TextUnitType.Companion companion = TextUnitType.INSTANCE;
            if (!TextUnitType.IsEnabledMessage(jColorUtilsCompanion, TextUnitType.Companion.IsEnabledMessage())) {
                throw new IllegalStateException("Only Sp can convert to Px".toString());
            }
            return density.IsEnabledMessageCompanion(density.b_(j));
        }

        public static int FlutterError(Density density, long j) {
            return MathKt.roundToInt(density.ColorUtils(j));
        }

        public static float IsEnabledMessageCompanion(Density density, int i) {
            return Dp.FlutterError(i / density.ColorUtils());
        }

        public static float ColorUtils(Density density, float f) {
            return Dp.FlutterError(f / density.ColorUtils());
        }

        public static long ColorUtilsCompanion(Density density, float f) {
            return density.FlutterError(density.ColorUtilsCompanion(f));
        }

        public static long IsEnabledMessageCompanion(Density density, long j) {
            DpSize.Companion companion = DpSize.INSTANCE;
            if (j != DpSize.Companion.IsEnabledMessage()) {
                return SizeKt.ColorUtils(density.IsEnabledMessageCompanion(DpSize.ColorUtils(j)), density.IsEnabledMessageCompanion(DpSize.IsEnabledMessage(j)));
            }
            Size.Companion companion2 = Size.INSTANCE;
            return Size.Companion.IsEnabledMessage();
        }

        public static long ColorUtils(Density density, long j) {
            Size.Companion companion = Size.INSTANCE;
            if (j != Size.Companion.IsEnabledMessage()) {
                return DpKt.ColorUtils(density.ColorUtilsCompanion(Size.IsEnabledMessage(j)), density.ColorUtilsCompanion(Size.FlutterError(j)));
            }
            DpSize.Companion companion2 = DpSize.INSTANCE;
            return DpSize.Companion.IsEnabledMessage();
        }
    }
}
