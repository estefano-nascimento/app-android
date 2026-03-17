package androidx.compose.ui.layout;

import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0087@\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0011\u0010\u000b\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\t\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u0006\u0010\n\u0088\u0001\r\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/layout/ScaleFactor;", "", "", "p0", "ColorUtils", "(J)J", "IsEnabledMessage", "J", "", "ColorUtilsCompanion", "(J)F", "FlutterError", "Companion", "packedValue"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class ScaleFactor {
    private static final long FlutterError = ScaleFactorKt.ColorUtilsCompanion(Float.NaN, Float.NaN);
    private final long IsEnabledMessage;

    public static long ColorUtils(long j) {
        return j;
    }

    public static final float ColorUtilsCompanion(long j) {
        if (j == FlutterError) {
            throw new IllegalStateException("ScaleFactor is unspecified".toString());
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final float IsEnabledMessage(long j) {
        if (j == FlutterError) {
            throw new IllegalStateException("ScaleFactor is unspecified".toString());
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j & KeyboardMap.kValueMask));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ScaleFactor) && this.IsEnabledMessage == ((ScaleFactor) obj).IsEnabledMessage;
    }

    public final int hashCode() {
        return UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
    }

    public final String toString() {
        long j = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("ScaleFactor(");
        sb.append(ScaleFactorKt.IsEnabledMessage(ColorUtilsCompanion(j)));
        sb.append(", ");
        sb.append(ScaleFactorKt.IsEnabledMessage(IsEnabledMessage(j)));
        sb.append(')');
        return sb.toString();
    }
}
