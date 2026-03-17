package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Xml;
import androidx.collection.ArrayMap;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public class AnimatedVectorDrawableCompat extends VectorDrawableCommon implements Animatable2Compat {
    final Drawable.Callback ColorUtils;
    private AnimatedVectorDrawableCompatState ColorUtilsCompanion;
    AnimatedVectorDrawableDelegateState FlutterError;
    ArrayList<Animatable2Compat.AnimationCallback> IsEnabledMessage;
    private android.animation.ArgbEvaluator Messages_gKt;
    private Animator.AnimatorListener ToggleMessageCompanion;
    private Context WakelockPlusApiCompanion;

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    AnimatedVectorDrawableCompat() {
        this(null, null, null);
    }

    private AnimatedVectorDrawableCompat(Context context) {
        this(context, null, null);
    }

    private AnimatedVectorDrawableCompat(Context context, AnimatedVectorDrawableCompatState animatedVectorDrawableCompatState, Resources resources) {
        this.Messages_gKt = null;
        this.ToggleMessageCompanion = null;
        this.IsEnabledMessage = null;
        AnonymousClass1 anonymousClass1 = new Drawable.Callback() { // from class: androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.1
            AnonymousClass1() {
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public void invalidateDrawable(Drawable drawable) {
                AnimatedVectorDrawableCompat.this.invalidateSelf();
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
                AnimatedVectorDrawableCompat.this.scheduleSelf(runnable, j);
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
                AnimatedVectorDrawableCompat.this.unscheduleSelf(runnable);
            }
        };
        this.ColorUtils = anonymousClass1;
        this.WakelockPlusApiCompanion = context;
        if (animatedVectorDrawableCompatState != null) {
            this.ColorUtilsCompanion = animatedVectorDrawableCompatState;
        } else {
            this.ColorUtilsCompanion = new AnimatedVectorDrawableCompatState(context, animatedVectorDrawableCompatState, anonymousClass1, resources);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (this.IsEnabledMessageCompanion != null) {
            this.IsEnabledMessageCompanion.mutate();
        }
        return this;
    }

    public static AnimatedVectorDrawableCompat ColorUtils(Context context, int i) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat(context);
            animatedVectorDrawableCompat.IsEnabledMessageCompanion = ResourcesCompat.ColorUtilsCompanion(context.getResources(), i, context.getTheme());
            animatedVectorDrawableCompat.IsEnabledMessageCompanion.setCallback(animatedVectorDrawableCompat.ColorUtils);
            animatedVectorDrawableCompat.FlutterError = new AnimatedVectorDrawableDelegateState(animatedVectorDrawableCompat.IsEnabledMessageCompanion.getConstantState());
            return animatedVectorDrawableCompat;
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(i);
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next != 2) {
                throw new XmlPullParserException("No start tag found");
            }
            return FlutterError(context, context.getResources(), xml, attributeSetAsAttributeSet, context.getTheme());
        } catch (IOException | XmlPullParserException unused) {
            return null;
        }
    }

    public static AnimatedVectorDrawableCompat FlutterError(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat(context);
        animatedVectorDrawableCompat.inflate(resources, xmlPullParser, attributeSet, theme);
        return animatedVectorDrawableCompat;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.IsEnabledMessageCompanion == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new AnimatedVectorDrawableDelegateState(this.IsEnabledMessageCompanion.getConstantState());
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        if (this.IsEnabledMessageCompanion != null) {
            return this.IsEnabledMessageCompanion.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.ColorUtilsCompanion.IsEnabledMessageCompanion;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.IsEnabledMessageCompanion != null) {
            this.IsEnabledMessageCompanion.draw(canvas);
            return;
        }
        this.ColorUtilsCompanion.ColorUtilsCompanion.draw(canvas);
        if (this.ColorUtilsCompanion.FlutterError.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        if (this.IsEnabledMessageCompanion != null) {
            this.IsEnabledMessageCompanion.setBounds(rect);
        } else {
            this.ColorUtilsCompanion.ColorUtilsCompanion.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        if (this.IsEnabledMessageCompanion != null) {
            return this.IsEnabledMessageCompanion.setState(iArr);
        }
        return this.ColorUtilsCompanion.ColorUtilsCompanion.setState(iArr);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        if (this.IsEnabledMessageCompanion != null) {
            return this.IsEnabledMessageCompanion.setLevel(i);
        }
        return this.ColorUtilsCompanion.ColorUtilsCompanion.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        if (this.IsEnabledMessageCompanion != null) {
            return DrawableCompat.ColorUtils(this.IsEnabledMessageCompanion);
        }
        return this.ColorUtilsCompanion.ColorUtilsCompanion.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.IsEnabledMessageCompanion != null) {
            this.IsEnabledMessageCompanion.setAlpha(i);
        } else {
            this.ColorUtilsCompanion.ColorUtilsCompanion.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.IsEnabledMessageCompanion != null) {
            this.IsEnabledMessageCompanion.setColorFilter(colorFilter);
        } else {
            this.ColorUtilsCompanion.ColorUtilsCompanion.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        if (this.IsEnabledMessageCompanion != null) {
            return DrawableCompat.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
        }
        return this.ColorUtilsCompanion.ColorUtilsCompanion.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i) {
        if (this.IsEnabledMessageCompanion != null) {
            DrawableCompat.ColorUtils(this.IsEnabledMessageCompanion, i);
        } else {
            this.ColorUtilsCompanion.ColorUtilsCompanion.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.IsEnabledMessageCompanion != null) {
            DrawableCompat.ColorUtils(this.IsEnabledMessageCompanion, colorStateList);
        } else {
            this.ColorUtilsCompanion.ColorUtilsCompanion.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.IsEnabledMessageCompanion != null) {
            DrawableCompat.FlutterError(this.IsEnabledMessageCompanion, mode);
        } else {
            this.ColorUtilsCompanion.ColorUtilsCompanion.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        if (this.IsEnabledMessageCompanion != null) {
            return this.IsEnabledMessageCompanion.setVisible(z, z2);
        }
        this.ColorUtilsCompanion.ColorUtilsCompanion.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (this.IsEnabledMessageCompanion != null) {
            return this.IsEnabledMessageCompanion.isStateful();
        }
        return this.ColorUtilsCompanion.ColorUtilsCompanion.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.IsEnabledMessageCompanion != null) {
            return this.IsEnabledMessageCompanion.getOpacity();
        }
        return this.ColorUtilsCompanion.ColorUtilsCompanion.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.IsEnabledMessageCompanion != null) {
            return this.IsEnabledMessageCompanion.getIntrinsicWidth();
        }
        return this.ColorUtilsCompanion.ColorUtilsCompanion.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.IsEnabledMessageCompanion != null) {
            return this.IsEnabledMessageCompanion.getIntrinsicHeight();
        }
        return this.ColorUtilsCompanion.ColorUtilsCompanion.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        if (this.IsEnabledMessageCompanion != null) {
            return DrawableCompat.WakelockPlusApiCompanion(this.IsEnabledMessageCompanion);
        }
        return this.ColorUtilsCompanion.ColorUtilsCompanion.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        if (this.IsEnabledMessageCompanion != null) {
            DrawableCompat.FlutterError(this.IsEnabledMessageCompanion, z);
        } else {
            this.ColorUtilsCompanion.ColorUtilsCompanion.setAutoMirrored(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        if (this.IsEnabledMessageCompanion != null) {
            DrawableCompat.ColorUtils(this.IsEnabledMessageCompanion, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth();
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth + 1 || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayColorUtils = TypedArrayUtils.ColorUtils(resources, theme, attributeSet, AndroidResources.ColorUtils);
                    int resourceId = typedArrayColorUtils.getResourceId(0, 0);
                    if (resourceId != 0) {
                        VectorDrawableCompat vectorDrawableCompatIsEnabledMessage = VectorDrawableCompat.IsEnabledMessage(resources, resourceId, theme);
                        vectorDrawableCompatIsEnabledMessage.ColorUtils(false);
                        vectorDrawableCompatIsEnabledMessage.setCallback(this.ColorUtils);
                        if (this.ColorUtilsCompanion.ColorUtilsCompanion != null) {
                            this.ColorUtilsCompanion.ColorUtilsCompanion.setCallback(null);
                        }
                        this.ColorUtilsCompanion.ColorUtilsCompanion = vectorDrawableCompatIsEnabledMessage;
                    }
                    typedArrayColorUtils.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, AndroidResources.IsEnabledMessage);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.WakelockPlusApiCompanion;
                        if (context != null) {
                            ColorUtils(string, AnimatorInflaterCompat.ColorUtils(context, resourceId2));
                        } else {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        this.ColorUtilsCompanion.IsEnabledMessage();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        if (this.IsEnabledMessageCompanion != null) {
            DrawableCompat.ColorUtilsCompanion(this.IsEnabledMessageCompanion, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        if (this.IsEnabledMessageCompanion != null) {
            return DrawableCompat.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
        }
        return false;
    }

    static class AnimatedVectorDrawableDelegateState extends Drawable.ConstantState {
        private final Drawable.ConstantState FlutterError;

        public AnimatedVectorDrawableDelegateState(Drawable.ConstantState constantState) {
            this.FlutterError = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat();
            animatedVectorDrawableCompat.IsEnabledMessageCompanion = this.FlutterError.newDrawable();
            animatedVectorDrawableCompat.IsEnabledMessageCompanion.setCallback(animatedVectorDrawableCompat.ColorUtils);
            return animatedVectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat();
            animatedVectorDrawableCompat.IsEnabledMessageCompanion = this.FlutterError.newDrawable(resources);
            animatedVectorDrawableCompat.IsEnabledMessageCompanion.setCallback(animatedVectorDrawableCompat.ColorUtils);
            return animatedVectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat();
            animatedVectorDrawableCompat.IsEnabledMessageCompanion = this.FlutterError.newDrawable(resources, theme);
            animatedVectorDrawableCompat.IsEnabledMessageCompanion.setCallback(animatedVectorDrawableCompat.ColorUtils);
            return animatedVectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.FlutterError.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.FlutterError.getChangingConfigurations();
        }
    }

    static class AnimatedVectorDrawableCompatState extends Drawable.ConstantState {
        ArrayList<Animator> ColorUtils;
        VectorDrawableCompat ColorUtilsCompanion;
        AnimatorSet FlutterError;
        ArrayMap<Animator, String> IsEnabledMessage;
        int IsEnabledMessageCompanion;

        public AnimatedVectorDrawableCompatState(Context context, AnimatedVectorDrawableCompatState animatedVectorDrawableCompatState, Drawable.Callback callback, Resources resources) {
            if (animatedVectorDrawableCompatState != null) {
                this.IsEnabledMessageCompanion = animatedVectorDrawableCompatState.IsEnabledMessageCompanion;
                VectorDrawableCompat vectorDrawableCompat = animatedVectorDrawableCompatState.ColorUtilsCompanion;
                if (vectorDrawableCompat != null) {
                    Drawable.ConstantState constantState = vectorDrawableCompat.getConstantState();
                    if (resources != null) {
                        this.ColorUtilsCompanion = (VectorDrawableCompat) constantState.newDrawable(resources);
                    } else {
                        this.ColorUtilsCompanion = (VectorDrawableCompat) constantState.newDrawable();
                    }
                    VectorDrawableCompat vectorDrawableCompat2 = (VectorDrawableCompat) this.ColorUtilsCompanion.mutate();
                    this.ColorUtilsCompanion = vectorDrawableCompat2;
                    vectorDrawableCompat2.setCallback(callback);
                    this.ColorUtilsCompanion.setBounds(animatedVectorDrawableCompatState.ColorUtilsCompanion.getBounds());
                    this.ColorUtilsCompanion.ColorUtils(false);
                }
                ArrayList<Animator> arrayList = animatedVectorDrawableCompatState.ColorUtils;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.ColorUtils = new ArrayList<>(size);
                    this.IsEnabledMessage = new ArrayMap<>(size);
                    for (int i = 0; i < size; i++) {
                        Animator animator = animatedVectorDrawableCompatState.ColorUtils.get(i);
                        Animator animatorClone = animator.clone();
                        String str = animatedVectorDrawableCompatState.IsEnabledMessage.get(animator);
                        animatorClone.setTarget(this.ColorUtilsCompanion.ColorUtils(str));
                        this.ColorUtils.add(animatorClone);
                        this.IsEnabledMessage.put(animatorClone, str);
                    }
                    IsEnabledMessage();
                }
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        public void IsEnabledMessage() {
            if (this.FlutterError == null) {
                this.FlutterError = new AnimatorSet();
            }
            this.FlutterError.playTogether(this.ColorUtils);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.IsEnabledMessageCompanion;
        }
    }

    private void ColorUtils(String str, Animator animator) {
        animator.setTarget(this.ColorUtilsCompanion.ColorUtilsCompanion.ColorUtils(str));
        if (this.ColorUtilsCompanion.ColorUtils == null) {
            this.ColorUtilsCompanion.ColorUtils = new ArrayList<>();
            this.ColorUtilsCompanion.IsEnabledMessage = new ArrayMap<>();
        }
        this.ColorUtilsCompanion.ColorUtils.add(animator);
        this.ColorUtilsCompanion.IsEnabledMessage.put(animator, str);
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        if (this.IsEnabledMessageCompanion != null) {
            return ((AnimatedVectorDrawable) this.IsEnabledMessageCompanion).isRunning();
        }
        return this.ColorUtilsCompanion.FlutterError.isRunning();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.IsEnabledMessageCompanion != null) {
            ((AnimatedVectorDrawable) this.IsEnabledMessageCompanion).start();
        } else {
            if (this.ColorUtilsCompanion.FlutterError.isStarted()) {
                return;
            }
            this.ColorUtilsCompanion.FlutterError.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.IsEnabledMessageCompanion != null) {
            ((AnimatedVectorDrawable) this.IsEnabledMessageCompanion).stop();
        } else {
            this.ColorUtilsCompanion.FlutterError.end();
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$1 */
    class AnonymousClass1 implements Drawable.Callback {
        AnonymousClass1() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            AnimatedVectorDrawableCompat.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            AnimatedVectorDrawableCompat.this.scheduleSelf(runnable, j);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            AnimatedVectorDrawableCompat.this.unscheduleSelf(runnable);
        }
    }

    public void IsEnabledMessageCompanion(Animatable2Compat.AnimationCallback animationCallback) {
        if (this.IsEnabledMessageCompanion != null) {
            IsEnabledMessageCompanion((AnimatedVectorDrawable) this.IsEnabledMessageCompanion, animationCallback);
            return;
        }
        if (animationCallback == null) {
            return;
        }
        if (this.IsEnabledMessage == null) {
            this.IsEnabledMessage = new ArrayList<>();
        }
        if (this.IsEnabledMessage.contains(animationCallback)) {
            return;
        }
        this.IsEnabledMessage.add(animationCallback);
        if (this.ToggleMessageCompanion == null) {
            this.ToggleMessageCompanion = new AnimatorListenerAdapter() { // from class: androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.2
                AnonymousClass2() {
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    ArrayList arrayList = new ArrayList(AnimatedVectorDrawableCompat.this.IsEnabledMessage);
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((Animatable2Compat.AnimationCallback) arrayList.get(i)).onAnimationStart(AnimatedVectorDrawableCompat.this);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    ArrayList arrayList = new ArrayList(AnimatedVectorDrawableCompat.this.IsEnabledMessage);
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((Animatable2Compat.AnimationCallback) arrayList.get(i)).onAnimationEnd(AnimatedVectorDrawableCompat.this);
                    }
                }
            };
        }
        this.ColorUtilsCompanion.FlutterError.addListener(this.ToggleMessageCompanion);
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$2 */
    class AnonymousClass2 extends AnimatorListenerAdapter {
        AnonymousClass2() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ArrayList arrayList = new ArrayList(AnimatedVectorDrawableCompat.this.IsEnabledMessage);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((Animatable2Compat.AnimationCallback) arrayList.get(i)).onAnimationStart(AnimatedVectorDrawableCompat.this);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ArrayList arrayList = new ArrayList(AnimatedVectorDrawableCompat.this.IsEnabledMessage);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((Animatable2Compat.AnimationCallback) arrayList.get(i)).onAnimationEnd(AnimatedVectorDrawableCompat.this);
            }
        }
    }

    private static void IsEnabledMessageCompanion(AnimatedVectorDrawable animatedVectorDrawable, Animatable2Compat.AnimationCallback animationCallback) {
        animatedVectorDrawable.registerAnimationCallback(animationCallback.getPlatformCallback());
    }
}
