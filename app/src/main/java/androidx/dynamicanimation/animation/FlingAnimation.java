package androidx.dynamicanimation.animation;

import androidx.dynamicanimation.animation.DynamicAnimation;

/* JADX INFO: loaded from: classes6.dex */
public final class FlingAnimation extends DynamicAnimation<FlingAnimation> {
    private final DragForce ICustomTabsCallbackStub;

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    final boolean ColorUtilsCompanion(long j) {
        DragForce dragForce = this.ICustomTabsCallbackStub;
        float f = this.ICustomTabsCallbackStubProxy;
        float f2 = this.ICustomTabsCallback_Parcel;
        float f3 = j;
        dragForce.ColorUtils.IsEnabledMessage = (float) (((double) f2) * Math.exp((f3 / 1000.0f) * dragForce.FlutterError));
        DynamicAnimation.MassState massState = dragForce.ColorUtils;
        float f4 = f2 / dragForce.FlutterError;
        massState.ColorUtils = (float) (((double) (f - f4)) + (((double) f4) * Math.exp((r4 * f3) / 1000.0f)));
        float f5 = dragForce.ColorUtils.ColorUtils;
        if (Math.abs(dragForce.ColorUtils.IsEnabledMessage) < dragForce.ColorUtilsCompanion) {
            dragForce.ColorUtils.IsEnabledMessage = 0.0f;
        }
        DynamicAnimation.MassState massState2 = dragForce.ColorUtils;
        this.ICustomTabsCallbackStubProxy = massState2.ColorUtils;
        this.ICustomTabsCallback_Parcel = massState2.IsEnabledMessage;
        if (this.ICustomTabsCallbackStubProxy < this.CoroutineDebuggingKt) {
            this.ICustomTabsCallbackStubProxy = this.CoroutineDebuggingKt;
            return true;
        }
        if (this.ICustomTabsCallbackStubProxy <= this.ICustomTabsCallbackDefault) {
            return FlutterError(this.ICustomTabsCallbackStubProxy, this.ICustomTabsCallback_Parcel);
        }
        this.ICustomTabsCallbackStubProxy = this.ICustomTabsCallbackDefault;
        return true;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    final boolean FlutterError(float f, float f2) {
        if (f < this.ICustomTabsCallbackDefault && f > this.CoroutineDebuggingKt) {
            if (Math.abs(f2) >= this.ICustomTabsCallbackStub.ColorUtilsCompanion) {
                return false;
            }
        }
        return true;
    }

    static final class DragForce implements Force {
        float ColorUtilsCompanion;
        float FlutterError = -4.2f;
        final DynamicAnimation.MassState ColorUtils = new DynamicAnimation.MassState();

        DragForce() {
        }
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public final /* bridge */ /* synthetic */ DynamicAnimation ColorUtilsCompanion(float f) {
        super.ColorUtilsCompanion(f);
        return this;
    }
}
