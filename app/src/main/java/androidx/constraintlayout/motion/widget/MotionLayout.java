package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.constraintlayout.motion.utils.StopLogic;
import androidx.constraintlayout.motion.widget.MotionScene;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Flow;
import androidx.constraintlayout.solver.widgets.Guideline;
import androidx.constraintlayout.solver.widgets.Helper;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import androidx.constraintlayout.solver.widgets.VirtualLayout;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.Constraints;
import androidx.constraintlayout.widget.R;
import androidx.constraintlayout.widget.StateSet;
import androidx.core.view.NestedScrollingParent3;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class MotionLayout extends ConstraintLayout implements NestedScrollingParent3 {
    public static boolean ColorUtils = false;
    boolean ArtificialStackFrames;
    private boolean AudioAttributesCompatParcelizer;
    private int AudioAttributesImplApi21Parcelizer;
    private ArrayList<MotionHelper> AudioAttributesImplApi26Parcelizer;
    private boolean AudioAttributesImplBaseParcelizer;
    int ColorUtilsCompanion;
    boolean CoroutineDebuggingKt;
    int FlutterError;
    int ICustomTabsCallback;
    int ICustomTabsCallbackDefault;
    float ICustomTabsCallbackStub;
    int ICustomTabsCallbackStubProxy;
    MotionScene ICustomTabsCallback_Parcel;
    int ICustomTabsService;
    Model ICustomTabsServiceDefault;
    long ICustomTabsServiceStub;
    float ICustomTabsServiceStubProxy;
    int ICustomTabsService_Parcel;
    float IEngagementSignalsCallback;
    float IEngagementSignalsCallbackDefault;
    int IEngagementSignalsCallbackStub;
    public float IEngagementSignalsCallbackStubProxy;
    public float IEngagementSignalsCallback_Parcel;
    private DecelerateInterpolator INotificationSideChannel;
    private int INotificationSideChannelDefault;
    private float INotificationSideChannelStub;
    private float INotificationSideChannelStubProxy;
    private int INotificationSideChannel_Parcel;
    ArrayList<Integer> IPostMessageService;
    public float IPostMessageServiceDefault;
    TransitionState IPostMessageServiceStub;
    float IPostMessageServiceStubProxy;
    boolean IPostMessageService_Parcel;
    TransitionListener ITrustedWebActivityCallback;
    ArrayList<TransitionListener> ITrustedWebActivityCallbackDefault;
    int ITrustedWebActivityCallbackStub;
    private RectF ITrustedWebActivityCallbackStubProxy;
    private long ITrustedWebActivityCallback_Parcel;
    private float ITrustedWebActivityService;
    private float ITrustedWebActivityServiceDefault;
    private boolean ITrustedWebActivityServiceStub;
    private KeyCache ITrustedWebActivityServiceStubProxy;
    private boolean ITrustedWebActivityService_Parcel;
    private View IconCompatParcelizer;
    int IsEnabledMessage;
    boolean IsEnabledMessageCompanion;
    private StateCache MediaBrowserCompat;
    private long MediaBrowserCompatApi21Impl;
    private StopLogic MediaBrowserCompatCallbackHandler;
    private boolean MediaBrowserCompatConnectionCallback;
    int Messages_gKt;
    private long RemoteActionCompatParcelizer;
    public HashMap<View, MotionController> ToggleMessage;
    int ToggleMessageCompanion;
    int WakelockPlusApi;
    public Interpolator WakelockPlusApiCodec;
    DevModeDraw WakelockPlusApiCompanion;
    boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    int WakelockPlusApiCompanionExternalSyntheticLambda1;
    boolean WakelockPlusApiCompanioncodec2;
    protected boolean _BOUNDARY;
    public float _CREATION;
    private int read;
    private ArrayList<MotionHelper> write;

    protected interface MotionTracker {
        void ColorUtils();

        float ColorUtilsCompanion();

        void ColorUtilsCompanion(MotionEvent motionEvent);

        void FlutterError();

        float IsEnabledMessage();
    }

    public interface TransitionListener {
        void ColorUtils(float f);
    }

    enum TransitionState {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    private static boolean ColorUtils(float f, float f2, float f3) {
        if (f > 0.0f) {
            float f4 = f / f3;
            return f2 + ((f * f4) - (((f3 * f4) * f4) / 2.0f)) > 1.0f;
        }
        float f5 = (-f) / f3;
        return f2 + ((f * f5) + (((f3 * f5) * f5) / 2.0f)) < 0.0f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScrollAccepted(View view, View view2, int i, int i2) {
    }

    public MotionLayout(Context context) {
        super(context);
        this._CREATION = 0.0f;
        this.IsEnabledMessage = -1;
        this.ColorUtilsCompanion = -1;
        this.WakelockPlusApi = -1;
        this.INotificationSideChannel_Parcel = 0;
        this.read = 0;
        this.WakelockPlusApiCompanioncodec2 = true;
        this.ToggleMessage = new HashMap<>();
        this.ITrustedWebActivityCallback_Parcel = 0L;
        this.IPostMessageServiceDefault = 1.0f;
        this.IPostMessageServiceStubProxy = 0.0f;
        this.IEngagementSignalsCallbackStubProxy = 0.0f;
        this.IEngagementSignalsCallback_Parcel = 0.0f;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
        this.ArtificialStackFrames = false;
        this.FlutterError = 0;
        this.AudioAttributesImplBaseParcelizer = false;
        this.MediaBrowserCompatCallbackHandler = new StopLogic();
        this.INotificationSideChannel = new DecelerateInterpolator();
        this.IsEnabledMessageCompanion = true;
        this.IPostMessageService_Parcel = false;
        this.ITrustedWebActivityServiceStub = false;
        this.write = null;
        this.AudioAttributesImplApi26Parcelizer = null;
        this.ITrustedWebActivityCallbackDefault = null;
        this.INotificationSideChannelDefault = 0;
        this.RemoteActionCompatParcelizer = -1L;
        this.INotificationSideChannelStubProxy = 0.0f;
        this.AudioAttributesImplApi21Parcelizer = 0;
        this.INotificationSideChannelStub = 0.0f;
        this.CoroutineDebuggingKt = false;
        this._BOUNDARY = false;
        this.ITrustedWebActivityServiceStubProxy = new KeyCache();
        this.ITrustedWebActivityService_Parcel = false;
        this.IPostMessageServiceStub = TransitionState.UNDEFINED;
        this.ICustomTabsServiceDefault = new Model();
        this.AudioAttributesCompatParcelizer = false;
        this.ITrustedWebActivityCallbackStubProxy = new RectF();
        this.IconCompatParcelizer = null;
        this.IPostMessageService = new ArrayList<>();
        ColorUtils((AttributeSet) null);
    }

    public MotionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this._CREATION = 0.0f;
        this.IsEnabledMessage = -1;
        this.ColorUtilsCompanion = -1;
        this.WakelockPlusApi = -1;
        this.INotificationSideChannel_Parcel = 0;
        this.read = 0;
        this.WakelockPlusApiCompanioncodec2 = true;
        this.ToggleMessage = new HashMap<>();
        this.ITrustedWebActivityCallback_Parcel = 0L;
        this.IPostMessageServiceDefault = 1.0f;
        this.IPostMessageServiceStubProxy = 0.0f;
        this.IEngagementSignalsCallbackStubProxy = 0.0f;
        this.IEngagementSignalsCallback_Parcel = 0.0f;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
        this.ArtificialStackFrames = false;
        this.FlutterError = 0;
        this.AudioAttributesImplBaseParcelizer = false;
        this.MediaBrowserCompatCallbackHandler = new StopLogic();
        this.INotificationSideChannel = new DecelerateInterpolator();
        this.IsEnabledMessageCompanion = true;
        this.IPostMessageService_Parcel = false;
        this.ITrustedWebActivityServiceStub = false;
        this.write = null;
        this.AudioAttributesImplApi26Parcelizer = null;
        this.ITrustedWebActivityCallbackDefault = null;
        this.INotificationSideChannelDefault = 0;
        this.RemoteActionCompatParcelizer = -1L;
        this.INotificationSideChannelStubProxy = 0.0f;
        this.AudioAttributesImplApi21Parcelizer = 0;
        this.INotificationSideChannelStub = 0.0f;
        this.CoroutineDebuggingKt = false;
        this._BOUNDARY = false;
        this.ITrustedWebActivityServiceStubProxy = new KeyCache();
        this.ITrustedWebActivityService_Parcel = false;
        this.IPostMessageServiceStub = TransitionState.UNDEFINED;
        this.ICustomTabsServiceDefault = new Model();
        this.AudioAttributesCompatParcelizer = false;
        this.ITrustedWebActivityCallbackStubProxy = new RectF();
        this.IconCompatParcelizer = null;
        this.IPostMessageService = new ArrayList<>();
        ColorUtils(attributeSet);
    }

    public MotionLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this._CREATION = 0.0f;
        this.IsEnabledMessage = -1;
        this.ColorUtilsCompanion = -1;
        this.WakelockPlusApi = -1;
        this.INotificationSideChannel_Parcel = 0;
        this.read = 0;
        this.WakelockPlusApiCompanioncodec2 = true;
        this.ToggleMessage = new HashMap<>();
        this.ITrustedWebActivityCallback_Parcel = 0L;
        this.IPostMessageServiceDefault = 1.0f;
        this.IPostMessageServiceStubProxy = 0.0f;
        this.IEngagementSignalsCallbackStubProxy = 0.0f;
        this.IEngagementSignalsCallback_Parcel = 0.0f;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
        this.ArtificialStackFrames = false;
        this.FlutterError = 0;
        this.AudioAttributesImplBaseParcelizer = false;
        this.MediaBrowserCompatCallbackHandler = new StopLogic();
        this.INotificationSideChannel = new DecelerateInterpolator();
        this.IsEnabledMessageCompanion = true;
        this.IPostMessageService_Parcel = false;
        this.ITrustedWebActivityServiceStub = false;
        this.write = null;
        this.AudioAttributesImplApi26Parcelizer = null;
        this.ITrustedWebActivityCallbackDefault = null;
        this.INotificationSideChannelDefault = 0;
        this.RemoteActionCompatParcelizer = -1L;
        this.INotificationSideChannelStubProxy = 0.0f;
        this.AudioAttributesImplApi21Parcelizer = 0;
        this.INotificationSideChannelStub = 0.0f;
        this.CoroutineDebuggingKt = false;
        this._BOUNDARY = false;
        this.ITrustedWebActivityServiceStubProxy = new KeyCache();
        this.ITrustedWebActivityService_Parcel = false;
        this.IPostMessageServiceStub = TransitionState.UNDEFINED;
        this.ICustomTabsServiceDefault = new Model();
        this.AudioAttributesCompatParcelizer = false;
        this.ITrustedWebActivityCallbackStubProxy = new RectF();
        this.IconCompatParcelizer = null;
        this.IPostMessageService = new ArrayList<>();
        ColorUtils(attributeSet);
    }

    protected static MotionTracker IsEnabledMessageCompanion() {
        return MyTracker.IsEnabledMessageCompanion();
    }

    final void IsEnabledMessage(TransitionState transitionState) {
        if (transitionState == TransitionState.FINISHED && this.ColorUtilsCompanion == -1) {
            return;
        }
        TransitionState transitionState2 = this.IPostMessageServiceStub;
        this.IPostMessageServiceStub = transitionState;
        if (transitionState2 == TransitionState.MOVING && transitionState == TransitionState.MOVING) {
            ColorUtils();
        }
        int i = AnonymousClass2.IsEnabledMessageCompanion[transitionState2.ordinal()];
        if (i == 1 || i == 2) {
            if (transitionState == TransitionState.MOVING) {
                ColorUtils();
            }
            if (transitionState == TransitionState.FINISHED) {
                Messages_gKt();
                return;
            }
            return;
        }
        if (i == 3 && transitionState == TransitionState.FINISHED) {
            Messages_gKt();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.MotionLayout$2 */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[TransitionState.values().length];
            IsEnabledMessageCompanion = iArr;
            try {
                iArr[TransitionState.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IsEnabledMessageCompanion[TransitionState.SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IsEnabledMessageCompanion[TransitionState.MOVING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                IsEnabledMessageCompanion[TransitionState.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static class MyTracker implements MotionTracker {
        private static MyTracker IsEnabledMessage = new MyTracker();
        VelocityTracker IsEnabledMessageCompanion;

        private MyTracker() {
        }

        public static MyTracker IsEnabledMessageCompanion() {
            IsEnabledMessage.IsEnabledMessageCompanion = VelocityTracker.obtain();
            return IsEnabledMessage;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        public final void FlutterError() {
            VelocityTracker velocityTracker = this.IsEnabledMessageCompanion;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.IsEnabledMessageCompanion = null;
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        public final void ColorUtilsCompanion(MotionEvent motionEvent) {
            VelocityTracker velocityTracker = this.IsEnabledMessageCompanion;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        public final void ColorUtils() {
            VelocityTracker velocityTracker = this.IsEnabledMessageCompanion;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(1000);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        public final float IsEnabledMessage() {
            VelocityTracker velocityTracker = this.IsEnabledMessageCompanion;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        public final float ColorUtilsCompanion() {
            VelocityTracker velocityTracker = this.IsEnabledMessageCompanion;
            if (velocityTracker != null) {
                return velocityTracker.getYVelocity();
            }
            return 0.0f;
        }
    }

    public void setTransition(int i, int i2) {
        if (isAttachedToWindow()) {
            MotionScene motionScene = this.ICustomTabsCallback_Parcel;
            if (motionScene != null) {
                this.IsEnabledMessage = i;
                this.WakelockPlusApi = i2;
                motionScene.IsEnabledMessageCompanion(i, i2);
                Model model = this.ICustomTabsServiceDefault;
                ConstraintWidgetContainer constraintWidgetContainer = this.mLayoutWidget;
                model.ColorUtils(this.ICustomTabsCallback_Parcel.ColorUtils(i), this.ICustomTabsCallback_Parcel.ColorUtils(i2));
                this.ICustomTabsServiceDefault.FlutterError();
                invalidate();
                this.IEngagementSignalsCallbackStubProxy = 0.0f;
                ColorUtilsCompanion(0.0f);
                return;
            }
            return;
        }
        if (this.MediaBrowserCompat == null) {
            this.MediaBrowserCompat = new StateCache();
        }
        this.MediaBrowserCompat.WakelockPlusApi = i;
        this.MediaBrowserCompat.FlutterError = i2;
    }

    protected final void ColorUtils(MotionScene.Transition transition) {
        MotionScene motionScene = this.ICustomTabsCallback_Parcel;
        motionScene.IsEnabledMessageCompanion = transition;
        if (transition != null && transition.Messages_gKt != null) {
            motionScene.IsEnabledMessageCompanion.Messages_gKt.ColorUtilsCompanion(motionScene.IsEnabledMessage);
        }
        IsEnabledMessage(TransitionState.SETUP);
        int i = this.ColorUtilsCompanion;
        MotionScene.Transition transition2 = this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion;
        float f = i == (transition2 == null ? -1 : transition2.ColorUtils) ? 1.0f : 0.0f;
        this.IEngagementSignalsCallbackStubProxy = f;
        this.IPostMessageServiceStubProxy = f;
        this.IEngagementSignalsCallback_Parcel = f;
        this.MediaBrowserCompatApi21Impl = (transition.WakelockPlusApiCompanion & 1) != 0 ? -1L : System.nanoTime();
        MotionScene.Transition transition3 = this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion;
        int i2 = transition3 == null ? -1 : transition3.IsEnabledMessage;
        MotionScene.Transition transition4 = this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion;
        int i3 = transition4 != null ? transition4.ColorUtils : -1;
        if (i2 == this.IsEnabledMessage && i3 == this.WakelockPlusApi) {
            return;
        }
        this.IsEnabledMessage = i2;
        this.WakelockPlusApi = i3;
        this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion(i2, i3);
        Model model = this.ICustomTabsServiceDefault;
        ConstraintWidgetContainer constraintWidgetContainer = this.mLayoutWidget;
        model.ColorUtils(this.ICustomTabsCallback_Parcel.ColorUtils(this.IsEnabledMessage), this.ICustomTabsCallback_Parcel.ColorUtils(this.WakelockPlusApi));
        Model model2 = this.ICustomTabsServiceDefault;
        int i4 = this.IsEnabledMessage;
        int i5 = this.WakelockPlusApi;
        model2.Messages_gKt = i4;
        model2.IsEnabledMessageCompanion = i5;
        this.ICustomTabsServiceDefault.FlutterError();
        this.ICustomTabsServiceDefault.FlutterError();
        invalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void loadLayoutDescription(int i) {
        if (i == 0) {
            this.ICustomTabsCallback_Parcel = null;
            return;
        }
        try {
            this.ICustomTabsCallback_Parcel = new MotionScene(getContext(), this, i);
            if (isAttachedToWindow()) {
                this.ICustomTabsCallback_Parcel.IsEnabledMessage(this);
                Model model = this.ICustomTabsServiceDefault;
                ConstraintWidgetContainer constraintWidgetContainer = this.mLayoutWidget;
                model.ColorUtils(this.ICustomTabsCallback_Parcel.ColorUtils(this.IsEnabledMessage), this.ICustomTabsCallback_Parcel.ColorUtils(this.WakelockPlusApi));
                this.ICustomTabsServiceDefault.FlutterError();
                invalidate();
                this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion(isRtl());
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("unable to parse MotionScene file", e);
        }
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return super.isAttachedToWindow();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void setState(int i, int i2, int i3) {
        IsEnabledMessage(TransitionState.SETUP);
        this.ColorUtilsCompanion = i;
        this.IsEnabledMessage = -1;
        this.WakelockPlusApi = -1;
        if (this.mConstraintLayoutSpec != null) {
            this.mConstraintLayoutSpec.IsEnabledMessageCompanion(i, i2, i3);
            return;
        }
        MotionScene motionScene = this.ICustomTabsCallback_Parcel;
        if (motionScene != null) {
            motionScene.ColorUtils(i).IsEnabledMessageCompanion(this);
        }
    }

    public void setInterpolatedProgress(float f) {
        if (this.ICustomTabsCallback_Parcel != null) {
            IsEnabledMessage(TransitionState.MOVING);
            Interpolator interpolatorIsEnabledMessage = this.ICustomTabsCallback_Parcel.IsEnabledMessage();
            if (interpolatorIsEnabledMessage != null) {
                setProgress(interpolatorIsEnabledMessage.getInterpolation(f));
                return;
            }
        }
        setProgress(f);
    }

    public void setProgress(float f, float f2) {
        if (isAttachedToWindow()) {
            setProgress(f);
            IsEnabledMessage(TransitionState.MOVING);
            this._CREATION = f2;
            ColorUtilsCompanion(1.0f);
            return;
        }
        if (this.MediaBrowserCompat == null) {
            this.MediaBrowserCompat = new StateCache();
        }
        this.MediaBrowserCompat.WakelockPlusApiCompanion = f;
        this.MediaBrowserCompat.Messages_gKt = f2;
    }

    class StateCache {
        float WakelockPlusApiCompanion = Float.NaN;
        float Messages_gKt = Float.NaN;
        int WakelockPlusApi = -1;
        int FlutterError = -1;
        final String ColorUtilsCompanion = "motion.progress";
        final String IsEnabledMessage = "motion.velocity";
        final String ColorUtils = "motion.StartState";
        final String IsEnabledMessageCompanion = "motion.EndState";

        StateCache() {
        }

        final void FlutterError() {
            int i = this.WakelockPlusApi;
            if (i != -1 || this.FlutterError != -1) {
                if (i == -1) {
                    MotionLayout.this.IsEnabledMessageCompanion(this.FlutterError);
                } else {
                    int i2 = this.FlutterError;
                    if (i2 == -1) {
                        MotionLayout.this.setState(i, -1, -1);
                    } else {
                        MotionLayout.this.setTransition(i, i2);
                    }
                }
                MotionLayout.this.IsEnabledMessage(TransitionState.SETUP);
            }
            if (Float.isNaN(this.Messages_gKt)) {
                if (Float.isNaN(this.WakelockPlusApiCompanion)) {
                    return;
                }
                MotionLayout.this.setProgress(this.WakelockPlusApiCompanion);
            } else {
                MotionLayout.this.setProgress(this.WakelockPlusApiCompanion, this.Messages_gKt);
                this.WakelockPlusApiCompanion = Float.NaN;
                this.Messages_gKt = Float.NaN;
                this.WakelockPlusApi = -1;
                this.FlutterError = -1;
            }
        }
    }

    public void setTransitionState(Bundle bundle) {
        if (this.MediaBrowserCompat == null) {
            this.MediaBrowserCompat = new StateCache();
        }
        StateCache stateCache = this.MediaBrowserCompat;
        stateCache.WakelockPlusApiCompanion = bundle.getFloat("motion.progress");
        stateCache.Messages_gKt = bundle.getFloat("motion.velocity");
        stateCache.WakelockPlusApi = bundle.getInt("motion.StartState");
        stateCache.FlutterError = bundle.getInt("motion.EndState");
        if (isAttachedToWindow()) {
            this.MediaBrowserCompat.FlutterError();
        }
    }

    public void setProgress(float f) {
        if (!isAttachedToWindow()) {
            if (this.MediaBrowserCompat == null) {
                this.MediaBrowserCompat = new StateCache();
            }
            this.MediaBrowserCompat.WakelockPlusApiCompanion = f;
            return;
        }
        if (f <= 0.0f) {
            this.ColorUtilsCompanion = this.IsEnabledMessage;
            if (this.IEngagementSignalsCallbackStubProxy == 0.0f) {
                IsEnabledMessage(TransitionState.FINISHED);
            }
        } else if (f >= 1.0f) {
            this.ColorUtilsCompanion = this.WakelockPlusApi;
            if (this.IEngagementSignalsCallbackStubProxy == 1.0f) {
                IsEnabledMessage(TransitionState.FINISHED);
            }
        } else {
            this.ColorUtilsCompanion = -1;
            IsEnabledMessage(TransitionState.MOVING);
        }
        if (this.ICustomTabsCallback_Parcel == null) {
            return;
        }
        this.MediaBrowserCompatConnectionCallback = true;
        this.IEngagementSignalsCallback_Parcel = f;
        this.IPostMessageServiceStubProxy = f;
        this.MediaBrowserCompatApi21Impl = -1L;
        this.ITrustedWebActivityCallback_Parcel = -1L;
        this.WakelockPlusApiCodec = null;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
        invalidate();
    }

    class DecelerateInterpolator extends MotionInterpolator {
        float IsEnabledMessageCompanion;
        float IsEnabledMessage = 0.0f;
        float FlutterError = 0.0f;

        DecelerateInterpolator() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2;
            float f3;
            float f4 = this.IsEnabledMessage;
            if (f4 > 0.0f) {
                float f5 = this.IsEnabledMessageCompanion;
                float f6 = f4 / f5;
                if (f6 < f) {
                    f = f6;
                }
                MotionLayout.this._CREATION = f4 - (f5 * f);
                f2 = (this.IsEnabledMessage * f) - (((this.IsEnabledMessageCompanion * f) * f) / 2.0f);
                f3 = this.FlutterError;
            } else {
                float f7 = this.IsEnabledMessageCompanion;
                float f8 = (-f4) / f7;
                if (f8 < f) {
                    f = f8;
                }
                MotionLayout.this._CREATION = f4 + (f7 * f);
                f2 = (this.IsEnabledMessage * f) + (((this.IsEnabledMessageCompanion * f) * f) / 2.0f);
                f3 = this.FlutterError;
            }
            return f2 + f3;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionInterpolator
        public final float FlutterError() {
            return MotionLayout.this._CREATION;
        }
    }

    public void ColorUtilsCompanion(float f) {
        MotionScene motionScene = this.ICustomTabsCallback_Parcel;
        if (motionScene == null) {
            return;
        }
        float f2 = this.IEngagementSignalsCallbackStubProxy;
        float f3 = this.IPostMessageServiceStubProxy;
        if (f2 != f3 && this.MediaBrowserCompatConnectionCallback) {
            this.IEngagementSignalsCallbackStubProxy = f3;
        }
        float f4 = this.IEngagementSignalsCallbackStubProxy;
        if (f4 == f) {
            return;
        }
        this.AudioAttributesImplBaseParcelizer = false;
        this.IEngagementSignalsCallback_Parcel = f;
        this.IPostMessageServiceDefault = (motionScene.IsEnabledMessageCompanion != null ? r5.ColorUtilsCompanion : motionScene.FlutterError) / 1000.0f;
        setProgress(this.IEngagementSignalsCallback_Parcel);
        this.WakelockPlusApiCodec = this.ICustomTabsCallback_Parcel.IsEnabledMessage();
        this.MediaBrowserCompatConnectionCallback = false;
        this.ITrustedWebActivityCallback_Parcel = System.nanoTime();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
        this.IPostMessageServiceStubProxy = f4;
        this.IEngagementSignalsCallbackStubProxy = f4;
        invalidate();
    }

    public final void IsEnabledMessageCompanion(int i) {
        if (isAttachedToWindow()) {
            MotionScene motionScene = this.ICustomTabsCallback_Parcel;
            if (motionScene != null && motionScene.ToggleMessageCompanion != null) {
                StateSet stateSet = this.ICustomTabsCallback_Parcel.ToggleMessageCompanion;
                int i2 = this.ColorUtilsCompanion;
                StateSet.State state = stateSet.IsEnabledMessageCompanion.get(i);
                if (state == null) {
                    i2 = i;
                } else if (state.IsEnabledMessage != i2) {
                    Iterator<StateSet.Variant> it = state.ColorUtilsCompanion.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (i2 == it.next().ColorUtils) {
                                break;
                            }
                        } else {
                            i2 = state.IsEnabledMessage;
                            break;
                        }
                    }
                }
                if (i2 != -1) {
                    i = i2;
                }
            }
            int i3 = this.ColorUtilsCompanion;
            if (i3 != i) {
                if (this.IsEnabledMessage == i) {
                    ColorUtilsCompanion(0.0f);
                    return;
                }
                if (this.WakelockPlusApi == i) {
                    ColorUtilsCompanion(1.0f);
                    return;
                }
                this.WakelockPlusApi = i;
                if (i3 != -1) {
                    setTransition(i3, i);
                    ColorUtilsCompanion(1.0f);
                    this.IEngagementSignalsCallbackStubProxy = 0.0f;
                    ColorUtilsCompanion(1.0f);
                    return;
                }
                this.AudioAttributesImplBaseParcelizer = false;
                this.IEngagementSignalsCallback_Parcel = 1.0f;
                this.IPostMessageServiceStubProxy = 0.0f;
                this.IEngagementSignalsCallbackStubProxy = 0.0f;
                this.MediaBrowserCompatApi21Impl = System.nanoTime();
                this.ITrustedWebActivityCallback_Parcel = System.nanoTime();
                this.MediaBrowserCompatConnectionCallback = false;
                this.WakelockPlusApiCodec = null;
                this.IPostMessageServiceDefault = (this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion != null ? r6.ColorUtilsCompanion : r5.FlutterError) / 1000.0f;
                this.IsEnabledMessage = -1;
                this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion(-1, this.WakelockPlusApi);
                MotionScene.Transition transition = this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion;
                if (transition != null) {
                    int unused = transition.IsEnabledMessage;
                }
                int childCount = getChildCount();
                this.ToggleMessage.clear();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = getChildAt(i4);
                    this.ToggleMessage.put(childAt, new MotionController(childAt));
                }
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
                Model model = this.ICustomTabsServiceDefault;
                ConstraintWidgetContainer constraintWidgetContainer = this.mLayoutWidget;
                model.ColorUtils(null, this.ICustomTabsCallback_Parcel.ColorUtils(i));
                this.ICustomTabsServiceDefault.FlutterError();
                invalidate();
                this.ICustomTabsServiceDefault.IsEnabledMessageCompanion();
                int childCount2 = getChildCount();
                for (int i5 = 0; i5 < childCount2; i5++) {
                    View childAt2 = getChildAt(i5);
                    MotionController motionController = this.ToggleMessage.get(childAt2);
                    if (motionController != null) {
                        motionController.ICustomTabsCallbackDefault.WakelockPlusApiCodec = 0.0f;
                        motionController.ICustomTabsCallbackDefault.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0.0f;
                        MotionPaths motionPaths = motionController.ICustomTabsCallbackDefault;
                        float x2 = childAt2.getX();
                        float y = childAt2.getY();
                        float width = childAt2.getWidth();
                        float height = childAt2.getHeight();
                        motionPaths.WakelockPlusApiCompanionExternalSyntheticLambda0 = x2;
                        motionPaths._CREATION = y;
                        motionPaths.ArtificialStackFrames = width;
                        motionPaths.IsEnabledMessage = height;
                        MotionConstrainedPoint motionConstrainedPoint = motionController._BOUNDARY;
                        float x3 = childAt2.getX();
                        float y2 = childAt2.getY();
                        float width2 = childAt2.getWidth();
                        float height2 = childAt2.getHeight();
                        motionConstrainedPoint.ICustomTabsCallbackStubProxy = x3;
                        motionConstrainedPoint.IEngagementSignalsCallbackDefault = y2;
                        motionConstrainedPoint.ICustomTabsCallback_Parcel = width2;
                        motionConstrainedPoint.ToggleMessageCompanion = height2;
                        motionConstrainedPoint.ICustomTabsCallbackStub = childAt2.getVisibility();
                        motionConstrainedPoint.FlutterError = childAt2.getVisibility() != 0 ? 0.0f : childAt2.getAlpha();
                        motionConstrainedPoint.ColorUtilsCompanion = false;
                        motionConstrainedPoint.ColorUtils = childAt2.getElevation();
                        motionConstrainedPoint.WakelockPlusApiCodec = childAt2.getRotation();
                        motionConstrainedPoint._CREATION = childAt2.getRotationX();
                        motionConstrainedPoint.ICustomTabsCallback = childAt2.getRotationY();
                        motionConstrainedPoint.ICustomTabsCallbackDefault = childAt2.getScaleX();
                        motionConstrainedPoint.CoroutineDebuggingKt = childAt2.getScaleY();
                        motionConstrainedPoint.WakelockPlusApi = childAt2.getPivotX();
                        motionConstrainedPoint.Messages_gKt = childAt2.getPivotY();
                        motionConstrainedPoint._BOUNDARY = childAt2.getTranslationX();
                        motionConstrainedPoint.ICustomTabsService = childAt2.getTranslationY();
                        motionConstrainedPoint.ICustomTabsServiceDefault = childAt2.getTranslationZ();
                    }
                }
                int width3 = getWidth();
                int height3 = getHeight();
                for (int i6 = 0; i6 < childCount; i6++) {
                    MotionController motionController2 = this.ToggleMessage.get(getChildAt(i6));
                    this.ICustomTabsCallback_Parcel.ColorUtils(motionController2);
                    motionController2.IsEnabledMessageCompanion(width3, height3, System.nanoTime());
                }
                MotionScene.Transition transition2 = this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion;
                float f = transition2 != null ? transition2.ICustomTabsCallback : 0.0f;
                if (f != 0.0f) {
                    float fMin = Float.MAX_VALUE;
                    float fMax = -3.4028235E38f;
                    for (int i7 = 0; i7 < childCount; i7++) {
                        MotionController motionController3 = this.ToggleMessage.get(getChildAt(i7));
                        float f2 = motionController3.ColorUtils._CREATION + motionController3.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda0;
                        fMin = Math.min(fMin, f2);
                        fMax = Math.max(fMax, f2);
                    }
                    for (int i8 = 0; i8 < childCount; i8++) {
                        MotionController motionController4 = this.ToggleMessage.get(getChildAt(i8));
                        float f3 = motionController4.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda0;
                        float f4 = motionController4.ColorUtils._CREATION;
                        motionController4.ICustomTabsCallback = 1.0f / (1.0f - f);
                        motionController4.WakelockPlusApiCompanionExternalSyntheticLambda0 = f - ((((f3 + f4) - fMin) * f) / (fMax - fMin));
                    }
                }
                this.IPostMessageServiceStubProxy = 0.0f;
                this.IEngagementSignalsCallbackStubProxy = 0.0f;
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
                invalidate();
                return;
            }
            return;
        }
        if (this.MediaBrowserCompat == null) {
            this.MediaBrowserCompat = new StateCache();
        }
        this.MediaBrowserCompat.FlutterError = i;
    }

    class Model {
        int IsEnabledMessageCompanion;
        int Messages_gKt;
        ConstraintWidgetContainer FlutterError = new ConstraintWidgetContainer();
        ConstraintWidgetContainer ColorUtils = new ConstraintWidgetContainer();
        ConstraintSet IsEnabledMessage = null;
        ConstraintSet ColorUtilsCompanion = null;

        Model() {
        }

        final void ColorUtils(ConstraintSet constraintSet, ConstraintSet constraintSet2) {
            this.IsEnabledMessage = constraintSet;
            this.ColorUtilsCompanion = constraintSet2;
            this.FlutterError = new ConstraintWidgetContainer();
            this.ColorUtils = new ConstraintWidgetContainer();
            this.FlutterError.IsEnabledMessageCompanion(MotionLayout.this.mLayoutWidget.IsEnabledMessageCompanion());
            this.ColorUtils.IsEnabledMessageCompanion(MotionLayout.this.mLayoutWidget.IsEnabledMessageCompanion());
            this.FlutterError.RatingCompat.clear();
            this.ColorUtils.RatingCompat.clear();
            FlutterError(MotionLayout.this.mLayoutWidget, this.FlutterError);
            FlutterError(MotionLayout.this.mLayoutWidget, this.ColorUtils);
            if (MotionLayout.this.IEngagementSignalsCallbackStubProxy > 0.5d) {
                if (constraintSet != null) {
                    FlutterError(this.FlutterError, constraintSet);
                }
                FlutterError(this.ColorUtils, constraintSet2);
            } else {
                FlutterError(this.ColorUtils, constraintSet2);
                if (constraintSet != null) {
                    FlutterError(this.FlutterError, constraintSet);
                }
            }
            this.FlutterError.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2 = MotionLayout.this.isRtl();
            ConstraintWidgetContainer constraintWidgetContainer = this.FlutterError;
            constraintWidgetContainer.IsEnabledMessage.ColorUtils(constraintWidgetContainer);
            this.ColorUtils.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2 = MotionLayout.this.isRtl();
            ConstraintWidgetContainer constraintWidgetContainer2 = this.ColorUtils;
            constraintWidgetContainer2.IsEnabledMessage.ColorUtils(constraintWidgetContainer2);
            ViewGroup.LayoutParams layoutParams = MotionLayout.this.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    this.FlutterError.ITrustedWebActivityService[0] = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    this.ColorUtils.ITrustedWebActivityService[0] = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                }
                if (layoutParams.height == -2) {
                    this.FlutterError.ITrustedWebActivityService[1] = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    this.ColorUtils.ITrustedWebActivityService[1] = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void FlutterError(ConstraintWidgetContainer constraintWidgetContainer, ConstraintSet constraintSet) {
            SparseArray<ConstraintWidget> sparseArray = new SparseArray<>();
            Constraints.LayoutParams layoutParams = new Constraints.LayoutParams();
            sparseArray.clear();
            sparseArray.put(0, constraintWidgetContainer);
            sparseArray.put(MotionLayout.this.getId(), constraintWidgetContainer);
            for (ConstraintWidget constraintWidget : constraintWidgetContainer.RatingCompat) {
                sparseArray.put(((View) constraintWidget.ICustomTabsCallbackStubProxy).getId(), constraintWidget);
            }
            for (ConstraintWidget constraintWidget2 : constraintWidgetContainer.RatingCompat) {
                View view = (View) constraintWidget2.ICustomTabsCallbackStubProxy;
                int id = view.getId();
                if (constraintSet.IsEnabledMessage.containsKey(Integer.valueOf(id))) {
                    constraintSet.IsEnabledMessage.get(Integer.valueOf(id)).ColorUtils(layoutParams);
                }
                constraintWidget2.WakelockPlusApi(constraintSet.IsEnabledMessageCompanion(view.getId()).IsEnabledMessage.ITrustedWebActivityCallback_Parcel);
                constraintWidget2.ColorUtilsCompanion(constraintSet.IsEnabledMessageCompanion(view.getId()).IsEnabledMessage.IPostMessageServiceStub);
                if (view instanceof ConstraintHelper) {
                    ConstraintHelper constraintHelper = (ConstraintHelper) view;
                    int id2 = constraintHelper.getId();
                    if (constraintSet.IsEnabledMessage.containsKey(Integer.valueOf(id2))) {
                        ConstraintSet.Constraint constraint = constraintSet.IsEnabledMessage.get(Integer.valueOf(id2));
                        if (constraintWidget2 instanceof HelperWidget) {
                            constraintHelper.ColorUtilsCompanion(constraint, (HelperWidget) constraintWidget2, layoutParams, sparseArray);
                        }
                    }
                    if (view instanceof Barrier) {
                        ((Barrier) view).FlutterError();
                    }
                }
                layoutParams.resolveLayoutDirection(MotionLayout.this.getLayoutDirection());
                MotionLayout.this.applyConstraintsFromLayoutParams(false, view, constraintWidget2, layoutParams, sparseArray);
                if (constraintSet.IsEnabledMessageCompanion(view.getId()).FlutterError.ColorUtils == 1) {
                    constraintWidget2.MediaBrowserCompatMediaBrowserImplApi214 = view.getVisibility();
                } else {
                    constraintWidget2.MediaBrowserCompatMediaBrowserImplApi214 = constraintSet.IsEnabledMessageCompanion(view.getId()).FlutterError.IsEnabledMessageCompanion;
                }
            }
            for (ConstraintWidget constraintWidget3 : constraintWidgetContainer.RatingCompat) {
                if (constraintWidget3 instanceof VirtualLayout) {
                    ConstraintHelper constraintHelper2 = (ConstraintHelper) constraintWidget3.ICustomTabsCallbackStubProxy;
                    Helper helper = (Helper) constraintWidget3;
                    constraintHelper2.ColorUtilsCompanion(helper, sparseArray);
                    VirtualLayout virtualLayout = (VirtualLayout) helper;
                    for (int i = 0; i < virtualLayout.MediaDescriptionCompat; i++) {
                        ConstraintWidget constraintWidget4 = virtualLayout.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26[i];
                        if (constraintWidget4 != null) {
                            constraintWidget4.ITrustedWebActivityCallbackDefault = true;
                        }
                    }
                }
            }
        }

        public final void FlutterError() {
            IsEnabledMessageCompanion(MotionLayout.this.INotificationSideChannel_Parcel, MotionLayout.this.read);
            MotionLayout.IsEnabledMessage(MotionLayout.this);
        }

        private void IsEnabledMessageCompanion(int i, int i2) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            MotionLayout.this.ITrustedWebActivityCallbackStub = mode;
            MotionLayout.this.WakelockPlusApiCompanionExternalSyntheticLambda1 = mode2;
            int optimizationLevel = MotionLayout.this.getOptimizationLevel();
            if (MotionLayout.this.ColorUtilsCompanion == MotionLayout.this.IsEnabledMessage) {
                MotionLayout.this.resolveSystem(this.ColorUtils, optimizationLevel, i, i2);
                if (this.IsEnabledMessage != null) {
                    MotionLayout.this.resolveSystem(this.FlutterError, optimizationLevel, i, i2);
                }
            } else {
                if (this.IsEnabledMessage != null) {
                    MotionLayout.this.resolveSystem(this.FlutterError, optimizationLevel, i, i2);
                }
                MotionLayout.this.resolveSystem(this.ColorUtils, optimizationLevel, i, i2);
            }
            if (!(MotionLayout.this.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
                MotionLayout.this.ITrustedWebActivityCallbackStub = mode;
                MotionLayout.this.WakelockPlusApiCompanionExternalSyntheticLambda1 = mode2;
                if (MotionLayout.this.ColorUtilsCompanion == MotionLayout.this.IsEnabledMessage) {
                    MotionLayout.this.resolveSystem(this.ColorUtils, optimizationLevel, i, i2);
                    if (this.IsEnabledMessage != null) {
                        MotionLayout.this.resolveSystem(this.FlutterError, optimizationLevel, i, i2);
                    }
                } else {
                    if (this.IsEnabledMessage != null) {
                        MotionLayout.this.resolveSystem(this.FlutterError, optimizationLevel, i, i2);
                    }
                    MotionLayout.this.resolveSystem(this.ColorUtils, optimizationLevel, i, i2);
                }
                MotionLayout motionLayout = MotionLayout.this;
                ConstraintWidgetContainer constraintWidgetContainer = this.FlutterError;
                motionLayout.IEngagementSignalsCallbackStub = constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplApi217;
                MotionLayout motionLayout2 = MotionLayout.this;
                ConstraintWidgetContainer constraintWidgetContainer2 = this.FlutterError;
                motionLayout2.ICustomTabsService_Parcel = constraintWidgetContainer2.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidgetContainer2.IEngagementSignalsCallback;
                MotionLayout motionLayout3 = MotionLayout.this;
                ConstraintWidgetContainer constraintWidgetContainer3 = this.ColorUtils;
                motionLayout3.Messages_gKt = constraintWidgetContainer3.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidgetContainer3.MediaBrowserCompatMediaBrowserImplApi217;
                MotionLayout motionLayout4 = MotionLayout.this;
                ConstraintWidgetContainer constraintWidgetContainer4 = this.ColorUtils;
                motionLayout4.ToggleMessageCompanion = constraintWidgetContainer4.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidgetContainer4.IEngagementSignalsCallback;
                MotionLayout motionLayout5 = MotionLayout.this;
                motionLayout5._BOUNDARY = (motionLayout5.IEngagementSignalsCallbackStub == MotionLayout.this.Messages_gKt && MotionLayout.this.ICustomTabsService_Parcel == MotionLayout.this.ToggleMessageCompanion) ? false : true;
            }
            int i3 = MotionLayout.this.IEngagementSignalsCallbackStub;
            int i4 = MotionLayout.this.ICustomTabsService_Parcel;
            if (MotionLayout.this.ITrustedWebActivityCallbackStub == Integer.MIN_VALUE || MotionLayout.this.ITrustedWebActivityCallbackStub == 0) {
                i3 = (int) (MotionLayout.this.IEngagementSignalsCallbackStub + (MotionLayout.this.ICustomTabsCallbackStub * (MotionLayout.this.Messages_gKt - MotionLayout.this.IEngagementSignalsCallbackStub)));
            }
            int i5 = i3;
            if (MotionLayout.this.WakelockPlusApiCompanionExternalSyntheticLambda1 == Integer.MIN_VALUE || MotionLayout.this.WakelockPlusApiCompanionExternalSyntheticLambda1 == 0) {
                i4 = (int) (MotionLayout.this.ICustomTabsService_Parcel + (MotionLayout.this.ICustomTabsCallbackStub * (MotionLayout.this.ToggleMessageCompanion - MotionLayout.this.ICustomTabsService_Parcel)));
            }
            MotionLayout.this.resolveMeasuredDimension(i, i2, i5, i4, this.FlutterError.MediaDescriptionCompatApi23Impl || this.ColorUtils.MediaDescriptionCompatApi23Impl, this.FlutterError.MediaBrowserCompatMediaBrowserImplBase2 || this.ColorUtils.MediaBrowserCompatMediaBrowserImplBase2);
        }

        public final void IsEnabledMessageCompanion() {
            int childCount = MotionLayout.this.getChildCount();
            MotionLayout.this.ToggleMessage.clear();
            for (int i = 0; i < childCount; i++) {
                View childAt = MotionLayout.this.getChildAt(i);
                MotionLayout.this.ToggleMessage.put(childAt, new MotionController(childAt));
            }
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt2 = MotionLayout.this.getChildAt(i2);
                MotionController motionController = MotionLayout.this.ToggleMessage.get(childAt2);
                if (motionController != null) {
                    if (this.IsEnabledMessage != null) {
                        ConstraintWidget constraintWidgetFlutterError = FlutterError(this.FlutterError, childAt2);
                        if (constraintWidgetFlutterError != null) {
                            motionController.ColorUtils(constraintWidgetFlutterError, this.IsEnabledMessage);
                        } else if (MotionLayout.this.FlutterError != 0) {
                            Debug.IsEnabledMessageCompanion();
                            Debug.ColorUtils(childAt2);
                        }
                    }
                    if (this.ColorUtilsCompanion != null) {
                        ConstraintWidget constraintWidgetFlutterError2 = FlutterError(this.ColorUtils, childAt2);
                        if (constraintWidgetFlutterError2 != null) {
                            motionController.ColorUtilsCompanion(constraintWidgetFlutterError2, this.ColorUtilsCompanion);
                        } else if (MotionLayout.this.FlutterError != 0) {
                            Debug.IsEnabledMessageCompanion();
                            Debug.ColorUtils(childAt2);
                        }
                    }
                }
            }
        }

        private static void FlutterError(ConstraintWidgetContainer constraintWidgetContainer, ConstraintWidgetContainer constraintWidgetContainer2) {
            ConstraintWidget constraintWidget;
            ArrayList<ConstraintWidget> arrayList = constraintWidgetContainer.RatingCompat;
            HashMap<ConstraintWidget, ConstraintWidget> map = new HashMap<>();
            map.put(constraintWidgetContainer, constraintWidgetContainer2);
            constraintWidgetContainer2.RatingCompat.clear();
            constraintWidgetContainer2.ColorUtilsCompanion(constraintWidgetContainer, map);
            for (ConstraintWidget constraintWidget2 : arrayList) {
                if (constraintWidget2 instanceof androidx.constraintlayout.solver.widgets.Barrier) {
                    constraintWidget = new androidx.constraintlayout.solver.widgets.Barrier();
                } else if (constraintWidget2 instanceof Guideline) {
                    constraintWidget = new Guideline();
                } else if (constraintWidget2 instanceof Flow) {
                    constraintWidget = new Flow();
                } else if (constraintWidget2 instanceof Helper) {
                    constraintWidget = new HelperWidget();
                } else {
                    constraintWidget = new ConstraintWidget();
                }
                constraintWidgetContainer2.IsEnabledMessage(constraintWidget);
                map.put(constraintWidget2, constraintWidget);
            }
            for (ConstraintWidget constraintWidget3 : arrayList) {
                map.get(constraintWidget3).ColorUtilsCompanion(constraintWidget3, map);
            }
        }

        private static ConstraintWidget FlutterError(ConstraintWidgetContainer constraintWidgetContainer, View view) {
            if (constraintWidgetContainer.ICustomTabsCallbackStubProxy == view) {
                return constraintWidgetContainer;
            }
            ArrayList<ConstraintWidget> arrayList = constraintWidgetContainer.RatingCompat;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ConstraintWidget constraintWidget = arrayList.get(i);
                if (constraintWidget.ICustomTabsCallbackStubProxy == view) {
                    return constraintWidget;
                }
            }
            return null;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        MotionScene motionScene;
        if (this._BOUNDARY || this.ColorUtilsCompanion != -1 || (motionScene = this.ICustomTabsCallback_Parcel) == null || motionScene.IsEnabledMessageCompanion == null || this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion.ToggleMessage != 0) {
            super.requestLayout();
        }
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        StringBuilder sb = new StringBuilder();
        sb.append(Debug.ColorUtils(context, this.IsEnabledMessage));
        sb.append("->");
        sb.append(Debug.ColorUtils(context, this.WakelockPlusApi));
        sb.append(" (pos:");
        sb.append(this.IEngagementSignalsCallbackStubProxy);
        sb.append(" Dpos/Dt:");
        sb.append(this._CREATION);
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x007e  */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r18, int r19) {
        /*
            Method dump skipped, instruction units count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.onMeasure(int, int):void");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        MotionScene motionScene = this.ICustomTabsCallback_Parcel;
        return (motionScene == null || motionScene.IsEnabledMessageCompanion == null || this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion.Messages_gKt == null || (this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion.Messages_gKt.IsEnabledMessageCompanion & 2) != 0) ? false : true;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onStopNestedScroll(View view, int i) {
        MotionScene motionScene = this.ICustomTabsCallback_Parcel;
        if (motionScene == null) {
            return;
        }
        float f = this.IEngagementSignalsCallback;
        float f2 = this.IEngagementSignalsCallbackDefault;
        float f3 = f / f2;
        float f4 = this.ICustomTabsServiceStubProxy / f2;
        MotionScene.Transition transition = motionScene.IsEnabledMessageCompanion;
        if (transition == null || transition.Messages_gKt == null) {
            return;
        }
        TouchResponse touchResponse = motionScene.IsEnabledMessageCompanion.Messages_gKt;
        touchResponse.ColorUtilsCompanion = false;
        float f5 = touchResponse.WakelockPlusApiCompanionExternalSyntheticLambda1.IEngagementSignalsCallbackStubProxy;
        touchResponse.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(touchResponse.WakelockPlusApiCompanionExternalSyntheticLambda0, f5, touchResponse.ArtificialStackFrames, touchResponse.ICustomTabsCallbackDefault, touchResponse.ColorUtils);
        float f6 = touchResponse.CoroutineDebuggingKt;
        float[] fArr = touchResponse.ColorUtils;
        float f7 = f6 != 0.0f ? (f3 * f6) / fArr[0] : (f4 * touchResponse._BOUNDARY) / fArr[1];
        if (!Float.isNaN(f7)) {
            f5 += f7 / 3.0f;
        }
        if (f5 != 0.0f) {
            boolean z = f5 != 1.0f;
            int i2 = touchResponse.WakelockPlusApiCodec;
            if ((i2 != 3) && z) {
                touchResponse.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(i2, ((double) f5) >= 0.5d ? 1.0f : 0.0f, f7);
            }
        }
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (this.IPostMessageService_Parcel || i != 0 || i2 != 0) {
            iArr[0] = iArr[0] + i3;
            iArr[1] = iArr[1] + i4;
        }
        this.IPostMessageService_Parcel = false;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
        float f;
        float f2;
        MotionScene.Transition transition;
        TouchResponse touchResponse;
        int i4;
        MotionScene motionScene = this.ICustomTabsCallback_Parcel;
        if (motionScene == null || motionScene.IsEnabledMessageCompanion == null || !(!this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion.FlutterError)) {
            return;
        }
        MotionScene.Transition transition2 = this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion;
        if (transition2 == null || !(!transition2.FlutterError) || (touchResponse = transition2.Messages_gKt) == null || (i4 = touchResponse._CREATION) == -1 || view.getId() == i4) {
            MotionScene motionScene2 = this.ICustomTabsCallback_Parcel;
            if (motionScene2 != null && (transition = motionScene2.IsEnabledMessageCompanion) != null && transition.Messages_gKt != null && motionScene2.IsEnabledMessageCompanion.Messages_gKt.WakelockPlusApiCompanioncodec2) {
                float f3 = this.IPostMessageServiceStubProxy;
                if ((f3 == 1.0f || f3 == 0.0f) && view.canScrollVertically(-1)) {
                    return;
                }
            }
            if (transition2.Messages_gKt != null && (this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion.Messages_gKt.IsEnabledMessageCompanion & 1) != 0) {
                MotionScene motionScene3 = this.ICustomTabsCallback_Parcel;
                float f4 = i;
                float f5 = i2;
                MotionScene.Transition transition3 = motionScene3.IsEnabledMessageCompanion;
                if (transition3 == null || transition3.Messages_gKt == null) {
                    f2 = 0.0f;
                } else {
                    TouchResponse touchResponse2 = motionScene3.IsEnabledMessageCompanion.Messages_gKt;
                    touchResponse2.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(touchResponse2.WakelockPlusApiCompanionExternalSyntheticLambda0, touchResponse2.WakelockPlusApiCompanionExternalSyntheticLambda1.IEngagementSignalsCallbackStubProxy, touchResponse2.ArtificialStackFrames, touchResponse2.ICustomTabsCallbackDefault, touchResponse2.ColorUtils);
                    float f6 = touchResponse2.CoroutineDebuggingKt;
                    if (f6 != 0.0f) {
                        float[] fArr = touchResponse2.ColorUtils;
                        if (fArr[0] == 0.0f) {
                            fArr[0] = 1.0E-7f;
                        }
                        f2 = (f4 * f6) / fArr[0];
                    } else {
                        float[] fArr2 = touchResponse2.ColorUtils;
                        if (fArr2[1] == 0.0f) {
                            fArr2[1] = 1.0E-7f;
                        }
                        f2 = (f5 * touchResponse2._BOUNDARY) / fArr2[1];
                    }
                }
                float f7 = this.IEngagementSignalsCallbackStubProxy;
                if ((f7 <= 0.0f && f2 < 0.0f) || (f7 >= 1.0f && f2 > 0.0f)) {
                    view.setNestedScrollingEnabled(false);
                    view.post(new Runnable() { // from class: androidx.constraintlayout.motion.widget.MotionLayout.1
                        final /* synthetic */ View ColorUtilsCompanion;

                        AnonymousClass1(View view2) {
                            view = view2;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            view.setNestedScrollingEnabled(true);
                        }
                    });
                    return;
                }
            }
            float f8 = this.IPostMessageServiceStubProxy;
            long jNanoTime = System.nanoTime();
            float f9 = i;
            this.IEngagementSignalsCallback = f9;
            float f10 = i2;
            this.ICustomTabsServiceStubProxy = f10;
            this.IEngagementSignalsCallbackDefault = (float) ((jNanoTime - this.ICustomTabsServiceStub) * 1.0E-9d);
            this.ICustomTabsServiceStub = jNanoTime;
            MotionScene motionScene4 = this.ICustomTabsCallback_Parcel;
            MotionScene.Transition transition4 = motionScene4.IsEnabledMessageCompanion;
            if (transition4 != null && transition4.Messages_gKt != null) {
                TouchResponse touchResponse3 = motionScene4.IsEnabledMessageCompanion.Messages_gKt;
                float f11 = touchResponse3.WakelockPlusApiCompanionExternalSyntheticLambda1.IEngagementSignalsCallbackStubProxy;
                if (!touchResponse3.ColorUtilsCompanion) {
                    touchResponse3.ColorUtilsCompanion = true;
                    touchResponse3.WakelockPlusApiCompanionExternalSyntheticLambda1.setProgress(f11);
                }
                touchResponse3.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(touchResponse3.WakelockPlusApiCompanionExternalSyntheticLambda0, f11, touchResponse3.ArtificialStackFrames, touchResponse3.ICustomTabsCallbackDefault, touchResponse3.ColorUtils);
                float f12 = touchResponse3.CoroutineDebuggingKt;
                float[] fArr3 = touchResponse3.ColorUtils;
                if (Math.abs((f12 * fArr3[0]) + (touchResponse3._BOUNDARY * fArr3[1])) < 0.01d) {
                    float[] fArr4 = touchResponse3.ColorUtils;
                    fArr4[0] = 0.01f;
                    fArr4[1] = 0.01f;
                }
                float f13 = touchResponse3.CoroutineDebuggingKt;
                if (f13 != 0.0f) {
                    f = (f9 * f13) / touchResponse3.ColorUtils[0];
                } else {
                    f = (f10 * touchResponse3._BOUNDARY) / touchResponse3.ColorUtils[1];
                }
                float fMax = Math.max(Math.min(f11 + f, 1.0f), 0.0f);
                if (fMax != touchResponse3.WakelockPlusApiCompanionExternalSyntheticLambda1.IEngagementSignalsCallbackStubProxy) {
                    touchResponse3.WakelockPlusApiCompanionExternalSyntheticLambda1.setProgress(fMax);
                }
            }
            if (f8 != this.IPostMessageServiceStubProxy) {
                iArr[0] = i;
                iArr[1] = i2;
            }
            FlutterError(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.IPostMessageService_Parcel = true;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.MotionLayout$1 */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ View ColorUtilsCompanion;

        AnonymousClass1(View view2) {
            view = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            view.setNestedScrollingEnabled(true);
        }
    }

    class DevModeDraw {
        Paint ArtificialStackFrames;
        int CoroutineDebuggingKt;
        Paint ICustomTabsCallback;
        int Messages_gKt;
        DashPathEffect ToggleMessage;
        float[] ToggleMessageCompanion;
        Paint WakelockPlusApi;
        Paint WakelockPlusApiCodec;
        Path WakelockPlusApiCompanionExternalSyntheticLambda0;
        Paint WakelockPlusApiCompanionExternalSyntheticLambda1;
        int[] WakelockPlusApiCompanioncodec2;
        float[] _BOUNDARY;
        float[] _CREATION;
        final int ColorUtils = -21965;
        final int ColorUtilsCompanion = -2067046;
        final int FlutterError = -13391360;
        final int IsEnabledMessage = 1996488704;
        final int IsEnabledMessageCompanion = 10;
        Rect WakelockPlusApiCompanion = new Rect();
        boolean ICustomTabsCallbackDefault = false;

        public DevModeDraw() {
            this.CoroutineDebuggingKt = 1;
            Paint paint = new Paint();
            this.WakelockPlusApiCodec = paint;
            paint.setAntiAlias(true);
            this.WakelockPlusApiCodec.setColor(-21965);
            this.WakelockPlusApiCodec.setStrokeWidth(2.0f);
            this.WakelockPlusApiCodec.setStyle(Paint.Style.STROKE);
            Paint paint2 = new Paint();
            this.ArtificialStackFrames = paint2;
            paint2.setAntiAlias(true);
            this.ArtificialStackFrames.setColor(-2067046);
            this.ArtificialStackFrames.setStrokeWidth(2.0f);
            this.ArtificialStackFrames.setStyle(Paint.Style.STROKE);
            Paint paint3 = new Paint();
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = paint3;
            paint3.setAntiAlias(true);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.setColor(-13391360);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.setStrokeWidth(2.0f);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.setStyle(Paint.Style.STROKE);
            Paint paint4 = new Paint();
            this.ICustomTabsCallback = paint4;
            paint4.setAntiAlias(true);
            this.ICustomTabsCallback.setColor(-13391360);
            this.ICustomTabsCallback.setTextSize(MotionLayout.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this._BOUNDARY = new float[8];
            Paint paint5 = new Paint();
            this.WakelockPlusApi = paint5;
            paint5.setAntiAlias(true);
            DashPathEffect dashPathEffect = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
            this.ToggleMessage = dashPathEffect;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.setPathEffect(dashPathEffect);
            this.ToggleMessageCompanion = new float[100];
            this.WakelockPlusApiCompanioncodec2 = new int[50];
            if (this.ICustomTabsCallbackDefault) {
                this.WakelockPlusApiCodec.setStrokeWidth(8.0f);
                this.WakelockPlusApi.setStrokeWidth(8.0f);
                this.ArtificialStackFrames.setStrokeWidth(8.0f);
                this.CoroutineDebuggingKt = 4;
            }
        }

        public final void ColorUtilsCompanion(Canvas canvas, int i, int i2, MotionController motionController) {
            if (i == 4) {
                FlutterError(canvas);
            }
            if (i == 2) {
                ColorUtilsCompanion(canvas);
            }
            if (i == 3) {
                IsEnabledMessageCompanion(canvas);
            }
            canvas.drawLines(this._CREATION, this.WakelockPlusApiCodec);
            ColorUtils(canvas, i, i2, motionController);
        }

        private void ColorUtils(Canvas canvas, int i, int i2, MotionController motionController) {
            int width;
            int height;
            int i3;
            float f;
            float f2;
            if (motionController._CREATION != null) {
                width = motionController._CREATION.getWidth();
                height = motionController._CREATION.getHeight();
            } else {
                width = 0;
                height = 0;
            }
            for (int i4 = 1; i4 < i2 - 1; i4++) {
                if (i != 4 || this.WakelockPlusApiCompanioncodec2[i4 - 1] != 0) {
                    float[] fArr = this.ToggleMessageCompanion;
                    int i5 = i4 * 2;
                    float f3 = fArr[i5];
                    float f4 = fArr[i5 + 1];
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0.reset();
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0.moveTo(f3, f4 + 10.0f);
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0.lineTo(f3 + 10.0f, f4);
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0.lineTo(f3, f4 - 10.0f);
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0.lineTo(f3 - 10.0f, f4);
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0.close();
                    int i6 = i4 - 1;
                    motionController.WakelockPlusApiCompanioncodec2.get(i6);
                    if (i == 4) {
                        int i7 = this.WakelockPlusApiCompanioncodec2[i6];
                        if (i7 == 1) {
                            IsEnabledMessageCompanion(canvas, f3 - 0.0f, f4 - 0.0f);
                        } else if (i7 == 2) {
                            ColorUtils(canvas, f3 - 0.0f, f4 - 0.0f);
                        } else {
                            if (i7 == 3) {
                                i3 = 3;
                                f = f4;
                                f2 = f3;
                                IsEnabledMessage(canvas, f3 - 0.0f, f4 - 0.0f, width, height);
                            }
                            canvas.drawPath(this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.WakelockPlusApi);
                        }
                        i3 = 3;
                        f = f4;
                        f2 = f3;
                        canvas.drawPath(this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.WakelockPlusApi);
                    } else {
                        i3 = 3;
                        f = f4;
                        f2 = f3;
                    }
                    if (i == 2) {
                        IsEnabledMessageCompanion(canvas, f2 - 0.0f, f - 0.0f);
                    }
                    if (i == i3) {
                        ColorUtils(canvas, f2 - 0.0f, f - 0.0f);
                    }
                    if (i == 6) {
                        IsEnabledMessage(canvas, f2 - 0.0f, f - 0.0f, width, height);
                    }
                    canvas.drawPath(this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.WakelockPlusApi);
                }
            }
            float[] fArr2 = this._CREATION;
            if (fArr2.length > 1) {
                canvas.drawCircle(fArr2[0], fArr2[1], 8.0f, this.ArtificialStackFrames);
                float[] fArr3 = this._CREATION;
                canvas.drawCircle(fArr3[fArr3.length - 2], fArr3[fArr3.length - 1], 8.0f, this.ArtificialStackFrames);
            }
        }

        private void ColorUtilsCompanion(Canvas canvas) {
            float[] fArr = this._CREATION;
            canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }

        private void FlutterError(Canvas canvas) {
            boolean z = false;
            boolean z2 = false;
            for (int i = 0; i < this.Messages_gKt; i++) {
                int i2 = this.WakelockPlusApiCompanioncodec2[i];
                if (i2 == 1) {
                    z = true;
                }
                if (i2 == 2) {
                    z2 = true;
                }
            }
            if (z) {
                ColorUtilsCompanion(canvas);
            }
            if (z2) {
                IsEnabledMessageCompanion(canvas);
            }
        }

        private void IsEnabledMessageCompanion(Canvas canvas, float f, float f2) {
            float[] fArr = this._CREATION;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            float fHypot = (float) Math.hypot(f3 - f5, f4 - f6);
            float f7 = f5 - f3;
            float f8 = f6 - f4;
            float f9 = (((f - f3) * f7) + ((f2 - f4) * f8)) / (fHypot * fHypot);
            float f10 = f3 + (f7 * f9);
            float f11 = f4 + (f9 * f8);
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f10, f11);
            float fHypot2 = (float) Math.hypot(f10 - f, f11 - f2);
            StringBuilder sb = new StringBuilder("");
            sb.append(((int) ((fHypot2 * 100.0f) / fHypot)) / 100.0f);
            String string = sb.toString();
            this.ICustomTabsCallback.getTextBounds(string, 0, string.length(), this.WakelockPlusApiCompanion);
            canvas.drawTextOnPath(string, path, (fHypot2 / 2.0f) - (this.WakelockPlusApiCompanion.width() / 2), -20.0f, this.ICustomTabsCallback);
            canvas.drawLine(f, f2, f10, f11, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }

        private void IsEnabledMessageCompanion(Canvas canvas) {
            float[] fArr = this._CREATION;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[fArr.length - 2];
            float f4 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f, f3), Math.max(f2, f4), Math.max(f, f3), Math.max(f2, f4), this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            canvas.drawLine(Math.min(f, f3), Math.min(f2, f4), Math.min(f, f3), Math.max(f2, f4), this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }

        private void ColorUtils(Canvas canvas, float f, float f2) {
            float[] fArr = this._CREATION;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            float fMin = Math.min(f3, f5);
            float fMax = Math.max(f4, f6);
            float fMin2 = f - Math.min(f3, f5);
            float fMax2 = Math.max(f4, f6) - f2;
            StringBuilder sb = new StringBuilder("");
            sb.append(((int) (((double) ((fMin2 * 100.0f) / Math.abs(f5 - f3))) + 0.5d)) / 100.0f);
            String string = sb.toString();
            this.ICustomTabsCallback.getTextBounds(string, 0, string.length(), this.WakelockPlusApiCompanion);
            canvas.drawText(string, ((fMin2 / 2.0f) - (this.WakelockPlusApiCompanion.width() / 2)) + fMin, f2 - 20.0f, this.ICustomTabsCallback);
            canvas.drawLine(f, f2, Math.min(f3, f5), f2, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            StringBuilder sb2 = new StringBuilder("");
            sb2.append(((int) (((double) ((fMax2 * 100.0f) / Math.abs(f6 - f4))) + 0.5d)) / 100.0f);
            String string2 = sb2.toString();
            this.ICustomTabsCallback.getTextBounds(string2, 0, string2.length(), this.WakelockPlusApiCompanion);
            canvas.drawText(string2, f + 5.0f, fMax - ((fMax2 / 2.0f) - (this.WakelockPlusApiCompanion.height() / 2)), this.ICustomTabsCallback);
            canvas.drawLine(f, f2, f, Math.max(f4, f6), this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }

        private void IsEnabledMessage(Canvas canvas, float f, float f2, int i, int i2) {
            StringBuilder sb = new StringBuilder("");
            sb.append(((int) (((double) (((f - (i / 2)) * 100.0f) / (MotionLayout.this.getWidth() - i))) + 0.5d)) / 100.0f);
            String string = sb.toString();
            this.ICustomTabsCallback.getTextBounds(string, 0, string.length(), this.WakelockPlusApiCompanion);
            canvas.drawText(string, ((f / 2.0f) - (this.WakelockPlusApiCompanion.width() / 2)) + 0.0f, f2 - 20.0f, this.ICustomTabsCallback);
            canvas.drawLine(f, f2, Math.min(0.0f, 1.0f), f2, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            StringBuilder sb2 = new StringBuilder("");
            sb2.append(((int) (((double) (((f2 - (i2 / 2)) * 100.0f) / (MotionLayout.this.getHeight() - i2))) + 0.5d)) / 100.0f);
            String string2 = sb2.toString();
            this.ICustomTabsCallback.getTextBounds(string2, 0, string2.length(), this.WakelockPlusApiCompanion);
            canvas.drawText(string2, f + 5.0f, 0.0f - ((f2 / 2.0f) - (this.WakelockPlusApiCompanion.height() / 2)), this.ICustomTabsCallback);
            canvas.drawLine(f, f2, f, Math.max(0.0f, 1.0f), this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:213:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0339  */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void dispatchDraw(android.graphics.Canvas r28) {
        /*
            Method dump skipped, instruction units count: 1165
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.ITrustedWebActivityService_Parcel = true;
        try {
            if (this.ICustomTabsCallback_Parcel == null) {
                super.onLayout(z, i, i2, i3, i4);
                return;
            }
            int i5 = i3 - i;
            int i6 = i4 - i2;
            if (this.ICustomTabsCallbackDefault != i5 || this.ICustomTabsCallback != i6) {
                this.ICustomTabsServiceDefault.FlutterError();
                invalidate();
                FlutterError(true);
            }
            this.ICustomTabsCallbackDefault = i5;
            this.ICustomTabsCallback = i6;
            this.ICustomTabsService = i5;
            this.ICustomTabsCallbackStubProxy = i6;
        } finally {
            this.ITrustedWebActivityService_Parcel = false;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void parseLayoutDescription(int i) {
        this.mConstraintLayoutSpec = null;
    }

    private void ColorUtils(AttributeSet attributeSet) {
        MotionScene motionScene;
        ColorUtils = isInEditMode();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.ActivityResultRegistryKt);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            boolean z = true;
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.BackHandlerKtBackHandler21) {
                    this.ICustomTabsCallback_Parcel = new MotionScene(getContext(), this, typedArrayObtainStyledAttributes.getResourceId(index, -1));
                } else if (index == R.styleable.ActivityResultRegistryKtrememberLauncherForActivityResult11) {
                    this.ColorUtilsCompanion = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                } else if (index == R.styleable.BackHandlerKtBackHandler21invokeinlinedonDispose1) {
                    this.IEngagementSignalsCallback_Parcel = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
                } else if (index == R.styleable.ActivityResultRegistryKtrememberLauncherForActivityResult11ExternalSyntheticLambda0) {
                    z = typedArrayObtainStyledAttributes.getBoolean(index, z);
                } else if (index == R.styleable.BackHandlerKt) {
                    if (this.FlutterError == 0) {
                        this.FlutterError = typedArrayObtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == R.styleable.BackHandlerKtBackHandler11) {
                    this.FlutterError = typedArrayObtainStyledAttributes.getInt(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (!z) {
                this.ICustomTabsCallback_Parcel = null;
            }
        }
        if (this.FlutterError != 0) {
            ColorUtilsCompanion();
        }
        if (this.ColorUtilsCompanion != -1 || (motionScene = this.ICustomTabsCallback_Parcel) == null) {
            return;
        }
        MotionScene.Transition transition = motionScene.IsEnabledMessageCompanion;
        this.ColorUtilsCompanion = transition == null ? -1 : transition.IsEnabledMessage;
        MotionScene.Transition transition2 = this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion;
        this.IsEnabledMessage = transition2 == null ? -1 : transition2.IsEnabledMessage;
        MotionScene.Transition transition3 = this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion;
        this.WakelockPlusApi = transition3 != null ? transition3.ColorUtils : -1;
    }

    public void setScene(MotionScene motionScene) {
        this.ICustomTabsCallback_Parcel = motionScene;
        motionScene.IsEnabledMessageCompanion(isRtl());
        this.ICustomTabsServiceDefault.FlutterError();
        invalidate();
    }

    private void ColorUtilsCompanion() {
        MotionScene motionScene = this.ICustomTabsCallback_Parcel;
        if (motionScene == null) {
            return;
        }
        MotionScene.Transition transition = motionScene.IsEnabledMessageCompanion;
        int i = transition == null ? -1 : transition.IsEnabledMessage;
        MotionScene motionScene2 = this.ICustomTabsCallback_Parcel;
        MotionScene.Transition transition2 = motionScene2.IsEnabledMessageCompanion;
        ConstraintSet constraintSetColorUtils = motionScene2.ColorUtils(transition2 == null ? -1 : transition2.IsEnabledMessage);
        Debug.ColorUtils(getContext(), i);
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int id = childAt.getId();
            if ((constraintSetColorUtils.IsEnabledMessage.containsKey(Integer.valueOf(id)) ? constraintSetColorUtils.IsEnabledMessage.get(Integer.valueOf(id)) : null) == null) {
                Debug.ColorUtils(childAt);
            }
        }
        Integer[] numArr = (Integer[]) constraintSetColorUtils.IsEnabledMessage.keySet().toArray(new Integer[0]);
        int length = numArr.length;
        int[] iArr = new int[length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = numArr[i3].intValue();
        }
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            Debug.ColorUtils(getContext(), i5);
            findViewById(iArr[i4]);
            int i6 = constraintSetColorUtils.IsEnabledMessageCompanion(i5).IsEnabledMessage.IPostMessageServiceStub;
            int i7 = constraintSetColorUtils.IsEnabledMessageCompanion(i5).IsEnabledMessage.ITrustedWebActivityCallback_Parcel;
        }
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        for (MotionScene.Transition transition3 : this.ICustomTabsCallback_Parcel.Messages_gKt) {
            MotionScene.Transition transition4 = this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion;
            Context context = getContext();
            if (transition3.IsEnabledMessage != -1) {
                context.getResources().getResourceEntryName(transition3.IsEnabledMessage);
            }
            if (transition3.ColorUtils != -1) {
                context.getResources().getResourceEntryName(transition3.ColorUtils);
            }
            int i8 = transition3.ColorUtilsCompanion;
            int i9 = transition3.IsEnabledMessage;
            int i10 = transition3.ColorUtils;
            int i11 = transition3.IsEnabledMessage;
            int i12 = transition3.ColorUtils;
            Debug.ColorUtils(getContext(), i11);
            Debug.ColorUtils(getContext(), i12);
            sparseIntArray.get(i11);
            sparseIntArray2.get(i12);
            sparseIntArray.put(i11, i12);
            sparseIntArray2.put(i12, i11);
            this.ICustomTabsCallback_Parcel.ColorUtils(i11);
            this.ICustomTabsCallback_Parcel.ColorUtils(i12);
        }
    }

    public void setDebugMode(int i) {
        this.FlutterError = i;
        invalidate();
    }

    private boolean FlutterError(float f, float f2, View view, MotionEvent motionEvent) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (FlutterError(view.getLeft() + f, view.getTop() + f2, viewGroup.getChildAt(i), motionEvent)) {
                    return true;
                }
            }
        }
        this.ITrustedWebActivityCallbackStubProxy.set(view.getLeft() + f, view.getTop() + f2, f + view.getRight(), f2 + view.getBottom());
        if (motionEvent.getAction() == 0) {
            if (this.ITrustedWebActivityCallbackStubProxy.contains(motionEvent.getX(), motionEvent.getY()) && view.onTouchEvent(motionEvent)) {
                return true;
            }
        } else if (view.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        MotionScene.Transition transition;
        TouchResponse touchResponse;
        int i;
        RectF rectFFlutterError;
        MotionScene motionScene = this.ICustomTabsCallback_Parcel;
        if (motionScene != null && this.WakelockPlusApiCompanioncodec2 && (transition = motionScene.IsEnabledMessageCompanion) != null && (!transition.FlutterError) && (touchResponse = transition.Messages_gKt) != null && ((motionEvent.getAction() != 0 || (rectFFlutterError = touchResponse.FlutterError(this, new RectF())) == null || rectFFlutterError.contains(motionEvent.getX(), motionEvent.getY())) && (i = touchResponse._CREATION) != -1)) {
            View view = this.IconCompatParcelizer;
            if (view == null || view.getId() != i) {
                this.IconCompatParcelizer = findViewById(i);
            }
            if (this.IconCompatParcelizer != null) {
                this.ITrustedWebActivityCallbackStubProxy.set(r0.getLeft(), this.IconCompatParcelizer.getTop(), this.IconCompatParcelizer.getRight(), this.IconCompatParcelizer.getBottom());
                if (this.ITrustedWebActivityCallbackStubProxy.contains(motionEvent.getX(), motionEvent.getY()) && !FlutterError(0.0f, 0.0f, this.IconCompatParcelizer, motionEvent)) {
                    return onTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        MotionScene motionScene = this.ICustomTabsCallback_Parcel;
        if (motionScene != null && this.WakelockPlusApiCompanioncodec2 && motionScene.ColorUtilsCompanion()) {
            if (this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion != null && !(!r0.FlutterError)) {
                return super.onTouchEvent(motionEvent);
            }
            this.ICustomTabsCallback_Parcel.IsEnabledMessage(motionEvent, this.ColorUtilsCompanion, this);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        MotionScene motionScene = this.ICustomTabsCallback_Parcel;
        if (motionScene != null && (i = this.ColorUtilsCompanion) != -1) {
            ConstraintSet constraintSetColorUtils = motionScene.ColorUtils(i);
            this.ICustomTabsCallback_Parcel.IsEnabledMessage(this);
            if (constraintSetColorUtils != null) {
                constraintSetColorUtils.IsEnabledMessageCompanion(this);
            }
            this.IsEnabledMessage = this.ColorUtilsCompanion;
        }
        FlutterError();
        StateCache stateCache = this.MediaBrowserCompat;
        if (stateCache != null) {
            stateCache.FlutterError();
            return;
        }
        MotionScene motionScene2 = this.ICustomTabsCallback_Parcel;
        if (motionScene2 == null || motionScene2.IsEnabledMessageCompanion == null || this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion.IsEnabledMessageCompanion != 4) {
            return;
        }
        ColorUtilsCompanion(1.0f);
        IsEnabledMessage(TransitionState.SETUP);
        IsEnabledMessage(TransitionState.MOVING);
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        MotionScene motionScene = this.ICustomTabsCallback_Parcel;
        if (motionScene != null) {
            motionScene.IsEnabledMessageCompanion(isRtl());
        }
    }

    final void FlutterError() {
        MotionScene motionScene;
        MotionScene.Transition transition;
        MotionScene motionScene2 = this.ICustomTabsCallback_Parcel;
        if (motionScene2 == null) {
            return;
        }
        if (motionScene2.IsEnabledMessageCompanion(this, this.ColorUtilsCompanion)) {
            requestLayout();
            return;
        }
        int i = this.ColorUtilsCompanion;
        if (i != -1) {
            this.ICustomTabsCallback_Parcel.ColorUtils(this, i);
        }
        if (!this.ICustomTabsCallback_Parcel.ColorUtilsCompanion() || (transition = (motionScene = this.ICustomTabsCallback_Parcel).IsEnabledMessageCompanion) == null || transition.Messages_gKt == null) {
            return;
        }
        motionScene.IsEnabledMessageCompanion.Messages_gKt.IsEnabledMessageCompanion();
    }

    final void ColorUtilsCompanion(int i, float f, float f2, float f3, float[] fArr) {
        HashMap<View, MotionController> map = this.ToggleMessage;
        View viewById = getViewById(i);
        MotionController motionController = map.get(viewById);
        if (motionController == null) {
            if (viewById != null) {
                viewById.getContext().getResources().getResourceName(i);
            }
        } else {
            motionController.IsEnabledMessageCompanion(f, f2, f3, fArr);
            float y = viewById.getY();
            this.ITrustedWebActivityServiceDefault = f;
            this.ITrustedWebActivityService = y;
        }
    }

    private void ColorUtils() {
        ArrayList<TransitionListener> arrayList;
        if ((this.ITrustedWebActivityCallback == null && ((arrayList = this.ITrustedWebActivityCallbackDefault) == null || arrayList.isEmpty())) || this.INotificationSideChannelStub == this.IPostMessageServiceStubProxy) {
            return;
        }
        if (this.AudioAttributesImplApi21Parcelizer != -1) {
            ArrayList<TransitionListener> arrayList2 = this.ITrustedWebActivityCallbackDefault;
            if (arrayList2 != null) {
                for (TransitionListener transitionListener : arrayList2) {
                }
            }
            this.CoroutineDebuggingKt = true;
        }
        this.AudioAttributesImplApi21Parcelizer = -1;
        float f = this.IPostMessageServiceStubProxy;
        this.INotificationSideChannelStub = f;
        TransitionListener transitionListener2 = this.ITrustedWebActivityCallback;
        if (transitionListener2 != null) {
            transitionListener2.ColorUtils(f);
        }
        ArrayList<TransitionListener> arrayList3 = this.ITrustedWebActivityCallbackDefault;
        if (arrayList3 != null) {
            Iterator<TransitionListener> it = arrayList3.iterator();
            while (it.hasNext()) {
                it.next().ColorUtils(this.IPostMessageServiceStubProxy);
            }
        }
        this.CoroutineDebuggingKt = true;
    }

    private void Messages_gKt() {
        int iIntValue;
        ArrayList<TransitionListener> arrayList;
        if ((this.ITrustedWebActivityCallback != null || ((arrayList = this.ITrustedWebActivityCallbackDefault) != null && !arrayList.isEmpty())) && this.AudioAttributesImplApi21Parcelizer == -1) {
            this.AudioAttributesImplApi21Parcelizer = this.ColorUtilsCompanion;
            if (this.IPostMessageService.isEmpty()) {
                iIntValue = -1;
            } else {
                iIntValue = this.IPostMessageService.get(r0.size() - 1).intValue();
            }
            int i = this.ColorUtilsCompanion;
            if (iIntValue != i && i != -1) {
                this.IPostMessageService.add(Integer.valueOf(i));
            }
        }
        IsEnabledMessage();
    }

    private void IsEnabledMessage() {
        ArrayList<TransitionListener> arrayList;
        if (this.ITrustedWebActivityCallback == null && ((arrayList = this.ITrustedWebActivityCallbackDefault) == null || arrayList.isEmpty())) {
            return;
        }
        this.CoroutineDebuggingKt = false;
        for (Integer num : this.IPostMessageService) {
            ArrayList<TransitionListener> arrayList2 = this.ITrustedWebActivityCallbackDefault;
            if (arrayList2 != null) {
                for (TransitionListener transitionListener : arrayList2) {
                }
            }
        }
        this.IPostMessageService.clear();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.ITrustedWebActivityCallbackDefault == null) {
                this.ITrustedWebActivityCallbackDefault = new ArrayList<>();
            }
            this.ITrustedWebActivityCallbackDefault.add(motionHelper);
            if (motionHelper.FlutterError) {
                if (this.write == null) {
                    this.write = new ArrayList<>();
                }
                this.write.add(motionHelper);
            }
            if (motionHelper.ColorUtils) {
                if (this.AudioAttributesImplApi26Parcelizer == null) {
                    this.AudioAttributesImplApi26Parcelizer = new ArrayList<>();
                }
                this.AudioAttributesImplApi26Parcelizer.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<MotionHelper> arrayList = this.write;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<MotionHelper> arrayList2 = this.AudioAttributesImplApi26Parcelizer;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    public void setOnShow(float f) {
        ArrayList<MotionHelper> arrayList = this.write;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.write.get(i).setProgress(f);
            }
        }
    }

    public void setOnHide(float f) {
        ArrayList<MotionHelper> arrayList = this.AudioAttributesImplApi26Parcelizer;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.AudioAttributesImplApi26Parcelizer.get(i).setProgress(f);
            }
        }
    }

    public void setTransitionDuration(int i) {
        MotionScene motionScene = this.ICustomTabsCallback_Parcel;
        if (motionScene == null) {
            return;
        }
        MotionScene.Transition transition = motionScene.IsEnabledMessageCompanion;
        if (transition != null) {
            transition.ColorUtilsCompanion = i;
        } else {
            motionScene.FlutterError = i;
        }
    }

    static /* synthetic */ void IsEnabledMessage(MotionLayout motionLayout) {
        int childCount = motionLayout.getChildCount();
        motionLayout.ICustomTabsServiceDefault.IsEnabledMessageCompanion();
        motionLayout.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
        int width = motionLayout.getWidth();
        int height = motionLayout.getHeight();
        MotionScene.Transition transition = motionLayout.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion;
        int i = transition != null ? transition._BOUNDARY : -1;
        int i2 = 0;
        if (i != -1) {
            for (int i3 = 0; i3 < childCount; i3++) {
                MotionController motionController = motionLayout.ToggleMessage.get(motionLayout.getChildAt(i3));
                if (motionController != null) {
                    motionController.WakelockPlusApiCodec = i;
                }
            }
        }
        for (int i4 = 0; i4 < childCount; i4++) {
            MotionController motionController2 = motionLayout.ToggleMessage.get(motionLayout.getChildAt(i4));
            if (motionController2 != null) {
                motionLayout.ICustomTabsCallback_Parcel.ColorUtils(motionController2);
                float f = motionLayout.IPostMessageServiceDefault;
                motionController2.IsEnabledMessageCompanion(width, height, System.nanoTime());
            }
        }
        MotionScene.Transition transition2 = motionLayout.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion;
        float f2 = transition2 != null ? transition2.ICustomTabsCallback : 0.0f;
        if (f2 != 0.0f) {
            boolean z = ((double) f2) < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            float fAbs = Math.abs(f2);
            float fMin = Float.MAX_VALUE;
            float fMax = -3.4028235E38f;
            float fMin2 = Float.MAX_VALUE;
            float fMax2 = -3.4028235E38f;
            for (int i5 = 0; i5 < childCount; i5++) {
                MotionController motionController3 = motionLayout.ToggleMessage.get(motionLayout.getChildAt(i5));
                if (!Float.isNaN(motionController3.ArtificialStackFrames)) {
                    for (int i6 = 0; i6 < childCount; i6++) {
                        MotionController motionController4 = motionLayout.ToggleMessage.get(motionLayout.getChildAt(i6));
                        if (!Float.isNaN(motionController4.ArtificialStackFrames)) {
                            fMin = Math.min(fMin, motionController4.ArtificialStackFrames);
                            fMax = Math.max(fMax, motionController4.ArtificialStackFrames);
                        }
                    }
                    while (i2 < childCount) {
                        MotionController motionController5 = motionLayout.ToggleMessage.get(motionLayout.getChildAt(i2));
                        if (!Float.isNaN(motionController5.ArtificialStackFrames)) {
                            motionController5.ICustomTabsCallback = 1.0f / (1.0f - fAbs);
                            if (z) {
                                motionController5.WakelockPlusApiCompanionExternalSyntheticLambda0 = fAbs - (((fMax - motionController5.ArtificialStackFrames) / (fMax - fMin)) * fAbs);
                            } else {
                                motionController5.WakelockPlusApiCompanionExternalSyntheticLambda0 = fAbs - (((motionController5.ArtificialStackFrames - fMin) * fAbs) / (fMax - fMin));
                            }
                        }
                        i2++;
                    }
                    return;
                }
                float f3 = motionController3.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda0;
                float f4 = motionController3.ColorUtils._CREATION;
                float f5 = z ? f4 - f3 : f4 + f3;
                fMin2 = Math.min(fMin2, f5);
                fMax2 = Math.max(fMax2, f5);
            }
            while (i2 < childCount) {
                MotionController motionController6 = motionLayout.ToggleMessage.get(motionLayout.getChildAt(i2));
                float f6 = motionController6.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda0;
                float f7 = motionController6.ColorUtils._CREATION;
                float f8 = z ? f7 - f6 : f7 + f6;
                motionController6.ICustomTabsCallback = 1.0f / (1.0f - fAbs);
                motionController6.WakelockPlusApiCompanionExternalSyntheticLambda0 = fAbs - (((f8 - fMin2) * fAbs) / (fMax2 - fMin2));
                i2++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:295:0x0209 A[PHI: r2
      0x0209: PHI (r2v3 int) = (r2v1 int), (r2v4 int) binds: [B:300:0x0216, B:293:0x0206] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void FlutterError(boolean r23) {
        /*
            Method dump skipped, instruction units count: 556
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.FlutterError(boolean):void");
    }

    public final void FlutterError(int i, float f, float f2) {
        if (this.ICustomTabsCallback_Parcel == null || this.IEngagementSignalsCallbackStubProxy == f) {
            return;
        }
        this.AudioAttributesImplBaseParcelizer = true;
        this.ITrustedWebActivityCallback_Parcel = System.nanoTime();
        float f3 = (this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion != null ? r2.ColorUtilsCompanion : r1.FlutterError) / 1000.0f;
        this.IPostMessageServiceDefault = f3;
        this.IEngagementSignalsCallback_Parcel = f;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
        float f4 = 0.0f;
        if (i == 0 || i == 1 || i == 2) {
            if (i == 1) {
                f = 0.0f;
            } else if (i == 2) {
                f = 1.0f;
            }
            StopLogic stopLogic = this.MediaBrowserCompatCallbackHandler;
            float f5 = this.IEngagementSignalsCallbackStubProxy;
            MotionScene motionScene = this.ICustomTabsCallback_Parcel;
            MotionScene.Transition transition = motionScene.IsEnabledMessageCompanion;
            float f6 = (transition == null || transition.Messages_gKt == null) ? 0.0f : motionScene.IsEnabledMessageCompanion.Messages_gKt.WakelockPlusApiCompanion;
            MotionScene motionScene2 = this.ICustomTabsCallback_Parcel;
            MotionScene.Transition transition2 = motionScene2.IsEnabledMessageCompanion;
            stopLogic.IsEnabledMessageCompanion(f5, f, f2, f3, f6, (transition2 == null || transition2.Messages_gKt == null) ? 0.0f : motionScene2.IsEnabledMessageCompanion.Messages_gKt.WakelockPlusApi);
            int i2 = this.ColorUtilsCompanion;
            this.IEngagementSignalsCallback_Parcel = f;
            this.ColorUtilsCompanion = i2;
            this.WakelockPlusApiCodec = this.MediaBrowserCompatCallbackHandler;
        } else if (i == 4) {
            DecelerateInterpolator decelerateInterpolator = this.INotificationSideChannel;
            float f7 = this.IEngagementSignalsCallbackStubProxy;
            MotionScene motionScene3 = this.ICustomTabsCallback_Parcel;
            MotionScene.Transition transition3 = motionScene3.IsEnabledMessageCompanion;
            if (transition3 != null && transition3.Messages_gKt != null) {
                f4 = motionScene3.IsEnabledMessageCompanion.Messages_gKt.WakelockPlusApiCompanion;
            }
            decelerateInterpolator.IsEnabledMessage = f2;
            decelerateInterpolator.FlutterError = f7;
            decelerateInterpolator.IsEnabledMessageCompanion = f4;
            this.WakelockPlusApiCodec = this.INotificationSideChannel;
        } else if (i == 5) {
            float f8 = this.IEngagementSignalsCallbackStubProxy;
            MotionScene motionScene4 = this.ICustomTabsCallback_Parcel;
            MotionScene.Transition transition4 = motionScene4.IsEnabledMessageCompanion;
            if (ColorUtils(f2, f8, (transition4 == null || transition4.Messages_gKt == null) ? 0.0f : motionScene4.IsEnabledMessageCompanion.Messages_gKt.WakelockPlusApiCompanion)) {
                DecelerateInterpolator decelerateInterpolator2 = this.INotificationSideChannel;
                float f9 = this.IEngagementSignalsCallbackStubProxy;
                MotionScene motionScene5 = this.ICustomTabsCallback_Parcel;
                MotionScene.Transition transition5 = motionScene5.IsEnabledMessageCompanion;
                if (transition5 != null && transition5.Messages_gKt != null) {
                    f4 = motionScene5.IsEnabledMessageCompanion.Messages_gKt.WakelockPlusApiCompanion;
                }
                decelerateInterpolator2.IsEnabledMessage = f2;
                decelerateInterpolator2.FlutterError = f9;
                decelerateInterpolator2.IsEnabledMessageCompanion = f4;
                this.WakelockPlusApiCodec = this.INotificationSideChannel;
            } else {
                StopLogic stopLogic2 = this.MediaBrowserCompatCallbackHandler;
                float f10 = this.IEngagementSignalsCallbackStubProxy;
                float f11 = this.IPostMessageServiceDefault;
                MotionScene motionScene6 = this.ICustomTabsCallback_Parcel;
                MotionScene.Transition transition6 = motionScene6.IsEnabledMessageCompanion;
                float f12 = (transition6 == null || transition6.Messages_gKt == null) ? 0.0f : motionScene6.IsEnabledMessageCompanion.Messages_gKt.WakelockPlusApiCompanion;
                MotionScene motionScene7 = this.ICustomTabsCallback_Parcel;
                MotionScene.Transition transition7 = motionScene7.IsEnabledMessageCompanion;
                stopLogic2.IsEnabledMessageCompanion(f10, f, f2, f11, f12, (transition7 == null || transition7.Messages_gKt == null) ? 0.0f : motionScene7.IsEnabledMessageCompanion.Messages_gKt.WakelockPlusApi);
                this._CREATION = 0.0f;
                int i3 = this.ColorUtilsCompanion;
                this.IEngagementSignalsCallback_Parcel = f;
                this.ColorUtilsCompanion = i3;
                this.WakelockPlusApiCodec = this.MediaBrowserCompatCallbackHandler;
            }
        }
        this.MediaBrowserCompatConnectionCallback = false;
        this.ITrustedWebActivityCallback_Parcel = System.nanoTime();
        invalidate();
    }

    public void setTransition(int i) {
        MotionScene.Transition next;
        MotionScene motionScene = this.ICustomTabsCallback_Parcel;
        if (motionScene != null) {
            Iterator<MotionScene.Transition> it = motionScene.Messages_gKt.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (next.ArtificialStackFrames == i) {
                        break;
                    }
                }
            }
            this.IsEnabledMessage = next.IsEnabledMessage;
            this.WakelockPlusApi = next.ColorUtils;
            if (isAttachedToWindow()) {
                int i2 = this.ColorUtilsCompanion;
                float f = i2 == this.IsEnabledMessage ? 0.0f : i2 == this.WakelockPlusApi ? 1.0f : Float.NaN;
                MotionScene motionScene2 = this.ICustomTabsCallback_Parcel;
                motionScene2.IsEnabledMessageCompanion = next;
                if (next != null && next.Messages_gKt != null) {
                    motionScene2.IsEnabledMessageCompanion.Messages_gKt.ColorUtilsCompanion(motionScene2.IsEnabledMessage);
                }
                Model model = this.ICustomTabsServiceDefault;
                ConstraintWidgetContainer constraintWidgetContainer = this.mLayoutWidget;
                model.ColorUtils(this.ICustomTabsCallback_Parcel.ColorUtils(this.IsEnabledMessage), this.ICustomTabsCallback_Parcel.ColorUtils(this.WakelockPlusApi));
                this.ICustomTabsServiceDefault.FlutterError();
                invalidate();
                this.IEngagementSignalsCallbackStubProxy = !Float.isNaN(f) ? f : 0.0f;
                if (Float.isNaN(f)) {
                    Debug.IsEnabledMessageCompanion();
                    ColorUtilsCompanion(0.0f);
                    return;
                } else {
                    setProgress(f);
                    return;
                }
            }
            if (this.MediaBrowserCompat == null) {
                this.MediaBrowserCompat = new StateCache();
            }
            this.MediaBrowserCompat.WakelockPlusApi = this.IsEnabledMessage;
            this.MediaBrowserCompat.FlutterError = this.WakelockPlusApi;
        }
    }

    public void setTransitionListener(TransitionListener transitionListener) {
        this.ITrustedWebActivityCallback = transitionListener;
    }

    public void setInteractionEnabled(boolean z) {
        this.WakelockPlusApiCompanioncodec2 = z;
    }
}
