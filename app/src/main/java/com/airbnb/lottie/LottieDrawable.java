package com.airbnb.lottie;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import com.airbnb.lottie.manager.FontAssetManager;
import com.airbnb.lottie.manager.ImageAssetManager;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.model.layer.CompositionLayer;
import com.airbnb.lottie.parser.LayerParser;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.LottieValueAnimator;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;
import com.airbnb.lottie.value.SimpleLottieValueCallback;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class LottieDrawable extends Drawable implements Drawable.Callback, Animatable {
    boolean ArtificialStackFrames;
    public LottieComposition ColorUtils;
    public final LottieValueAnimator ColorUtilsCompanion;
    private int CoroutineDebuggingKt;
    CompositionLayer FlutterError;
    private final Set<ColorFilterData> ICustomTabsCallback;
    public FontAssetDelegate IsEnabledMessage;
    public boolean IsEnabledMessageCompanion;
    public ImageAssetManager Messages_gKt;
    boolean ToggleMessage;
    public FontAssetManager ToggleMessageCompanion;
    public ImageAssetDelegate WakelockPlusApi;
    float WakelockPlusApiCodec;
    public String WakelockPlusApiCompanion;
    public TextDelegate WakelockPlusApiCompanionExternalSyntheticLambda0;
    boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final ArrayList<LazyCompositionTask> WakelockPlusApiCompanioncodec2;
    private final Matrix _CREATION = new Matrix();

    public interface LazyCompositionTask {
        void ColorUtils();
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface RepeatMode {
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieDrawable$1 */
    class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        AnonymousClass1() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (LottieDrawable.this.FlutterError != null) {
                LottieDrawable.this.FlutterError.setProgress(LottieDrawable.this.ColorUtilsCompanion.ColorUtilsCompanion());
            }
        }
    }

    public LottieDrawable() {
        LottieValueAnimator lottieValueAnimator = new LottieValueAnimator();
        this.ColorUtilsCompanion = lottieValueAnimator;
        this.WakelockPlusApiCodec = 1.0f;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
        this.ICustomTabsCallback = new HashSet();
        this.WakelockPlusApiCompanioncodec2 = new ArrayList<>();
        this.CoroutineDebuggingKt = 255;
        this.ToggleMessage = false;
        lottieValueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.airbnb.lottie.LottieDrawable.1
            AnonymousClass1() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (LottieDrawable.this.FlutterError != null) {
                    LottieDrawable.this.FlutterError.setProgress(LottieDrawable.this.ColorUtilsCompanion.ColorUtilsCompanion());
                }
            }
        });
    }

    final void FlutterError() {
        this.FlutterError = new CompositionLayer(this, LayerParser.IsEnabledMessage(this.ColorUtils), this.ColorUtils.Messages_gKt, this.ColorUtils);
    }

    public final void IsEnabledMessage() {
        if (this.ColorUtilsCompanion.isRunning()) {
            this.ColorUtilsCompanion.cancel();
        }
        this.ColorUtils = null;
        this.FlutterError = null;
        this.Messages_gKt = null;
        LottieValueAnimator lottieValueAnimator = this.ColorUtilsCompanion;
        lottieValueAnimator.ColorUtils = null;
        lottieValueAnimator.FlutterError = -2.1474836E9f;
        lottieValueAnimator.ColorUtilsCompanion = 2.1474836E9f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.ToggleMessage) {
            return;
        }
        this.ToggleMessage = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.CoroutineDebuggingKt = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Logger.IsEnabledMessageCompanion("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float f;
        int iSave;
        this.ToggleMessage = false;
        L.ColorUtilsCompanion("Drawable#draw");
        if (this.FlutterError == null) {
            return;
        }
        float f2 = this.WakelockPlusApiCodec;
        float fMin = Math.min(canvas.getWidth() / this.ColorUtils.FlutterError.width(), canvas.getHeight() / this.ColorUtils.FlutterError.height());
        if (f2 > fMin) {
            f = this.WakelockPlusApiCodec / fMin;
        } else {
            fMin = f2;
            f = 1.0f;
        }
        if (f > 1.0f) {
            iSave = canvas.save();
            float fWidth = this.ColorUtils.FlutterError.width() / 2.0f;
            float fHeight = this.ColorUtils.FlutterError.height() / 2.0f;
            float f3 = fWidth * fMin;
            float f4 = fHeight * fMin;
            float f5 = this.WakelockPlusApiCodec;
            canvas.translate((fWidth * f5) - f3, (f5 * fHeight) - f4);
            canvas.scale(f, f, f3, f4);
        } else {
            iSave = -1;
        }
        this._CREATION.reset();
        this._CREATION.preScale(fMin, fMin);
        this.FlutterError.draw(canvas, this._CREATION, this.CoroutineDebuggingKt);
        L.IsEnabledMessageCompanion("Drawable#draw");
        if (iSave > 0) {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        IsEnabledMessageCompanion();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.WakelockPlusApiCompanioncodec2.clear();
        this.ColorUtilsCompanion.IsEnabledMessage();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.ColorUtilsCompanion.isRunning();
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieDrawable$2 */
    class AnonymousClass2 implements LazyCompositionTask {
        AnonymousClass2() {
        }

        @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
        public final void ColorUtils() {
            LottieDrawable.this.IsEnabledMessageCompanion();
        }
    }

    public final void IsEnabledMessageCompanion() {
        if (this.FlutterError == null) {
            this.WakelockPlusApiCompanioncodec2.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.LottieDrawable.2
                AnonymousClass2() {
                }

                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                public final void ColorUtils() {
                    LottieDrawable.this.IsEnabledMessageCompanion();
                }
            });
            return;
        }
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 || this.ColorUtilsCompanion.getRepeatCount() == 0) {
            this.ColorUtilsCompanion.ToggleMessage();
        }
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            return;
        }
        IsEnabledMessageCompanion((int) (this.ColorUtilsCompanion.WakelockPlusApiCompanion < 0.0f ? WakelockPlusApi() : ColorUtilsCompanion()));
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieDrawable$3 */
    class AnonymousClass3 implements LazyCompositionTask {
        AnonymousClass3() {
        }

        @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
        public final void ColorUtils() {
            LottieDrawable lottieDrawable = LottieDrawable.this;
            if (lottieDrawable.FlutterError == null) {
                lottieDrawable.WakelockPlusApiCompanioncodec2.add(lottieDrawable.new AnonymousClass3());
            } else {
                lottieDrawable.ColorUtilsCompanion.Messages_gKt();
            }
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieDrawable$4 */
    class AnonymousClass4 implements LazyCompositionTask {
        final /* synthetic */ int IsEnabledMessageCompanion;

        AnonymousClass4(int i) {
            i = i;
        }

        @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
        public final void ColorUtils() {
            LottieDrawable.this.ColorUtilsCompanion(i);
        }
    }

    public final void ColorUtilsCompanion(int i) {
        if (this.ColorUtils == null) {
            this.WakelockPlusApiCompanioncodec2.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.LottieDrawable.4
                final /* synthetic */ int IsEnabledMessageCompanion;

                AnonymousClass4(int i2) {
                    i = i2;
                }

                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                public final void ColorUtils() {
                    LottieDrawable.this.ColorUtilsCompanion(i);
                }
            });
        } else {
            this.ColorUtilsCompanion.ColorUtilsCompanion(i2, (int) r0.ColorUtilsCompanion);
        }
    }

    private float WakelockPlusApi() {
        LottieValueAnimator lottieValueAnimator = this.ColorUtilsCompanion;
        LottieComposition lottieComposition = lottieValueAnimator.ColorUtils;
        if (lottieComposition == null) {
            return 0.0f;
        }
        float f = lottieValueAnimator.FlutterError;
        return f == -2.1474836E9f ? lottieComposition.WakelockPlusApiCompanioncodec2 : f;
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieDrawable$5 */
    class AnonymousClass5 implements LazyCompositionTask {
        final /* synthetic */ float IsEnabledMessageCompanion;

        AnonymousClass5(float f) {
            f = f;
        }

        @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
        public final void ColorUtils() {
            LottieDrawable.this.IsEnabledMessageCompanion(f);
        }
    }

    public final void IsEnabledMessageCompanion(float f) {
        LottieComposition lottieComposition = this.ColorUtils;
        if (lottieComposition == null) {
            this.WakelockPlusApiCompanioncodec2.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.LottieDrawable.5
                final /* synthetic */ float IsEnabledMessageCompanion;

                AnonymousClass5(float f2) {
                    f = f2;
                }

                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                public final void ColorUtils() {
                    LottieDrawable.this.IsEnabledMessageCompanion(f);
                }
            });
        } else {
            ColorUtilsCompanion((int) MiscUtils.IsEnabledMessageCompanion(lottieComposition.WakelockPlusApiCompanioncodec2, this.ColorUtils.ColorUtilsCompanion, f2));
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieDrawable$6 */
    class AnonymousClass6 implements LazyCompositionTask {
        final /* synthetic */ int IsEnabledMessageCompanion;

        AnonymousClass6(int i) {
            i = i;
        }

        @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
        public final void ColorUtils() {
            LottieDrawable.this.ColorUtils(i);
        }
    }

    public final void ColorUtils(int i) {
        if (this.ColorUtils == null) {
            this.WakelockPlusApiCompanioncodec2.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.LottieDrawable.6
                final /* synthetic */ int IsEnabledMessageCompanion;

                AnonymousClass6(int i2) {
                    i = i2;
                }

                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                public final void ColorUtils() {
                    LottieDrawable.this.ColorUtils(i);
                }
            });
            return;
        }
        LottieValueAnimator lottieValueAnimator = this.ColorUtilsCompanion;
        lottieValueAnimator.ColorUtilsCompanion(lottieValueAnimator.FlutterError, i2 + 0.99f);
    }

    private float ColorUtilsCompanion() {
        LottieValueAnimator lottieValueAnimator = this.ColorUtilsCompanion;
        LottieComposition lottieComposition = lottieValueAnimator.ColorUtils;
        if (lottieComposition == null) {
            return 0.0f;
        }
        float f = lottieValueAnimator.ColorUtilsCompanion;
        return f == 2.1474836E9f ? lottieComposition.ColorUtilsCompanion : f;
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieDrawable$7 */
    class AnonymousClass7 implements LazyCompositionTask {
        final /* synthetic */ float ColorUtilsCompanion;

        AnonymousClass7(float f) {
            f = f;
        }

        @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
        public final void ColorUtils() {
            LottieDrawable.this.ColorUtilsCompanion(f);
        }
    }

    public final void ColorUtilsCompanion(float f) {
        LottieComposition lottieComposition = this.ColorUtils;
        if (lottieComposition == null) {
            this.WakelockPlusApiCompanioncodec2.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.LottieDrawable.7
                final /* synthetic */ float ColorUtilsCompanion;

                AnonymousClass7(float f2) {
                    f = f2;
                }

                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                public final void ColorUtils() {
                    LottieDrawable.this.ColorUtilsCompanion(f);
                }
            });
        } else {
            ColorUtils((int) MiscUtils.IsEnabledMessageCompanion(lottieComposition.WakelockPlusApiCompanioncodec2, this.ColorUtils.ColorUtilsCompanion, f2));
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieDrawable$8 */
    class AnonymousClass8 implements LazyCompositionTask {
        final /* synthetic */ String FlutterError;

        AnonymousClass8(String str) {
            str = str;
        }

        @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
        public final void ColorUtils() {
            LottieDrawable.this.IsEnabledMessageCompanion(str);
        }
    }

    public final void IsEnabledMessageCompanion(String str) {
        LottieComposition lottieComposition = this.ColorUtils;
        if (lottieComposition == null) {
            this.WakelockPlusApiCompanioncodec2.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.LottieDrawable.8
                final /* synthetic */ String FlutterError;

                AnonymousClass8(String str2) {
                    str = str2;
                }

                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                public final void ColorUtils() {
                    LottieDrawable.this.IsEnabledMessageCompanion(str);
                }
            });
            return;
        }
        Marker markerIsEnabledMessageCompanion = lottieComposition.IsEnabledMessageCompanion(str2);
        if (markerIsEnabledMessageCompanion == null) {
            StringBuilder sb = new StringBuilder("Cannot find marker with name ");
            sb.append(str2);
            sb.append(".");
            throw new IllegalArgumentException(sb.toString());
        }
        ColorUtilsCompanion((int) markerIsEnabledMessageCompanion.startFrame);
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieDrawable$9 */
    class AnonymousClass9 implements LazyCompositionTask {
        final /* synthetic */ String ColorUtils;

        AnonymousClass9(String str) {
            str = str;
        }

        @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
        public final void ColorUtils() {
            LottieDrawable.this.ColorUtils(str);
        }
    }

    public final void ColorUtils(String str) {
        LottieComposition lottieComposition = this.ColorUtils;
        if (lottieComposition == null) {
            this.WakelockPlusApiCompanioncodec2.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.LottieDrawable.9
                final /* synthetic */ String ColorUtils;

                AnonymousClass9(String str2) {
                    str = str2;
                }

                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                public final void ColorUtils() {
                    LottieDrawable.this.ColorUtils(str);
                }
            });
            return;
        }
        Marker markerIsEnabledMessageCompanion = lottieComposition.IsEnabledMessageCompanion(str2);
        if (markerIsEnabledMessageCompanion == null) {
            StringBuilder sb = new StringBuilder("Cannot find marker with name ");
            sb.append(str2);
            sb.append(".");
            throw new IllegalArgumentException(sb.toString());
        }
        ColorUtils((int) (markerIsEnabledMessageCompanion.startFrame + markerIsEnabledMessageCompanion.durationFrames));
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieDrawable$10 */
    class AnonymousClass10 implements LazyCompositionTask {
        final /* synthetic */ String ColorUtilsCompanion;

        AnonymousClass10(String str) {
            str = str;
        }

        @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
        public final void ColorUtils() {
            LottieDrawable.this.IsEnabledMessage(str);
        }
    }

    public final void IsEnabledMessage(String str) {
        LottieComposition lottieComposition = this.ColorUtils;
        if (lottieComposition == null) {
            this.WakelockPlusApiCompanioncodec2.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.LottieDrawable.10
                final /* synthetic */ String ColorUtilsCompanion;

                AnonymousClass10(String str2) {
                    str = str2;
                }

                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                public final void ColorUtils() {
                    LottieDrawable.this.IsEnabledMessage(str);
                }
            });
            return;
        }
        Marker markerIsEnabledMessageCompanion = lottieComposition.IsEnabledMessageCompanion(str2);
        if (markerIsEnabledMessageCompanion == null) {
            StringBuilder sb = new StringBuilder("Cannot find marker with name ");
            sb.append(str2);
            sb.append(".");
            throw new IllegalArgumentException(sb.toString());
        }
        int i = (int) markerIsEnabledMessageCompanion.startFrame;
        ColorUtilsCompanion(i, ((int) markerIsEnabledMessageCompanion.durationFrames) + i);
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieDrawable$11 */
    class AnonymousClass11 implements LazyCompositionTask {
        final /* synthetic */ int IsEnabledMessage;
        final /* synthetic */ int IsEnabledMessageCompanion;

        AnonymousClass11(int i, int i2) {
            i = i;
            i = i2;
        }

        @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
        public final void ColorUtils() {
            LottieDrawable.this.ColorUtilsCompanion(i, i);
        }
    }

    public final void ColorUtilsCompanion(int i, int i2) {
        if (this.ColorUtils == null) {
            this.WakelockPlusApiCompanioncodec2.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.LottieDrawable.11
                final /* synthetic */ int IsEnabledMessage;
                final /* synthetic */ int IsEnabledMessageCompanion;

                AnonymousClass11(int i3, int i22) {
                    i = i3;
                    i = i22;
                }

                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                public final void ColorUtils() {
                    LottieDrawable.this.ColorUtilsCompanion(i, i);
                }
            });
        } else {
            this.ColorUtilsCompanion.ColorUtilsCompanion(i3, i22 + 0.99f);
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieDrawable$12 */
    class AnonymousClass12 implements LazyCompositionTask {
        final /* synthetic */ float ColorUtilsCompanion;
        final /* synthetic */ float IsEnabledMessage;

        AnonymousClass12(float f, float f2) {
            f = f;
            f = f2;
        }

        @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
        public final void ColorUtils() {
            LottieDrawable.this.ColorUtilsCompanion(f, f);
        }
    }

    public final void ColorUtilsCompanion(float f, float f2) {
        LottieComposition lottieComposition = this.ColorUtils;
        if (lottieComposition == null) {
            this.WakelockPlusApiCompanioncodec2.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.LottieDrawable.12
                final /* synthetic */ float ColorUtilsCompanion;
                final /* synthetic */ float IsEnabledMessage;

                AnonymousClass12(float f3, float f22) {
                    f = f3;
                    f = f22;
                }

                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                public final void ColorUtils() {
                    LottieDrawable.this.ColorUtilsCompanion(f, f);
                }
            });
        } else {
            ColorUtilsCompanion((int) MiscUtils.IsEnabledMessageCompanion(lottieComposition.WakelockPlusApiCompanioncodec2, this.ColorUtils.ColorUtilsCompanion, f3), (int) MiscUtils.IsEnabledMessageCompanion(this.ColorUtils.WakelockPlusApiCompanioncodec2, this.ColorUtils.ColorUtilsCompanion, f22));
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieDrawable$13 */
    class AnonymousClass13 implements LazyCompositionTask {
        final /* synthetic */ int ColorUtilsCompanion;

        AnonymousClass13(int i) {
            i = i;
        }

        @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
        public final void ColorUtils() {
            LottieDrawable.this.IsEnabledMessageCompanion(i);
        }
    }

    public final void IsEnabledMessageCompanion(int i) {
        if (this.ColorUtils == null) {
            this.WakelockPlusApiCompanioncodec2.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.LottieDrawable.13
                final /* synthetic */ int ColorUtilsCompanion;

                AnonymousClass13(int i2) {
                    i = i2;
                }

                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                public final void ColorUtils() {
                    LottieDrawable.this.IsEnabledMessageCompanion(i);
                }
            });
        } else {
            this.ColorUtilsCompanion.ColorUtilsCompanion(i2);
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieDrawable$14 */
    class AnonymousClass14 implements LazyCompositionTask {
        final /* synthetic */ float ColorUtils;

        AnonymousClass14(float f) {
            f = f;
        }

        @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
        public final void ColorUtils() {
            LottieDrawable.this.IsEnabledMessage(f);
        }
    }

    public final void IsEnabledMessage(float f) {
        LottieComposition lottieComposition = this.ColorUtils;
        if (lottieComposition == null) {
            this.WakelockPlusApiCompanioncodec2.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.LottieDrawable.14
                final /* synthetic */ float ColorUtils;

                AnonymousClass14(float f2) {
                    f = f2;
                }

                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                public final void ColorUtils() {
                    LottieDrawable.this.IsEnabledMessage(f);
                }
            });
        } else {
            this.ColorUtilsCompanion.ColorUtilsCompanion(MiscUtils.IsEnabledMessageCompanion(lottieComposition.WakelockPlusApiCompanioncodec2, this.ColorUtils.ColorUtilsCompanion, f2));
        }
    }

    private List<KeyPath> IsEnabledMessageCompanion(KeyPath keyPath) {
        if (this.FlutterError == null) {
            Logger.IsEnabledMessageCompanion("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        this.FlutterError.resolveKeyPath(keyPath, 0, arrayList, new KeyPath(new String[0]));
        return arrayList;
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieDrawable$15 */
    class AnonymousClass15 implements LazyCompositionTask {
        final /* synthetic */ KeyPath ColorUtils;
        final /* synthetic */ LottieValueCallback IsEnabledMessage;
        final /* synthetic */ Object IsEnabledMessageCompanion;

        AnonymousClass15(KeyPath keyPath, Object obj, LottieValueCallback lottieValueCallback) {
            keyPath = keyPath;
            obj = obj;
            lottieValueCallback = lottieValueCallback;
        }

        @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
        public final void ColorUtils() {
            LottieDrawable.this.ColorUtilsCompanion(keyPath, obj, lottieValueCallback);
        }
    }

    public final <T> void ColorUtilsCompanion(KeyPath keyPath, T t, LottieValueCallback<T> lottieValueCallback) {
        if (this.FlutterError == null) {
            this.WakelockPlusApiCompanioncodec2.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.LottieDrawable.15
                final /* synthetic */ KeyPath ColorUtils;
                final /* synthetic */ LottieValueCallback IsEnabledMessage;
                final /* synthetic */ Object IsEnabledMessageCompanion;

                AnonymousClass15(KeyPath keyPath2, Object t2, LottieValueCallback lottieValueCallback2) {
                    keyPath = keyPath2;
                    obj = t2;
                    lottieValueCallback = lottieValueCallback2;
                }

                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                public final void ColorUtils() {
                    LottieDrawable.this.ColorUtilsCompanion(keyPath, obj, lottieValueCallback);
                }
            });
            return;
        }
        if (keyPath2.getResolvedElement() != null) {
            keyPath2.getResolvedElement().addValueCallback(t2, lottieValueCallback2);
        } else {
            List<KeyPath> listIsEnabledMessageCompanion = IsEnabledMessageCompanion(keyPath2);
            for (int i = 0; i < listIsEnabledMessageCompanion.size(); i++) {
                listIsEnabledMessageCompanion.get(i).getResolvedElement().addValueCallback(t2, lottieValueCallback2);
            }
            if (!(!listIsEnabledMessageCompanion.isEmpty())) {
                return;
            }
        }
        invalidateSelf();
        if (t2 == LottieProperty.CoroutineDebuggingKt) {
            IsEnabledMessage(this.ColorUtilsCompanion.ColorUtilsCompanion());
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieDrawable$16 */
    class AnonymousClass16<T> extends LottieValueCallback<T> {
        final /* synthetic */ SimpleLottieValueCallback IsEnabledMessageCompanion;

        @Override // com.airbnb.lottie.value.LottieValueCallback
        public final T IsEnabledMessage(LottieFrameInfo<T> lottieFrameInfo) {
            return (T) this.IsEnabledMessageCompanion.ColorUtils();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class ColorFilterData {
        final String ColorUtilsCompanion;
        final ColorFilter FlutterError;
        final String IsEnabledMessage;

        public int hashCode() {
            String str = this.IsEnabledMessage;
            int iHashCode = str != null ? str.hashCode() * 527 : 17;
            String str2 = this.ColorUtilsCompanion;
            return str2 != null ? iHashCode * 31 * str2.hashCode() : iHashCode;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ColorFilterData)) {
                return false;
            }
            ColorFilterData colorFilterData = (ColorFilterData) obj;
            return hashCode() == colorFilterData.hashCode() && this.FlutterError == colorFilterData.FlutterError;
        }
    }

    final void ColorUtils() {
        if (this.ColorUtils == null) {
            return;
        }
        float f = this.WakelockPlusApiCodec;
        setBounds(0, 0, (int) (r0.FlutterError.width() * f), (int) (this.ColorUtils.FlutterError.height() * f));
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.ColorUtils == null) {
            return -1;
        }
        return (int) (r0.FlutterError.height() * this.WakelockPlusApiCodec);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.ColorUtils == null) {
            return -1;
        }
        return (int) (r0.FlutterError.width() * this.WakelockPlusApiCodec);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.CoroutineDebuggingKt;
    }
}
