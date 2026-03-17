package androidx.appcompat.graphics.drawable;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.appcompat.graphics.drawable.DrawableContainerCompat;
import androidx.appcompat.graphics.drawable.StateListDrawableCompat;
import androidx.appcompat.resources.Compatibility;
import androidx.appcompat.resources.R;
import androidx.appcompat.widget.ResourceManagerInternal;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.drawable.TintAwareDrawable;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public class AnimatedStateListDrawableCompat extends StateListDrawableCompat implements TintAwareDrawable {
    private AnimatedStateListState ColorUtils;
    private int ColorUtilsCompanion;
    private int FlutterError;
    private boolean IsEnabledMessage;
    private Transition IsEnabledMessageCompanion;

    @Override // androidx.appcompat.graphics.drawable.StateListDrawableCompat, androidx.appcompat.graphics.drawable.DrawableContainerCompat, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    public AnimatedStateListDrawableCompat() {
        this(null, null);
    }

    AnimatedStateListDrawableCompat(AnimatedStateListState animatedStateListState, Resources resources) {
        super(null);
        this.FlutterError = -1;
        this.ColorUtilsCompanion = -1;
        IsEnabledMessage(new AnimatedStateListState(animatedStateListState, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    public static AnimatedStateListDrawableCompat FlutterError(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (!name.equals("animated-selector")) {
            StringBuilder sb = new StringBuilder();
            sb.append(xmlPullParser.getPositionDescription());
            sb.append(": invalid animated-selector tag ");
            sb.append(name);
            throw new XmlPullParserException(sb.toString());
        }
        AnimatedStateListDrawableCompat animatedStateListDrawableCompat = new AnimatedStateListDrawableCompat();
        animatedStateListDrawableCompat.ColorUtils(context, resources, xmlPullParser, attributeSet, theme);
        return animatedStateListDrawableCompat;
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawableCompat
    public void ColorUtils(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray typedArrayColorUtils = TypedArrayUtils.ColorUtils(resources, theme, attributeSet, R.styleable.IsEnabledMessageCompanion);
        setVisible(typedArrayColorUtils.getBoolean(R.styleable.Messages_gKt, true), true);
        ColorUtilsCompanion(typedArrayColorUtils);
        ColorUtils(resources);
        typedArrayColorUtils.recycle();
        IsEnabledMessageCompanion(context, resources, xmlPullParser, attributeSet, theme);
        ColorUtils();
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainerCompat, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        Transition transition = this.IsEnabledMessageCompanion;
        if (transition != null && (visible || z2)) {
            if (z) {
                transition.ColorUtilsCompanion();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainerCompat, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        Transition transition = this.IsEnabledMessageCompanion;
        if (transition != null) {
            transition.IsEnabledMessageCompanion();
            this.IsEnabledMessageCompanion = null;
            FlutterError(this.FlutterError);
            this.FlutterError = -1;
            this.ColorUtilsCompanion = -1;
        }
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawableCompat, androidx.appcompat.graphics.drawable.DrawableContainerCompat, android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int iFlutterError = this.ColorUtils.FlutterError(iArr);
        boolean z = iFlutterError != FlutterError() && (IsEnabledMessageCompanion(iFlutterError) || FlutterError(iFlutterError));
        Drawable current = getCurrent();
        return current != null ? z | current.setState(iArr) : z;
    }

    private boolean IsEnabledMessageCompanion(int i) {
        int iFlutterError;
        int iIsEnabledMessageCompanion;
        Transition animatableTransition;
        Transition transition = this.IsEnabledMessageCompanion;
        if (transition == null) {
            iFlutterError = FlutterError();
        } else {
            if (i == this.FlutterError) {
                return true;
            }
            if (i == this.ColorUtilsCompanion && transition.FlutterError()) {
                transition.ColorUtils();
                this.FlutterError = this.ColorUtilsCompanion;
                this.ColorUtilsCompanion = i;
                return true;
            }
            iFlutterError = this.FlutterError;
            transition.IsEnabledMessageCompanion();
        }
        this.IsEnabledMessageCompanion = null;
        this.ColorUtilsCompanion = -1;
        this.FlutterError = -1;
        AnimatedStateListState animatedStateListState = this.ColorUtils;
        int iIsEnabledMessage = animatedStateListState.IsEnabledMessage(iFlutterError);
        int iIsEnabledMessage2 = animatedStateListState.IsEnabledMessage(i);
        if (iIsEnabledMessage2 == 0 || iIsEnabledMessage == 0 || (iIsEnabledMessageCompanion = animatedStateListState.IsEnabledMessageCompanion(iIsEnabledMessage, iIsEnabledMessage2)) < 0) {
            return false;
        }
        boolean zColorUtils = animatedStateListState.ColorUtils(iIsEnabledMessage, iIsEnabledMessage2);
        FlutterError(iIsEnabledMessageCompanion);
        Object current = getCurrent();
        if (current instanceof AnimationDrawable) {
            animatableTransition = new AnimationDrawableTransition((AnimationDrawable) current, animatedStateListState.ColorUtilsCompanion(iIsEnabledMessage, iIsEnabledMessage2), zColorUtils);
        } else if (current instanceof AnimatedVectorDrawableCompat) {
            animatableTransition = new AnimatedVectorDrawableTransition((AnimatedVectorDrawableCompat) current);
        } else {
            if (current instanceof Animatable) {
                animatableTransition = new AnimatableTransition((Animatable) current);
            }
            return false;
        }
        animatableTransition.ColorUtilsCompanion();
        this.IsEnabledMessageCompanion = animatableTransition;
        this.ColorUtilsCompanion = iFlutterError;
        this.FlutterError = i;
        return true;
    }

    static abstract class Transition {
        public void ColorUtils() {
        }

        public abstract void ColorUtilsCompanion();

        public boolean FlutterError() {
            return false;
        }

        public abstract void IsEnabledMessageCompanion();

        private Transition() {
        }

        /* synthetic */ Transition(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    static class AnimatableTransition extends Transition {
        private final Animatable IsEnabledMessageCompanion;

        AnimatableTransition(Animatable animatable) {
            super();
            this.IsEnabledMessageCompanion = animatable;
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        public void ColorUtilsCompanion() {
            this.IsEnabledMessageCompanion.start();
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        public void IsEnabledMessageCompanion() {
            this.IsEnabledMessageCompanion.stop();
        }
    }

    static class AnimationDrawableTransition extends Transition {
        private final ObjectAnimator ColorUtils;
        private final boolean ColorUtilsCompanion;

        AnimationDrawableTransition(AnimationDrawable animationDrawable, boolean z, boolean z2) {
            super();
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i = z ? numberOfFrames - 1 : 0;
            int i2 = z ? 0 : numberOfFrames - 1;
            FrameInterpolator frameInterpolator = new FrameInterpolator(animationDrawable, z);
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, i2);
            objectAnimatorOfInt.setAutoCancel(true);
            objectAnimatorOfInt.setDuration(frameInterpolator.ColorUtilsCompanion());
            objectAnimatorOfInt.setInterpolator(frameInterpolator);
            this.ColorUtilsCompanion = z2;
            this.ColorUtils = objectAnimatorOfInt;
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        public void ColorUtilsCompanion() {
            this.ColorUtils.start();
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        public void ColorUtils() {
            this.ColorUtils.reverse();
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        public void IsEnabledMessageCompanion() {
            this.ColorUtils.cancel();
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        public boolean FlutterError() {
            return this.ColorUtilsCompanion;
        }
    }

    static class AnimatedVectorDrawableTransition extends Transition {
        private final AnimatedVectorDrawableCompat IsEnabledMessageCompanion;

        AnimatedVectorDrawableTransition(AnimatedVectorDrawableCompat animatedVectorDrawableCompat) {
            super();
            this.IsEnabledMessageCompanion = animatedVectorDrawableCompat;
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        public void ColorUtilsCompanion() {
            this.IsEnabledMessageCompanion.start();
        }

        @Override // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.Transition
        public void IsEnabledMessageCompanion() {
            this.IsEnabledMessageCompanion.stop();
        }
    }

    private void ColorUtilsCompanion(TypedArray typedArray) {
        AnimatedStateListState animatedStateListState = this.ColorUtils;
        animatedStateListState.IsEnabledMessageCompanion |= Compatibility.Api21Impl.FlutterError(typedArray);
        animatedStateListState.IsEnabledMessage(typedArray.getBoolean(R.styleable.WakelockPlusApiCompanion, animatedStateListState.ITrustedWebActivityCallback));
        animatedStateListState.ColorUtilsCompanion(typedArray.getBoolean(R.styleable.ColorUtils, animatedStateListState._CREATION));
        animatedStateListState.IsEnabledMessageCompanion(typedArray.getInt(R.styleable.FlutterError, animatedStateListState.ICustomTabsServiceDefault));
        animatedStateListState.FlutterError(typedArray.getInt(R.styleable.IsEnabledMessage, animatedStateListState.ICustomTabsCallbackStubProxy));
        setDither(typedArray.getBoolean(R.styleable.ColorUtilsCompanion, animatedStateListState.ICustomTabsCallback));
    }

    private void ColorUtils() {
        onStateChange(getState());
    }

    private void IsEnabledMessageCompanion(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth) {
                if (xmlPullParser.getName().equals("item")) {
                    ColorUtilsCompanion(context, resources, xmlPullParser, attributeSet, theme);
                } else if (xmlPullParser.getName().equals("transition")) {
                    IsEnabledMessage(context, resources, xmlPullParser, attributeSet, theme);
                }
            }
        }
    }

    private int IsEnabledMessage(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray typedArrayColorUtils = TypedArrayUtils.ColorUtils(resources, theme, attributeSet, R.styleable.WakelockPlusApiCompanioncodec2);
        int resourceId = typedArrayColorUtils.getResourceId(R.styleable.ArtificialStackFrames, -1);
        int resourceId2 = typedArrayColorUtils.getResourceId(R.styleable.WakelockPlusApiCodec, -1);
        int resourceId3 = typedArrayColorUtils.getResourceId(R.styleable.WakelockPlusApiCompanionExternalSyntheticLambda1, -1);
        Drawable drawableIsEnabledMessageCompanion = resourceId3 > 0 ? ResourceManagerInternal.ColorUtils().IsEnabledMessageCompanion(context, resourceId3) : null;
        boolean z = typedArrayColorUtils.getBoolean(R.styleable.WakelockPlusApiCompanionExternalSyntheticLambda0, false);
        typedArrayColorUtils.recycle();
        if (drawableIsEnabledMessageCompanion == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                StringBuilder sb = new StringBuilder();
                sb.append(xmlPullParser.getPositionDescription());
                sb.append(": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
                throw new XmlPullParserException(sb.toString());
            }
            if (xmlPullParser.getName().equals("animated-vector")) {
                drawableIsEnabledMessageCompanion = AnimatedVectorDrawableCompat.FlutterError(context, resources, xmlPullParser, attributeSet, theme);
            } else {
                drawableIsEnabledMessageCompanion = Compatibility.Api21Impl.FlutterError(resources, xmlPullParser, attributeSet, theme);
            }
        }
        if (drawableIsEnabledMessageCompanion == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(xmlPullParser.getPositionDescription());
            sb2.append(": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
            throw new XmlPullParserException(sb2.toString());
        }
        if (resourceId == -1 || resourceId2 == -1) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(xmlPullParser.getPositionDescription());
            sb3.append(": <transition> tag requires 'fromId' & 'toId' attributes");
            throw new XmlPullParserException(sb3.toString());
        }
        return this.ColorUtils.ColorUtils(resourceId, resourceId2, drawableIsEnabledMessageCompanion, z);
    }

    private int ColorUtilsCompanion(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray typedArrayColorUtils = TypedArrayUtils.ColorUtils(resources, theme, attributeSet, R.styleable.ToggleMessageCompanion);
        int resourceId = typedArrayColorUtils.getResourceId(R.styleable.ToggleMessage, 0);
        int resourceId2 = typedArrayColorUtils.getResourceId(R.styleable.WakelockPlusApi, -1);
        Drawable drawableIsEnabledMessageCompanion = resourceId2 > 0 ? ResourceManagerInternal.ColorUtils().IsEnabledMessageCompanion(context, resourceId2) : null;
        typedArrayColorUtils.recycle();
        int[] iArrColorUtilsCompanion = ColorUtilsCompanion(attributeSet);
        if (drawableIsEnabledMessageCompanion == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                StringBuilder sb = new StringBuilder();
                sb.append(xmlPullParser.getPositionDescription());
                sb.append(": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
                throw new XmlPullParserException(sb.toString());
            }
            if (xmlPullParser.getName().equals("vector")) {
                drawableIsEnabledMessageCompanion = VectorDrawableCompat.IsEnabledMessage(resources, xmlPullParser, attributeSet, theme);
            } else {
                drawableIsEnabledMessageCompanion = Compatibility.Api21Impl.FlutterError(resources, xmlPullParser, attributeSet, theme);
            }
        }
        if (drawableIsEnabledMessageCompanion == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(xmlPullParser.getPositionDescription());
            sb2.append(": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
            throw new XmlPullParserException(sb2.toString());
        }
        return this.ColorUtils.IsEnabledMessageCompanion(iArrColorUtilsCompanion, drawableIsEnabledMessageCompanion, resourceId);
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawableCompat, androidx.appcompat.graphics.drawable.DrawableContainerCompat, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.IsEnabledMessage && super.mutate() == this) {
            this.ColorUtils.IsEnabledMessageCompanion();
            this.IsEnabledMessage = true;
        }
        return this;
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawableCompat, androidx.appcompat.graphics.drawable.DrawableContainerCompat
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public AnimatedStateListState IsEnabledMessage() {
        return new AnimatedStateListState(this.ColorUtils, this, null);
    }

    static class AnimatedStateListState extends StateListDrawableCompat.StateListState {
        LongSparseArray<Long> ColorUtils;
        SparseArrayCompat<Integer> IsEnabledMessage;

        private static long WakelockPlusApi(int i, int i2) {
            return ((long) i2) | (((long) i) << 32);
        }

        AnimatedStateListState(AnimatedStateListState animatedStateListState, AnimatedStateListDrawableCompat animatedStateListDrawableCompat, Resources resources) {
            super(animatedStateListState, animatedStateListDrawableCompat, resources);
            if (animatedStateListState != null) {
                this.ColorUtils = animatedStateListState.ColorUtils;
                this.IsEnabledMessage = animatedStateListState.IsEnabledMessage;
            } else {
                this.ColorUtils = new LongSparseArray<>();
                this.IsEnabledMessage = new SparseArrayCompat<>();
            }
        }

        @Override // androidx.appcompat.graphics.drawable.StateListDrawableCompat.StateListState, androidx.appcompat.graphics.drawable.DrawableContainerCompat.DrawableContainerState
        void IsEnabledMessageCompanion() {
            this.ColorUtils = this.ColorUtils.clone();
            this.IsEnabledMessage = this.IsEnabledMessage.clone();
        }

        int ColorUtils(int i, int i2, Drawable drawable, boolean z) {
            int iIsEnabledMessageCompanion = super.IsEnabledMessageCompanion(drawable);
            long jWakelockPlusApi = WakelockPlusApi(i, i2);
            long j = z ? 8589934592L : 0L;
            long j2 = iIsEnabledMessageCompanion;
            this.ColorUtils.IsEnabledMessageCompanion(jWakelockPlusApi, Long.valueOf(j2 | j));
            if (z) {
                this.ColorUtils.IsEnabledMessageCompanion(WakelockPlusApi(i2, i), Long.valueOf(4294967296L | j2 | j));
            }
            return iIsEnabledMessageCompanion;
        }

        int IsEnabledMessageCompanion(int[] iArr, Drawable drawable, int i) {
            int iIsEnabledMessage = super.IsEnabledMessage(iArr, drawable);
            this.IsEnabledMessage.ColorUtilsCompanion(iIsEnabledMessage, Integer.valueOf(i));
            return iIsEnabledMessage;
        }

        int FlutterError(int[] iArr) {
            int iIsEnabledMessage = super.IsEnabledMessage(iArr);
            return iIsEnabledMessage >= 0 ? iIsEnabledMessage : super.IsEnabledMessage(StateSet.WILD_CARD);
        }

        int IsEnabledMessage(int i) {
            if (i < 0) {
                return 0;
            }
            return this.IsEnabledMessage.IsEnabledMessage(i, 0).intValue();
        }

        int IsEnabledMessageCompanion(int i, int i2) {
            return (int) this.ColorUtils.ColorUtils(WakelockPlusApi(i, i2), -1L).longValue();
        }

        boolean ColorUtilsCompanion(int i, int i2) {
            return (this.ColorUtils.ColorUtils(WakelockPlusApi(i, i2), -1L).longValue() & 4294967296L) != 0;
        }

        boolean ColorUtils(int i, int i2) {
            return (this.ColorUtils.ColorUtils(WakelockPlusApi(i, i2), -1L).longValue() & 8589934592L) != 0;
        }

        @Override // androidx.appcompat.graphics.drawable.StateListDrawableCompat.StateListState, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new AnimatedStateListDrawableCompat(this, null);
        }

        @Override // androidx.appcompat.graphics.drawable.StateListDrawableCompat.StateListState, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new AnimatedStateListDrawableCompat(this, resources);
        }
    }

    @Override // androidx.appcompat.graphics.drawable.StateListDrawableCompat, androidx.appcompat.graphics.drawable.DrawableContainerCompat
    void IsEnabledMessage(DrawableContainerCompat.DrawableContainerState drawableContainerState) {
        super.IsEnabledMessage(drawableContainerState);
        if (drawableContainerState instanceof AnimatedStateListState) {
            this.ColorUtils = (AnimatedStateListState) drawableContainerState;
        }
    }

    static class FrameInterpolator implements TimeInterpolator {
        private int[] ColorUtils;
        private int ColorUtilsCompanion;
        private int FlutterError;

        FrameInterpolator(AnimationDrawable animationDrawable, boolean z) {
            ColorUtils(animationDrawable, z);
        }

        int ColorUtils(AnimationDrawable animationDrawable, boolean z) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.FlutterError = numberOfFrames;
            int[] iArr = this.ColorUtils;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.ColorUtils = new int[numberOfFrames];
            }
            int[] iArr2 = this.ColorUtils;
            int i = 0;
            for (int i2 = 0; i2 < numberOfFrames; i2++) {
                int duration = animationDrawable.getDuration(z ? (numberOfFrames - i2) - 1 : i2);
                iArr2[i2] = duration;
                i += duration;
            }
            this.ColorUtilsCompanion = i;
            return i;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            int i = (int) ((f * this.ColorUtilsCompanion) + 0.5f);
            int i2 = this.FlutterError;
            int[] iArr = this.ColorUtils;
            int i3 = 0;
            while (i3 < i2) {
                int i4 = iArr[i3];
                if (i < i4) {
                    break;
                }
                i -= i4;
                i3++;
            }
            return (i3 / i2) + (i3 < i2 ? i / this.ColorUtilsCompanion : 0.0f);
        }

        int ColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }
    }
}
