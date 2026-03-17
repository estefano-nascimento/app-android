package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.core.R;
import androidx.core.graphics.Insets;
import androidx.core.util.HalfKt$$ExternalSyntheticApiModelOutline0;
import androidx.core.view.WindowInsetsCompat;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class WindowInsetsAnimationCompat {
    private Impl IsEnabledMessageCompanion;

    public WindowInsetsAnimationCompat(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.IsEnabledMessageCompanion = new Impl30(i, interpolator, j);
        } else {
            this.IsEnabledMessageCompanion = new Impl21(i, interpolator, j);
        }
    }

    private WindowInsetsAnimationCompat(WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.IsEnabledMessageCompanion = new Impl30(windowInsetsAnimation);
        }
    }

    public final float ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion.IsEnabledMessage();
    }

    public final long ColorUtils() {
        return this.IsEnabledMessageCompanion.ColorUtils();
    }

    public final void ColorUtils(float f) {
        this.IsEnabledMessageCompanion.FlutterError(f);
    }

    public static final class BoundsCompat {
        private final Insets ColorUtils;
        private final Insets IsEnabledMessage;

        public BoundsCompat(Insets insets, Insets insets2) {
            this.ColorUtils = insets;
            this.IsEnabledMessage = insets2;
        }

        private BoundsCompat(WindowInsetsAnimation.Bounds bounds) {
            this.ColorUtils = Impl30.kp_(bounds);
            this.IsEnabledMessage = Impl30.ko_(bounds);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Bounds{lower=");
            sb.append(this.ColorUtils);
            sb.append(" upper=");
            sb.append(this.IsEnabledMessage);
            sb.append("}");
            return sb.toString();
        }

        public final WindowInsetsAnimation.Bounds km_() {
            return Impl30.kn_(this);
        }

        public static BoundsCompat kl_(WindowInsetsAnimation.Bounds bounds) {
            return new BoundsCompat(bounds);
        }

        public final Insets ColorUtilsCompanion() {
            return this.IsEnabledMessage;
        }

        public final Insets FlutterError() {
            return this.ColorUtils;
        }
    }

    static WindowInsetsAnimationCompat kk_(WindowInsetsAnimation windowInsetsAnimation) {
        return new WindowInsetsAnimationCompat(windowInsetsAnimation);
    }

    public static abstract class Callback {
        WindowInsets ColorUtils;
        private final int ColorUtilsCompanion;

        /* JADX INFO: loaded from: classes2.dex */
        @Retention(RetentionPolicy.SOURCE)
        public @interface DispatchMode {
        }

        public void ColorUtilsCompanion(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        }

        public BoundsCompat FlutterError(WindowInsetsAnimationCompat windowInsetsAnimationCompat, BoundsCompat boundsCompat) {
            return boundsCompat;
        }

        public void FlutterError(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        }

        public abstract WindowInsetsCompat IsEnabledMessage(WindowInsetsCompat windowInsetsCompat, List<WindowInsetsAnimationCompat> list);

        public Callback(int i) {
            this.ColorUtilsCompanion = i;
        }

        public final int ColorUtils() {
            return this.ColorUtilsCompanion;
        }
    }

    static void ColorUtils(View view, Callback callback) {
        if (Build.VERSION.SDK_INT >= 30) {
            Impl30.FlutterError(view, callback);
        } else {
            Impl21.ColorUtils(view, callback);
        }
    }

    static class Impl {
        private final Interpolator ColorUtils;
        private final int ColorUtilsCompanion;
        private float IsEnabledMessage;
        private final long IsEnabledMessageCompanion;

        Impl(int i, Interpolator interpolator, long j) {
            this.ColorUtilsCompanion = i;
            this.ColorUtils = interpolator;
            this.IsEnabledMessageCompanion = j;
        }

        public float IsEnabledMessage() {
            Interpolator interpolator = this.ColorUtils;
            return interpolator != null ? interpolator.getInterpolation(this.IsEnabledMessage) : this.IsEnabledMessage;
        }

        public void FlutterError(float f) {
            this.IsEnabledMessage = f;
        }

        public long ColorUtils() {
            return this.IsEnabledMessageCompanion;
        }
    }

    static class Impl21 extends Impl {
        private static final Interpolator ColorUtilsCompanion = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
        private static final Interpolator IsEnabledMessage = new FastOutLinearInInterpolator();
        private static final Interpolator FlutterError = new DecelerateInterpolator();

        Impl21(int i, Interpolator interpolator, long j) {
            super(i, interpolator, j);
        }

        static void ColorUtils(View view, Callback callback) {
            Object tag = view.getTag(R.id.read);
            if (callback == null) {
                view.setTag(R.id.AudioAttributesImplApi26Parcelizer, null);
                if (tag == null) {
                    view.setOnApplyWindowInsetsListener(null);
                    return;
                }
                return;
            }
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListenerFlutterError = FlutterError(view, callback);
            view.setTag(R.id.AudioAttributesImplApi26Parcelizer, onApplyWindowInsetsListenerFlutterError);
            if (tag == null) {
                view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListenerFlutterError);
            }
        }

        private static View.OnApplyWindowInsetsListener FlutterError(View view, Callback callback) {
            return new Impl21OnApplyWindowInsetsListener(view, callback);
        }

        static BoundsCompat IsEnabledMessage(WindowInsetsCompat windowInsetsCompat, WindowInsetsCompat windowInsetsCompat2, int i) {
            Insets insetsIsEnabledMessageCompanion = windowInsetsCompat.IsEnabledMessageCompanion(i);
            Insets insetsIsEnabledMessageCompanion2 = windowInsetsCompat2.IsEnabledMessageCompanion(i);
            return new BoundsCompat(Insets.ColorUtils(Math.min(insetsIsEnabledMessageCompanion.IsEnabledMessageCompanion, insetsIsEnabledMessageCompanion2.IsEnabledMessageCompanion), Math.min(insetsIsEnabledMessageCompanion.IsEnabledMessage, insetsIsEnabledMessageCompanion2.IsEnabledMessage), Math.min(insetsIsEnabledMessageCompanion.FlutterError, insetsIsEnabledMessageCompanion2.FlutterError), Math.min(insetsIsEnabledMessageCompanion.ColorUtils, insetsIsEnabledMessageCompanion2.ColorUtils)), Insets.ColorUtils(Math.max(insetsIsEnabledMessageCompanion.IsEnabledMessageCompanion, insetsIsEnabledMessageCompanion2.IsEnabledMessageCompanion), Math.max(insetsIsEnabledMessageCompanion.IsEnabledMessage, insetsIsEnabledMessageCompanion2.IsEnabledMessage), Math.max(insetsIsEnabledMessageCompanion.FlutterError, insetsIsEnabledMessageCompanion2.FlutterError), Math.max(insetsIsEnabledMessageCompanion.ColorUtils, insetsIsEnabledMessageCompanion2.ColorUtils)));
        }

        static int FlutterError(WindowInsetsCompat windowInsetsCompat, WindowInsetsCompat windowInsetsCompat2) {
            int i = 0;
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if (!windowInsetsCompat.IsEnabledMessageCompanion(i2).equals(windowInsetsCompat2.IsEnabledMessageCompanion(i2))) {
                    i |= i2;
                }
            }
            return i;
        }

        static Interpolator IsEnabledMessage(int i, WindowInsetsCompat windowInsetsCompat, WindowInsetsCompat windowInsetsCompat2) {
            return (i & 8) != 0 ? windowInsetsCompat.IsEnabledMessageCompanion(WindowInsetsCompat.Type.ColorUtils()).ColorUtils > windowInsetsCompat2.IsEnabledMessageCompanion(WindowInsetsCompat.Type.ColorUtils()).ColorUtils ? ColorUtilsCompanion : IsEnabledMessage : FlutterError;
        }

        static WindowInsetsCompat IsEnabledMessage(WindowInsetsCompat windowInsetsCompat, WindowInsetsCompat windowInsetsCompat2, float f, int i) {
            WindowInsetsCompat.Builder builder = new WindowInsetsCompat.Builder(windowInsetsCompat);
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) == 0) {
                    builder.ColorUtilsCompanion(i2, windowInsetsCompat.IsEnabledMessageCompanion(i2));
                } else {
                    Insets insetsIsEnabledMessageCompanion = windowInsetsCompat.IsEnabledMessageCompanion(i2);
                    Insets insetsIsEnabledMessageCompanion2 = windowInsetsCompat2.IsEnabledMessageCompanion(i2);
                    float f2 = 1.0f - f;
                    builder.ColorUtilsCompanion(i2, WindowInsetsCompat.IsEnabledMessageCompanion(insetsIsEnabledMessageCompanion, (int) (((double) ((insetsIsEnabledMessageCompanion.IsEnabledMessageCompanion - insetsIsEnabledMessageCompanion2.IsEnabledMessageCompanion) * f2)) + 0.5d), (int) (((double) ((insetsIsEnabledMessageCompanion.IsEnabledMessage - insetsIsEnabledMessageCompanion2.IsEnabledMessage) * f2)) + 0.5d), (int) (((double) ((insetsIsEnabledMessageCompanion.FlutterError - insetsIsEnabledMessageCompanion2.FlutterError) * f2)) + 0.5d), (int) (((double) ((insetsIsEnabledMessageCompanion.ColorUtils - insetsIsEnabledMessageCompanion2.ColorUtils) * f2)) + 0.5d)));
                }
            }
            return builder.IsEnabledMessageCompanion();
        }

        static class Impl21OnApplyWindowInsetsListener implements View.OnApplyWindowInsetsListener {
            final Callback ColorUtilsCompanion;
            private WindowInsetsCompat FlutterError;

            Impl21OnApplyWindowInsetsListener(View view, Callback callback) {
                this.ColorUtilsCompanion = callback;
                WindowInsetsCompat windowInsetsCompatICustomTabsCallbackStubProxy = ViewCompat.ICustomTabsCallbackStubProxy(view);
                this.FlutterError = windowInsetsCompatICustomTabsCallbackStubProxy != null ? new WindowInsetsCompat.Builder(windowInsetsCompatICustomTabsCallbackStubProxy).IsEnabledMessageCompanion() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                if (!view.isLaidOut()) {
                    this.FlutterError = WindowInsetsCompat.ColorUtilsCompanion(windowInsets, view);
                    return Impl21.FlutterError(view, windowInsets);
                }
                WindowInsetsCompat windowInsetsCompatColorUtilsCompanion = WindowInsetsCompat.ColorUtilsCompanion(windowInsets, view);
                if (this.FlutterError == null) {
                    this.FlutterError = ViewCompat.ICustomTabsCallbackStubProxy(view);
                }
                if (this.FlutterError == null) {
                    this.FlutterError = windowInsetsCompatColorUtilsCompanion;
                    return Impl21.FlutterError(view, windowInsets);
                }
                Callback callbackFlutterError = Impl21.FlutterError(view);
                if (callbackFlutterError != null && Objects.equals(callbackFlutterError.ColorUtils, windowInsets)) {
                    return Impl21.FlutterError(view, windowInsets);
                }
                int iFlutterError = Impl21.FlutterError(windowInsetsCompatColorUtilsCompanion, this.FlutterError);
                if (iFlutterError == 0) {
                    return Impl21.FlutterError(view, windowInsets);
                }
                WindowInsetsCompat windowInsetsCompat = this.FlutterError;
                WindowInsetsAnimationCompat windowInsetsAnimationCompat = new WindowInsetsAnimationCompat(iFlutterError, Impl21.IsEnabledMessage(iFlutterError, windowInsetsCompatColorUtilsCompanion, windowInsetsCompat), 160L);
                windowInsetsAnimationCompat.ColorUtils(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(windowInsetsAnimationCompat.ColorUtils());
                BoundsCompat boundsCompatIsEnabledMessage = Impl21.IsEnabledMessage(windowInsetsCompatColorUtilsCompanion, windowInsetsCompat, iFlutterError);
                Impl21.ColorUtilsCompanion(view, windowInsetsAnimationCompat, windowInsets, false);
                duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.WindowInsetsAnimationCompat.Impl21.Impl21OnApplyWindowInsetsListener.1
                    final /* synthetic */ WindowInsetsCompat ColorUtilsCompanion;
                    final /* synthetic */ WindowInsetsAnimationCompat FlutterError;
                    final /* synthetic */ int IsEnabledMessage;
                    final /* synthetic */ WindowInsetsCompat IsEnabledMessageCompanion;
                    final /* synthetic */ View WakelockPlusApiCompanion;

                    AnonymousClass1(WindowInsetsAnimationCompat windowInsetsAnimationCompat2, WindowInsetsCompat windowInsetsCompatColorUtilsCompanion2, WindowInsetsCompat windowInsetsCompat2, int iFlutterError2, View view2) {
                        windowInsetsAnimationCompat = windowInsetsAnimationCompat2;
                        windowInsetsCompat = windowInsetsCompatColorUtilsCompanion2;
                        windowInsetsCompat = windowInsetsCompat2;
                        i = iFlutterError2;
                        view = view2;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        windowInsetsAnimationCompat.ColorUtils(valueAnimator.getAnimatedFraction());
                        Impl21.ColorUtils(view, Impl21.IsEnabledMessage(windowInsetsCompat, windowInsetsCompat, windowInsetsAnimationCompat.ColorUtilsCompanion(), i), Collections.singletonList(windowInsetsAnimationCompat));
                    }
                });
                duration.addListener(new AnimatorListenerAdapter() { // from class: androidx.core.view.WindowInsetsAnimationCompat.Impl21.Impl21OnApplyWindowInsetsListener.2
                    final /* synthetic */ View ColorUtils;
                    final /* synthetic */ WindowInsetsAnimationCompat IsEnabledMessageCompanion;

                    AnonymousClass2(WindowInsetsAnimationCompat windowInsetsAnimationCompat2, View view2) {
                        windowInsetsAnimationCompat = windowInsetsAnimationCompat2;
                        view = view2;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        windowInsetsAnimationCompat.ColorUtils(1.0f);
                        Impl21.IsEnabledMessageCompanion(view, windowInsetsAnimationCompat);
                    }
                });
                OneShotPreDrawListener.ColorUtils(view2, new Runnable() { // from class: androidx.core.view.WindowInsetsAnimationCompat.Impl21.Impl21OnApplyWindowInsetsListener.3
                    final /* synthetic */ ValueAnimator ColorUtils;
                    final /* synthetic */ BoundsCompat ColorUtilsCompanion;
                    final /* synthetic */ WindowInsetsAnimationCompat FlutterError;
                    final /* synthetic */ View IsEnabledMessage;

                    AnonymousClass3(View view2, WindowInsetsAnimationCompat windowInsetsAnimationCompat2, BoundsCompat boundsCompatIsEnabledMessage2, ValueAnimator duration2) {
                        view = view2;
                        windowInsetsAnimationCompat = windowInsetsAnimationCompat2;
                        boundsCompat = boundsCompatIsEnabledMessage2;
                        valueAnimator = duration2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        Impl21.ColorUtilsCompanion(view, windowInsetsAnimationCompat, boundsCompat);
                        valueAnimator.start();
                    }
                });
                this.FlutterError = windowInsetsCompatColorUtilsCompanion2;
                return Impl21.FlutterError(view2, windowInsets);
            }

            /* JADX INFO: renamed from: androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$1 */
            class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
                final /* synthetic */ WindowInsetsCompat ColorUtilsCompanion;
                final /* synthetic */ WindowInsetsAnimationCompat FlutterError;
                final /* synthetic */ int IsEnabledMessage;
                final /* synthetic */ WindowInsetsCompat IsEnabledMessageCompanion;
                final /* synthetic */ View WakelockPlusApiCompanion;

                AnonymousClass1(WindowInsetsAnimationCompat windowInsetsAnimationCompat2, WindowInsetsCompat windowInsetsCompatColorUtilsCompanion2, WindowInsetsCompat windowInsetsCompat2, int iFlutterError2, View view2) {
                    windowInsetsAnimationCompat = windowInsetsAnimationCompat2;
                    windowInsetsCompat = windowInsetsCompatColorUtilsCompanion2;
                    windowInsetsCompat = windowInsetsCompat2;
                    i = iFlutterError2;
                    view = view2;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    windowInsetsAnimationCompat.ColorUtils(valueAnimator.getAnimatedFraction());
                    Impl21.ColorUtils(view, Impl21.IsEnabledMessage(windowInsetsCompat, windowInsetsCompat, windowInsetsAnimationCompat.ColorUtilsCompanion(), i), Collections.singletonList(windowInsetsAnimationCompat));
                }
            }

            /* JADX INFO: renamed from: androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$2 */
            class AnonymousClass2 extends AnimatorListenerAdapter {
                final /* synthetic */ View ColorUtils;
                final /* synthetic */ WindowInsetsAnimationCompat IsEnabledMessageCompanion;

                AnonymousClass2(WindowInsetsAnimationCompat windowInsetsAnimationCompat2, View view2) {
                    windowInsetsAnimationCompat = windowInsetsAnimationCompat2;
                    view = view2;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    windowInsetsAnimationCompat.ColorUtils(1.0f);
                    Impl21.IsEnabledMessageCompanion(view, windowInsetsAnimationCompat);
                }
            }

            /* JADX INFO: renamed from: androidx.core.view.WindowInsetsAnimationCompat$Impl21$Impl21OnApplyWindowInsetsListener$3 */
            class AnonymousClass3 implements Runnable {
                final /* synthetic */ ValueAnimator ColorUtils;
                final /* synthetic */ BoundsCompat ColorUtilsCompanion;
                final /* synthetic */ WindowInsetsAnimationCompat FlutterError;
                final /* synthetic */ View IsEnabledMessage;

                AnonymousClass3(View view2, WindowInsetsAnimationCompat windowInsetsAnimationCompat2, BoundsCompat boundsCompatIsEnabledMessage2, ValueAnimator duration2) {
                    view = view2;
                    windowInsetsAnimationCompat = windowInsetsAnimationCompat2;
                    boundsCompat = boundsCompatIsEnabledMessage2;
                    valueAnimator = duration2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    Impl21.ColorUtilsCompanion(view, windowInsetsAnimationCompat, boundsCompat);
                    valueAnimator.start();
                }
            }
        }

        static WindowInsets FlutterError(View view, WindowInsets windowInsets) {
            return view.getTag(R.id.read) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        static void ColorUtilsCompanion(View view, WindowInsetsAnimationCompat windowInsetsAnimationCompat, WindowInsets windowInsets, boolean z) {
            Callback callbackFlutterError = FlutterError(view);
            if (callbackFlutterError != null) {
                callbackFlutterError.ColorUtils = windowInsets;
                if (!z) {
                    callbackFlutterError.ColorUtilsCompanion(windowInsetsAnimationCompat);
                    z = callbackFlutterError.ColorUtils() == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    ColorUtilsCompanion(viewGroup.getChildAt(i), windowInsetsAnimationCompat, windowInsets, z);
                }
            }
        }

        static void ColorUtilsCompanion(View view, WindowInsetsAnimationCompat windowInsetsAnimationCompat, BoundsCompat boundsCompat) {
            Callback callbackFlutterError = FlutterError(view);
            if (callbackFlutterError != null) {
                callbackFlutterError.FlutterError(windowInsetsAnimationCompat, boundsCompat);
                if (callbackFlutterError.ColorUtils() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    ColorUtilsCompanion(viewGroup.getChildAt(i), windowInsetsAnimationCompat, boundsCompat);
                }
            }
        }

        static void ColorUtils(View view, WindowInsetsCompat windowInsetsCompat, List<WindowInsetsAnimationCompat> list) {
            Callback callbackFlutterError = FlutterError(view);
            if (callbackFlutterError != null) {
                windowInsetsCompat = callbackFlutterError.IsEnabledMessage(windowInsetsCompat, list);
                if (callbackFlutterError.ColorUtils() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    ColorUtils(viewGroup.getChildAt(i), windowInsetsCompat, list);
                }
            }
        }

        static void IsEnabledMessageCompanion(View view, WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
            Callback callbackFlutterError = FlutterError(view);
            if (callbackFlutterError != null) {
                callbackFlutterError.FlutterError(windowInsetsAnimationCompat);
                if (callbackFlutterError.ColorUtils() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    IsEnabledMessageCompanion(viewGroup.getChildAt(i), windowInsetsAnimationCompat);
                }
            }
        }

        static Callback FlutterError(View view) {
            Object tag = view.getTag(R.id.AudioAttributesImplApi26Parcelizer);
            if (tag instanceof Impl21OnApplyWindowInsetsListener) {
                return ((Impl21OnApplyWindowInsetsListener) tag).ColorUtilsCompanion;
            }
            return null;
        }
    }

    static class Impl30 extends Impl {
        private final WindowInsetsAnimation IsEnabledMessage;

        Impl30(WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.IsEnabledMessage = windowInsetsAnimation;
        }

        Impl30(int i, Interpolator interpolator, long j) {
            this(HalfKt$$ExternalSyntheticApiModelOutline0.ju_(i, interpolator, j));
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        public long ColorUtils() {
            return this.IsEnabledMessage.getDurationMillis();
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        public void FlutterError(float f) {
            this.IsEnabledMessage.setFraction(f);
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        public float IsEnabledMessage() {
            return this.IsEnabledMessage.getInterpolatedFraction();
        }

        static class ProxyCallback extends WindowInsetsAnimation$Callback {
            private final Callback ColorUtils;
            private List<WindowInsetsAnimationCompat> FlutterError;
            private final HashMap<WindowInsetsAnimation, WindowInsetsAnimationCompat> IsEnabledMessage;
            private ArrayList<WindowInsetsAnimationCompat> IsEnabledMessageCompanion;

            ProxyCallback(Callback callback) {
                super(callback.ColorUtils());
                this.IsEnabledMessage = new HashMap<>();
                this.ColorUtils = callback;
            }

            private WindowInsetsAnimationCompat kq_(WindowInsetsAnimation windowInsetsAnimation) {
                WindowInsetsAnimationCompat windowInsetsAnimationCompat = this.IsEnabledMessage.get(windowInsetsAnimation);
                if (windowInsetsAnimationCompat != null) {
                    return windowInsetsAnimationCompat;
                }
                WindowInsetsAnimationCompat windowInsetsAnimationCompatKk_ = WindowInsetsAnimationCompat.kk_(windowInsetsAnimation);
                this.IsEnabledMessage.put(windowInsetsAnimation, windowInsetsAnimationCompatKk_);
                return windowInsetsAnimationCompatKk_;
            }

            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                this.ColorUtils.ColorUtilsCompanion(kq_(windowInsetsAnimation));
            }

            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                return this.ColorUtils.FlutterError(kq_(windowInsetsAnimation), BoundsCompat.kl_(bounds)).km_();
            }

            public WindowInsets onProgress(WindowInsets windowInsets, List<WindowInsetsAnimation> list) {
                ArrayList<WindowInsetsAnimationCompat> arrayList = this.IsEnabledMessageCompanion;
                if (arrayList == null) {
                    ArrayList<WindowInsetsAnimationCompat> arrayList2 = new ArrayList<>(list.size());
                    this.IsEnabledMessageCompanion = arrayList2;
                    this.FlutterError = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimationJv_ = HalfKt$$ExternalSyntheticApiModelOutline0.jv_(list.get(size));
                    WindowInsetsAnimationCompat windowInsetsAnimationCompatKq_ = kq_(windowInsetsAnimationJv_);
                    windowInsetsAnimationCompatKq_.ColorUtils(windowInsetsAnimationJv_.getFraction());
                    this.IsEnabledMessageCompanion.add(windowInsetsAnimationCompatKq_);
                }
                return this.ColorUtils.IsEnabledMessage(WindowInsetsCompat.ColorUtilsCompanion(windowInsets), this.FlutterError).ArtificialStackFrames();
            }

            public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.ColorUtils.FlutterError(kq_(windowInsetsAnimation));
                this.IsEnabledMessage.remove(windowInsetsAnimation);
            }
        }

        public static void FlutterError(View view, Callback callback) {
            view.setWindowInsetsAnimationCallback(callback != null ? new ProxyCallback(callback) : null);
        }

        public static WindowInsetsAnimation.Bounds kn_(BoundsCompat boundsCompat) {
            HalfKt$$ExternalSyntheticApiModelOutline0.ToggleMessage();
            Insets insetsFlutterError = boundsCompat.FlutterError();
            android.graphics.Insets insetsIt_ = Insets.Api29Impl.it_(insetsFlutterError.IsEnabledMessageCompanion, insetsFlutterError.IsEnabledMessage, insetsFlutterError.FlutterError, insetsFlutterError.ColorUtils);
            Insets insetsColorUtilsCompanion = boundsCompat.ColorUtilsCompanion();
            return HalfKt$$ExternalSyntheticApiModelOutline0.jt_(insetsIt_, Insets.Api29Impl.it_(insetsColorUtilsCompanion.IsEnabledMessageCompanion, insetsColorUtilsCompanion.IsEnabledMessage, insetsColorUtilsCompanion.FlutterError, insetsColorUtilsCompanion.ColorUtils));
        }

        public static Insets kp_(WindowInsetsAnimation.Bounds bounds) {
            return Insets.is_(bounds.getLowerBound());
        }

        public static Insets ko_(WindowInsetsAnimation.Bounds bounds) {
            return Insets.is_(bounds.getUpperBound());
        }
    }
}
