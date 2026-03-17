package androidx.compose.ui.unit;

import androidx.compose.ui.unit.Dp;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u000f8Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0010\u001a\u00020\u000f8Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0011\u0088\u0001\u0013\u0092\u0001\u00020\u0002\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/unit/DpOffset;", "", "", "p0", "IsEnabledMessage", "(J)J", "", "IsEnabledMessageCompanion", "(J)I", "", "WakelockPlusApiCompanion", "(J)Ljava/lang/String;", "ColorUtilsCompanion", "J", "ColorUtils", "Landroidx/compose/ui/unit/Dp;", "FlutterError", "(J)F", "Companion", "packedValue"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class DpOffset {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long FlutterError = DpKt.IsEnabledMessageCompanion(Dp.FlutterError(0.0f), Dp.FlutterError(0.0f));
    private static final long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final long ColorUtils;

    public static long IsEnabledMessage(long j) {
        return j;
    }

    public static final boolean IsEnabledMessageCompanion(long j, long j2) {
        return j == j2;
    }

    private /* synthetic */ DpOffset(long j) {
        this.ColorUtils = j;
    }

    public final String toString() {
        return WakelockPlusApiCompanion(this.ColorUtils);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\t\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/unit/DpOffset$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/unit/DpOffset;", "IsEnabledMessageCompanion", "J", "ColorUtilsCompanion", "()J", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static long FlutterError() {
            return DpOffset.FlutterError;
        }

        public static long ColorUtilsCompanion() {
            return DpOffset.IsEnabledMessageCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final float FlutterError(long j) {
        if (j == IsEnabledMessageCompanion) {
            throw new IllegalStateException("DpOffset is unspecified".toString());
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Dp.FlutterError(Float.intBitsToFloat((int) (j >> 32)));
    }

    public static final float ColorUtils(long j) {
        if (j == IsEnabledMessageCompanion) {
            throw new IllegalStateException("DpOffset is unspecified".toString());
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Dp.FlutterError(Float.intBitsToFloat((int) (j & KeyboardMap.kValueMask)));
    }

    public static String WakelockPlusApiCompanion(long j) {
        if (j == Companion.ColorUtilsCompanion()) {
            return "DpOffset.Unspecified";
        }
        StringBuilder sb = new StringBuilder("(");
        sb.append((Object) Dp.ColorUtilsCompanion(FlutterError(j)));
        sb.append(", ");
        sb.append((Object) Dp.ColorUtilsCompanion(ColorUtils(j)));
        sb.append(')');
        return sb.toString();
    }

    static {
        Dp.Companion companion = Dp.INSTANCE;
        float fColorUtils = Dp.Companion.ColorUtils();
        Dp.Companion companion2 = Dp.INSTANCE;
        IsEnabledMessageCompanion = DpKt.IsEnabledMessageCompanion(fColorUtils, Dp.Companion.ColorUtils());
    }

    public final boolean equals(Object obj) {
        return (obj instanceof DpOffset) && this.ColorUtils == ((DpOffset) obj).ColorUtils;
    }

    public final int hashCode() {
        return UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
    }

    public static int IsEnabledMessageCompanion(long j) {
        return UByte$$ExternalSyntheticBackport0.m(j);
    }

    public static final /* synthetic */ DpOffset ColorUtilsCompanion(long j) {
        return new DpOffset(j);
    }
}
