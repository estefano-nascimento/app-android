package androidx.compose.animation.core;

import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0081@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0004\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\f\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\f\u0010\n\u0088\u0001\r\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/animation/core/Motion;", "", "", "p0", "FlutterError", "(J)J", "J", "IsEnabledMessage", "", "ColorUtilsCompanion", "(J)F", "ColorUtils", "IsEnabledMessageCompanion", "packedValue"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class Motion {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final long IsEnabledMessage;

    public static long FlutterError(long j) {
        return j;
    }

    public static final float ColorUtilsCompanion(long j) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final float IsEnabledMessageCompanion(long j) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j & KeyboardMap.kValueMask));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Motion) && this.IsEnabledMessage == ((Motion) obj).IsEnabledMessage;
    }

    public final int hashCode() {
        return UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
    }

    public final String toString() {
        long j = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("Motion(packedValue=");
        sb.append(j);
        sb.append(')');
        return sb.toString();
    }
}
