package br.com.xpinc.stock.widget.xpviewcomponents.chart.helper;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 $2\u00020\u0001:\u0002%$B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001aR\u0016\u0010!\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010#"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScrubGestureDetector;", "Landroid/view/View$OnTouchListener;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScrubGestureDetector$ScrubListener;", "p0", "Landroid/os/Handler;", "p1", "", "p2", "", "p3", "<init>", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScrubGestureDetector$ScrubListener;Landroid/os/Handler;FJ)V", "", "", "IsEnabledMessage", "(Z)V", "Landroid/view/View;", "Landroid/view/MotionEvent;", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "WakelockPlusApi", "Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScrubGestureDetector$ScrubListener;", "ColorUtils", "Landroid/os/Handler;", "FlutterError", "WakelockPlusApiCompanion", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "ToggleMessage", "J", "ColorUtilsCompanion", "Z", "Messages_gKt", "ToggleMessageCompanion", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "Companion", "ScrubListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ScrubGestureDetector implements View.OnTouchListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final long IsEnabledMessageCompanion = 250;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Handler FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private boolean IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private float ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private float Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final long ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Runnable ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final ScrubListener ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final float IsEnabledMessageCompanion;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScrubGestureDetector$ScrubListener;", "", "", "p0", "p1", "", "FlutterError", "(FF)V", "ColorUtilsCompanion", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface ScrubListener {
        void ColorUtilsCompanion();

        void FlutterError();

        void FlutterError(float p0, float p1);
    }

    public ScrubGestureDetector(ScrubListener scrubListener, Handler handler, float f, long j) {
        Intrinsics.checkNotNullParameter(scrubListener, "");
        Intrinsics.checkNotNullParameter(handler, "");
        this.ColorUtils = scrubListener;
        this.FlutterError = handler;
        this.IsEnabledMessageCompanion = f;
        this.ColorUtilsCompanion = j;
        this.ToggleMessage = new Runnable() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.chart.helper.ScrubGestureDetector$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // java.lang.Runnable
            public final void run() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 111;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                ScrubGestureDetector.IsEnabledMessageCompanion(this.ColorUtils);
                int i4 = IsEnabledMessageCompanion + 61;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        };
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ScrubGestureDetector(ScrubListener scrubListener, Handler handler, float f, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        long j2;
        if ((i & 8) != 0) {
            int i2 = Messages_gKt + 19;
            int i3 = i2 % 128;
            WakelockPlusApiCompanioncodec2 = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            long j3 = IsEnabledMessageCompanion;
            int i4 = i3 + 59;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            j2 = j3;
        } else {
            j2 = j;
        }
        this(scrubListener, handler, f, j2);
    }

    private static final void IsEnabledMessage(ScrubGestureDetector scrubGestureDetector) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 117;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(scrubGestureDetector, "");
            scrubGestureDetector.ColorUtils.FlutterError(scrubGestureDetector.Messages_gKt, scrubGestureDetector.ToggleMessageCompanion);
            int i3 = 9 / 0;
        } else {
            Intrinsics.checkNotNullParameter(scrubGestureDetector, "");
            scrubGestureDetector.ColorUtils.FlutterError(scrubGestureDetector.Messages_gKt, scrubGestureDetector.ToggleMessageCompanion);
        }
        int i4 = Messages_gKt + 31;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View p0, MotionEvent p1) {
        int i;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (!this.IsEnabledMessage) {
            int i3 = WakelockPlusApiCompanioncodec2 + 35;
            Messages_gKt = i3 % 128;
            if (i3 % 2 == 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        float x2 = p1.getX();
        float y = p1.getY();
        int actionMasked = p1.getActionMasked();
        if (actionMasked == 0) {
            this.Messages_gKt = x2;
            this.ToggleMessageCompanion = y;
            this.ColorUtils.FlutterError();
            this.FlutterError.postDelayed(this.ToggleMessage, this.ColorUtilsCompanion);
            return true;
        }
        int i4 = Messages_gKt + 95;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0 ? actionMasked != 1 : actionMasked != 1) {
            if (actionMasked == 2) {
                float eventTime = p1.getEventTime() - p1.getDownTime();
                float f = this.ColorUtilsCompanion;
                if (eventTime <= f) {
                    this.ColorUtils.FlutterError();
                    i = Messages_gKt + 71;
                } else {
                    if (eventTime < f) {
                        float f2 = this.Messages_gKt;
                        float f3 = this.ToggleMessageCompanion;
                        float f4 = this.IsEnabledMessageCompanion;
                        if (x2 - f2 >= f4 || y - f3 >= f4) {
                            this.FlutterError.removeCallbacks(this.ToggleMessage);
                            return false;
                        }
                        return true;
                    }
                    this.FlutterError.removeCallbacks(this.ToggleMessage);
                    this.ColorUtils.FlutterError(x2, y);
                    i = Messages_gKt + 109;
                }
                WakelockPlusApiCompanioncodec2 = i % 128;
                int i5 = i % 2;
                return true;
            }
            if (actionMasked != 3) {
                return false;
            }
        }
        this.FlutterError.removeCallbacks(this.ToggleMessage);
        this.ColorUtils.ColorUtilsCompanion();
        return true;
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/chart/helper/ScrubGestureDetector$Companion;", "", "<init>", "()V", "", "IsEnabledMessageCompanion", "J", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void IsEnabledMessage(boolean p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 37;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        this.IsEnabledMessage = p0;
        if (i4 != 0) {
            int i5 = 77 / 0;
        }
        int i6 = i3 + 91;
        WakelockPlusApiCompanioncodec2 = i6 % 128;
        int i7 = i6 % 2;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 123;
        WakelockPlusApiCodec = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(ScrubGestureDetector scrubGestureDetector) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 75;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(scrubGestureDetector);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
