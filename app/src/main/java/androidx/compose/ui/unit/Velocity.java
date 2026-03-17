package androidx.compose.ui.unit;

import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0007J\u001b\u0010\t\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\bH\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\t\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\t\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0011\u0010\r\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\r\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\u0088\u0001\u0012\u0092\u0001\u00020\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/unit/Velocity;", "", "", "p0", "ColorUtils", "(J)J", "FlutterError", "(JJ)J", "", "ColorUtilsCompanion", "(JF)J", "", "(J)Ljava/lang/String;", "IsEnabledMessageCompanion", "J", "IsEnabledMessage", "(J)F", "Companion", "packedValue"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class Velocity {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final long IsEnabledMessage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long ColorUtilsCompanion = VelocityKt.IsEnabledMessage(0.0f, 0.0f);

    public static long ColorUtils(long j) {
        return j;
    }

    public static final boolean IsEnabledMessage(long j, long j2) {
        return j == j2;
    }

    private /* synthetic */ Velocity(long j) {
        this.IsEnabledMessage = j;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/unit/Velocity$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Velocity;", "ColorUtilsCompanion", "J", "FlutterError", "()J"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static long FlutterError() {
            return Velocity.ColorUtilsCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static String ColorUtilsCompanion(long j) {
        StringBuilder sb = new StringBuilder("(");
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        sb.append(Float.intBitsToFloat((int) (j >> 32)));
        sb.append(", ");
        FloatCompanionObject floatCompanionObject2 = FloatCompanionObject.INSTANCE;
        sb.append(Float.intBitsToFloat((int) (j & KeyboardMap.kValueMask)));
        sb.append(") px/sec");
        return sb.toString();
    }

    public final String toString() {
        return ColorUtilsCompanion(this.IsEnabledMessage);
    }

    public static final float IsEnabledMessageCompanion(long j) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final float IsEnabledMessage(long j) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j & KeyboardMap.kValueMask));
    }

    public static /* synthetic */ long ColorUtils(long j, float f, float f2, int i) {
        if ((i & 1) != 0) {
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
            f = Float.intBitsToFloat((int) (j >> 32));
        }
        if ((i & 2) != 0) {
            FloatCompanionObject floatCompanionObject2 = FloatCompanionObject.INSTANCE;
            f2 = Float.intBitsToFloat((int) (j & KeyboardMap.kValueMask));
        }
        return VelocityKt.IsEnabledMessage(f, f2);
    }

    public static final long FlutterError(long j, long j2) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        FloatCompanionObject floatCompanionObject2 = FloatCompanionObject.INSTANCE;
        float fIntBitsToFloat2 = fIntBitsToFloat - Float.intBitsToFloat((int) (j2 >> 32));
        FloatCompanionObject floatCompanionObject3 = FloatCompanionObject.INSTANCE;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j & KeyboardMap.kValueMask));
        FloatCompanionObject floatCompanionObject4 = FloatCompanionObject.INSTANCE;
        return VelocityKt.IsEnabledMessage(fIntBitsToFloat2, fIntBitsToFloat3 - Float.intBitsToFloat((int) (j2 & KeyboardMap.kValueMask)));
    }

    public static final long ColorUtils(long j, long j2) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        FloatCompanionObject floatCompanionObject2 = FloatCompanionObject.INSTANCE;
        float fIntBitsToFloat2 = fIntBitsToFloat + Float.intBitsToFloat((int) (j2 >> 32));
        FloatCompanionObject floatCompanionObject3 = FloatCompanionObject.INSTANCE;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j & KeyboardMap.kValueMask));
        FloatCompanionObject floatCompanionObject4 = FloatCompanionObject.INSTANCE;
        return VelocityKt.IsEnabledMessage(fIntBitsToFloat2, fIntBitsToFloat3 + Float.intBitsToFloat((int) (j2 & KeyboardMap.kValueMask)));
    }

    public static final long ColorUtilsCompanion(long j, float f) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) * f;
        FloatCompanionObject floatCompanionObject2 = FloatCompanionObject.INSTANCE;
        return VelocityKt.IsEnabledMessage(fIntBitsToFloat, Float.intBitsToFloat((int) (j & KeyboardMap.kValueMask)) * f);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Velocity) && this.IsEnabledMessage == ((Velocity) obj).IsEnabledMessage;
    }

    public final int hashCode() {
        return UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
    }

    public static final /* synthetic */ Velocity FlutterError(long j) {
        return new Velocity(j);
    }
}
