package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseKeyframeAnimation<K, A> {
    protected LottieValueCallback<A> ColorUtils;
    private Keyframe<K> ToggleMessageCompanion;
    private Keyframe<K> WakelockPlusApi;
    private final List<? extends Keyframe<K>> WakelockPlusApiCompanioncodec2;
    public final List<AnimationListener> IsEnabledMessageCompanion = new ArrayList(1);
    public boolean FlutterError = false;
    public float IsEnabledMessage = 0.0f;
    private float Messages_gKt = -1.0f;
    private A WakelockPlusApiCompanion = null;
    private float ToggleMessage = -1.0f;
    private float ColorUtilsCompanion = -1.0f;

    public interface AnimationListener {
        void onValueChanged();
    }

    abstract A ColorUtilsCompanion(Keyframe<K> keyframe, float f);

    BaseKeyframeAnimation(List<? extends Keyframe<K>> list) {
        this.WakelockPlusApiCompanioncodec2 = list;
    }

    public void ColorUtils(float f) {
        if (this.WakelockPlusApiCompanioncodec2.isEmpty()) {
            return;
        }
        Keyframe<K> keyframeColorUtils = ColorUtils();
        if (f < ToggleMessage()) {
            f = ToggleMessage();
        } else if (f > IsEnabledMessageCompanion()) {
            f = IsEnabledMessageCompanion();
        }
        if (f == this.IsEnabledMessage) {
            return;
        }
        this.IsEnabledMessage = f;
        Keyframe<K> keyframeColorUtils2 = ColorUtils();
        if (keyframeColorUtils == keyframeColorUtils2 && keyframeColorUtils2.Messages_gKt == null) {
            return;
        }
        ToggleMessageCompanion();
    }

    public void ToggleMessageCompanion() {
        for (int i = 0; i < this.IsEnabledMessageCompanion.size(); i++) {
            this.IsEnabledMessageCompanion.get(i).onValueChanged();
        }
    }

    final float FlutterError() {
        if (this.FlutterError) {
            return 0.0f;
        }
        Keyframe<K> keyframeColorUtils = ColorUtils();
        if (keyframeColorUtils.Messages_gKt == null) {
            return 0.0f;
        }
        return (this.IsEnabledMessage - keyframeColorUtils.ColorUtils()) / (keyframeColorUtils.ColorUtilsCompanion() - keyframeColorUtils.ColorUtils());
    }

    protected final float ColorUtilsCompanion() {
        Keyframe<K> keyframeColorUtils = ColorUtils();
        if (keyframeColorUtils.Messages_gKt == null) {
            return 0.0f;
        }
        return keyframeColorUtils.Messages_gKt.getInterpolation(FlutterError());
    }

    private float ToggleMessage() {
        if (this.ToggleMessage == -1.0f) {
            this.ToggleMessage = this.WakelockPlusApiCompanioncodec2.isEmpty() ? 0.0f : this.WakelockPlusApiCompanioncodec2.get(0).ColorUtils();
        }
        return this.ToggleMessage;
    }

    float IsEnabledMessageCompanion() {
        float fColorUtilsCompanion;
        if (this.ColorUtilsCompanion == -1.0f) {
            if (this.WakelockPlusApiCompanioncodec2.isEmpty()) {
                fColorUtilsCompanion = 1.0f;
            } else {
                fColorUtilsCompanion = this.WakelockPlusApiCompanioncodec2.get(r0.size() - 1).ColorUtilsCompanion();
            }
            this.ColorUtilsCompanion = fColorUtilsCompanion;
        }
        return this.ColorUtilsCompanion;
    }

    public A IsEnabledMessage() {
        Keyframe<K> keyframeColorUtils = ColorUtils();
        float fColorUtilsCompanion = ColorUtilsCompanion();
        if (this.ColorUtils == null && keyframeColorUtils == this.ToggleMessageCompanion && this.Messages_gKt == fColorUtilsCompanion) {
            return this.WakelockPlusApiCompanion;
        }
        this.ToggleMessageCompanion = keyframeColorUtils;
        this.Messages_gKt = fColorUtilsCompanion;
        A aColorUtilsCompanion = ColorUtilsCompanion(keyframeColorUtils, fColorUtilsCompanion);
        this.WakelockPlusApiCompanion = aColorUtilsCompanion;
        return aColorUtilsCompanion;
    }

    protected final Keyframe<K> ColorUtils() {
        Keyframe<K> keyframe = this.WakelockPlusApi;
        if (keyframe != null) {
            float f = this.IsEnabledMessage;
            if (f >= keyframe.ColorUtils() && f < keyframe.ColorUtilsCompanion()) {
                return this.WakelockPlusApi;
            }
        }
        Keyframe<K> keyframe2 = this.WakelockPlusApiCompanioncodec2.get(r0.size() - 1);
        if (this.IsEnabledMessage < keyframe2.ColorUtils()) {
            for (int size = this.WakelockPlusApiCompanioncodec2.size() - 1; size >= 0; size--) {
                keyframe2 = this.WakelockPlusApiCompanioncodec2.get(size);
                float f2 = this.IsEnabledMessage;
                if (f2 >= keyframe2.ColorUtils() && f2 < keyframe2.ColorUtilsCompanion()) {
                    break;
                }
            }
        }
        this.WakelockPlusApi = keyframe2;
        return keyframe2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void IsEnabledMessageCompanion(LottieValueCallback<A> lottieValueCallback) {
        LottieValueCallback<A> lottieValueCallback2 = this.ColorUtils;
        if (lottieValueCallback2 != null) {
            lottieValueCallback2.FlutterError = null;
        }
        this.ColorUtils = lottieValueCallback;
        if (lottieValueCallback != null) {
            lottieValueCallback.FlutterError = this;
        }
    }
}
