package androidx.compose.ui.input.pointer.util;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.Velocity;
import androidx.compose.ui.unit.VelocityKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000bø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\u0003R\u0019\u0010\f\u001a\u00020\u00068\u0001@\u0001X\u0080\fø\u0001\u0001¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u00020\u00048\u0001@\u0001X\u0080\f¢\u0006\u0006\n\u0004\b\t\u0010\u000fR\u0014\u0010\t\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u000e\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/input/pointer/util/VelocityTracker;", "", "<init>", "()V", "", "p0", "Landroidx/compose/ui/geometry/Offset;", "p1", "", "ColorUtils", "(JJ)V", "Landroidx/compose/ui/unit/Velocity;", "FlutterError", "(J)J", "IsEnabledMessage", "J", "IsEnabledMessageCompanion", "Landroidx/compose/ui/input/pointer/util/VelocityTracker1D;", "Landroidx/compose/ui/input/pointer/util/VelocityTracker1D;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class VelocityTracker {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    long FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final VelocityTracker1D ColorUtils = new VelocityTracker1D(false, null, 3, null);

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final VelocityTracker1D IsEnabledMessage = new VelocityTracker1D(false, null, 3, null);

    public VelocityTracker() {
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        this.FlutterError = Offset.Companion.IsEnabledMessageCompanion();
    }

    public final void ColorUtils(long p0, long p1) {
        VelocityTracker1D velocityTracker1D = this.ColorUtils;
        float fToggleMessage = Offset.ToggleMessage(p1);
        int i = (velocityTracker1D.IsEnabledMessageCompanion + 1) % 20;
        velocityTracker1D.IsEnabledMessageCompanion = i;
        VelocityTrackerKt.ColorUtilsCompanion(velocityTracker1D.WakelockPlusApi, i, p0, fToggleMessage);
        VelocityTracker1D velocityTracker1D2 = this.IsEnabledMessage;
        float fMessages_gKt = Offset.Messages_gKt(p1);
        int i2 = (velocityTracker1D2.IsEnabledMessageCompanion + 1) % 20;
        velocityTracker1D2.IsEnabledMessageCompanion = i2;
        VelocityTrackerKt.ColorUtilsCompanion(velocityTracker1D2.WakelockPlusApi, i2, p0, fMessages_gKt);
    }

    public final long FlutterError(long p0) {
        if (Velocity.IsEnabledMessageCompanion(p0) <= 0.0f || Velocity.IsEnabledMessage(p0) <= 0.0f) {
            StringBuilder sb = new StringBuilder("maximumVelocity should be a positive value. You specified=");
            sb.append((Object) Velocity.ColorUtilsCompanion(p0));
            throw new IllegalStateException(sb.toString().toString());
        }
        return VelocityKt.IsEnabledMessage(this.ColorUtils.ColorUtils(Velocity.IsEnabledMessageCompanion(p0)), this.IsEnabledMessage.ColorUtils(Velocity.IsEnabledMessage(p0)));
    }

    public final void ColorUtils() {
        VelocityTracker1D velocityTracker1D = this.ColorUtils;
        ArraysKt.fill$default(velocityTracker1D.WakelockPlusApi, (Object) null, 0, 0, 6, (Object) null);
        velocityTracker1D.IsEnabledMessageCompanion = 0;
        VelocityTracker1D velocityTracker1D2 = this.IsEnabledMessage;
        ArraysKt.fill$default(velocityTracker1D2.WakelockPlusApi, (Object) null, 0, 0, 6, (Object) null);
        velocityTracker1D2.IsEnabledMessageCompanion = 0;
        this.IsEnabledMessageCompanion = 0L;
    }
}
