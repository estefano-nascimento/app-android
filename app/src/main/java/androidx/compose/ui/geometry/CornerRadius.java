package androidx.compose.ui.geometry;

import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0011\u0010\n\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\f\u0010\u0010\u0088\u0001\u0012\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/geometry/CornerRadius;", "", "", "p0", "ColorUtilsCompanion", "(J)J", "", "FlutterError", "(J)I", "", "IsEnabledMessageCompanion", "(J)Ljava/lang/String;", "IsEnabledMessage", "J", "", "ColorUtils", "(J)F", "Companion", "packedValue"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class CornerRadius {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final long ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long ColorUtilsCompanion = ColorUtilsCompanion((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & KeyboardMap.kValueMask));

    public static final boolean ColorUtils(long j, long j2) {
        return j == j2;
    }

    public static long ColorUtilsCompanion(long j) {
        return j;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/geometry/CornerRadius$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/geometry/CornerRadius;", "ColorUtilsCompanion", "J", "IsEnabledMessage", "()J", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static long IsEnabledMessage() {
            return CornerRadius.ColorUtilsCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String toString() {
        return IsEnabledMessageCompanion(this.ColorUtilsCompanion);
    }

    public static final float ColorUtils(long j) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final float IsEnabledMessage(long j) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j & KeyboardMap.kValueMask));
    }

    public static String IsEnabledMessageCompanion(long j) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        FloatCompanionObject floatCompanionObject2 = FloatCompanionObject.INSTANCE;
        int i2 = (int) (j & KeyboardMap.kValueMask);
        if (fIntBitsToFloat == Float.intBitsToFloat(i2)) {
            StringBuilder sb = new StringBuilder("CornerRadius.circular(");
            FloatCompanionObject floatCompanionObject3 = FloatCompanionObject.INSTANCE;
            sb.append(GeometryUtilsKt.IsEnabledMessageCompanion(Float.intBitsToFloat(i)));
            sb.append(')');
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder("CornerRadius.elliptical(");
        FloatCompanionObject floatCompanionObject4 = FloatCompanionObject.INSTANCE;
        sb2.append(GeometryUtilsKt.IsEnabledMessageCompanion(Float.intBitsToFloat(i)));
        sb2.append(", ");
        FloatCompanionObject floatCompanionObject5 = FloatCompanionObject.INSTANCE;
        sb2.append(GeometryUtilsKt.IsEnabledMessageCompanion(Float.intBitsToFloat(i2)));
        sb2.append(')');
        return sb2.toString();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof CornerRadius) && this.ColorUtilsCompanion == ((CornerRadius) obj).ColorUtilsCompanion;
    }

    public final int hashCode() {
        return UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion);
    }

    public static int FlutterError(long j) {
        return UByte$$ExternalSyntheticBackport0.m(j);
    }
}
