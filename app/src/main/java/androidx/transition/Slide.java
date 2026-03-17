package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes6.dex */
public class Slide extends Visibility {
    private CalculateSlide ToggleMessageCompanion;
    private int WakelockPlusApiCompanion;
    private static final TimeInterpolator WakelockPlusApi = new DecelerateInterpolator();
    private static final TimeInterpolator IsEnabledMessage = new AccelerateInterpolator();
    private static final CalculateSlide ColorUtilsCompanion = new CalculateSlideHorizontal() { // from class: androidx.transition.Slide.1
        @Override // androidx.transition.Slide.CalculateSlide
        public final float ColorUtils(ViewGroup viewGroup, View view) {
            return view.getTranslationX() - viewGroup.getWidth();
        }
    };
    private static final CalculateSlide ToggleMessage = new CalculateSlideHorizontal() { // from class: androidx.transition.Slide.2
        @Override // androidx.transition.Slide.CalculateSlide
        public final float ColorUtils(ViewGroup viewGroup, View view) {
            if (ViewCompat.WakelockPlusApiCompanioncodec2(viewGroup) == 1) {
                return view.getTranslationX() + viewGroup.getWidth();
            }
            return view.getTranslationX() - viewGroup.getWidth();
        }
    };
    private static final CalculateSlide Messages_gKt = new CalculateSlideVertical() { // from class: androidx.transition.Slide.3
        @Override // androidx.transition.Slide.CalculateSlide
        public final float IsEnabledMessage(ViewGroup viewGroup, View view) {
            return view.getTranslationY() - viewGroup.getHeight();
        }
    };
    private static final CalculateSlide IsEnabledMessageCompanion = new CalculateSlideHorizontal() { // from class: androidx.transition.Slide.4
        @Override // androidx.transition.Slide.CalculateSlide
        public final float ColorUtils(ViewGroup viewGroup, View view) {
            return view.getTranslationX() + viewGroup.getWidth();
        }
    };
    private static final CalculateSlide ColorUtils = new CalculateSlideHorizontal() { // from class: androidx.transition.Slide.5
        @Override // androidx.transition.Slide.CalculateSlide
        public final float ColorUtils(ViewGroup viewGroup, View view) {
            if (ViewCompat.WakelockPlusApiCompanioncodec2(viewGroup) == 1) {
                return view.getTranslationX() - viewGroup.getWidth();
            }
            return view.getTranslationX() + viewGroup.getWidth();
        }
    };
    private static final CalculateSlide FlutterError = new CalculateSlideVertical() { // from class: androidx.transition.Slide.6
        @Override // androidx.transition.Slide.CalculateSlide
        public final float IsEnabledMessage(ViewGroup viewGroup, View view) {
            return view.getTranslationY() + viewGroup.getHeight();
        }
    };

    interface CalculateSlide {
        float ColorUtils(ViewGroup viewGroup, View view);

        float IsEnabledMessage(ViewGroup viewGroup, View view);
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface GravityFlag {
    }

    static abstract class CalculateSlideHorizontal implements CalculateSlide {
        private CalculateSlideHorizontal() {
        }

        /* synthetic */ CalculateSlideHorizontal(byte b) {
            this();
        }

        @Override // androidx.transition.Slide.CalculateSlide
        public final float IsEnabledMessage(ViewGroup viewGroup, View view) {
            return view.getTranslationY();
        }
    }

    static abstract class CalculateSlideVertical implements CalculateSlide {
        private CalculateSlideVertical() {
        }

        /* synthetic */ CalculateSlideVertical(byte b) {
            this();
        }

        @Override // androidx.transition.Slide.CalculateSlide
        public final float ColorUtils(ViewGroup viewGroup, View view) {
            return view.getTranslationX();
        }
    }

    public Slide() {
        this.ToggleMessageCompanion = FlutterError;
        this.WakelockPlusApiCompanion = 80;
        FlutterError(80);
    }

    public Slide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ToggleMessageCompanion = FlutterError;
        this.WakelockPlusApiCompanion = 80;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.WakelockPlusApi);
        int iColorUtilsCompanion = TypedArrayUtils.ColorUtilsCompanion(typedArrayObtainStyledAttributes, (XmlPullParser) attributeSet, "slideEdge", 0, 80);
        typedArrayObtainStyledAttributes.recycle();
        FlutterError(iColorUtilsCompanion);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void captureStartValues(TransitionValues transitionValues) {
        super.captureStartValues(transitionValues);
        int[] iArr = new int[2];
        transitionValues.ColorUtils.getLocationOnScreen(iArr);
        transitionValues.IsEnabledMessageCompanion.put("android:slide:screenPosition", iArr);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void captureEndValues(TransitionValues transitionValues) {
        super.captureEndValues(transitionValues);
        int[] iArr = new int[2];
        transitionValues.ColorUtils.getLocationOnScreen(iArr);
        transitionValues.IsEnabledMessageCompanion.put("android:slide:screenPosition", iArr);
    }

    private void FlutterError(int i) {
        CalculateSlide calculateSlide;
        if (i == 3) {
            calculateSlide = ColorUtilsCompanion;
        } else if (i == 5) {
            calculateSlide = IsEnabledMessageCompanion;
        } else if (i == 48) {
            calculateSlide = Messages_gKt;
        } else if (i == 80) {
            calculateSlide = FlutterError;
        } else {
            if (i != 8388611) {
                if (i != 8388613) {
                    throw new IllegalArgumentException("Invalid slide direction");
                }
                this.ToggleMessageCompanion = ColorUtils;
                this.WakelockPlusApiCompanion = i;
                SidePropagation sidePropagation = new SidePropagation();
                sidePropagation.FlutterError = i;
                setPropagation(sidePropagation);
            }
            calculateSlide = ToggleMessage;
        }
        this.ToggleMessageCompanion = calculateSlide;
        this.WakelockPlusApiCompanion = i;
        SidePropagation sidePropagation2 = new SidePropagation();
        sidePropagation2.FlutterError = i;
        setPropagation(sidePropagation2);
    }

    @Override // androidx.transition.Visibility
    public Animator onAppear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues2 == null) {
            return null;
        }
        int[] iArr = (int[]) transitionValues2.IsEnabledMessageCompanion.get("android:slide:screenPosition");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return TranslationAnimationCreator.ColorUtils(view, transitionValues2, iArr[0], iArr[1], this.ToggleMessageCompanion.ColorUtils(viewGroup, view), this.ToggleMessageCompanion.IsEnabledMessage(viewGroup, view), translationX, translationY, WakelockPlusApi, this);
    }

    @Override // androidx.transition.Visibility
    public Animator onDisappear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues == null) {
            return null;
        }
        int[] iArr = (int[]) transitionValues.IsEnabledMessageCompanion.get("android:slide:screenPosition");
        return TranslationAnimationCreator.ColorUtils(view, transitionValues, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.ToggleMessageCompanion.ColorUtils(viewGroup, view), this.ToggleMessageCompanion.IsEnabledMessage(viewGroup, view), IsEnabledMessage, this);
    }
}
