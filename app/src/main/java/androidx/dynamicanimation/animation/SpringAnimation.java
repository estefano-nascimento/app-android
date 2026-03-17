package androidx.dynamicanimation.animation;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import androidx.dynamicanimation.animation.DynamicAnimation;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes2.dex */
public final class SpringAnimation extends DynamicAnimation<SpringAnimation> {
    private boolean ICustomTabsCallbackStub;
    public SpringForce ICustomTabsService;
    private float ICustomTabsServiceStubProxy;

    public <K> SpringAnimation(K k, FloatPropertyCompat<K> floatPropertyCompat) {
        super(k, floatPropertyCompat);
        this.ICustomTabsService = null;
        this.ICustomTabsServiceStubProxy = Float.MAX_VALUE;
        this.ICustomTabsCallbackStub = false;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public final void FlutterError() {
        IsEnabledMessage();
        SpringForce springForce = this.ICustomTabsService;
        double dAbs = Math.abs(IsEnabledMessageCompanion());
        springForce.FlutterError = dAbs;
        springForce.WakelockPlusApi = dAbs * 62.5d;
        super.FlutterError();
    }

    public final void ColorUtilsCompanion() {
        if (this.ICustomTabsService.IsEnabledMessage <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this._CREATION) {
            this.ICustomTabsCallbackStub = true;
        }
    }

    private void IsEnabledMessage() {
        SpringForce springForce = this.ICustomTabsService;
        if (springForce == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double d = (float) springForce.IsEnabledMessageCompanion;
        if (d > this.ICustomTabsCallbackDefault) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (d < this.CoroutineDebuggingKt) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
    }

    public final void FlutterError(float f) {
        if (this._CREATION) {
            this.ICustomTabsServiceStubProxy = f;
            return;
        }
        if (this.ICustomTabsService == null) {
            this.ICustomTabsService = new SpringForce(f);
        }
        this.ICustomTabsService.IsEnabledMessageCompanion = f;
        IsEnabledMessage();
        SpringForce springForce = this.ICustomTabsService;
        double dAbs = Math.abs(IsEnabledMessageCompanion());
        springForce.FlutterError = dAbs;
        springForce.WakelockPlusApi = dAbs * 62.5d;
        super.FlutterError();
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    final boolean FlutterError(float f, float f2) {
        SpringForce springForce = this.ICustomTabsService;
        return ((double) Math.abs(f2)) < springForce.WakelockPlusApi && ((double) Math.abs(f - ((float) springForce.IsEnabledMessageCompanion))) < springForce.FlutterError;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    final boolean ColorUtilsCompanion(long j) {
        if (this.ICustomTabsCallbackStub) {
            float f = this.ICustomTabsServiceStubProxy;
            if (f != Float.MAX_VALUE) {
                this.ICustomTabsService.IsEnabledMessageCompanion = f;
                this.ICustomTabsServiceStubProxy = Float.MAX_VALUE;
            }
            this.ICustomTabsCallbackStubProxy = (float) this.ICustomTabsService.IsEnabledMessageCompanion;
            this.ICustomTabsCallback_Parcel = 0.0f;
            this.ICustomTabsCallbackStub = false;
            return true;
        }
        if (this.ICustomTabsServiceStubProxy == Float.MAX_VALUE) {
            DynamicAnimation.MassState massStateColorUtils = this.ICustomTabsService.ColorUtils(this.ICustomTabsCallbackStubProxy, this.ICustomTabsCallback_Parcel, j);
            this.ICustomTabsCallbackStubProxy = massStateColorUtils.ColorUtils;
            this.ICustomTabsCallback_Parcel = massStateColorUtils.IsEnabledMessage;
        } else {
            double d = this.ICustomTabsService.IsEnabledMessageCompanion;
            long j2 = j / 2;
            DynamicAnimation.MassState massStateColorUtils2 = this.ICustomTabsService.ColorUtils(this.ICustomTabsCallbackStubProxy, this.ICustomTabsCallback_Parcel, j2);
            this.ICustomTabsService.IsEnabledMessageCompanion = this.ICustomTabsServiceStubProxy;
            this.ICustomTabsServiceStubProxy = Float.MAX_VALUE;
            DynamicAnimation.MassState massStateColorUtils3 = this.ICustomTabsService.ColorUtils(massStateColorUtils2.ColorUtils, massStateColorUtils2.IsEnabledMessage, j2);
            this.ICustomTabsCallbackStubProxy = massStateColorUtils3.ColorUtils;
            this.ICustomTabsCallback_Parcel = massStateColorUtils3.IsEnabledMessage;
        }
        this.ICustomTabsCallbackStubProxy = Math.max(this.ICustomTabsCallbackStubProxy, this.CoroutineDebuggingKt);
        this.ICustomTabsCallbackStubProxy = Math.min(this.ICustomTabsCallbackStubProxy, this.ICustomTabsCallbackDefault);
        if (!FlutterError(this.ICustomTabsCallbackStubProxy, this.ICustomTabsCallback_Parcel)) {
            return false;
        }
        this.ICustomTabsCallbackStubProxy = (float) this.ICustomTabsService.IsEnabledMessageCompanion;
        this.ICustomTabsCallback_Parcel = 0.0f;
        return true;
    }
}
