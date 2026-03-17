package androidx.dynamicanimation.animation;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.dynamicanimation.animation.AnimationHandler;
import androidx.dynamicanimation.animation.DynamicAnimation;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DynamicAnimation<T extends DynamicAnimation<T>> implements AnimationHandler.AnimationFrameCallback {
    private float ICustomTabsCallbackStub;
    final Object ICustomTabsServiceDefault;
    final FloatPropertyCompat _BOUNDARY;
    public static final ViewProperty ToggleMessage = new ViewProperty("translationX") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.1
        {
            byte b = 0;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ float getValue(View view) {
            return view.getTranslationX();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ void setValue(View view, float f) {
            view.setTranslationX(f);
        }
    };
    public static final ViewProperty ToggleMessageCompanion = new ViewProperty("translationY") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.2
        {
            byte b = 0;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ float getValue(View view) {
            return view.getTranslationY();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ void setValue(View view, float f) {
            view.setTranslationY(f);
        }
    };
    public static final ViewProperty WakelockPlusApiCompanioncodec2 = new ViewProperty("translationZ") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.3
        {
            byte b = 0;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ float getValue(View view) {
            return ViewCompat.ICustomTabsCallbackStub(view);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ void setValue(View view, float f) {
            ViewCompat.IsEnabledMessageCompanion(view, f);
        }
    };
    public static final ViewProperty ColorUtilsCompanion = new ViewProperty("scaleX") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.4
        {
            byte b = 0;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ float getValue(View view) {
            return view.getScaleX();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ void setValue(View view, float f) {
            view.setScaleX(f);
        }
    };
    public static final ViewProperty WakelockPlusApiCompanion = new ViewProperty("scaleY") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.5
        {
            byte b = 0;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ float getValue(View view) {
            return view.getScaleY();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ void setValue(View view, float f) {
            view.setScaleY(f);
        }
    };
    public static final ViewProperty IsEnabledMessageCompanion = new ViewProperty("rotation") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.6
        {
            byte b = 0;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ float getValue(View view) {
            return view.getRotation();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ void setValue(View view, float f) {
            view.setRotation(f);
        }
    };
    public static final ViewProperty IsEnabledMessage = new ViewProperty("rotationX") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.7
        {
            byte b = 0;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ float getValue(View view) {
            return view.getRotationX();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ void setValue(View view, float f) {
            view.setRotationX(f);
        }
    };
    public static final ViewProperty ColorUtils = new ViewProperty("rotationY") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.8
        {
            byte b = 0;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ float getValue(View view) {
            return view.getRotationY();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ void setValue(View view, float f) {
            view.setRotationY(f);
        }
    };
    public static final ViewProperty WakelockPlusApiCodec = new ViewProperty("x") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.9
        {
            byte b = 0;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ float getValue(View view) {
            return view.getX();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ void setValue(View view, float f) {
            view.setX(f);
        }
    };
    public static final ViewProperty ArtificialStackFrames = new ViewProperty("y") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.10
        {
            byte b = 0;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ float getValue(View view) {
            return view.getY();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ void setValue(View view, float f) {
            view.setY(f);
        }
    };
    public static final ViewProperty WakelockPlusApiCompanionExternalSyntheticLambda0 = new ViewProperty("z") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.11
        {
            byte b = 0;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ float getValue(View view) {
            return ViewCompat.ICustomTabsService_Parcel(view);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ void setValue(View view, float f) {
            ViewCompat.FlutterError(view, f);
        }
    };
    public static final ViewProperty FlutterError = new ViewProperty("alpha") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.12
        {
            byte b = 0;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ float getValue(View view) {
            return view.getAlpha();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ void setValue(View view, float f) {
            view.setAlpha(f);
        }
    };
    public static final ViewProperty WakelockPlusApi = new ViewProperty("scrollX") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.13
        {
            byte b = 0;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ float getValue(View view) {
            return view.getScrollX();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ void setValue(View view, float f) {
            view.setScrollX((int) f);
        }
    };
    public static final ViewProperty Messages_gKt = new ViewProperty("scrollY") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.14
        {
            byte b = 0;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ float getValue(View view) {
            return view.getScrollY();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final /* synthetic */ void setValue(View view, float f) {
            view.setScrollY((int) f);
        }
    };
    float ICustomTabsCallback_Parcel = 0.0f;
    public float ICustomTabsCallbackStubProxy = Float.MAX_VALUE;
    public boolean ICustomTabsCallback = false;
    boolean _CREATION = false;
    float ICustomTabsCallbackDefault = Float.MAX_VALUE;
    float CoroutineDebuggingKt = -3.4028235E38f;
    private long ICustomTabsService = 0;
    public final ArrayList<OnAnimationEndListener> WakelockPlusApiCompanionExternalSyntheticLambda1 = new ArrayList<>();
    private final ArrayList<OnAnimationUpdateListener> IEngagementSignalsCallback = new ArrayList<>();

    public interface OnAnimationEndListener {
        void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2);
    }

    public interface OnAnimationUpdateListener {
    }

    abstract boolean ColorUtilsCompanion(long j);

    abstract boolean FlutterError(float f, float f2);

    public static abstract class ViewProperty extends FloatPropertyCompat<View> {
        /* synthetic */ ViewProperty(String str, byte b) {
            this(str);
        }

        private ViewProperty(String str) {
            super(str);
        }
    }

    static class MassState {
        float ColorUtils;
        float IsEnabledMessage;

        MassState() {
        }
    }

    /* JADX INFO: renamed from: androidx.dynamicanimation.animation.DynamicAnimation$15, reason: invalid class name */
    class AnonymousClass15 extends FloatPropertyCompat {
        final /* synthetic */ FloatValueHolder FlutterError;

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(Object obj) {
            return this.FlutterError.getValue();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(Object obj, float f) {
            this.FlutterError.setValue(f);
        }
    }

    <K> DynamicAnimation(K k, FloatPropertyCompat<K> floatPropertyCompat) {
        float f;
        this.ICustomTabsServiceDefault = k;
        this._BOUNDARY = floatPropertyCompat;
        if (floatPropertyCompat == IsEnabledMessageCompanion || floatPropertyCompat == IsEnabledMessage || floatPropertyCompat == ColorUtils) {
            f = 0.1f;
        } else if (floatPropertyCompat == FlutterError) {
            this.ICustomTabsCallbackStub = 0.00390625f;
            return;
        } else {
            if (floatPropertyCompat == ColorUtilsCompanion || floatPropertyCompat == WakelockPlusApiCompanion) {
                this.ICustomTabsCallbackStub = 0.00390625f;
                return;
            }
            f = 1.0f;
        }
        this.ICustomTabsCallbackStub = f;
    }

    private static <T> void IsEnabledMessageCompanion(ArrayList<T> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public void FlutterError() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        boolean z = this._CREATION;
        if (z || z) {
            return;
        }
        this._CREATION = true;
        if (!this.ICustomTabsCallback) {
            this.ICustomTabsCallbackStubProxy = this._BOUNDARY.getValue(this.ICustomTabsServiceDefault);
        }
        float f = this.ICustomTabsCallbackStubProxy;
        if (f > this.ICustomTabsCallbackDefault || f < this.CoroutineDebuggingKt) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        AnimationHandler animationHandlerIsEnabledMessageCompanion = AnimationHandler.IsEnabledMessageCompanion();
        if (animationHandlerIsEnabledMessageCompanion.IsEnabledMessage.size() == 0) {
            if (animationHandlerIsEnabledMessageCompanion.WakelockPlusApiCompanion == null) {
                animationHandlerIsEnabledMessageCompanion.WakelockPlusApiCompanion = new AnimationHandler.FrameCallbackProvider16(animationHandlerIsEnabledMessageCompanion.FlutterError);
            }
            animationHandlerIsEnabledMessageCompanion.WakelockPlusApiCompanion.FlutterError();
        }
        if (animationHandlerIsEnabledMessageCompanion.IsEnabledMessage.contains(this)) {
            return;
        }
        animationHandlerIsEnabledMessageCompanion.IsEnabledMessage.add(this);
    }

    public final void ColorUtils() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
        }
        if (this._CREATION) {
            ColorUtils(true);
        }
    }

    @Override // androidx.dynamicanimation.animation.AnimationHandler.AnimationFrameCallback
    public final boolean ColorUtils(long j) {
        long j2 = this.ICustomTabsService;
        if (j2 == 0) {
            this.ICustomTabsService = j;
            FlutterError(this.ICustomTabsCallbackStubProxy);
            return false;
        }
        this.ICustomTabsService = j;
        boolean zColorUtilsCompanion = ColorUtilsCompanion(j - j2);
        float fMin = Math.min(this.ICustomTabsCallbackStubProxy, this.ICustomTabsCallbackDefault);
        this.ICustomTabsCallbackStubProxy = fMin;
        float fMax = Math.max(fMin, this.CoroutineDebuggingKt);
        this.ICustomTabsCallbackStubProxy = fMax;
        FlutterError(fMax);
        if (zColorUtilsCompanion) {
            ColorUtils(false);
        }
        return zColorUtilsCompanion;
    }

    private void ColorUtils(boolean z) {
        this._CREATION = false;
        AnimationHandler animationHandlerIsEnabledMessageCompanion = AnimationHandler.IsEnabledMessageCompanion();
        animationHandlerIsEnabledMessageCompanion.IsEnabledMessageCompanion.remove(this);
        int iIndexOf = animationHandlerIsEnabledMessageCompanion.IsEnabledMessage.indexOf(this);
        if (iIndexOf >= 0) {
            animationHandlerIsEnabledMessageCompanion.IsEnabledMessage.set(iIndexOf, null);
            animationHandlerIsEnabledMessageCompanion.WakelockPlusApi = true;
        }
        this.ICustomTabsService = 0L;
        this.ICustomTabsCallback = false;
        for (int i = 0; i < this.WakelockPlusApiCompanionExternalSyntheticLambda1.size(); i++) {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.get(i) != null) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1.get(i).onAnimationEnd(this, z, this.ICustomTabsCallbackStubProxy, this.ICustomTabsCallback_Parcel);
            }
        }
        IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
    }

    private void FlutterError(float f) {
        this._BOUNDARY.setValue(this.ICustomTabsServiceDefault, f);
        for (int i = 0; i < this.IEngagementSignalsCallback.size(); i++) {
            if (this.IEngagementSignalsCallback.get(i) != null) {
                this.IEngagementSignalsCallback.get(i);
            }
        }
        IsEnabledMessageCompanion(this.IEngagementSignalsCallback);
    }

    public T ColorUtilsCompanion(float f) {
        this.ICustomTabsCallback_Parcel = f;
        return this;
    }

    final float IsEnabledMessageCompanion() {
        return this.ICustomTabsCallbackStub * 0.75f;
    }
}
