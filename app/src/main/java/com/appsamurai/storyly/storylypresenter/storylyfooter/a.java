package com.appsamurai.storyly.storylypresenter.storylyfooter;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.viewbinding.ViewBindings;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.StoryType;
import com.appsamurai.storyly.data.m0;
import com.appsamurai.storyly.databinding.p;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.storylypresenter.storylyfooter.a;
import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.callback.Callback;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final /* synthetic */ KProperty<Object>[] k = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(a.class, "storylyItem", "getStorylyItem$storyly_release()Lcom/appsamurai/storyly/data/StorylyItem;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(a.class, "storylyCurrentIndex", "getStorylyCurrentIndex$storyly_release()Ljava/lang/Integer;", 0))};
    public final ViewGroup a;
    public final com.appsamurai.storyly.localization.a b;
    public C0187a c;
    public final ReadWriteProperty d;
    public final ReadWriteProperty e;
    public Function0<Unit> f;
    public Function0<Unit> g;
    public Function1<? super Long, Unit> h;
    public Function0<Unit> i;
    public Function0<Unit> j;

    /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.storylyfooter.a$a, reason: collision with other inner class name */
    public static class C0187a {
        public final ViewGroup a;
        public c b;

        public C0187a(ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "");
            this.a = viewGroup;
            this.b = c.NotHiding;
        }

        public static final void b(C0187a c0187a) {
            Intrinsics.checkNotNullParameter(c0187a, "");
            c0187a.a.setVisibility(8);
        }

        public static final void c(C0187a c0187a) {
            Intrinsics.checkNotNullParameter(c0187a, "");
            c0187a.b = c.NotHiding;
            c0187a.a.setVisibility(0);
        }

        public void g() {
            this.a.animate().cancel();
            this.a.animate().alpha(1.0f).setDuration(400L).withStartAction(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylyfooter.a$a$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    a.C0187a.c(this.f$0);
                }
            });
        }

        public static final void a(C0187a c0187a) {
            Intrinsics.checkNotNullParameter(c0187a, "");
            c0187a.b = c.NotShowing;
        }

        public void b() {
            this.a.animate().cancel();
            this.a.animate().alpha(0.0f).setDuration(400L).withStartAction(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylyfooter.a$a$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    a.C0187a.a(this.f$0);
                }
            }).withEndAction(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylyfooter.a$a$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    a.C0187a.b(this.f$0);
                }
            });
        }

        public void f() {
            throw null;
        }

        public void e() {
            throw null;
        }

        public void d() {
            throw null;
        }

        public void c() {
            throw null;
        }

        public void a(List<Pair<Integer, Float>> list) {
            throw null;
        }

        public void a(Long l, Long l2) {
            throw null;
        }

        public final ViewGroup a() {
            return this.a;
        }
    }

    public enum c {
        NotShowing,
        NotHiding
    }

    public static final class d extends ObservableProperty<m0> {
        public final /* synthetic */ a a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Object obj, a aVar) {
            super(null);
            this.a = aVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, m0 m0Var, m0 m0Var2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            m0 m0Var3 = m0Var2;
            if (m0Var3 != null) {
                this.a.a.setVisibility(8);
                this.a.a.removeAllViews();
                a aVar = this.a;
                b bVar = null;
                if (m0Var3.j == StoryType.LongVideo) {
                    View viewInflate = LayoutInflater.from(aVar.a.getContext()).inflate(R.layout.st_seek_bar, (ViewGroup) null, false);
                    int i = R.id.st_play_pause;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                    if (imageView != null) {
                        i = R.id.st_seek_bar;
                        SeekBar seekBar = (SeekBar) ViewBindings.findChildViewById(viewInflate, i);
                        if (seekBar != null) {
                            i = R.id.st_seek_bar_time;
                            TextView textView = (TextView) ViewBindings.findChildViewById(viewInflate, i);
                            if (textView != null) {
                                p pVar = new p((RelativeLayout) viewInflate, imageView, seekBar, textView);
                                Intrinsics.checkNotNullExpressionValue(pVar, "");
                                bVar = new b(aVar, pVar);
                            }
                        }
                    }
                    throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
                }
                if (bVar != null) {
                    aVar.c = bVar;
                    a aVar2 = this.a;
                    C0187a c0187a = aVar2.c;
                    if (c0187a != null) {
                        aVar2.a.addView(c0187a.a);
                        this.a.a.setVisibility(0);
                    }
                }
            }
        }
    }

    public static final class e extends ObservableProperty<Integer> {
        public final /* synthetic */ a a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Object obj, a aVar) {
            super(null);
            this.a = aVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Integer num, Integer num2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            a aVar = this.a;
            if (aVar.c != null) {
            }
        }
    }

    public a(ViewGroup viewGroup, com.appsamurai.storyly.localization.a aVar) {
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        this.a = viewGroup;
        this.b = aVar;
        Delegates delegates = Delegates.INSTANCE;
        this.d = new d(null, this);
        Delegates delegates2 = Delegates.INSTANCE;
        this.e = new e(null, this);
    }

    public final class b extends C0187a {
        public final p c;
        public boolean d;
        public Handler e;
        public final /* synthetic */ a f;

        /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.storylyfooter.a$b$a, reason: collision with other inner class name */
        public static final class C0188a implements SeekBar.OnSeekBarChangeListener {
            public final /* synthetic */ a a;
            public final /* synthetic */ b b;

            public C0188a(a aVar, b bVar) {
                this.a = aVar;
                this.b = bVar;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                Function0<Unit> function0 = this.a.i;
                if (function0 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    function0 = null;
                }
                function0.invoke();
                this.b.d = true;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
                if (seekBar == null) {
                    return;
                }
                a aVar = this.a;
                m0 m0Var = (m0) aVar.d.getValue(aVar, a.k[0]);
                if (m0Var == null) {
                    return;
                }
                Function1<? super Long, Unit> function1 = this.a.h;
                Function0<Unit> function0 = null;
                if (function1 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    function1 = null;
                }
                function1.invoke(Long.valueOf(m0Var.i == null ? 0L : (long) (r0.longValue() * ((double) seekBar.getProgress()) * 0.01d)));
                Function0<Unit> function02 = this.a.j;
                if (function02 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    function0 = function02;
                }
                function0.invoke();
                this.b.d = false;
            }
        }

        /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.storylyfooter.a$b$b, reason: collision with other inner class name */
        public final class C0189b extends Drawable {
            public final List<Pair<Integer, Float>> a;
            public final float b;
            public final Paint c;
            public final Paint d;

            public C0189b(b bVar, List<Pair<Integer, Float>> list) {
                Intrinsics.checkNotNullParameter(bVar, "");
                Intrinsics.checkNotNullParameter(list, "");
                this.a = list;
                float dimension = bVar.a().getContext().getResources().getDimension(R.dimen.st_seek_bar_background_thickness);
                this.b = bVar.a().getContext().getResources().getDimension(R.dimen.st_seek_bar_background_padding);
                Paint paint = new Paint(1);
                paint.setColor(-1);
                paint.setStrokeWidth(dimension);
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStyle(Paint.Style.STROKE);
                Unit unit = Unit.INSTANCE;
                this.c = paint;
                Paint paint2 = new Paint(1);
                paint2.setColor(Color.parseColor("#FF5F4A"));
                paint2.setStrokeWidth(dimension);
                paint2.setStrokeCap(Paint.Cap.ROUND);
                paint2.setStyle(Paint.Style.STROKE);
                Unit unit2 = Unit.INSTANCE;
                this.d = paint2;
            }

            @Override // android.graphics.drawable.Drawable
            public final void draw(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "");
                Rect bounds = getBounds();
                float f = bounds.left;
                Iterator<T> it = this.a.iterator();
                float fWidth = f;
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    canvas.drawLine(fWidth, bounds.centerY(), (bounds.width() * ((Number) pair.getSecond()).floatValue()) - this.b, getBounds().centerY(), ((Number) pair.getFirst()).intValue() == 0 ? this.c : this.d);
                    fWidth = (bounds.width() * ((Number) pair.getSecond()).floatValue()) + this.b;
                }
            }

            @Override // android.graphics.drawable.Drawable
            public final int getOpacity() {
                return -3;
            }

            @Override // android.graphics.drawable.Drawable
            public final void setAlpha(int i) {
            }

            @Override // android.graphics.drawable.Drawable
            public final void setColorFilter(ColorFilter colorFilter) {
            }
        }

        public final class c extends Drawable {
            public final List<Pair<Integer, Float>> a;
            public final float b;
            public final Paint c;

            public c(b bVar, List<Pair<Integer, Float>> list) {
                Intrinsics.checkNotNullParameter(bVar, "");
                Intrinsics.checkNotNullParameter(list, "");
                this.a = list;
                float dimension = bVar.a().getContext().getResources().getDimension(R.dimen.st_seek_bar_background_thickness);
                this.b = bVar.a().getContext().getResources().getDimension(R.dimen.st_seek_bar_background_padding);
                Paint paint = new Paint(1);
                paint.setColor(Color.parseColor("#00E0E4"));
                paint.setStrokeWidth(dimension);
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStyle(Paint.Style.STROKE);
                Unit unit = Unit.INSTANCE;
                this.c = paint;
            }

            @Override // android.graphics.drawable.Drawable
            public final void draw(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "");
                float level = (getLevel() / 100.0f) / 100.0f;
                float f = getBounds().left;
                Iterator<T> it = this.a.iterator();
                float fWidth = f;
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    if (((Number) pair.getSecond()).floatValue() < level) {
                        canvas.drawLine(fWidth, r1.centerY(), (r1.width() * ((Number) pair.getSecond()).floatValue()) - this.b, r1.centerY(), this.c);
                        fWidth = (r1.width() * ((Number) pair.getSecond()).floatValue()) + this.b;
                    }
                }
                canvas.drawLine(fWidth, r1.centerY(), r1.width() * level, r1.centerY(), this.c);
            }

            @Override // android.graphics.drawable.Drawable
            public final int getOpacity() {
                return -3;
            }

            @Override // android.graphics.drawable.Drawable
            public final void setAlpha(int i) {
            }

            @Override // android.graphics.drawable.Drawable
            public final void setColorFilter(ColorFilter colorFilter) {
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public b(final a aVar, p pVar) {
            Intrinsics.checkNotNullParameter(aVar, "");
            Intrinsics.checkNotNullParameter(pVar, "");
            this.f = aVar;
            RelativeLayout relativeLayoutA = pVar.a();
            Intrinsics.checkNotNullExpressionValue(relativeLayoutA, "");
            super(relativeLayoutA);
            this.c = pVar;
            this.e = new Handler(Looper.getMainLooper());
            pVar.c.setProgress(0);
            pVar.d.setText(aVar.b.a(R.string.st_long_video_time_text, a((Long) null)));
            pVar.b.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.storylyfooter.a$b$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.b.m656x589dc684(this.f$0, aVar, view);
                }
            });
            pVar.c.setOnSeekBarChangeListener(new C0188a(aVar, this));
        }

        public static final void a(b bVar, a aVar, View view) {
            Function0<Unit> function0;
            Intrinsics.checkNotNullParameter(bVar, "");
            Intrinsics.checkNotNullParameter(aVar, "");
            if (bVar.c.b.isSelected()) {
                function0 = aVar.g;
                if (function0 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    function0 = null;
                }
            } else {
                function0 = aVar.f;
                if (function0 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    function0 = null;
                }
            }
            function0.invoke();
        }

        public static final void b(b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "");
            bVar.b();
        }

        @Override // com.appsamurai.storyly.storylypresenter.storylyfooter.a.C0187a
        public final void c() {
            this.c.b.setSelected(true);
        }

        @Override // com.appsamurai.storyly.storylypresenter.storylyfooter.a.C0187a
        public final void d() {
            this.c.b.setSelected(false);
        }

        @Override // com.appsamurai.storyly.storylypresenter.storylyfooter.a.C0187a
        public final void e() {
            this.e.removeCallbacksAndMessages(null);
            this.e.postDelayed(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylyfooter.a$b$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    a.b.a(this.f$0);
                }
            }, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        }

        @Override // com.appsamurai.storyly.storylypresenter.storylyfooter.a.C0187a
        public final void f() {
            this.e.removeCallbacksAndMessages(null);
        }

        @Override // com.appsamurai.storyly.storylypresenter.storylyfooter.a.C0187a
        public final void g() {
            super.g();
            this.e.removeCallbacksAndMessages(null);
            this.e.postDelayed(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylyfooter.a$b$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    a.b.b(this.f$0);
                }
            }, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        }

        public static final void a(b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "");
            bVar.b();
        }

        @Override // com.appsamurai.storyly.storylypresenter.storylyfooter.a.C0187a
        public final void a(Long l, Long l2) {
            if (l == null || l2 == null) {
                return;
            }
            if (!this.d) {
                this.c.c.setProgress((int) ((l.longValue() * 100) / l2.longValue()));
            }
            this.c.d.setText(this.f.b.a(R.string.st_long_video_time_text, a(l)));
        }

        @Override // com.appsamurai.storyly.storylypresenter.storylyfooter.a.C0187a
        public final void a(List<Pair<Integer, Float>> list) {
            Intrinsics.checkNotNullParameter(list, "");
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{new C0189b(this, list), new c(this, list)});
            layerDrawable.setId(0, android.R.id.background);
            layerDrawable.setId(1, android.R.id.progress);
            this.c.c.setProgressDrawable(layerDrawable);
        }

        public final String a(Long l) {
            if (l == null) {
                return this.f.b.a(R.string.st_default_long_video_time_text, (2 & 2) != 0 ? new Object[0] : null);
            }
            int iLongValue = (int) ((l.longValue() / 1000.0f) % 60.0f);
            StringBuilder sb = new StringBuilder();
            sb.append((int) ((l.longValue() / 1000.0f) / 60.0f));
            sb.append(':');
            sb.append(iLongValue < 10 ? Intrinsics.stringPlus(AdkSettings.PLATFORM_TYPE_MOBILE, Integer.valueOf(iLongValue)) : String.valueOf(iLongValue));
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: instrumented$0$new$-Lcom-appsamurai-storyly-storylypresenter-storylyfooter-a-Lcom-appsamurai-storyly-databinding-p--V, reason: not valid java name */
        public static /* synthetic */ void m656x589dc684(b bVar, a aVar, View view) {
            Callback.onClick_enter(view);
            try {
                a(bVar, aVar, view);
            } finally {
                Callback.onClick_exit();
            }
        }
    }
}
