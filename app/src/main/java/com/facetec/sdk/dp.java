package com.facetec.sdk;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.text.Html;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import com.dynatrace.android.agent.Global;
import com.facetec.sdk.b;
import com.facetec.sdk.f;
import io.flutter.embedding.android.KeyboardMap;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class dp {
    private static final f<Resources> c = new f<>();
    private static final f<Resources> e = new f<>();
    private static final f<DisplayMetrics> b = new f<>();
    private static final f<FaceTecSize> a = new f<>();
    private static WeakReference<Activity> f = null;
    static final boolean d = ay.d(new String[]{"Surface Duo 2", "HZ1-00006", "SM-F90"});

    enum d {
        COLOR,
        RESOURCE
    }

    dp() {
    }

    static Resources e() {
        return c.d(new f.d() { // from class: com.facetec.sdk.dp$$ExternalSyntheticLambda5
            @Override // com.facetec.sdk.f.d
            public final Object create() {
                return Resources.getSystem();
            }
        });
    }

    static Resources a(final Context context) {
        f<Resources> fVar = e;
        Objects.requireNonNull(context);
        return fVar.d(new f.d() { // from class: com.facetec.sdk.dp$$ExternalSyntheticLambda4
            @Override // com.facetec.sdk.f.d
            public final Object create() {
                return context.getResources();
            }
        });
    }

    static FaceTecSize c(Activity activity) {
        return a(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static FaceTecSize a(Activity activity) {
        float fJ;
        try {
            fJ = ai.j();
        } catch (ak unused) {
            fJ = 1.77f;
        }
        int measuredWidth = activity.getWindow().getDecorView().getMeasuredWidth();
        return new FaceTecSize(measuredWidth, (int) (((double) measuredWidth) * ((double) fJ)));
    }

    static FaceTecSize b() {
        if (!d) {
            return c();
        }
        WeakReference<Activity> weakReference = f;
        final Activity activity = weakReference == null ? null : weakReference.get();
        if (activity == null) {
            return c();
        }
        f<FaceTecSize> fVar = a;
        if (fVar.a() != null && (fVar.a().height == 0 || fVar.a().width == 0)) {
            fVar.c();
        }
        return fVar.d(new f.d() { // from class: com.facetec.sdk.dp$$ExternalSyntheticLambda2
            @Override // com.facetec.sdk.f.d
            public final Object create() {
                return dp.a(activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object a() {
        return e().getDisplayMetrics();
    }

    static DisplayMetrics d() {
        return b.d(new f.d() { // from class: com.facetec.sdk.dp$$ExternalSyntheticLambda3
            @Override // com.facetec.sdk.f.d
            public final Object create() {
                return dp.a();
            }
        });
    }

    static FaceTecSize c() {
        DisplayMetrics displayMetricsD = d();
        return new FaceTecSize(displayMetricsD.widthPixels, displayMetricsD.heightPixels);
    }

    static d c(Context context, int i) {
        long j = ((long) i) & KeyboardMap.kValueMask;
        if (j == 0 || j > 16777215) {
            return d.COLOR;
        }
        try {
            a(context).getValue(i, new TypedValue(), true);
            return d.RESOURCE;
        } catch (Exception unused) {
            return d.COLOR;
        }
    }

    static int a(int i) {
        return Color.argb(Math.round(Color.alpha(i) * 0.5f), Color.red(i), Color.green(i), Color.blue(i));
    }

    static int d(int i, int i2) {
        return Color.argb(i2, Color.red(i), Color.green(i), Color.blue(i));
    }

    /* JADX INFO: renamed from: com.facetec.sdk.dp$2, reason: invalid class name */
    static final /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] e;

        static {
            int[] iArr = new int[d.values().length];
            e = iArr;
            try {
                iArr[d.RESOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                e[d.COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static int e(Context context, int i) {
        if (AnonymousClass2.e[c(context, i).ordinal()] != 1) {
            return i;
        }
        try {
            return ContextCompat.getColor(context, i);
        } catch (Throwable unused) {
            return i;
        }
    }

    static int b(Context context, int i, int i2) {
        int color;
        int color2;
        int i3 = AnonymousClass2.e[c(context, i).ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                return 255;
            }
            return (i >> 24) & 255;
        }
        Drawable drawable = ContextCompat.getDrawable(context, i);
        if (drawable != null) {
            if (drawable instanceof ShapeDrawable) {
                return ((ShapeDrawable) drawable).getPaint().getAlpha();
            }
            if (!(drawable instanceof GradientDrawable)) {
                if (drawable instanceof ColorDrawable) {
                    return drawable.getAlpha();
                }
                return 255;
            }
            if (Build.VERSION.SDK_INT >= 24) {
                int[] colors = ((GradientDrawable) drawable).getColors();
                if (colors == null) {
                    return 255;
                }
                int i4 = 0;
                for (int i5 : colors) {
                    int i6 = AnonymousClass2.e[c(context, i5).ordinal()];
                    if (i6 == 1) {
                        color2 = ContextCompat.getColor(context, i5) >> 24;
                    } else if (i6 == 2) {
                        color2 = i5 >> 24;
                    }
                    i4 += color2 & 255;
                }
                return i4 / colors.length;
            }
            color = i2 >> 24;
        } else {
            color = ContextCompat.getColor(context, i) >> 24;
        }
        return 255 & color;
    }

    static GradientDrawable c(Context context, GradientDrawable gradientDrawable, int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            int[] colors = gradientDrawable.getColors();
            if (colors != null) {
                for (int i2 = 0; i2 < colors.length; i2++) {
                    int i3 = AnonymousClass2.e[c(context, colors[i2]).ordinal()];
                    if (i3 == 1) {
                        colors[i2] = d(e(context, colors[i2]), 255);
                    } else if (i3 == 2) {
                        colors[i2] = d(colors[i2], 255);
                    }
                }
            }
            gradientDrawable.setColors(colors);
        } else {
            gradientDrawable.setColor(d(i, 255));
        }
        return gradientDrawable;
    }

    static void a(View view, int i, int i2) {
        int i3 = AnonymousClass2.e[c(view.getContext(), i).ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                return;
            }
            view.setBackgroundColor(d(i, 255));
        } else {
            if (ContextCompat.getDrawable(view.getContext(), i) != null) {
                Drawable drawableMutate = ContextCompat.getDrawable(view.getContext(), i).mutate();
                if (drawableMutate instanceof ShapeDrawable) {
                    ((ShapeDrawable) drawableMutate).getPaint().setAlpha(255);
                } else if (drawableMutate instanceof GradientDrawable) {
                    drawableMutate = c(view.getContext(), (GradientDrawable) drawableMutate, i2);
                } else if (drawableMutate instanceof ColorDrawable) {
                    drawableMutate.setAlpha(255);
                }
                view.setBackground(drawableMutate);
                return;
            }
            view.setBackgroundColor(d(ContextCompat.getColor(view.getContext(), i), 255));
        }
    }

    static void b(Context context, Drawable drawable, int i) {
        int i2 = AnonymousClass2.e[c(context, i).ordinal()];
        if (i2 == 1) {
            if (drawable instanceof GradientDrawable) {
                ((GradientDrawable) drawable).setColor(ContextCompat.getColor(context, i));
            }
        } else if (i2 == 2 && (drawable instanceof GradientDrawable)) {
            ((GradientDrawable) drawable).setColor(i);
        }
    }

    static void e(TextView textView, String str) {
        String strReplace = str.replace(Global.NEWLINE, "<br/>");
        if (Build.VERSION.SDK_INT < 24) {
            textView.setText(Html.fromHtml(strReplace));
        } else {
            textView.setText(Html.fromHtml(strReplace, 63));
        }
    }

    static void e(Drawable drawable, int i) {
        if (drawable instanceof GradientDrawable) {
            ((GradientDrawable) drawable).setColor(i);
        } else if (drawable instanceof ColorDrawable) {
            ((ColorDrawable) drawable).setColor(i);
        } else if (drawable instanceof ShapeDrawable) {
            ((ShapeDrawable) drawable).getPaint().setColor(i);
        }
    }

    static void c(Drawable drawable, int i) {
        if (drawable instanceof ShapeDrawable) {
            ((ShapeDrawable) drawable).getPaint().setColor(i);
        } else if (drawable instanceof GradientDrawable) {
            ((GradientDrawable) drawable).setColor(i);
        } else if (drawable instanceof ColorDrawable) {
            ((ColorDrawable) drawable).setColor(i);
        }
    }

    static void a(Drawable drawable, int i, int i2, double d2) {
        if (drawable instanceof GradientDrawable) {
            GradientDrawable gradientDrawable = (GradientDrawable) drawable;
            gradientDrawable.setStroke(i2, i);
            gradientDrawable.setCornerRadius((float) d2);
        }
    }

    static void e(Context context, TextView textView, Drawable drawable, int i) {
        int i2 = AnonymousClass2.e[c(textView.getContext(), i).ordinal()];
        if (i2 == 1) {
            if (drawable instanceof ShapeDrawable) {
                ((ShapeDrawable) drawable).getPaint().setColor(ContextCompat.getColor(context, i));
                return;
            } else if (drawable instanceof GradientDrawable) {
                ((GradientDrawable) drawable).setColor(ContextCompat.getColor(context, i));
                return;
            } else {
                if (drawable instanceof ColorDrawable) {
                    ((ColorDrawable) drawable).setColor(ContextCompat.getColor(context, i));
                    return;
                }
                return;
            }
        }
        if (i2 != 2) {
            return;
        }
        if (drawable instanceof ShapeDrawable) {
            ((ShapeDrawable) drawable).getPaint().setColor(i);
        } else if (drawable instanceof GradientDrawable) {
            ((GradientDrawable) drawable).setColor(i);
        } else if (drawable instanceof ColorDrawable) {
            ((ColorDrawable) drawable).setColor(i);
        }
    }

    static void e(TextView textView, int i) {
        int i2 = AnonymousClass2.e[c(textView.getContext(), i).ordinal()];
        if (i2 == 1) {
            textView.setTextColor(ContextCompat.getColor(textView.getContext(), i));
        } else {
            if (i2 != 2) {
                return;
            }
            textView.setTextColor(i);
        }
    }

    static void d(Button button, int i) {
        button.setTextColor(i);
    }

    static void c(Context context, TextView textView, Drawable drawable, int i, int i2, double d2) {
        int i3 = AnonymousClass2.e[c(textView.getContext(), i).ordinal()];
        if (i3 == 1) {
            if (drawable instanceof GradientDrawable) {
                GradientDrawable gradientDrawable = (GradientDrawable) drawable;
                gradientDrawable.setStroke(i2, ContextCompat.getColor(context, i));
                gradientDrawable.setCornerRadius((float) d2);
                return;
            }
            return;
        }
        if (i3 == 2 && (drawable instanceof GradientDrawable)) {
            GradientDrawable gradientDrawable2 = (GradientDrawable) drawable;
            gradientDrawable2.setStroke(i2, i);
            gradientDrawable2.setCornerRadius((float) d2);
        }
    }

    static void d(ImageView imageView, int i, Animatable2Compat.AnimationCallback animationCallback, boolean z) {
        Drawable drawable;
        AnimatedVectorDrawableCompat animatedVectorDrawableCompatE;
        if (imageView == null || (drawable = ContextCompat.getDrawable(imageView.getContext(), i)) == null) {
            return;
        }
        if ((drawable instanceof Animatable) && (animatedVectorDrawableCompatE = ay.e(imageView.getContext(), i)) != null) {
            imageView.setImageDrawable(animatedVectorDrawableCompatE);
            if (animationCallback != null) {
                animatedVectorDrawableCompatE.IsEnabledMessageCompanion(animationCallback);
            }
            if (z) {
                a(imageView);
                return;
            }
            return;
        }
        imageView.setImageDrawable(drawable);
    }

    static void a(ImageView imageView) {
        Object drawable;
        if (imageView == null || (drawable = imageView.getDrawable()) == null || !(drawable instanceof Animatable)) {
            return;
        }
        try {
            ((Animatable) drawable).start();
        } catch (Exception unused) {
        }
    }

    static ObjectAnimator d(View view, float f2, final Runnable runnable) {
        if (view == null) {
            return null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", view.getAlpha(), f2);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.addListener(new b() { // from class: com.facetec.sdk.dp$$ExternalSyntheticLambda1
            @Override // com.facetec.sdk.b, android.animation.Animator.AnimatorListener
            public final /* synthetic */ void onAnimationCancel(Animator animator) {
                b.CC.$default$onAnimationCancel(this, animator);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                dp.b(runnable, animator);
            }

            @Override // com.facetec.sdk.b, android.animation.Animator.AnimatorListener
            public final /* synthetic */ void onAnimationRepeat(Animator animator) {
                b.CC.$default$onAnimationRepeat(this, animator);
            }

            @Override // com.facetec.sdk.b, android.animation.Animator.AnimatorListener
            public final /* synthetic */ void onAnimationStart(Animator animator) {
                b.CC.$default$onAnimationStart(this, animator);
            }
        });
        objectAnimatorOfFloat.start();
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Runnable runnable, Animator animator) {
        if (runnable != null) {
            runnable.run();
        }
    }

    static void a(bl blVar) {
        a.c();
        f = new WeakReference<>(blVar);
    }
}
