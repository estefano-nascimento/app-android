package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.widget.EmojiTextView;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.storylypresenter.storylylayer.v;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.PreloadTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.util.Executors;
import com.dynatrace.android.callback.Callback;
import com.google.common.primitives.Ints;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends b3 {
    public final Lazy A;
    public final Lazy B;
    public final STRConfig h;
    public final com.appsamurai.storyly.localization.a i;
    public final Lazy j;
    public Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> k;
    public com.appsamurai.storyly.data.l0 l;
    public Function0<Unit> m;
    public AtomicInteger n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public AtomicInteger f102o;
    public int p;
    public int q;
    public float r;
    public float s;
    public boolean t;
    public final List<Integer> u;
    public final List<Integer> v;
    public final List<com.appsamurai.storyly.storylypresenter.storylylayer.d> w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final List<Target<?>> f103x;
    public final Lazy y;
    public final Lazy z;

    public enum a {
        ALL,
        NONE,
        TOP,
        BOTTOM
    }

    public static final class c implements Animator.AnimatorListener {
        public final /* synthetic */ com.appsamurai.storyly.storylypresenter.storylylayer.d a;
        public final /* synthetic */ long b;
        public final /* synthetic */ v c;
        public final /* synthetic */ float d;
        public final /* synthetic */ Integer e;
        public final /* synthetic */ float f;

        public c(com.appsamurai.storyly.storylypresenter.storylylayer.d dVar, long j, v vVar, float f, Integer num, float f2) {
            this.a = dVar;
            this.b = j;
            this.c = vVar;
            this.d = f;
            this.e = num;
            this.f = f2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            String str;
            String str2;
            Integer num;
            int i;
            this.a.getEmojiView().animate().setDuration(this.b).alpha(0.0f).scaleY(1.0f).scaleX(1.0f);
            int i2 = 0;
            for (Object obj : this.c.w) {
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                com.appsamurai.storyly.storylypresenter.storylylayer.d dVar = (com.appsamurai.storyly.storylypresenter.storylylayer.d) obj;
                v vVar = this.c;
                com.appsamurai.storyly.data.l0 l0Var = null;
                String strA = vVar.i.a(vVar.v.get(i2).intValue(), (2 & 2) != 0 ? new Object[0] : null);
                v vVar2 = this.c;
                com.appsamurai.storyly.localization.a aVar = vVar2.i;
                int i3 = R.string.st_desc_image_quiz_alt_text;
                Object[] objArr = new Object[2];
                com.appsamurai.storyly.data.l0 l0Var2 = vVar2.l;
                if (l0Var2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    l0Var2 = null;
                }
                List<String> list = l0Var2.c;
                if (list == null || (str = list.get(i2)) == null) {
                    str = "";
                }
                objArr[0] = str;
                com.appsamurai.storyly.data.l0 l0Var3 = this.c.l;
                if (l0Var3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    l0Var3 = null;
                }
                List<String> list2 = l0Var3.d;
                if (list2 == null || (str2 = list2.get(i2)) == null) {
                    str2 = "";
                }
                objArr[1] = str2;
                String strA2 = aVar.a(i3, objArr);
                AppCompatImageView optionImage = dVar.getOptionImage();
                optionImage.setImportantForAccessibility(1);
                optionImage.setContentDescription(this.c.i.a(dVar.a ? R.string.st_desc_quiz_after_sngl_true : R.string.st_desc_quiz_after_sngl_false, strA, strA2));
                dVar.getOptionImageWrongBgDrawable().setImageDrawable(v.a(this.c, this.d, new int[]{com.appsamurai.storyly.util.g.a(-1, 0.2f)}, 0.0f, 4));
                float f = (int) (this.c.q * 0.481269f);
                Integer num2 = this.e;
                if (num2 == null || i2 != num2.intValue()) {
                    dVar.getOptionImageWrongBgDrawable().animate().setDuration(this.b).alpha(1.0f);
                } else {
                    com.appsamurai.storyly.data.l0 l0Var4 = this.c.l;
                    if (l0Var4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        l0Var4 = null;
                    }
                    Integer num3 = l0Var4.e;
                    if (num3 == null || i2 != num3.intValue()) {
                        com.appsamurai.storyly.data.l0 l0Var5 = this.c.l;
                        if (l0Var5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("");
                        } else {
                            l0Var = l0Var5;
                        }
                        i = l0Var.d().a;
                    } else {
                        com.appsamurai.storyly.data.l0 l0Var6 = this.c.l;
                        if (l0Var6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("");
                        } else {
                            l0Var = l0Var6;
                        }
                        i = l0Var.b().a;
                    }
                    ImageView optionImageBorderDrawable = dVar.getOptionImageBorderDrawable();
                    v vVar3 = this.c;
                    a aVar2 = a.ALL;
                    float f2 = this.d;
                    float f3 = this.f;
                    Context context = vVar3.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "");
                    int i4 = i;
                    optionImageBorderDrawable.setImageDrawable(vVar3.a(aVar2, f2, f3, 0, i4, context));
                    AppCompatImageView optionChoiceResultImage = dVar.getOptionChoiceResultImage();
                    v vVar4 = this.c;
                    Context context2 = vVar4.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "");
                    optionChoiceResultImage.setBackground(vVar4.a(aVar2, 0.206f * f * 0.5f, f * 0.01936f, -1, i4, context2));
                }
                dVar.getOptionChoiceImage().animate().setDuration(this.b).alpha(0.0f);
                dVar.getOptionImageBorderDrawable().animate().setDuration(this.b).alpha(1.0f);
                dVar.getOptionChoiceResultImage().animate().setDuration(this.b).alpha(1.0f);
                if (this.c.t && (num = this.e) != null && i2 == num.intValue()) {
                    com.appsamurai.storyly.util.ui.n.a(dVar.getOptionImage());
                }
                i2++;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    public static final class i implements RequestListener<Drawable> {
        public i() {
        }

        public static final void a(v vVar) {
            Intrinsics.checkNotNullParameter(vVar, "");
            vVar.getOnLayerLoadFail$storyly_release().invoke();
        }

        @Override // com.bumptech.glide.request.RequestListener
        public final boolean onResourceReady(Drawable drawable, Object obj, Target<Drawable> target, DataSource dataSource, boolean z) {
            int iIncrementAndGet = v.this.n.incrementAndGet();
            com.appsamurai.storyly.data.l0 l0Var = v.this.l;
            if (l0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                l0Var = null;
            }
            if (iIncrementAndGet == l0Var.a.size()) {
                v.this.n.set(0);
                v.this.getOnLayerLoad$storyly_release().invoke();
            }
            return false;
        }

        @Override // com.bumptech.glide.request.RequestListener
        public final boolean onLoadFailed(GlideException glideException, Object obj, Target<Drawable> target, boolean z) {
            if (v.this.f102o.incrementAndGet() != 1) {
                return false;
            }
            Handler handler = new Handler(Looper.getMainLooper());
            final v vVar = v.this;
            handler.post(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.v$i$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    v.i.a(vVar);
                }
            });
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Context context, STRConfig sTRConfig, com.appsamurai.storyly.localization.a aVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        this.h = sTRConfig;
        this.i = aVar;
        this.j = LazyKt.lazy(new e(context));
        this.n = new AtomicInteger(0);
        this.f102o = new AtomicInteger(0);
        this.u = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.drawable.st_image_quiz_option_a), Integer.valueOf(R.drawable.st_image_quiz_option_b), Integer.valueOf(R.drawable.st_image_quiz_option_c), Integer.valueOf(R.drawable.st_image_quiz_option_d)});
        this.v = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.string.st_desc_option_a), Integer.valueOf(R.string.st_desc_option_b), Integer.valueOf(R.string.st_desc_option_c), Integer.valueOf(R.string.st_desc_option_d)});
        this.w = new ArrayList();
        this.f103x = new ArrayList();
        this.y = LazyKt.lazy(new f(context));
        this.z = LazyKt.lazy(new d(context));
        this.A = LazyKt.lazy(new h(context));
        this.B = LazyKt.lazy(new g(context));
        setImportantForAccessibility(2);
    }

    private final RelativeLayout getImageQuizOptionViewContainer() {
        return (RelativeLayout) this.z.getValue();
    }

    private final SharedPreferences getImageQuizSharedPreferences() {
        return (SharedPreferences) this.j.getValue();
    }

    private final LinearLayout getImageQuizView() {
        return (LinearLayout) this.y.getValue();
    }

    private final AppCompatTextView getQuizTitle() {
        return (AppCompatTextView) this.B.getValue();
    }

    private final RelativeLayout getQuizTitleContainer() {
        return (RelativeLayout) this.A.getValue();
    }

    private final void setImageFromSource(List<String> list) {
        int i2 = 0;
        for (Object obj : list) {
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            List<Target<?>> list2 = this.f103x;
            RequestBuilder<Drawable> requestBuilderIsEnabledMessageCompanion = Glide.ColorUtils(getContext().getApplicationContext()).IsEnabledMessageCompanion((String) obj);
            i iVar = new i();
            requestBuilderIsEnabledMessageCompanion.IsEnabledMessage = null;
            RequestBuilder<Drawable> requestBuilderIsEnabledMessage = requestBuilderIsEnabledMessageCompanion.IsEnabledMessage(iVar);
            list2.set(i2, requestBuilderIsEnabledMessage.ColorUtilsCompanion(PreloadTarget.IsEnabledMessageCompanion(requestBuilderIsEnabledMessage.ToggleMessage, Integer.MIN_VALUE, Integer.MIN_VALUE), null, requestBuilderIsEnabledMessage, Executors.FlutterError()));
            i2++;
        }
    }

    public final void a(com.appsamurai.storyly.data.q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        com.appsamurai.storyly.data.p0 p0Var = q0Var.j;
        com.appsamurai.storyly.data.l0 l0Var = null;
        com.appsamurai.storyly.data.l0 l0Var2 = p0Var instanceof com.appsamurai.storyly.data.l0 ? (com.appsamurai.storyly.data.l0) p0Var : null;
        if (l0Var2 == null) {
            return;
        }
        this.l = l0Var2;
        setStorylyLayerItem$storyly_release(q0Var);
        com.appsamurai.storyly.data.l0 l0Var3 = this.l;
        if (l0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            l0Var3 = null;
        }
        if (l0Var3.a.isEmpty()) {
            getOnLayerLoadFail$storyly_release().invoke();
            return;
        }
        com.appsamurai.storyly.data.l0 l0Var4 = this.l;
        if (l0Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            l0Var4 = null;
        }
        int i2 = 0;
        for (Object obj : l0Var4.a) {
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            this.w.add(new com.appsamurai.storyly.storylypresenter.storylylayer.d(context));
            this.f103x.add(null);
            i2++;
        }
        com.appsamurai.storyly.data.l0 l0Var5 = this.l;
        if (l0Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            l0Var5 = null;
        }
        Integer num = l0Var5.e;
        if (num != null) {
            this.w.get(num.intValue()).setRightAnswer(true);
        }
        com.appsamurai.storyly.data.l0 l0Var6 = this.l;
        if (l0Var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            l0Var = l0Var6;
        }
        setImageFromSource(l0Var.a);
        setRotation(q0Var.h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v2 */
    public final void b(Integer num, long j, float f2) {
        String str;
        String str2;
        Object[] objArr = null;
        if (num == null) {
            com.appsamurai.storyly.data.l0 l0Var = this.l;
            if (l0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                l0Var = null;
            }
            if (!l0Var.q) {
                return;
            }
        }
        List<Integer> listA = a(num);
        if (listA == null) {
            return;
        }
        int i2 = (int) (this.q * 0.481269f);
        ?? r13 = 0;
        int i3 = 0;
        for (Object obj : this.w) {
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            com.appsamurai.storyly.storylypresenter.storylylayer.d dVar = (com.appsamurai.storyly.storylypresenter.storylylayer.d) obj;
            String strA = this.i.a(this.v.get(i3).intValue(), (2 & 2) != 0 ? new Object[0] : null);
            com.appsamurai.storyly.localization.a aVar = this.i;
            int i4 = R.string.st_desc_image_quiz_alt_text;
            Object[] objArr2 = new Object[2];
            com.appsamurai.storyly.data.l0 l0Var2 = this.l;
            com.appsamurai.storyly.data.l0 l0Var3 = l0Var2;
            if (l0Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("storylyLayer");
                l0Var3 = objArr;
            }
            List<String> list = l0Var3.c;
            if (list == null || (str = list.get(i3)) == null) {
                str = "";
            }
            objArr2[r13] = str;
            com.appsamurai.storyly.data.l0 l0Var4 = this.l;
            com.appsamurai.storyly.data.l0 l0Var5 = l0Var4;
            if (l0Var4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("storylyLayer");
                l0Var5 = objArr;
            }
            List<String> list2 = l0Var5.d;
            if (list2 == null || (str2 = list2.get(i3)) == null) {
                str2 = "";
            }
            objArr2[1] = str2;
            String strA2 = aVar.a(i4, objArr2);
            dVar.setClickable(r13);
            AppCompatImageView optionImage = dVar.getOptionImage();
            optionImage.setImportantForAccessibility(1);
            com.appsamurai.storyly.localization.a aVar2 = this.i;
            int i5 = R.string.st_desc_quiz_after_poll;
            Integer num2 = listA.get(i3);
            Object[] objArr3 = new Object[3];
            objArr3[r13] = strA;
            objArr3[1] = strA2;
            objArr3[2] = num2;
            optionImage.setContentDescription(aVar2.a(i5, objArr3));
            float f3 = i2;
            if (num == null || i3 != num.intValue()) {
                dVar.getOptionImageWrongBgDrawable().setImageDrawable(a(f2, new int[]{com.appsamurai.storyly.util.g.a(-1, 0.2f)}, 1.0f));
                dVar.getOptionImageWrongBgDrawable().animate().setDuration(j).alpha(1.0f);
            } else {
                com.appsamurai.storyly.data.l0 l0Var6 = this.l;
                if (l0Var6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("storylyLayer");
                    l0Var6 = null;
                }
                com.appsamurai.storyly.data.f fVarB = l0Var6.m;
                if (fVarB == null) {
                    fVarB = com.appsamurai.storyly.config.styling.a.COLOR_212121.b();
                }
                int i6 = fVarB.a;
                ImageView optionImageBorderDrawable = dVar.getOptionImageBorderDrawable();
                a aVar3 = a.ALL;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                optionImageBorderDrawable.setImageDrawable(a(aVar3, f2, f3 * 0.01936f, 0, i6, context));
                AppCompatImageView optionChoiceImage = dVar.getOptionChoiceImage();
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "");
                optionChoiceImage.setBackground(a(aVar3, f3 * 0.5f, f3 * 0.0838f * 1.23f * 0.125f, -1, i6, context2));
                AppCompatImageView optionChoiceImage2 = dVar.getOptionChoiceImage();
                Drawable drawable = dVar.getOptionChoiceImage().getDrawable();
                if (drawable == null) {
                    drawable = null;
                } else {
                    DrawableCompat.ColorUtils(drawable, i6);
                    Unit unit = Unit.INSTANCE;
                }
                optionChoiceImage2.setImageDrawable(drawable);
            }
            if (this.t && num != null && i3 == num.intValue()) {
                com.appsamurai.storyly.util.ui.n.a(dVar.getOptionImage());
            }
            i3++;
            objArr = null;
            r13 = 0;
        }
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void e() {
        com.appsamurai.storyly.data.l0 l0Var = this.l;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            l0Var = null;
        }
        int size = l0Var.a.size();
        if (size > 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                com.appsamurai.storyly.storylypresenter.storylylayer.d dVar = this.w.get(i2);
                Glide.ColorUtils(dVar.getContext().getApplicationContext()).ColorUtils(new RequestManager.ClearTarget(dVar));
                dVar.getOptionImageContainer().removeAllViews();
                dVar.removeAllViews();
                Glide.ColorUtils(getContext().getApplicationContext()).ColorUtils(this.f103x.get(i2));
                this.f103x.set(i2, null);
                if (i3 >= size) {
                    break;
                } else {
                    i2 = i3;
                }
            }
        }
        this.n.set(0);
        this.f102o.set(0);
        getImageQuizOptionViewContainer().removeAllViews();
        getImageQuizView().removeAllViews();
        removeAllViews();
    }

    public final Function0<Unit> getOnImageReady$storyly_release() {
        Function0<Unit> function0 = this.m;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, Unit>, Unit> getOnUserReaction$storyly_release() {
        Function5 function5 = this.k;
        if (function5 != null) {
            return function5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final void a(Integer num, long j, float f2) {
        String str;
        String str2;
        com.appsamurai.storyly.storylypresenter.storylylayer.d dVar;
        float f3;
        int i2;
        int i3;
        int i4;
        Object[] objArr = null;
        if (num == null) {
            com.appsamurai.storyly.data.l0 l0Var = this.l;
            if (l0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                l0Var = null;
            }
            if (!l0Var.q) {
                return;
            }
        }
        List<Integer> listA = a(num);
        if (listA == null) {
            return;
        }
        int i5 = (int) (this.q * 0.481269f);
        float f4 = i5;
        int i6 = (int) (0.04516f * f4);
        int i7 = 0;
        int i8 = 0;
        for (Object obj : this.w) {
            if (i8 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            com.appsamurai.storyly.storylypresenter.storylylayer.d dVar2 = (com.appsamurai.storyly.storylypresenter.storylylayer.d) obj;
            String strA = this.i.a(this.v.get(i8).intValue(), (2 & 2) != 0 ? new Object[0] : null);
            com.appsamurai.storyly.localization.a aVar = this.i;
            int i9 = R.string.st_desc_image_quiz_alt_text;
            Object[] objArr2 = new Object[2];
            com.appsamurai.storyly.data.l0 l0Var2 = this.l;
            if (l0Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("storylyLayer");
                l0Var2 = null;
            }
            List<String> list = l0Var2.c;
            if (list == null || (str = list.get(i8)) == null) {
                str = "";
            }
            objArr2[i7] = str;
            com.appsamurai.storyly.data.l0 l0Var3 = this.l;
            if (l0Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("storylyLayer");
                l0Var3 = null;
            }
            List<String> list2 = l0Var3.d;
            if (list2 == null || (str2 = list2.get(i8)) == null) {
                str2 = "";
            }
            objArr2[1] = str2;
            String strA2 = aVar.a(i9, objArr2);
            dVar2.getPollResultAnimatedBar().setVisibility(0);
            dVar2.getOptionChoiceImage().setVisibility(8);
            dVar2.setClickable(false);
            AppCompatImageView optionImage = dVar2.getOptionImage();
            optionImage.setImportantForAccessibility(1);
            final int i10 = i5;
            optionImage.setContentDescription(this.i.a(R.string.st_desc_quiz_after_poll, strA, strA2, listA.get(i8)));
            float f5 = 0.0838f * f4 * 1.23f;
            if (num != null && i8 == num.intValue()) {
                ImageView optionImageBorderDrawable = dVar2.getOptionImageBorderDrawable();
                a aVar2 = a.ALL;
                com.appsamurai.storyly.data.l0 l0Var4 = this.l;
                if (l0Var4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("storylyLayer");
                    l0Var4 = null;
                }
                com.appsamurai.storyly.data.f fVarB = l0Var4.m;
                if (fVarB == null) {
                    fVarB = com.appsamurai.storyly.config.styling.a.COLOR_212121.b();
                }
                int i11 = fVarB.a;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                dVar = dVar2;
                i4 = i8;
                f3 = f4;
                i2 = i6;
                i3 = 0;
                optionImageBorderDrawable.setImageDrawable(a(aVar2, f2, f4 * 0.01936f, 0, i11, context));
                View pollResultAnimatedBar = dVar.getPollResultAnimatedBar();
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "");
                pollResultAnimatedBar.setBackground(a(aVar2, f5, f5 * 0.125f, -1, -16777216, context2));
            } else {
                dVar = dVar2;
                f3 = f4;
                i2 = i6;
                i3 = 0;
                i4 = i8;
                dVar.getOptionImageWrongBgDrawable().setImageDrawable(a(f2, new int[]{com.appsamurai.storyly.util.g.a(-1, 0.2f)}, 1.0f));
                dVar.getOptionImageWrongBgDrawable().animate().setDuration(j).alpha(1.0f);
            }
            int iIntValue = listA.get(i4).intValue();
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.setIntValues(i3, a(iIntValue));
            TextView percentageText = dVar.getPercentageText();
            StringBuilder sb = new StringBuilder();
            sb.append(iIntValue);
            sb.append('%');
            percentageText.setText(sb.toString());
            final com.appsamurai.storyly.storylypresenter.storylylayer.d dVar3 = dVar;
            final int i12 = i2;
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.v$$ExternalSyntheticLambda1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    v.a(dVar3, i10, i12, valueAnimator2);
                }
            });
            valueAnimator.setDuration(j);
            valueAnimator.setInterpolator(new DecelerateInterpolator());
            valueAnimator.start();
            if (this.t && num != null && i4 == num.intValue()) {
                com.appsamurai.storyly.util.ui.n.a(dVar3.getOptionImage());
            }
            i8 = i4 + 1;
            i5 = i10;
            i7 = i3;
            f4 = f3;
            objArr = null;
            i6 = i12;
        }
    }

    public static final void b(com.appsamurai.storyly.storylypresenter.storylylayer.d dVar, int i2, int i3, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(dVar, "");
        View pollResultAnimatedBar = dVar.getPollResultAnimatedBar();
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(((Integer) animatedValue).intValue(), (int) (i2 * 0.206f));
            layoutParams.addRule(6, dVar.getOptionImageContainer().getId());
            layoutParams.addRule(18, dVar.getOptionImageContainer().getId());
            layoutParams.topMargin = i3;
            layoutParams.setMarginStart(i3);
            Unit unit = Unit.INSTANCE;
            pollResultAnimatedBar.setLayoutParams(layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
    }

    public static final void a(com.appsamurai.storyly.storylypresenter.storylylayer.d dVar, int i2, int i3, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(dVar, "");
        View pollResultAnimatedBar = dVar.getPollResultAnimatedBar();
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(((Integer) animatedValue).intValue(), (int) (i2 * 0.206f));
            layoutParams.addRule(6, dVar.getOptionImageContainer().getId());
            layoutParams.addRule(18, dVar.getOptionImageContainer().getId());
            layoutParams.topMargin = i3;
            layoutParams.setMarginStart(i3);
            Unit unit = Unit.INSTANCE;
            pollResultAnimatedBar.setLayoutParams(layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
    }

    public final int a(int i2) {
        return ((i2 + 40) * ((int) (this.q * 0.481269f))) / 155;
    }

    public final void a(Integer num, float f2, float f3, long j, long j2) {
        com.appsamurai.storyly.data.f fVarD;
        if (num == null) {
            return;
        }
        com.appsamurai.storyly.storylypresenter.storylylayer.d dVar = this.w.get(num.intValue());
        com.appsamurai.storyly.data.l0 l0Var = this.l;
        com.appsamurai.storyly.data.l0 l0Var2 = null;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            l0Var = null;
        }
        if (Intrinsics.areEqual(l0Var.e, num)) {
            com.appsamurai.storyly.data.l0 l0Var3 = this.l;
            if (l0Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                l0Var2 = l0Var3;
            }
            fVarD = l0Var2.b();
        } else {
            com.appsamurai.storyly.data.l0 l0Var4 = this.l;
            if (l0Var4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                l0Var2 = l0Var4;
            }
            fVarD = l0Var2.d();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(dVar.getEmojiView(), "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(j);
        dVar.getEmojiView().setScaleX(1.3125f);
        dVar.getEmojiView().setScaleY(1.3125f);
        ImageView optionImageBorderDrawable = dVar.getOptionImageBorderDrawable();
        a aVar = a.ALL;
        int i2 = fVarD.a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        optionImageBorderDrawable.setImageDrawable(a(aVar, f2, f3, 0, i2, context));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "");
        objectAnimatorOfFloat.addListener(new c(dVar, j2, this, f2, num, f3));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(dVar.getOptionImageBorderDrawable(), "alpha", 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat);
        animatorSet.play(objectAnimatorOfFloat2);
        animatorSet.start();
    }

    public final void a(Integer num, float f2, float f3, long j) {
        List<Integer> listA;
        com.appsamurai.storyly.data.f fVarD;
        String str;
        String str2;
        int i2;
        Iterator it;
        com.appsamurai.storyly.storylypresenter.storylylayer.d dVar;
        int i3;
        int i4;
        int i5;
        if (num == null || (listA = a(num)) == null) {
            return;
        }
        com.appsamurai.storyly.storylypresenter.storylylayer.d dVar2 = this.w.get(num.intValue());
        com.appsamurai.storyly.data.l0 l0Var = this.l;
        String str3 = "";
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            l0Var = null;
        }
        if (Intrinsics.areEqual(l0Var.e, num)) {
            com.appsamurai.storyly.data.l0 l0Var2 = this.l;
            if (l0Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                l0Var2 = null;
            }
            fVarD = l0Var2.b();
        } else {
            com.appsamurai.storyly.data.l0 l0Var3 = this.l;
            if (l0Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                l0Var3 = null;
            }
            fVarD = l0Var3.d();
        }
        int i6 = (int) (this.q * 0.481269f);
        float f4 = i6;
        float f5 = 0.0838f * f4 * 1.23f;
        ImageView optionImageBorderDrawable = dVar2.getOptionImageBorderDrawable();
        a aVar = a.ALL;
        int i7 = fVarD.a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        optionImageBorderDrawable.setImageDrawable(a(aVar, f2, f3, 0, i7, context));
        Iterator it2 = this.w.iterator();
        int i8 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            if (i8 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            com.appsamurai.storyly.storylypresenter.storylylayer.d dVar3 = (com.appsamurai.storyly.storylypresenter.storylylayer.d) next;
            String strA = this.i.a(this.v.get(i8).intValue(), (2 & 2) != 0 ? new Object[0] : null);
            com.appsamurai.storyly.localization.a aVar2 = this.i;
            int i9 = R.string.st_desc_image_quiz_alt_text;
            Object[] objArr = new Object[2];
            com.appsamurai.storyly.data.l0 l0Var4 = this.l;
            if (l0Var4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("storylyLayer");
                l0Var4 = null;
            }
            List<String> list = l0Var4.c;
            if (list == null || (str = list.get(i8)) == null) {
                str = str3;
            }
            objArr[0] = str;
            com.appsamurai.storyly.data.l0 l0Var5 = this.l;
            if (l0Var5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("storylyLayer");
                l0Var5 = null;
            }
            List<String> list2 = l0Var5.d;
            if (list2 == null || (str2 = list2.get(i8)) == null) {
                str2 = str3;
            }
            objArr[1] = str2;
            String strA2 = aVar2.a(i9, objArr);
            AppCompatImageView optionImage = dVar3.getOptionImage();
            optionImage.setImportantForAccessibility(1);
            String str4 = str3;
            optionImage.setContentDescription(this.i.a(dVar3.a ? R.string.st_desc_quiz_after_sngl_true : R.string.st_desc_quiz_after_sngl_false, strA, strA2));
            dVar3.getOptionImageWrongBgDrawable().setImageDrawable(a(f2, new int[]{com.appsamurai.storyly.util.g.a(-1, 0.2f)}, 1.0f));
            dVar3.getPollResultAnimatedBar().setVisibility(0);
            if (i8 != num.intValue()) {
                dVar3.getOptionImageWrongBgDrawable().animate().setDuration(j).alpha(1.0f);
                dVar = dVar3;
                it = it2;
                i4 = i6;
                i5 = 0;
                i3 = i8;
            } else {
                com.appsamurai.storyly.data.l0 l0Var6 = this.l;
                if (l0Var6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("storylyLayer");
                    l0Var6 = null;
                }
                Integer num2 = l0Var6.e;
                if (num2 == null || i8 != num2.intValue()) {
                    com.appsamurai.storyly.data.l0 l0Var7 = this.l;
                    if (l0Var7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("storylyLayer");
                        l0Var7 = null;
                    }
                    i2 = l0Var7.d().a;
                } else {
                    com.appsamurai.storyly.data.l0 l0Var8 = this.l;
                    if (l0Var8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("storylyLayer");
                        l0Var8 = null;
                    }
                    i2 = l0Var8.b().a;
                }
                int i10 = i2;
                ImageView optionImageBorderDrawable2 = dVar3.getOptionImageBorderDrawable();
                a aVar3 = a.ALL;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                it = it2;
                dVar = dVar3;
                i3 = i8;
                i4 = i6;
                i5 = 0;
                optionImageBorderDrawable2.setImageDrawable(a(aVar3, f2, f3, 0, i10, context2));
                View pollResultAnimatedBar = dVar.getPollResultAnimatedBar();
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "context");
                pollResultAnimatedBar.setBackground(a(aVar3, f5, f5 * 0.125f, -1, i10, context3));
            }
            dVar.getOptionChoiceResultImage().animate().setDuration(j).alpha(1.0f);
            dVar.getOptionChoiceResultImage().setBackground(null);
            final int i11 = (int) (0.04516f * f4);
            int iIntValue = listA.get(i3).intValue();
            ViewGroup.LayoutParams layoutParams = dVar.getPercentageText().getLayoutParams();
            RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.setMarginStart((int) (0.206f * f4));
            }
            TextView percentageText = dVar.getPercentageText();
            StringBuilder sb = new StringBuilder();
            sb.append(iIntValue);
            sb.append('%');
            percentageText.setText(sb.toString());
            dVar.getPercentageText().measure(i5, i5);
            ValueAnimator valueAnimator = new ValueAnimator();
            int[] iArr = new int[2];
            iArr[i5] = a(iIntValue);
            int measuredWidth = dVar.getPercentageText().getMeasuredWidth();
            ViewGroup.LayoutParams layoutParams3 = dVar.getPercentageText().getLayoutParams();
            iArr[1] = measuredWidth + (layoutParams3 instanceof ViewGroup.MarginLayoutParams ? MarginLayoutParamsCompat.ColorUtilsCompanion((ViewGroup.MarginLayoutParams) layoutParams3) : i5);
            valueAnimator.setIntValues(i5, Ints.max(iArr));
            final com.appsamurai.storyly.storylypresenter.storylylayer.d dVar4 = dVar;
            final int i12 = i4;
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.v$$ExternalSyntheticLambda0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    v.b(dVar4, i12, i11, valueAnimator2);
                }
            });
            valueAnimator.setDuration(j);
            valueAnimator.setInterpolator(new DecelerateInterpolator());
            valueAnimator.start();
            if (this.t && i3 == num.intValue()) {
                com.appsamurai.storyly.util.ui.n.a(dVar4.getOptionImage());
            }
            i8 = i3 + 1;
            i6 = i12;
            str3 = str4;
            it2 = it;
        }
    }

    public final List<Integer> a(Integer num) {
        Unit unit;
        com.appsamurai.storyly.data.l0 l0Var = this.l;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            l0Var = null;
        }
        List<Integer> list = l0Var.f;
        if (list == null) {
            return null;
        }
        int size = list.size();
        com.appsamurai.storyly.data.l0 l0Var2 = this.l;
        if (l0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            l0Var2 = null;
        }
        if (size != l0Var2.a.size()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        com.appsamurai.storyly.data.l0 l0Var3 = this.l;
        if (l0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            l0Var3 = null;
        }
        int iSumOfInt = !l0Var3.q ? CollectionsKt.sumOfInt(list) + 1 : CollectionsKt.sumOfInt(list);
        int i2 = 0;
        if (iSumOfInt != 0) {
            for (Object obj : list) {
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                int iIntValue = ((Number) obj).intValue();
                if (num != null && num.intValue() == i2) {
                    iIntValue++;
                }
                arrayList.add(Integer.valueOf((int) Math.ceil((iIntValue / iSumOfInt) * 100.0f)));
                i2++;
            }
        } else {
            int size2 = list.size();
            while (i2 < size2) {
                arrayList.add(Integer.valueOf((int) Math.ceil(100.0d / ((double) list.size()))));
                i2++;
            }
        }
        while (CollectionsKt.sumOfInt(arrayList) != 100) {
            Integer num2 = (Integer) CollectionsKt.maxOrNull((Iterable) arrayList);
            if (num2 == null) {
                unit = null;
            } else {
                int iIntValue2 = num2.intValue();
                arrayList.set(arrayList.indexOf(Integer.valueOf(iIntValue2)), Integer.valueOf(100 - (CollectionsKt.sumOfInt(arrayList) - iIntValue2)));
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                return null;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0434  */
    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.appsamurai.storyly.storylypresenter.storylylayer.f r22) {
        /*
            Method dump skipped, instruction units count: 1320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.storylypresenter.storylylayer.v.a(com.appsamurai.storyly.storylypresenter.storylylayer.f):void");
    }

    public final void a(final com.appsamurai.storyly.storylypresenter.storylylayer.d dVar, final int i2, int i3, int i4, final float f2) {
        String str;
        String str2;
        String str3;
        float f3 = i3;
        int i5 = (int) (0.04516f * f3);
        int i6 = (int) (0.26f * f3);
        int i7 = (int) (0.897f * f3);
        float f4 = i4;
        final float f5 = f4 * 0.0838f;
        float f6 = this.q;
        float f7 = f5 * 1.23f;
        float f8 = f7 * 0.125f;
        String strA = this.i.a(this.v.get(i2).intValue(), (2 & 2) != 0 ? new Object[0] : null);
        com.appsamurai.storyly.localization.a aVar = this.i;
        int i8 = R.string.st_desc_image_quiz_alt_text;
        Object[] objArr = new Object[2];
        com.appsamurai.storyly.data.l0 l0Var = this.l;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            l0Var = null;
        }
        List<String> list = l0Var.c;
        if (list == null || (str = list.get(i2)) == null) {
            str = "";
        }
        objArr[0] = str;
        com.appsamurai.storyly.data.l0 l0Var2 = this.l;
        if (l0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            l0Var2 = null;
        }
        List<String> list2 = l0Var2.d;
        if (list2 == null || (str2 = list2.get(i2)) == null) {
            str2 = "";
        }
        objArr[1] = str2;
        String strA2 = aVar.a(i8, objArr);
        if (!this.t) {
            AppCompatImageView optionImage = dVar.getOptionImage();
            optionImage.setImportantForAccessibility(1);
            optionImage.setContentDescription(this.i.a(R.string.st_desc_quiz_before, strA, strA2));
            Unit unit = Unit.INSTANCE;
        }
        int i9 = (int) (f3 - f2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i9, i9);
        layoutParams.addRule(15, dVar.getOptionImageContainer().getId());
        layoutParams.addRule(14, dVar.getOptionImageContainer().getId());
        Unit unit2 = Unit.INSTANCE;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i3, i4);
        layoutParams2.addRule(15, dVar.getOptionImageContainer().getId());
        layoutParams2.addRule(14, dVar.getOptionImageContainer().getId());
        Unit unit3 = Unit.INSTANCE;
        dVar.getOptionImageContainer().addView(dVar.getOptionImage(), layoutParams);
        dVar.getOptionImageContainer().addView(dVar.getOptionImageBGDrawable(), layoutParams);
        dVar.getOptionImageContainer().addView(dVar.getOptionImageWrongBgDrawable(), layoutParams);
        dVar.getOptionImageContainer().addView(dVar.getOptionImageBorderDrawable(), layoutParams2);
        dVar.getOptionImageBGDrawable().setImageDrawable(a(f5, new int[]{com.appsamurai.storyly.util.g.a(-16777216, 0.72f), com.appsamurai.storyly.util.g.a(-16777216, 0.2f), com.appsamurai.storyly.util.g.a(-16777216, 0.1f), 0}, 0.8f));
        Unit unit4 = Unit.INSTANCE;
        float f9 = f3 * 0.206f;
        int i10 = (int) f9;
        RelativeLayout imageQuizOptionViewContainer = getImageQuizOptionViewContainer();
        AppCompatImageView optionChoiceImage = dVar.getOptionChoiceImage();
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(i10, i10);
        layoutParams3.addRule(6, dVar.getOptionImageContainer().getId());
        layoutParams3.addRule(18, dVar.getOptionImageContainer().getId());
        layoutParams3.topMargin = i5;
        layoutParams3.setMarginStart(i5);
        Unit unit5 = Unit.INSTANCE;
        imageQuizOptionViewContainer.addView(optionChoiceImage, layoutParams3);
        Unit unit6 = Unit.INSTANCE;
        ImageView optionImageBorderDrawable = dVar.getOptionImageBorderDrawable();
        a aVar2 = a.ALL;
        float f10 = f4 * 0.01936f;
        com.appsamurai.storyly.data.l0 l0Var3 = this.l;
        if (l0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            l0Var3 = null;
        }
        int i11 = l0Var3.c().a;
        Context context = dVar.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        optionImageBorderDrawable.setImageDrawable(a(aVar2, f5, f10, 0, i11, context));
        RelativeLayout imageQuizOptionViewContainer2 = getImageQuizOptionViewContainer();
        View pollResultAnimatedBar = dVar.getPollResultAnimatedBar();
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(0, 0);
        layoutParams4.addRule(6, dVar.getOptionImageContainer().getId());
        layoutParams4.addRule(18, dVar.getOptionImageContainer().getId());
        int i12 = i5 * 2;
        layoutParams4.topMargin = i12;
        layoutParams4.setMarginStart(i12);
        Unit unit7 = Unit.INSTANCE;
        imageQuizOptionViewContainer2.addView(pollResultAnimatedBar, layoutParams4);
        View pollResultAnimatedBar2 = dVar.getPollResultAnimatedBar();
        com.appsamurai.storyly.data.l0 l0Var4 = this.l;
        if (l0Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            l0Var4 = null;
        }
        int i13 = l0Var4.c().a;
        Context context2 = dVar.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        pollResultAnimatedBar2.setBackground(a(aVar2, f7, f8, -1, i13, context2));
        dVar.getPollResultAnimatedBar().setVisibility(8);
        int i14 = (int) (f9 * 0.28125f);
        dVar.getOptionChoiceImage().setPadding(i14, i14, i14, i14);
        Drawable drawableColorUtilsCompanion = AppCompatResources.ColorUtilsCompanion(dVar.getContext(), this.u.get(i2).intValue());
        if (drawableColorUtilsCompanion == null) {
            drawableColorUtilsCompanion = null;
        } else {
            DrawableCompat.ColorUtils(drawableColorUtilsCompanion, -1);
            Unit unit8 = Unit.INSTANCE;
        }
        dVar.getOptionChoiceImage().setImageDrawable(drawableColorUtilsCompanion);
        AppCompatImageView optionChoiceImage2 = dVar.getOptionChoiceImage();
        int iA = com.appsamurai.storyly.util.g.a(-16777216, 0.3f);
        Context context3 = dVar.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "");
        optionChoiceImage2.setBackground(a(aVar2, i10 * 0.5f, f8, iA, -1, context3));
        RelativeLayout imageQuizOptionViewContainer3 = getImageQuizOptionViewContainer();
        AppCompatImageView optionChoiceResultImage = dVar.getOptionChoiceResultImage();
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(i10, i10);
        layoutParams5.addRule(6, dVar.getOptionImageContainer().getId());
        layoutParams5.addRule(18, dVar.getOptionImageContainer().getId());
        layoutParams5.topMargin = i5;
        layoutParams5.setMarginStart(i5);
        Unit unit9 = Unit.INSTANCE;
        imageQuizOptionViewContainer3.addView(optionChoiceResultImage, layoutParams5);
        EmojiTextView emojiView = dVar.getEmojiView();
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(i10, -2);
        layoutParams6.addRule(6, dVar.getOptionImageContainer().getId());
        layoutParams6.addRule(18, dVar.getOptionImageContainer().getId());
        layoutParams6.topMargin = (int) (((double) i5) * 0.75d);
        layoutParams6.setMarginStart(i5);
        Unit unit10 = Unit.INSTANCE;
        imageQuizOptionViewContainer3.addView(emojiView, layoutParams6);
        dVar.getEmojiView().setTextSize(0, i7 * 0.17f);
        Unit unit11 = Unit.INSTANCE;
        com.appsamurai.storyly.data.l0 l0Var5 = this.l;
        if (l0Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            l0Var5 = null;
        }
        Integer num = l0Var5.e;
        int i15 = (num == null || i2 != num.intValue()) ? R.drawable.st_image_quiz_wrong : R.drawable.st_image_quiz_correct;
        dVar.getOptionChoiceResultImage().setPadding(i14, i14, i14, i14);
        dVar.getOptionChoiceResultImage().setImageResource(i15);
        AppCompatImageView optionChoiceResultImage2 = dVar.getOptionChoiceResultImage();
        com.appsamurai.storyly.data.l0 l0Var6 = this.l;
        if (l0Var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            l0Var6 = null;
        }
        int i16 = l0Var6.c().a;
        Context context4 = dVar.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "");
        optionChoiceResultImage2.setBackground(a(aVar2, f9 * 0.5f, f10, -1, i16, context4));
        RelativeLayout imageQuizOptionViewContainer4 = getImageQuizOptionViewContainer();
        TextView percentageText = dVar.getPercentageText();
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams((int) (0.387f * f3), -2);
        layoutParams7.addRule(6, dVar.getOptionImageContainer().getId());
        layoutParams7.addRule(18, dVar.getOptionImageContainer().getId());
        layoutParams7.setMarginStart((int) (f4 * 0.103f));
        layoutParams7.topMargin = i5 + ((int) (f9 * 0.1875f));
        Unit unit12 = Unit.INSTANCE;
        imageQuizOptionViewContainer4.addView(percentageText, layoutParams7);
        float f11 = f6 * 0.074f * 0.75f;
        dVar.getPercentageText().setTextSize(0, 0.85f * f11);
        TextView percentageText2 = dVar.getPercentageText();
        com.appsamurai.storyly.data.l0 l0Var7 = this.l;
        if (l0Var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            l0Var7 = null;
        }
        boolean z = l0Var7.f45o;
        com.appsamurai.storyly.data.l0 l0Var8 = this.l;
        if (l0Var8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            l0Var8 = null;
        }
        com.appsamurai.storyly.util.d.a(percentageText2, z, l0Var8.p);
        RelativeLayout imageQuizOptionViewContainer5 = getImageQuizOptionViewContainer();
        TextView optionText = dVar.getOptionText();
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(i7, i6);
        layoutParams8.addRule(8, dVar.getOptionImageContainer().getId());
        layoutParams8.addRule(18, dVar.getOptionImageContainer().getId());
        layoutParams8.setMarginStart((int) (0.05f * f3));
        layoutParams8.bottomMargin = (int) (f3 * 0.0774f);
        Unit unit13 = Unit.INSTANCE;
        imageQuizOptionViewContainer5.addView(optionText, layoutParams8);
        com.appsamurai.storyly.data.l0 l0Var9 = this.l;
        if (l0Var9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            l0Var9 = null;
        }
        List<String> list3 = l0Var9.c;
        if (list3 != null) {
            if ((!list3.isEmpty()) && list3.size() > i2) {
                TextView optionText2 = dVar.getOptionText();
                com.appsamurai.storyly.data.l0 l0Var10 = this.l;
                if (l0Var10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    l0Var10 = null;
                }
                List<String> list4 = l0Var10.c;
                if (list4 == null || (str3 = list4.get(i2)) == null) {
                    str3 = "";
                }
                optionText2.setText(str3);
            }
            Unit unit14 = Unit.INSTANCE;
        }
        dVar.getOptionText().setTypeface(this.h.getStory().getInteractiveTypeface$storyly_release());
        dVar.getOptionText().setTextSize(0, f11 * 0.7f);
        TextView optionText3 = dVar.getOptionText();
        com.appsamurai.storyly.data.l0 l0Var11 = this.l;
        if (l0Var11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            l0Var11 = null;
        }
        boolean z2 = l0Var11.f45o;
        com.appsamurai.storyly.data.l0 l0Var12 = this.l;
        if (l0Var12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            l0Var12 = null;
        }
        com.appsamurai.storyly.util.d.a(optionText3, z2, l0Var12.p);
        dVar.getOptionImage().setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.v$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                v.m695x6fc05c3b(this.f$0, i2, dVar, f5, f2, view);
            }
        });
        com.appsamurai.storyly.util.ui.n.a(dVar.getOptionImage(), new com.appsamurai.storyly.util.ui.c(null));
        Unit unit15 = Unit.INSTANCE;
    }

    public static final void a(v vVar, int i2, com.appsamurai.storyly.storylypresenter.storylylayer.d dVar, float f2, float f3, View view) {
        Unit unit;
        Intrinsics.checkNotNullParameter(vVar, "");
        Intrinsics.checkNotNullParameter(dVar, "");
        if (!vVar.t) {
            Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, Unit>, Unit> onUserReaction$storyly_release = vVar.getOnUserReaction$storyly_release();
            com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.f34x;
            com.appsamurai.storyly.data.q0 storylyLayerItem$storyly_release = vVar.getStorylyLayerItem$storyly_release();
            com.appsamurai.storyly.data.q0 storylyLayerItem$storyly_release2 = vVar.getStorylyLayerItem$storyly_release();
            StoryComponent storyComponentA = storylyLayerItem$storyly_release2.j.a(storylyLayerItem$storyly_release2, i2);
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, "activity", String.valueOf(i2));
            Unit unit2 = Unit.INSTANCE;
            onUserReaction$storyly_release.invoke(aVar, storylyLayerItem$storyly_release, storyComponentA, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null);
            String str = vVar.getStorylyLayerItem$storyly_release().i;
            SharedPreferences imageQuizSharedPreferences = vVar.getImageQuizSharedPreferences();
            Intrinsics.checkNotNullExpressionValue(imageQuizSharedPreferences, "");
            SharedPreferences.Editor editorEdit = imageQuizSharedPreferences.edit();
            Intrinsics.checkExpressionValueIsNotNull(editorEdit, "");
            editorEdit.putInt(str, i2);
            editorEdit.apply();
            com.appsamurai.storyly.data.l0 l0Var = vVar.l;
            com.appsamurai.storyly.data.l0 l0Var2 = null;
            if (l0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                l0Var = null;
            }
            if (l0Var.e == null) {
                unit = null;
            } else {
                if (dVar.a) {
                    dVar.getEmojiView().setText(EmojiCompat.IsEnabledMessageCompanion().ColorUtilsCompanion("🥳"));
                } else {
                    dVar.getEmojiView().setText(EmojiCompat.IsEnabledMessageCompanion().ColorUtilsCompanion("😕"));
                }
                com.appsamurai.storyly.data.l0 l0Var3 = vVar.l;
                if (l0Var3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    l0Var3 = null;
                }
                if (l0Var3.a()) {
                    vVar.a(Integer.valueOf(i2), f2, f3, 400L);
                } else {
                    vVar.a(Integer.valueOf(i2), f2, f3, 400L, 400L);
                }
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                com.appsamurai.storyly.data.l0 l0Var4 = vVar.l;
                if (l0Var4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    l0Var2 = l0Var4;
                }
                if (l0Var2.a()) {
                    vVar.a(Integer.valueOf(i2), 400L, f2);
                } else {
                    vVar.b(Integer.valueOf(i2), 400L, f2);
                }
            }
        }
        vVar.t = true;
    }

    public static /* synthetic */ Drawable a(v vVar, float f2, int[] iArr, float f3, int i2) {
        if ((i2 & 4) != 0) {
            f3 = 1.0f;
        }
        return vVar.a(f2, iArr, f3);
    }

    public final Drawable a(float f2, int[] iArr, float f3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        if (iArr.length == 1) {
            gradientDrawable.setColor(iArr[0]);
        } else {
            gradientDrawable.setColors(iArr);
        }
        gradientDrawable.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
        gradientDrawable.setGradientType(0);
        gradientDrawable.setCornerRadii(new float[]{f2, f2, f2, f2, f2, f2, f2, f2});
        gradientDrawable.setAlpha((int) (f3 * 255.0f));
        return gradientDrawable;
    }

    public final Drawable a(a aVar, float f2, float f3, int i2, int i3, Context context) {
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.st_rectangle_drawable_shape);
        if (drawable != null) {
            GradientDrawable gradientDrawable = (GradientDrawable) ((GradientDrawable) drawable).mutate();
            if (f3 != 0.0f) {
                gradientDrawable.setStroke((int) Math.ceil(f3), i3);
            }
            gradientDrawable.setColor(i2);
            int i4 = b.$EnumSwitchMapping$0[aVar.ordinal()];
            if (i4 == 1) {
                gradientDrawable.setCornerRadii(new float[]{f2, f2, f2, f2, 0.0f, 0.0f, 0.0f, 0.0f});
            } else if (i4 == 2) {
                gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, f2, f2, f2, f2});
            } else if (i4 == 3) {
                gradientDrawable.setCornerRadii(new float[]{f2, f2, f2, f2, f2, f2, f2, f2});
            }
            return gradientDrawable;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
    }

    public final void setOnUserReaction$storyly_release(Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> function5) {
        Intrinsics.checkNotNullParameter(function5, "");
        this.k = function5;
    }

    public final void setOnImageReady$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.m = function0;
    }

    public final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[a.values().length];
            a aVar = a.TOP;
            iArr[2] = 1;
            a aVar2 = a.BOTTOM;
            iArr[3] = 2;
            a aVar3 = a.ALL;
            iArr[0] = 3;
            a aVar4 = a.NONE;
            iArr[1] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final class d extends Lambda implements Function0<RelativeLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final RelativeLayout invoke() {
            return new RelativeLayout(this.a);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class e extends Lambda implements Function0<SharedPreferences> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final SharedPreferences invoke() {
            return this.a.getSharedPreferences("stryly-image-quiz-results", 0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class f extends Lambda implements Function0<LinearLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            return new LinearLayout(this.a);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class g extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            appCompatTextView.setMaxLines(2);
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            appCompatTextView.setGravity(17);
            appCompatTextView.setTextAlignment(4);
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setLineSpacing(0.0f, 1.0f);
            appCompatTextView.setImportantForAccessibility(2);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class h extends Lambda implements Function0<RelativeLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final RelativeLayout invoke() {
            return new RelativeLayout(this.a);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context) {
            super(0);
            this.a = context;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$a$-Lcom-appsamurai-storyly-storylypresenter-storylylayer-d-IIIF-V, reason: not valid java name */
    public static /* synthetic */ void m695x6fc05c3b(v vVar, int i2, com.appsamurai.storyly.storylypresenter.storylylayer.d dVar, float f2, float f3, View view) {
        Callback.onClick_enter(view);
        try {
            a(vVar, i2, dVar, f2, f3, view);
        } finally {
            Callback.onClick_exit();
        }
    }
}
