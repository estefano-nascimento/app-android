package androidx.compose.material3;

import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0081@\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\tR\u0011\u0010\u0007\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\b\u0088\u0001\r\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/material3/SliderRange;", "", "", "p0", "FlutterError", "(J)J", "", "ColorUtilsCompanion", "(J)F", "J", "IsEnabledMessageCompanion", "ColorUtils", "Companion", "packedValue"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class SliderRange {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long IsEnabledMessage = SliderKt.ColorUtilsCompanion(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final long IsEnabledMessageCompanion;

    public static long FlutterError(long j) {
        return j;
    }

    public static final boolean IsEnabledMessage(long j, long j2) {
        return j == j2;
    }

    private /* synthetic */ SliderRange(long j) {
        this.IsEnabledMessageCompanion = j;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/SliderRange$Companion;", "", "<init>", "()V", "Landroidx/compose/material3/SliderRange;", "IsEnabledMessage", "J", "ColorUtilsCompanion", "()J", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static long ColorUtilsCompanion() {
            return SliderRange.IsEnabledMessage;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final float ColorUtils(long j) {
        if (j == IsEnabledMessage) {
            throw new IllegalStateException("SliderRange is unspecified".toString());
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final float ColorUtilsCompanion(long j) {
        if (j == IsEnabledMessage) {
            throw new IllegalStateException("SliderRange is unspecified".toString());
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j & KeyboardMap.kValueMask));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof SliderRange) && this.IsEnabledMessageCompanion == ((SliderRange) obj).IsEnabledMessageCompanion;
    }

    public final int hashCode() {
        return UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion);
    }

    public final String toString() {
        long j = this.IsEnabledMessageCompanion;
        if (!SliderKt.FlutterError(j)) {
            return "FloatRange.Unspecified";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(ColorUtils(j));
        sb.append("..");
        sb.append(ColorUtilsCompanion(j));
        return sb.toString();
    }

    public static final /* synthetic */ SliderRange IsEnabledMessage(long j) {
        return new SliderRange(j);
    }
}
