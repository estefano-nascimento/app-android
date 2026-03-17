package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.view.ViewCompat;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes6.dex */
public class ChangeTransform extends Transition {
    boolean IsEnabledMessage;
    private boolean Messages_gKt;
    private Matrix ToggleMessageCompanion;
    private static final String[] ColorUtils = {"android:changeTransform:matrix", "android:changeTransform:transforms", "android:changeTransform:parentMatrix"};
    private static final Property<PathAnimatorMatrix, float[]> IsEnabledMessageCompanion = new Property<PathAnimatorMatrix, float[]>(float[].class, "nonTranslations") { // from class: androidx.transition.ChangeTransform.1
        @Override // android.util.Property
        public /* bridge */ /* synthetic */ float[] get(PathAnimatorMatrix pathAnimatorMatrix) {
            return null;
        }

        @Override // android.util.Property
        public /* synthetic */ void set(PathAnimatorMatrix pathAnimatorMatrix, float[] fArr) {
            PathAnimatorMatrix pathAnimatorMatrix2 = pathAnimatorMatrix;
            float[] fArr2 = fArr;
            System.arraycopy(fArr2, 0, pathAnimatorMatrix2.IsEnabledMessage, 0, fArr2.length);
            pathAnimatorMatrix2.ColorUtils();
        }
    };
    private static final Property<PathAnimatorMatrix, PointF> ColorUtilsCompanion = new Property<PathAnimatorMatrix, PointF>(PointF.class, "translations") { // from class: androidx.transition.ChangeTransform.2
        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(PathAnimatorMatrix pathAnimatorMatrix) {
            return null;
        }

        @Override // android.util.Property
        public /* synthetic */ void set(PathAnimatorMatrix pathAnimatorMatrix, PointF pointF) {
            PathAnimatorMatrix pathAnimatorMatrix2 = pathAnimatorMatrix;
            PointF pointF2 = pointF;
            pathAnimatorMatrix2.IsEnabledMessageCompanion = pointF2.x;
            pathAnimatorMatrix2.FlutterError = pointF2.y;
            pathAnimatorMatrix2.ColorUtils();
        }
    };
    private static final boolean FlutterError = true;

    public ChangeTransform() {
        this.IsEnabledMessage = true;
        this.Messages_gKt = true;
        this.ToggleMessageCompanion = new Matrix();
    }

