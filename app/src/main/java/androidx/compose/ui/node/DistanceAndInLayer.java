package androidx.compose.ui.node;

import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0083@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0004\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0000H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0007R\u0011\u0010\u000b\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\t\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000f\u0088\u0001\u0010\u0092\u0001\u00020\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/node/DistanceAndInLayer;", "", "", "p0", "IsEnabledMessage", "(J)J", "", "(JJ)I", "", "FlutterError", "(J)F", "IsEnabledMessageCompanion", "", "ColorUtils", "(J)Z", "J", "packedValue"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
final class DistanceAndInLayer {
    private final long IsEnabledMessage;

    public static final boolean ColorUtils(long j) {
        return ((int) (j & KeyboardMap.kValueMask)) != 0;
    }

    public static long IsEnabledMessage(long j) {
        return j;
    }

    public static final float FlutterError(long j) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final int IsEnabledMessage(long j, long j2) {
        boolean z = ((int) (j & KeyboardMap.kValueMask)) != 0;
        if (z != (((int) (KeyboardMap.kValueMask & j2)) != 0)) {
            return z ? -1 : 1;
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        FloatCompanionObject floatCompanionObject2 = FloatCompanionObject.INSTANCE;
        return (int) Math.signum(fIntBitsToFloat - Float.intBitsToFloat((int) (j2 >> 32)));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof DistanceAndInLayer) && this.IsEnabledMessage == ((DistanceAndInLayer) obj).IsEnabledMessage;
    }

    public final int hashCode() {
        return UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
    }

    public final String toString() {
        long j = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("DistanceAndInLayer(packedValue=");
        sb.append(j);
        sb.append(')');
        return sb.toString();
    }
}
