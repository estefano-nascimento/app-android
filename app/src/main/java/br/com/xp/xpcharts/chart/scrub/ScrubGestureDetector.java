package br.com.xp.xpcharts.chart.scrub;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R\u0014\u0010\u0012\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\f\u0010\u001aR\u001c\u0010\u0017\u001a\u00020\n8\u0007@\u0006X\u0086\f¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\f\u0010\u001fR\u0014\u0010\u001e\u001a\u00020 8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010!"}, d2 = {"Lbr/com/xp/xpcharts/chart/scrub/ScrubGestureDetector;", "Landroid/view/View$OnTouchListener;", "Lbr/com/xp/xpcharts/chart/scrub/ScrubGestureDetector$ScrubListener;", "p0", "Landroid/os/Handler;", "p1", "", "p2", "<init>", "(Lbr/com/xp/xpcharts/chart/scrub/ScrubGestureDetector$ScrubListener;Landroid/os/Handler;F)V", "", "", "IsEnabledMessage", "(Z)V", "Landroid/view/View;", "Landroid/view/MotionEvent;", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "WakelockPlusApiCompanion", "Lbr/com/xp/xpcharts/chart/scrub/ScrubGestureDetector$ScrubListener;", "ToggleMessageCompanion", "Landroid/os/Handler;", "IsEnabledMessageCompanion", "WakelockPlusApi", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtilsCompanion", "Z", "FlutterError", "ColorUtils", "ToggleMessage", "Messages_gKt", "()Z", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "Companion", "ScrubListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ScrubGestureDetector implements View.OnTouchListener {
    private static int ArtificialStackFrames = 0;
    private static final long ColorUtils = 250;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private boolean FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private float ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final boolean WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private float ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private boolean WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Runnable Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Handler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final ScrubListener IsEnabledMessage;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\t"}, d2 = {"Lbr/com/xp/xpcharts/chart/scrub/ScrubGestureDetector$ScrubListener;", "", "", "p0", "p1", "", "IsEnabledMessage", "(F)V", "FlutterError", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface ScrubListener {
        void FlutterError();

        void IsEnabledMessage();

        void IsEnabledMessage(float f);
    }

    public ScrubGestureDetector(ScrubListener scrubListener, Handler handler, float f) {
        Intrinsics.checkNotNullParameter(scrubListener, "");
        Intrinsics.checkNotNullParameter(handler, "");
        this.IsEnabledMessage = scrubListener;
        this.IsEnabledMessageCompanion = handler;
        this.ColorUtilsCompanion = f;
        this.WakelockPlusApiCompanion = true;
        this.Messages_gKt = new Runnable() { // from class: br.com.xp.xpcharts.chart.scrub.ScrubGestureDetector$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // java.lang.Runnable
            public final void run() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 33;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                ScrubGestureDetector.$r8$lambda$6U3jysrIzNsdG4KQa4M252ZhytI(this.IsEnabledMessageCompanion);
                int i4 = ColorUtils + 113;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
        };
    }

    private static final void FlutterError(ScrubGestureDetector scrubGestureDetector) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(scrubGestureDetector, "");
            ScrubListener scrubListener = scrubGestureDetector.IsEnabledMessage;
            float f = scrubGestureDetector.ColorUtils;
            float f2 = scrubGestureDetector.ToggleMessage;
            scrubListener.IsEnabledMessage(f);
            return;
        }
        Intrinsics.checkNotNullParameter(scrubGestureDetector, "");
        ScrubListener scrubListener2 = scrubGestureDetector.IsEnabledMessage;
        float f3 = scrubGestureDetector.ColorUtils;
        float f4 = scrubGestureDetector.ToggleMessage;
        scrubListener2.IsEnabledMessage(f3);
        throw null;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View p0, MotionEvent p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (!this.FlutterError) {
            int i2 = ArtificialStackFrames + 3;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        float x2 = p1.getX();
        float y = p1.getY();
        int actionMasked = p1.getActionMasked();
        if (actionMasked == 0) {
            this.ColorUtils = x2;
            this.ToggleMessage = y;
            this.WakelockPlusApi = true;
            this.IsEnabledMessage.IsEnabledMessage();
            this.IsEnabledMessageCompanion.postDelayed(this.Messages_gKt, ColorUtils);
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                float eventTime = p1.getEventTime() - p1.getDownTime();
                float f = ColorUtils;
                if (eventTime <= f) {
                    this.WakelockPlusApi = true;
                }
                this.IsEnabledMessage.IsEnabledMessage();
                if (eventTime >= f) {
                    this.IsEnabledMessageCompanion.removeCallbacks(this.Messages_gKt);
                    this.WakelockPlusApi = true;
                    this.IsEnabledMessage.IsEnabledMessage(x2);
                } else {
                    float f2 = this.ColorUtils;
                    float f3 = this.ToggleMessage;
                    float f4 = this.ColorUtilsCompanion;
                    if (x2 - f2 >= f4 || y - f3 >= f4) {
                        this.IsEnabledMessageCompanion.removeCallbacks(this.Messages_gKt);
                        return false;
                    }
                }
                return true;
            }
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0;
            int i5 = i4 + 13;
            ArtificialStackFrames = i5 % 128;
            if (i5 % 2 == 0 ? actionMasked != 3 : actionMasked != 5) {
                int i6 = i4 + 123;
                ArtificialStackFrames = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
        }
        this.IsEnabledMessageCompanion.removeCallbacks(this.Messages_gKt);
        this.WakelockPlusApi = false;
        this.IsEnabledMessage.FlutterError();
        return true;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xp/xpcharts/chart/scrub/ScrubGestureDetector$Companion;", "", "<init>", "()V", "", "ColorUtils", "J", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void IsEnabledMessage(boolean p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        this.FlutterError = p0;
        int i5 = i2 + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
    }

    public final boolean IsEnabledMessage() {
        boolean z;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            z = this.WakelockPlusApi;
            int i4 = 80 / 0;
        } else {
            z = this.WakelockPlusApi;
        }
        int i5 = i2 + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = WakelockPlusApiCodec + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$6U3jysrIzNsdG4KQa4M252ZhytI(ScrubGestureDetector scrubGestureDetector) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(scrubGestureDetector);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}
