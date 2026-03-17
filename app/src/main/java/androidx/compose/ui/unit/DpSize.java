package androidx.compose.ui.unit;

import androidx.compose.ui.unit.Dp;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\t8Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000b\u0088\u0001\u0010\u0092\u0001\u00020\u0002\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/unit/DpSize;", "", "", "p0", "ColorUtilsCompanion", "(J)J", "", "FlutterError", "(J)I", "Landroidx/compose/ui/unit/Dp;", "IsEnabledMessage", "(J)F", "IsEnabledMessageCompanion", "J", "ColorUtils", "Companion", "packedValue"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class DpSize {
    private static final long FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final long ColorUtils;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long ColorUtilsCompanion = DpKt.ColorUtils(Dp.FlutterError(0.0f), Dp.FlutterError(0.0f));

    public static long ColorUtilsCompanion(long j) {
        return j;
    }

    public static final boolean IsEnabledMessage(long j, long j2) {
        return j == j2;
    }

    private /* synthetic */ DpSize(long j) {
        this.ColorUtils = j;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/unit/DpSize$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/unit/DpSize;", "FlutterError", "J", "IsEnabledMessage", "()J", "ColorUtilsCompanion", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static long IsEnabledMessageCompanion() {
            return DpSize.ColorUtilsCompanion;
        }

        public static long IsEnabledMessage() {
            return DpSize.FlutterError;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final float ColorUtils(long j) {
        if (j == FlutterError) {
            throw new IllegalStateException("DpSize is unspecified".toString());
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Dp.FlutterError(Float.intBitsToFloat((int) (j >> 32)));
    }

    public static final float IsEnabledMessage(long j) {
        if (j == FlutterError) {
            throw new IllegalStateException("DpSize is unspecified".toString());
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Dp.FlutterError(Float.intBitsToFloat((int) (j & KeyboardMap.kValueMask)));
    }

    static {
        Dp.Companion companion = Dp.INSTANCE;
        float fColorUtils = Dp.Companion.ColorUtils();
        Dp.Companion companion2 = Dp.INSTANCE;
        FlutterError = DpKt.ColorUtils(fColorUtils, Dp.Companion.ColorUtils());
    }

    public final boolean equals(Object obj) {
        return (obj instanceof DpSize) && this.ColorUtils == ((DpSize) obj).ColorUtils;
    }

    public final int hashCode() {
        return UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
    }

    public final String toString() {
        long j = this.ColorUtils;
        if (j == Companion.IsEnabledMessage()) {
            return "DpSize.Unspecified";
        }
        StringBuilder sb = new StringBuilder();
        sb.append((Object) Dp.ColorUtilsCompanion(ColorUtils(j)));
        sb.append(" x ");
        sb.append((Object) Dp.ColorUtilsCompanion(IsEnabledMessage(j)));
        return sb.toString();
    }

    public static int FlutterError(long j) {
        return UByte$$ExternalSyntheticBackport0.m(j);
    }

    public static final /* synthetic */ DpSize IsEnabledMessageCompanion(long j) {
        return new DpSize(j);
    }
}
