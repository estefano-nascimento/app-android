package androidx.compose.ui.input.rotary;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0018\u001a\u00020\u00078\u0006¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0013\u001a\u00020\u00058\u0006¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u001a\u0010\u0014"}, d2 = {"Landroidx/compose/ui/input/rotary/RotaryScrollEvent;", "", "", "p0", "p1", "", "p2", "", "p3", "<init>", "(FFJI)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessage", "ColorUtilsCompanion", "I", "IsEnabledMessageCompanion", "J", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RotaryScrollEvent {
    private final float ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final float IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final long FlutterError;

    public RotaryScrollEvent(float f, float f2, long j, int i) {
        this.ColorUtils = f;
        this.IsEnabledMessage = f2;
        this.FlutterError = j;
        this.IsEnabledMessageCompanion = i;
    }

    public final boolean equals(Object p0) {
        if (p0 instanceof RotaryScrollEvent) {
            RotaryScrollEvent rotaryScrollEvent = (RotaryScrollEvent) p0;
            if (rotaryScrollEvent.ColorUtils == this.ColorUtils && rotaryScrollEvent.IsEnabledMessage == this.IsEnabledMessage && rotaryScrollEvent.FlutterError == this.FlutterError && rotaryScrollEvent.IsEnabledMessageCompanion == this.IsEnabledMessageCompanion) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iFloatToIntBits = Float.floatToIntBits(this.ColorUtils);
        return (((((iFloatToIntBits * 31) + Float.floatToIntBits(this.IsEnabledMessage)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.FlutterError)) * 31) + this.IsEnabledMessageCompanion;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RotaryScrollEvent(verticalScrollPixels=");
        sb.append(this.ColorUtils);
        sb.append(",horizontalScrollPixels=");
        sb.append(this.IsEnabledMessage);
        sb.append(",uptimeMillis=");
        sb.append(this.FlutterError);
        sb.append(",deviceId=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(')');
        return sb.toString();
    }
}