    public ChangeTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.IsEnabledMessage = true;
        this.Messages_gKt = true;
        this.ToggleMessageCompanion = new Matrix();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.ColorUtils);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        this.IsEnabledMessage = TypedArrayUtils.ColorUtils(typedArrayObtainStyledAttributes, xmlPullParser, "reparentWithOverlay", 1, true);
        this.Messages_gKt = TypedArrayUtils.ColorUtils(typedArrayObtainStyledAttributes, xmlPullParser, "reparent", 0, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void ColorUtilsCompanion(TransitionValues transitionValues) {
        View view = transitionValues.ColorUtils;
        if (view.getVisibility() == 8) {
            return;
        }
        transitionValues.IsEnabledMessageCompanion.put("android:changeTransform:parent", view.getParent());
        transitionValues.IsEnabledMessageCompanion.put("android:changeTransform:transforms", new Transforms(view));
        Matrix matrix = view.getMatrix();
        transitionValues.IsEnabledMessageCompanion.put("android:changeTransform:matrix", (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
        if (this.Messages_gKt) {
            Matrix matrix2 = new Matrix();
            ViewUtils.ColorUtils((ViewGroup) view.getParent(), matrix2);
            matrix2.preTranslate(-r2.getScrollX(), -r2.getScrollY());
            transitionValues.IsEnabledMessageCompanion.put("android:changeTransform:parentMatrix", matrix2);
            transitionValues.IsEnabledMessageCompanion.put("android:changeTransform:intermediateMatrix", view.getTag(R.id.Messages_gKt));
            transitionValues.IsEnabledMessageCompanion.put("android:changeTransform:intermediateParentMatrix", view.getTag(R.id.ColorUtilsCompanion));
        }
    }

    @Override // androidx.transition.Transition
    public void captureStartValues(TransitionValues transitionValues) {
        ColorUtilsCompanion(transitionValues);
        if (FlutterError) {
            return;
        }
        ((ViewGroup) transitionValues.ColorUtils.getParent()).startViewTransition(transitionValues.ColorUtils);
    }

    @Override // androidx.transition.Transition
    public void captureEndValues(TransitionValues transitionValues) {
        ColorUtilsCompanion(transitionValues);
    }

    @Override // androidx.transition.Transition
    public Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        ViewGroup viewGroup2;
        Object obj;
        TransitionValues matchedTransitionValues;
        ObjectAnimator objectAnimator = null;
        if (transitionValues != null && transitionValues2 != null && transitionValues.IsEnabledMessageCompanion.containsKey("android:changeTransform:parent") && transitionValues2.IsEnabledMessageCompanion.containsKey("android:changeTransform:parent")) {
            ViewGroup viewGroup3 = (ViewGroup) transitionValues.IsEnabledMessageCompanion.get("android:changeTransform:parent");
            ViewGroup viewGroup4 = (ViewGroup) transitionValues2.IsEnabledMessageCompanion.get("android:changeTransform:parent");
            boolean z = this.Messages_gKt && (!(isValidTarget(viewGroup3) && isValidTarget(viewGroup4)) ? viewGroup3 == viewGroup4 : !((matchedTransitionValues = getMatchedTransitionValues(viewGroup3, true)) == null || viewGroup4 != matchedTransitionValues.ColorUtils));
            Matrix matrix = (Matrix) transitionValues.IsEnabledMessageCompanion.get("android:changeTransform:intermediateMatrix");
            if (matrix != null) {
                transitionValues.IsEnabledMessageCompanion.put("android:changeTransform:matrix", matrix);
            }
            Matrix matrix2 = (Matrix) transitionValues.IsEnabledMessageCompanion.get("android:changeTransform:intermediateParentMatrix");
            if (matrix2 != null) {
                transitionValues.IsEnabledMessageCompanion.put("android:changeTransform:parentMatrix", matrix2);
            }
            if (z) {
                Matrix matrix3 = (Matrix) transitionValues2.IsEnabledMessageCompanion.get("android:changeTransform:parentMatrix");
                transitionValues2.ColorUtils.setTag(R.id.ColorUtilsCompanion, matrix3);
                Matrix matrix4 = this.ToggleMessageCompanion;
                matrix4.reset();
                matrix3.invert(matrix4);
                Matrix matrix5 = (Matrix) transitionValues.IsEnabledMessageCompanion.get("android:changeTransform:matrix");
                if (matrix5 == null) {
                    matrix5 = new Matrix();
                    transitionValues.IsEnabledMessageCompanion.put("android:changeTransform:matrix", matrix5);
                }
                matrix5.postConcat((Matrix) transitionValues.IsEnabledMessageCompanion.get("android:changeTransform:parentMatrix"));
                matrix5.postConcat(matrix4);
            }
            Matrix matrix6 = (Matrix) transitionValues.IsEnabledMessageCompanion.get("android:changeTransform:matrix");
            Matrix matrix7 = (Matrix) transitionValues2.IsEnabledMessageCompanion.get("android:changeTransform:matrix");
            if (matrix6 == null) {
                matrix6 = MatrixUtils.FlutterError;
            }
            if (matrix7 == null) {
                matrix7 = MatrixUtils.FlutterError;
            }
            final Matrix matrix8 = matrix7;
            if (matrix6.equals(matrix8)) {
                obj = "android:changeTransform:parent";
                viewGroup2 = viewGroup3;
            } else {
                final Transforms transforms = (Transforms) transitionValues2.IsEnabledMessageCompanion.get("android:changeTransform:transforms");
                final View view = transitionValues2.ColorUtils;
                FlutterError(view, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f);
                float[] fArr = new float[9];
                matrix6.getValues(fArr);
                float[] fArr2 = new float[9];
                matrix8.getValues(fArr2);
                final PathAnimatorMatrix pathAnimatorMatrix = new PathAnimatorMatrix(view, fArr);
                viewGroup2 = viewGroup3;
                obj = "android:changeTransform:parent";
                ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(pathAnimatorMatrix, PropertyValuesHolder.ofObject(IsEnabledMessageCompanion, new FloatArrayEvaluator(new float[9]), fArr, fArr2), PropertyValuesHolderUtils.IsEnabledMessage(ColorUtilsCompanion, getPathMotion().getPath(fArr[2], fArr[5], fArr2[2], fArr2[5])));
                final boolean z2 = z;
                AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: androidx.transition.ChangeTransform.3
                    private boolean ToggleMessage;
                    private Matrix ToggleMessageCompanion = new Matrix();

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        if (!this.ToggleMessage) {
                            if (z2 && ChangeTransform.this.IsEnabledMessage) {
                                FlutterError(matrix8);
                            } else {
                                view.setTag(R.id.Messages_gKt, null);
                                view.setTag(R.id.ColorUtilsCompanion, null);
                            }
                        }
                        ViewUtils.IsEnabledMessageCompanion(view, null);
                        transforms.IsEnabledMessage(view);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
                    public void onAnimationResume(Animator animator) {
                        ChangeTransform.IsEnabledMessageCompanion(view);
                    }

                    private void FlutterError(Matrix matrix9) {
                        this.ToggleMessageCompanion.set(matrix9);
                        view.setTag(R.id.Messages_gKt, this.ToggleMessageCompanion);
                        transforms.IsEnabledMessage(view);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
                    public void onAnimationPause(Animator animator) {
                        FlutterError(pathAnimatorMatrix.ColorUtils);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                        this.ToggleMessage = true;
                    }
                };
                objectAnimatorOfPropertyValuesHolder.addListener(animatorListenerAdapter);
                AnimatorUtils.IsEnabledMessageCompanion(objectAnimatorOfPropertyValuesHolder, animatorListenerAdapter);
                objectAnimator = objectAnimatorOfPropertyValuesHolder;
            }
            if (!z || objectAnimator == null || !this.IsEnabledMessage) {
                if (!FlutterError) {
                    viewGroup2.endViewTransition(transitionValues.ColorUtils);
                }
            } else {
                View view2 = transitionValues2.ColorUtils;
                Matrix matrix9 = new Matrix((Matrix) transitionValues2.IsEnabledMessageCompanion.get("android:changeTransform:parentMatrix"));
                ViewUtils.ColorUtilsCompanion(viewGroup, matrix9);
                GhostView ghostViewFlutterError = GhostViewUtils.FlutterError(view2, viewGroup, matrix9);
                if (ghostViewFlutterError != null) {
                    ghostViewFlutterError.FlutterError((ViewGroup) transitionValues.IsEnabledMessageCompanion.get(obj), transitionValues.ColorUtils);
                    Transition transition = this;
                    while (transition.mParent != null) {
                        transition = transition.mParent;
                    }
                    transition.addListener(new GhostListener(view2, ghostViewFlutterError));
                    if (FlutterError) {
                        if (transitionValues.ColorUtils != transitionValues2.ColorUtils) {
                            ViewUtils.ColorUtilsCompanion(transitionValues.ColorUtils, 0.0f);
                        }
                        ViewUtils.ColorUtilsCompanion(view2, 1.0f);
                    }
                }
            }
        }
        return objectAnimator;
    }

    static void IsEnabledMessageCompanion(View view) {
        FlutterError(view, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f);
    }

    static void FlutterError(View view, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        view.setTranslationX(f);
        view.setTranslationY(f2);
        ViewCompat.IsEnabledMessageCompanion(view, f3);
        view.setScaleX(f4);
        view.setScaleY(f5);
        view.setRotationX(f6);
        view.setRotationY(f7);
        view.setRotation(f8);
    }

    static class Transforms {
        final float ColorUtils;
        final float ColorUtilsCompanion;
        final float FlutterError;
        final float IsEnabledMessage;
        final float IsEnabledMessageCompanion;
        final float ToggleMessageCompanion;
        final float WakelockPlusApi;
        final float WakelockPlusApiCompanion;

        Transforms(View view) {
            this.ToggleMessageCompanion = view.getTranslationX();
            this.WakelockPlusApi = view.getTranslationY();
            this.WakelockPlusApiCompanion = ViewCompat.ICustomTabsCallbackStub(view);
            this.IsEnabledMessageCompanion = view.getScaleX();
            this.ColorUtilsCompanion = view.getScaleY();
            this.FlutterError = view.getRotationX();
            this.ColorUtils = view.getRotationY();
            this.IsEnabledMessage = view.getRotation();
        }

        public final void IsEnabledMessage(View view) {
            ChangeTransform.FlutterError(view, this.ToggleMessageCompanion, this.WakelockPlusApi, this.WakelockPlusApiCompanion, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.FlutterError, this.ColorUtils, this.IsEnabledMessage);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof Transforms)) {
                return false;
            }
            Transforms transforms = (Transforms) obj;
            return transforms.ToggleMessageCompanion == this.ToggleMessageCompanion && transforms.WakelockPlusApi == this.WakelockPlusApi && transforms.WakelockPlusApiCompanion == this.WakelockPlusApiCompanion && transforms.IsEnabledMessageCompanion == this.IsEnabledMessageCompanion && transforms.ColorUtilsCompanion == this.ColorUtilsCompanion && transforms.FlutterError == this.FlutterError && transforms.ColorUtils == this.ColorUtils && transforms.IsEnabledMessage == this.IsEnabledMessage;
        }

        public int hashCode() {
            float f = this.ToggleMessageCompanion;
            int iFloatToIntBits = f != 0.0f ? Float.floatToIntBits(f) : 0;
            float f2 = this.WakelockPlusApi;
            int iFloatToIntBits2 = f2 != 0.0f ? Float.floatToIntBits(f2) : 0;
            float f3 = this.WakelockPlusApiCompanion;
            int iFloatToIntBits3 = f3 != 0.0f ? Float.floatToIntBits(f3) : 0;
            float f4 = this.IsEnabledMessageCompanion;
            int iFloatToIntBits4 = f4 != 0.0f ? Float.floatToIntBits(f4) : 0;
            float f5 = this.ColorUtilsCompanion;
            int iFloatToIntBits5 = f5 != 0.0f ? Float.floatToIntBits(f5) : 0;
            float f6 = this.FlutterError;
            int iFloatToIntBits6 = f6 != 0.0f ? Float.floatToIntBits(f6) : 0;
            float f7 = this.ColorUtils;
            int iFloatToIntBits7 = f7 != 0.0f ? Float.floatToIntBits(f7) : 0;
            float f8 = this.IsEnabledMessage;
            return (((((((((((((iFloatToIntBits * 31) + iFloatToIntBits2) * 31) + iFloatToIntBits3) * 31) + iFloatToIntBits4) * 31) + iFloatToIntBits5) * 31) + iFloatToIntBits6) * 31) + iFloatToIntBits7) * 31) + (f8 != 0.0f ? Float.floatToIntBits(f8) : 0);
        }
    }

    static class GhostListener extends TransitionListenerAdapter {
        private GhostView ColorUtilsCompanion;
        private View IsEnabledMessage;

        GhostListener(View view, GhostView ghostView) {
            this.IsEnabledMessage = view;
            this.ColorUtilsCompanion = ghostView;
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
            GhostViewUtils.IsEnabledMessageCompanion(this.IsEnabledMessage);
            this.IsEnabledMessage.setTag(R.id.Messages_gKt, null);
            this.IsEnabledMessage.setTag(R.id.ColorUtilsCompanion, null);
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
            this.ColorUtilsCompanion.setVisibility(4);
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
            this.ColorUtilsCompanion.setVisibility(0);
        }
    }

    static class PathAnimatorMatrix {
        final Matrix ColorUtils = new Matrix();
        private final View ColorUtilsCompanion;
        float FlutterError;
        final float[] IsEnabledMessage;
        float IsEnabledMessageCompanion;

        PathAnimatorMatrix(View view, float[] fArr) {
            this.ColorUtilsCompanion = view;
            float[] fArr2 = (float[]) fArr.clone();
            this.IsEnabledMessage = fArr2;
            this.IsEnabledMessageCompanion = fArr2[2];
            this.FlutterError = fArr2[5];
            ColorUtils();
        }

        final void ColorUtils() {
            float[] fArr = this.IsEnabledMessage;
            fArr[2] = this.IsEnabledMessageCompanion;
            fArr[5] = this.FlutterError;
            this.ColorUtils.setValues(fArr);
            ViewUtils.IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.ColorUtils);
        }
    }

    @Override // androidx.transition.Transition
    public String[] getTransitionProperties() {
        return ColorUtils;
    }
}
