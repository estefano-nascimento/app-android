package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.view.ViewCompat;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ChangeBounds extends Transition {
    private static final Property<View, PointF> ColorUtilsCompanion;
    private static final Property<ViewBounds, PointF> FlutterError;
    private static final Property<View, PointF> IsEnabledMessageCompanion;
    private static final Property<ViewBounds, PointF> WakelockPlusApiCompanion;
    private int[] ArtificialStackFrames;
    private boolean Messages_gKt;
    private boolean WakelockPlusApi;
    private static final String[] ToggleMessageCompanion = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    private static final Property<Drawable, PointF> ColorUtils = new Property<Drawable, PointF>(PointF.class, "boundsOrigin") { // from class: androidx.transition.ChangeBounds.1
        private Rect IsEnabledMessageCompanion = new Rect();

        @Override // android.util.Property
        public /* synthetic */ PointF get(Drawable drawable) {
            drawable.copyBounds(this.IsEnabledMessageCompanion);
            return new PointF(this.IsEnabledMessageCompanion.left, this.IsEnabledMessageCompanion.top);
        }

        @Override // android.util.Property
        public /* synthetic */ void set(Drawable drawable, PointF pointF) {
            Drawable drawable2 = drawable;
            PointF pointF2 = pointF;
            drawable2.copyBounds(this.IsEnabledMessageCompanion);
            this.IsEnabledMessageCompanion.offsetTo(Math.round(pointF2.x), Math.round(pointF2.y));
            drawable2.setBounds(this.IsEnabledMessageCompanion);
        }
    };
    private static final Property<View, PointF> IsEnabledMessage = new Property<View, PointF>(PointF.class, "position") { // from class: androidx.transition.ChangeBounds.6
        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public /* synthetic */ void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            int iRound = Math.round(pointF2.x);
            int iRound2 = Math.round(pointF2.y);
            ViewUtils.IsEnabledMessageCompanion(view2, iRound, iRound2, view2.getWidth() + iRound, view2.getHeight() + iRound2);
        }
    };
    private static RectEvaluator ToggleMessage = new RectEvaluator();

    static {
        String str = "topLeft";
        WakelockPlusApiCompanion = new Property<ViewBounds, PointF>(PointF.class, str) { // from class: androidx.transition.ChangeBounds.2
            @Override // android.util.Property
            public /* bridge */ /* synthetic */ PointF get(ViewBounds viewBounds) {
                return null;
            }

            @Override // android.util.Property
            public /* synthetic */ void set(ViewBounds viewBounds, PointF pointF) {
                ViewBounds viewBounds2 = viewBounds;
                PointF pointF2 = pointF;
                viewBounds2.ColorUtilsCompanion = Math.round(pointF2.x);
                viewBounds2.FlutterError = Math.round(pointF2.y);
                int i = viewBounds2.WakelockPlusApi + 1;
                viewBounds2.WakelockPlusApi = i;
                if (i == viewBounds2.IsEnabledMessage) {
                    viewBounds2.IsEnabledMessageCompanion();
                }
            }
        };
        String str2 = "bottomRight";
        FlutterError = new Property<ViewBounds, PointF>(PointF.class, str2) { // from class: androidx.transition.ChangeBounds.3
            @Override // android.util.Property
            public /* bridge */ /* synthetic */ PointF get(ViewBounds viewBounds) {
                return null;
            }

            @Override // android.util.Property
            public /* synthetic */ void set(ViewBounds viewBounds, PointF pointF) {
                ViewBounds viewBounds2 = viewBounds;
                PointF pointF2 = pointF;
                viewBounds2.ColorUtils = Math.round(pointF2.x);
                viewBounds2.IsEnabledMessageCompanion = Math.round(pointF2.y);
                int i = viewBounds2.IsEnabledMessage + 1;
                viewBounds2.IsEnabledMessage = i;
                if (viewBounds2.WakelockPlusApi == i) {
                    viewBounds2.IsEnabledMessageCompanion();
                }
            }
        };
        ColorUtilsCompanion = new Property<View, PointF>(PointF.class, str2) { // from class: androidx.transition.ChangeBounds.4
            @Override // android.util.Property
            public /* bridge */ /* synthetic */ PointF get(View view) {
                return null;
            }

            @Override // android.util.Property
            public /* synthetic */ void set(View view, PointF pointF) {
                View view2 = view;
                PointF pointF2 = pointF;
                ViewUtils.IsEnabledMessageCompanion(view2, view2.getLeft(), view2.getTop(), Math.round(pointF2.x), Math.round(pointF2.y));
            }
        };
        IsEnabledMessageCompanion = new Property<View, PointF>(PointF.class, str) { // from class: androidx.transition.ChangeBounds.5
            @Override // android.util.Property
            public /* bridge */ /* synthetic */ PointF get(View view) {
                return null;
            }

            @Override // android.util.Property
            public /* synthetic */ void set(View view, PointF pointF) {
                View view2 = view;
                PointF pointF2 = pointF;
                ViewUtils.IsEnabledMessageCompanion(view2, Math.round(pointF2.x), Math.round(pointF2.y), view2.getRight(), view2.getBottom());
            }
        };
    }

    public ChangeBounds() {
        this.ArtificialStackFrames = new int[2];
        this.WakelockPlusApi = false;
        this.Messages_gKt = false;
    }

    public ChangeBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ArtificialStackFrames = new int[2];
        this.WakelockPlusApi = false;
        this.Messages_gKt = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.IsEnabledMessage);
        boolean zColorUtils = TypedArrayUtils.ColorUtils(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "resizeClip", 0, false);
        typedArrayObtainStyledAttributes.recycle();
        this.WakelockPlusApi = zColorUtils;
    }

    private void FlutterError(TransitionValues transitionValues) {
        View view = transitionValues.ColorUtils;
        if (!ViewCompat.IEngagementSignalsCallback_Parcel(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        transitionValues.IsEnabledMessageCompanion.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        transitionValues.IsEnabledMessageCompanion.put("android:changeBounds:parent", transitionValues.ColorUtils.getParent());
        if (this.Messages_gKt) {
            transitionValues.ColorUtils.getLocationInWindow(this.ArtificialStackFrames);
            transitionValues.IsEnabledMessageCompanion.put("android:changeBounds:windowX", Integer.valueOf(this.ArtificialStackFrames[0]));
            transitionValues.IsEnabledMessageCompanion.put("android:changeBounds:windowY", Integer.valueOf(this.ArtificialStackFrames[1]));
        }
        if (this.WakelockPlusApi) {
            transitionValues.IsEnabledMessageCompanion.put("android:changeBounds:clip", ViewCompat.WakelockPlusApiCompanion(view));
        }
    }

    @Override // androidx.transition.Transition
    public void captureStartValues(TransitionValues transitionValues) {
        FlutterError(transitionValues);
    }

    @Override // androidx.transition.Transition
    public void captureEndValues(TransitionValues transitionValues) {
        FlutterError(transitionValues);
    }

    @Override // androidx.transition.Transition
    public Animator createAnimator(final ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        int i;
        final View view;
        int i2;
        Rect rect;
        ObjectAnimator objectAnimator;
        Animator animatorColorUtils;
        TransitionValues matchedTransitionValues;
        if (transitionValues == null || transitionValues2 == null) {
            return null;
        }
        Map<String, Object> map = transitionValues.IsEnabledMessageCompanion;
        Map<String, Object> map2 = transitionValues2.IsEnabledMessageCompanion;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        final View view2 = transitionValues2.ColorUtils;
        if (!this.Messages_gKt || ((matchedTransitionValues = getMatchedTransitionValues(viewGroup2, true)) != null ? viewGroup3 == matchedTransitionValues.ColorUtils : viewGroup2 == viewGroup3)) {
            Rect rect2 = (Rect) transitionValues.IsEnabledMessageCompanion.get("android:changeBounds:bounds");
            Rect rect3 = (Rect) transitionValues2.IsEnabledMessageCompanion.get("android:changeBounds:bounds");
            int i3 = rect2.left;
            final int i4 = rect3.left;
            int i5 = rect2.top;
            final int i6 = rect3.top;
            int i7 = rect2.right;
            final int i8 = rect3.right;
            int i9 = rect2.bottom;
            final int i10 = rect3.bottom;
            int i11 = i7 - i3;
            int i12 = i9 - i5;
            int i13 = i8 - i4;
            int i14 = i10 - i6;
            Rect rect4 = (Rect) transitionValues.IsEnabledMessageCompanion.get("android:changeBounds:clip");
            final Rect rect5 = (Rect) transitionValues2.IsEnabledMessageCompanion.get("android:changeBounds:clip");
            if ((i11 == 0 || i12 == 0) && (i13 == 0 || i14 == 0)) {
                i = 0;
            } else {
                i = (i3 == i4 && i5 == i6) ? 0 : 1;
                if (i7 != i8 || i9 != i10) {
                    i++;
                }
            }
            if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
                i++;
            }
            if (i > 0) {
                if (!this.WakelockPlusApi) {
                    view = view2;
                    ViewUtils.IsEnabledMessageCompanion(view, i3, i5, i7, i9);
                    if (i == 2) {
                        if (i11 == i13 && i12 == i14) {
                            animatorColorUtils = ObjectAnimatorUtils.FlutterError(view, IsEnabledMessage, getPathMotion().getPath(i3, i5, i4, i6));
                        } else {
                            ViewBounds viewBounds = new ViewBounds(view);
                            ObjectAnimator objectAnimatorFlutterError = ObjectAnimatorUtils.FlutterError(viewBounds, WakelockPlusApiCompanion, getPathMotion().getPath(i3, i5, i4, i6));
                            ObjectAnimator objectAnimatorFlutterError2 = ObjectAnimatorUtils.FlutterError(viewBounds, FlutterError, getPathMotion().getPath(i7, i9, i8, i10));
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(objectAnimatorFlutterError, objectAnimatorFlutterError2);
                            animatorSet.addListener(new AnimatorListenerAdapter(viewBounds) { // from class: androidx.transition.ChangeBounds.7
                                final /* synthetic */ ViewBounds IsEnabledMessage;
                                private ViewBounds mViewBounds;

                                {
                                    this.IsEnabledMessage = viewBounds;
                                    this.mViewBounds = viewBounds;
                                }
                            });
                            animatorColorUtils = animatorSet;
                        }
                    } else if (i3 != i4 || i5 != i6) {
                        animatorColorUtils = ObjectAnimatorUtils.FlutterError(view, IsEnabledMessageCompanion, getPathMotion().getPath(i3, i5, i4, i6));
                    } else {
                        animatorColorUtils = ObjectAnimatorUtils.FlutterError(view, ColorUtilsCompanion, getPathMotion().getPath(i7, i9, i8, i10));
                    }
                } else {
                    view = view2;
                    ViewUtils.IsEnabledMessageCompanion(view, i3, i5, Math.max(i11, i13) + i3, Math.max(i12, i14) + i5);
                    ObjectAnimator objectAnimatorFlutterError3 = (i3 == i4 && i5 == i6) ? null : ObjectAnimatorUtils.FlutterError(view, IsEnabledMessage, getPathMotion().getPath(i3, i5, i4, i6));
                    if (rect4 == null) {
                        i2 = 0;
                        rect = new Rect(0, 0, i11, i12);
                    } else {
                        i2 = 0;
                        rect = rect4;
                    }
                    Rect rect6 = rect5 == null ? new Rect(i2, i2, i13, i14) : rect5;
                    if (rect.equals(rect6)) {
                        objectAnimator = null;
                    } else {
                        ViewCompat.IsEnabledMessage(view, rect);
                        RectEvaluator rectEvaluator = ToggleMessage;
                        Object[] objArr = new Object[2];
                        objArr[i2] = rect;
                        objArr[1] = rect6;
                        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(view, "clipBounds", rectEvaluator, objArr);
                        objectAnimatorOfObject.addListener(new AnimatorListenerAdapter() { // from class: androidx.transition.ChangeBounds.8
                            private boolean Messages_gKt;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationEnd(Animator animator) {
                                if (this.Messages_gKt) {
                                    return;
                                }
                                ViewCompat.IsEnabledMessage(view, rect5);
                                ViewUtils.IsEnabledMessageCompanion(view, i4, i6, i8, i10);
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationCancel(Animator animator) {
                                this.Messages_gKt = true;
                            }
                        });
                        objectAnimator = objectAnimatorOfObject;
                    }
                    animatorColorUtils = TransitionUtils.ColorUtils(objectAnimatorFlutterError3, objectAnimator);
                }
                if (!(view.getParent() instanceof ViewGroup)) {
                    return animatorColorUtils;
                }
                final ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                ViewGroupUtils.IsEnabledMessageCompanion(viewGroup4, true);
                addListener(new TransitionListenerAdapter() { // from class: androidx.transition.ChangeBounds.9
                    boolean ColorUtilsCompanion = false;

                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                    public void onTransitionCancel(Transition transition) {
                        ViewGroupUtils.IsEnabledMessageCompanion(viewGroup4, false);
                        this.ColorUtilsCompanion = true;
                    }

                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                    public void onTransitionEnd(Transition transition) {
                        if (!this.ColorUtilsCompanion) {
                            ViewGroupUtils.IsEnabledMessageCompanion(viewGroup4, false);
                        }
                        transition.removeListener(this);
                    }

                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                    public void onTransitionPause(Transition transition) {
                        ViewGroupUtils.IsEnabledMessageCompanion(viewGroup4, false);
                    }

                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                    public void onTransitionResume(Transition transition) {
                        ViewGroupUtils.IsEnabledMessageCompanion(viewGroup4, true);
                    }
                });
                return animatorColorUtils;
            }
        } else {
            int iIntValue = ((Integer) transitionValues.IsEnabledMessageCompanion.get("android:changeBounds:windowX")).intValue();
            int iIntValue2 = ((Integer) transitionValues.IsEnabledMessageCompanion.get("android:changeBounds:windowY")).intValue();
            int iIntValue3 = ((Integer) transitionValues2.IsEnabledMessageCompanion.get("android:changeBounds:windowX")).intValue();
            int iIntValue4 = ((Integer) transitionValues2.IsEnabledMessageCompanion.get("android:changeBounds:windowY")).intValue();
            if (iIntValue != iIntValue3 || iIntValue2 != iIntValue4) {
                viewGroup.getLocationInWindow(this.ArtificialStackFrames);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
                view2.draw(new Canvas(bitmapCreateBitmap));
                final BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                final float fColorUtilsCompanion = ViewUtils.ColorUtilsCompanion(view2);
                ViewUtils.ColorUtilsCompanion(view2, 0.0f);
                ViewUtils.IsEnabledMessage(viewGroup).ColorUtils(bitmapDrawable);
                PathMotion pathMotion = getPathMotion();
                int[] iArr = this.ArtificialStackFrames;
                int i15 = iArr[0];
                int i16 = iArr[1];
                ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, PropertyValuesHolderUtils.IsEnabledMessage(ColorUtils, pathMotion.getPath(iIntValue - i15, iIntValue2 - i16, iIntValue3 - i15, iIntValue4 - i16)));
                objectAnimatorOfPropertyValuesHolder.addListener(new AnimatorListenerAdapter() { // from class: androidx.transition.ChangeBounds.10
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        ViewUtils.IsEnabledMessage(viewGroup).IsEnabledMessage(bitmapDrawable);
                        ViewUtils.ColorUtilsCompanion(view2, fColorUtilsCompanion);
                    }
                });
                return objectAnimatorOfPropertyValuesHolder;
            }
        }
        return null;
    }

    static class ViewBounds {
        int ColorUtils;
        int ColorUtilsCompanion;
        int FlutterError;
        int IsEnabledMessage;
        int IsEnabledMessageCompanion;
        private View ToggleMessageCompanion;
        int WakelockPlusApi;

        ViewBounds(View view) {
            this.ToggleMessageCompanion = view;
        }

        final void IsEnabledMessageCompanion() {
            ViewUtils.IsEnabledMessageCompanion(this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.FlutterError, this.ColorUtils, this.IsEnabledMessageCompanion);
            this.WakelockPlusApi = 0;
            this.IsEnabledMessage = 0;
        }
    }

    @Override // androidx.transition.Transition
    public String[] getTransitionProperties() {
        return ToggleMessageCompanion;
    }
}
