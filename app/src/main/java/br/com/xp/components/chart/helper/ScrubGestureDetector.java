package br.com.xp.components.chart.helper;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 $2\u00020\u0001:\u0002%$B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0019\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001aR\u0016\u0010\u0014\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\""}, d2 = {"Lbr/com/xp/components/chart/helper/ScrubGestureDetector;", "Landroid/view/View$OnTouchListener;", "Lbr/com/xp/components/chart/helper/ScrubGestureDetector$ScrubListener;", "p0", "Landroid/os/Handler;", "p1", "", "p2", "", "p3", "<init>", "(Lbr/com/xp/components/chart/helper/ScrubGestureDetector$ScrubListener;Landroid/os/Handler;FJ)V", "", "", "ColorUtils", "(Z)V", "Landroid/view/View;", "Landroid/view/MotionEvent;", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "WakelockPlusApi", "Lbr/com/xp/components/chart/helper/ScrubGestureDetector$ScrubListener;", "FlutterError", "Landroid/os/Handler;", "IsEnabledMessage", "WakelockPlusApiCompanion", CoreConstants.Wrapper.Type.FLUTTER, "ToggleMessage", "J", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Z", "Ljava/lang/Runnable;", "Messages_gKt", "Ljava/lang/Runnable;", "ToggleMessageCompanion", "Companion", "ScrubListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ScrubGestureDetector implements View.OnTouchListener {
    private static int ArtificialStackFrames = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long IsEnabledMessage = 250;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private float WakelockPlusApiCompanion;
    private boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Handler IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private float WakelockPlusApi;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Runnable ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final ScrubListener ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final float FlutterError;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0005H&¢\u0006\u0004\b\n\u0010\t"}, d2 = {"Lbr/com/xp/components/chart/helper/ScrubGestureDetector$ScrubListener;", "", "", "p0", "p1", "", "FlutterError", "(F)V", "IsEnabledMessage", "()V", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface ScrubListener {
        void ColorUtils();

        void FlutterError(float f);

        void IsEnabledMessage();
    }

    private ScrubGestureDetector(ScrubListener scrubListener, Handler handler, float f, long j) {
        Intrinsics.checkNotNullParameter(scrubListener, "");
        Intrinsics.checkNotNullParameter(handler, "");
        this.ColorUtils = scrubListener;
        this.IsEnabledMessage = handler;
        this.FlutterError = f;
        this.IsEnabledMessageCompanion = j;
        this.ToggleMessageCompanion = new Runnable() { // from class: br.com.xp.components.chart.helper.ScrubGestureDetector$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // java.lang.Runnable
            public final void run() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 9;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                ScrubGestureDetector.m128$r8$lambda$_ORIrbPQPFIiV_LUO9VE50opPI(this.ColorUtils);
                int i4 = IsEnabledMessage + 49;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        };
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ScrubGestureDetector(ScrubListener scrubListener, Handler handler, float f, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        long j2;
        if ((i & 8) != 0) {
            int i2 = ToggleMessageCompanion;
            int i3 = i2 + 7;
            ArtificialStackFrames = i3 % 128;
            int i4 = i3 % 2;
            long j3 = IsEnabledMessage;
            int i5 = i2 + 35;
            ArtificialStackFrames = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            j2 = j3;
        } else {
            j2 = j;
        }
        this(scrubListener, handler, f, j2);
    }

    private static final void IsEnabledMessageCompanion(ScrubGestureDetector scrubGestureDetector) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 123;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(scrubGestureDetector, "");
            ScrubListener scrubListener = scrubGestureDetector.ColorUtils;
            float f = scrubGestureDetector.WakelockPlusApiCompanion;
            float f2 = scrubGestureDetector.WakelockPlusApi;
            scrubListener.FlutterError(f);
            int i3 = 3 / 0;
        } else {
            Intrinsics.checkNotNullParameter(scrubGestureDetector, "");
            ScrubListener scrubListener2 = scrubGestureDetector.ColorUtils;
            float f3 = scrubGestureDetector.WakelockPlusApiCompanion;
            float f4 = scrubGestureDetector.WakelockPlusApi;
            scrubListener2.FlutterError(f3);
        }
        int i4 = ArtificialStackFrames + 111;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 75 / 0;
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View p0, MotionEvent p1) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 81;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (!this.ColorUtilsCompanion) {
            return false;
        }
        float x2 = p1.getX();
        float y = p1.getY();
        int actionMasked = p1.getActionMasked();
        if (actionMasked == 0) {
            this.WakelockPlusApiCompanion = x2;
            this.WakelockPlusApi = y;
            this.ColorUtils.ColorUtils();
            this.IsEnabledMessage.postDelayed(this.ToggleMessageCompanion, this.IsEnabledMessageCompanion);
            return true;
        }
        int i3 = ToggleMessageCompanion + 33;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0 ? actionMasked != 1 : actionMasked != 1) {
            if (actionMasked == 2) {
                float eventTime = p1.getEventTime() - p1.getDownTime();
                float f = this.IsEnabledMessageCompanion;
                if (eventTime <= f) {
                    this.ColorUtils.ColorUtils();
                } else if (eventTime >= f) {
                    this.IsEnabledMessage.removeCallbacks(this.ToggleMessageCompanion);
                    this.ColorUtils.FlutterError(x2);
                } else {
                    float f2 = this.WakelockPlusApiCompanion;
                    float f3 = this.WakelockPlusApi;
                    float f4 = this.FlutterError;
                    if (x2 - f2 >= f4 || y - f3 >= f4) {
                        this.IsEnabledMessage.removeCallbacks(this.ToggleMessageCompanion);
                        return false;
                    }
                }
                return true;
            }
            if (actionMasked != 3) {
                return false;
            }
        }
        this.IsEnabledMessage.removeCallbacks(this.ToggleMessageCompanion);
        this.ColorUtils.IsEnabledMessage();
        return true;
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xp/components/chart/helper/ScrubGestureDetector$Companion;", "", "<init>", "()V", "", "IsEnabledMessage", "J", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void ColorUtils(boolean p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 65;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        this.ColorUtilsCompanion = p0;
        int i5 = i3 + 29;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
    }

    static {
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 69;
        WakelockPlusApiCodec = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$_ORIrbPQPF-IiV_LUO9VE50opPI, reason: not valid java name */
    public static /* synthetic */ void m128$r8$lambda$_ORIrbPQPFIiV_LUO9VE50opPI(ScrubGestureDetector scrubGestureDetector) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 63;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(scrubGestureDetector);
        int i4 = ToggleMessageCompanion + 87;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 29 / 0;
        }
    }
}
