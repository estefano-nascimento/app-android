package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.source.ShuffleOrder;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractConcatenatedTimeline extends Timeline {
    private final ShuffleOrder ColorUtils;
    private final int FlutterError;
    private final boolean IsEnabledMessageCompanion;

    protected abstract int ColorUtilsCompanion(int i);

    protected abstract int FlutterError(Object obj);

    protected abstract Object FlutterError(int i);

    protected abstract int IsEnabledMessage(int i);

    protected abstract int IsEnabledMessageCompanion(int i);

    protected abstract Timeline Messages_gKt(int i);

    protected abstract int ToggleMessage(int i);

    public static Object IsEnabledMessageCompanion(Object obj) {
        return ((Pair) obj).first;
    }

    public static Object IsEnabledMessage(Object obj) {
        return ((Pair) obj).second;
    }

    public static Object FlutterError(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    public AbstractConcatenatedTimeline(boolean z, ShuffleOrder shuffleOrder) {
        this.IsEnabledMessageCompanion = z;
        this.ColorUtils = shuffleOrder;
        this.FlutterError = shuffleOrder.FlutterError();
    }

    @Override // androidx.media3.common.Timeline
    public final int FlutterError(int i, int i2, boolean z) {
        if (this.IsEnabledMessageCompanion) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int iColorUtilsCompanion = ColorUtilsCompanion(i);
        int iToggleMessage = ToggleMessage(iColorUtilsCompanion);
        int iFlutterError = Messages_gKt(iColorUtilsCompanion).FlutterError(i - iToggleMessage, i2 != 2 ? i2 : 0, z);
        if (iFlutterError != -1) {
            return iToggleMessage + iFlutterError;
        }
        int iIsEnabledMessage = IsEnabledMessage(iColorUtilsCompanion, z);
        while (iIsEnabledMessage != -1 && Messages_gKt(iIsEnabledMessage).IsEnabledMessage() == 0) {
            iIsEnabledMessage = IsEnabledMessage(iIsEnabledMessage, z);
        }
        if (iIsEnabledMessage != -1) {
            return ToggleMessage(iIsEnabledMessage) + Messages_gKt(iIsEnabledMessage).ColorUtils(z);
        }
        if (i2 == 2) {
            return ColorUtils(z);
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0034, code lost:
    
        r6 = -1;
     */
    @Override // androidx.media3.common.Timeline
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int IsEnabledMessageCompanion(int r6, int r7, boolean r8) {
        /*
            r5 = this;
            boolean r0 = r5.IsEnabledMessageCompanion
            r1 = 0
            r2 = 2
            if (r0 == 0) goto Lb
            r8 = 1
            if (r7 != r8) goto La
            r7 = r2
        La:
            r8 = r1
        Lb:
            int r0 = r5.ColorUtilsCompanion(r6)
            int r3 = r5.ToggleMessage(r0)
            androidx.media3.common.Timeline r4 = r5.Messages_gKt(r0)
            if (r7 != r2) goto L1a
            goto L1b
        L1a:
            r1 = r7
        L1b:
            int r6 = r6 - r3
            int r6 = r4.IsEnabledMessageCompanion(r6, r1, r8)
            r1 = -1
            if (r6 == r1) goto L25
            int r3 = r3 + r6
            return r3
        L25:
            if (r8 == 0) goto L2e
            androidx.media3.exoplayer.source.ShuffleOrder r6 = r5.ColorUtils
            int r6 = r6.IsEnabledMessage(r0)
            goto L34
        L2e:
            if (r0 <= 0) goto L33
            int r6 = r0 + (-1)
            goto L34
        L33:
            r6 = r1
        L34:
            if (r6 == r1) goto L4e
            androidx.media3.common.Timeline r0 = r5.Messages_gKt(r6)
            int r0 = r0.IsEnabledMessage()
            if (r0 != 0) goto L4e
            if (r8 == 0) goto L49
            androidx.media3.exoplayer.source.ShuffleOrder r0 = r5.ColorUtils
            int r6 = r0.IsEnabledMessage(r6)
            goto L34
        L49:
            if (r6 <= 0) goto L33
            int r6 = r6 + (-1)
            goto L34
        L4e:
            if (r6 == r1) goto L5e
            int r7 = r5.ToggleMessage(r6)
            androidx.media3.common.Timeline r6 = r5.Messages_gKt(r6)
            int r6 = r6.IsEnabledMessage(r8)
            int r7 = r7 + r6
            return r7
        L5e:
            if (r7 != r2) goto L65
            int r6 = r5.IsEnabledMessage(r8)
            return r6
        L65:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.AbstractConcatenatedTimeline.IsEnabledMessageCompanion(int, int, boolean):int");
    }

    @Override // androidx.media3.common.Timeline
    public final int IsEnabledMessage(boolean z) {
        int i = this.FlutterError;
        if (i == 0) {
            return -1;
        }
        if (this.IsEnabledMessageCompanion) {
            z = false;
        }
        int iIsEnabledMessage = z ? this.ColorUtils.IsEnabledMessage() : i - 1;
        while (Messages_gKt(iIsEnabledMessage).IsEnabledMessage() == 0) {
            if (z) {
                iIsEnabledMessage = this.ColorUtils.IsEnabledMessage(iIsEnabledMessage);
            } else {
                iIsEnabledMessage = iIsEnabledMessage > 0 ? iIsEnabledMessage - 1 : -1;
            }
            if (iIsEnabledMessage == -1) {
                return -1;
            }
        }
        return ToggleMessage(iIsEnabledMessage) + Messages_gKt(iIsEnabledMessage).IsEnabledMessage(z);
    }

    @Override // androidx.media3.common.Timeline
    public final int ColorUtils(boolean z) {
        if (this.FlutterError == 0) {
            return -1;
        }
        if (this.IsEnabledMessageCompanion) {
            z = false;
        }
        int iColorUtilsCompanion = z ? this.ColorUtils.ColorUtilsCompanion() : 0;
        while (Messages_gKt(iColorUtilsCompanion).IsEnabledMessage() == 0) {
            iColorUtilsCompanion = IsEnabledMessage(iColorUtilsCompanion, z);
            if (iColorUtilsCompanion == -1) {
                return -1;
            }
        }
        return ToggleMessage(iColorUtilsCompanion) + Messages_gKt(iColorUtilsCompanion).ColorUtils(z);
    }

    @Override // androidx.media3.common.Timeline
    public final Timeline.Window IsEnabledMessageCompanion(int i, Timeline.Window window, long j) {
        int iColorUtilsCompanion = ColorUtilsCompanion(i);
        int iToggleMessage = ToggleMessage(iColorUtilsCompanion);
        int iIsEnabledMessage = IsEnabledMessage(iColorUtilsCompanion);
        Messages_gKt(iColorUtilsCompanion).IsEnabledMessageCompanion(i - iToggleMessage, window, j);
        Object objFlutterError = FlutterError(iColorUtilsCompanion);
        if (!Timeline.Window.IsEnabledMessage.equals(window.CoroutineDebuggingKt)) {
            objFlutterError = Pair.create(objFlutterError, window.CoroutineDebuggingKt);
        }
        window.CoroutineDebuggingKt = objFlutterError;
        window.FlutterError += iIsEnabledMessage;
        window.ToggleMessageCompanion += iIsEnabledMessage;
        return window;
    }

    @Override // androidx.media3.common.Timeline
    public final Timeline.Period IsEnabledMessage(int i, Timeline.Period period, boolean z) {
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
        int iToggleMessage = ToggleMessage(iIsEnabledMessageCompanion);
        Messages_gKt(iIsEnabledMessageCompanion).IsEnabledMessage(i - IsEnabledMessage(iIsEnabledMessageCompanion), period, z);
        period.Messages_gKt += iToggleMessage;
        if (z) {
            period.WakelockPlusApi = Pair.create(FlutterError(iIsEnabledMessageCompanion), Assertions.FlutterError(period.WakelockPlusApi));
        }
        return period;
    }

    @Override // androidx.media3.common.Timeline
    public final int ColorUtils(Object obj) {
        int iColorUtils;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int iFlutterError = FlutterError(obj2);
        if (iFlutterError == -1 || (iColorUtils = Messages_gKt(iFlutterError).ColorUtils(obj3)) == -1) {
            return -1;
        }
        return IsEnabledMessage(iFlutterError) + iColorUtils;
    }

    @Override // androidx.media3.common.Timeline
    public final Object ColorUtils(int i) {
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
        return Pair.create(FlutterError(iIsEnabledMessageCompanion), Messages_gKt(iIsEnabledMessageCompanion).ColorUtils(i - IsEnabledMessage(iIsEnabledMessageCompanion)));
    }

    private int IsEnabledMessage(int i, boolean z) {
        if (z) {
            return this.ColorUtils.ColorUtilsCompanion(i);
        }
        if (i < this.FlutterError - 1) {
            return i + 1;
        }
        return -1;
    }

    @Override // androidx.media3.common.Timeline
    public final Timeline.Period ColorUtils(Object obj, Timeline.Period period) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int iFlutterError = FlutterError(obj2);
        int iToggleMessage = ToggleMessage(iFlutterError);
        Messages_gKt(iFlutterError).ColorUtils(obj3, period);
        period.Messages_gKt += iToggleMessage;
        period.WakelockPlusApi = obj;
        return period;
    }
}
