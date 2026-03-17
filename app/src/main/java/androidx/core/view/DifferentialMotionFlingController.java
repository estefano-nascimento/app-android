package androidx.core.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes2.dex */
public class DifferentialMotionFlingController {
    public final Context ColorUtils;
    public int ColorUtilsCompanion;
    public final int[] FlutterError;
    public int IsEnabledMessage;
    public float IsEnabledMessageCompanion;
    public final FlingVelocityThresholdCalculator Messages_gKt;
    public VelocityTracker ToggleMessage;
    public final DifferentialMotionFlingTarget ToggleMessageCompanion;
    public int WakelockPlusApi;
    public final DifferentialVelocityProvider WakelockPlusApiCompanion;

    public interface DifferentialVelocityProvider {
        float ColorUtilsCompanion(VelocityTracker velocityTracker, MotionEvent motionEvent, int i);
    }

    public interface FlingVelocityThresholdCalculator {
        void ColorUtils(Context context, int[] iArr, MotionEvent motionEvent, int i);
    }

    public DifferentialMotionFlingController(Context context, DifferentialMotionFlingTarget differentialMotionFlingTarget) {
        this(context, differentialMotionFlingTarget, new FlingVelocityThresholdCalculator() { // from class: androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0
            @Override // androidx.core.view.DifferentialMotionFlingController.FlingVelocityThresholdCalculator
            public final void ColorUtils(Context context2, int[] iArr, MotionEvent motionEvent, int i) {
                DifferentialMotionFlingController.ColorUtilsCompanion(context2, iArr, motionEvent, i);
            }
        }, new DifferentialVelocityProvider() { // from class: androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda1
            @Override // androidx.core.view.DifferentialMotionFlingController.DifferentialVelocityProvider
            public final float ColorUtilsCompanion(VelocityTracker velocityTracker, MotionEvent motionEvent, int i) {
                return DifferentialMotionFlingController.ColorUtils(velocityTracker, motionEvent, i);
            }
        });
    }

    private DifferentialMotionFlingController(Context context, DifferentialMotionFlingTarget differentialMotionFlingTarget, FlingVelocityThresholdCalculator flingVelocityThresholdCalculator, DifferentialVelocityProvider differentialVelocityProvider) {
        this.ColorUtilsCompanion = -1;
        this.WakelockPlusApi = -1;
        this.IsEnabledMessage = -1;
        this.FlutterError = new int[]{Integer.MAX_VALUE, 0};
        this.ColorUtils = context;
        this.ToggleMessageCompanion = differentialMotionFlingTarget;
        this.Messages_gKt = flingVelocityThresholdCalculator;
        this.WakelockPlusApiCompanion = differentialVelocityProvider;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Context context, int[] iArr, MotionEvent motionEvent, int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        iArr[0] = ViewConfigurationCompat.FlutterError(context, viewConfiguration, motionEvent.getDeviceId(), i, motionEvent.getSource());
        iArr[1] = ViewConfigurationCompat.IsEnabledMessageCompanion(context, viewConfiguration, motionEvent.getDeviceId(), i, motionEvent.getSource());
    }

    public static /* synthetic */ float ColorUtils(VelocityTracker velocityTracker, MotionEvent motionEvent, int i) {
        VelocityTrackerCompat.FlutterError(velocityTracker, motionEvent);
        VelocityTrackerCompat.IsEnabledMessageCompanion(velocityTracker, 1000);
        return VelocityTrackerCompat.ColorUtilsCompanion(velocityTracker, i);
    }
}
