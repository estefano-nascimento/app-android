package com.appsamurai.storyly.util.ui.slider;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.Choreographer;
import com.appsamurai.storyly.R;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends Drawable implements Choreographer.FrameCallback {
    public final Context a;
    public final int b;
    public final int c;
    public final int d;
    public final List<a> e;
    public final List<a> f;
    public final Rect g;
    public final TextPaint h;
    public Drawable i;
    public long j;
    public boolean k;
    public a l;

    public static final class a {
        public final String a;
        public float b;
        public float c;
        public float d;
        public float e;
        public float f;
        public float g;

        public a(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            this.a = str;
        }
    }

    public c(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.a = context;
        this.b = context.getResources().getDimensionPixelSize(R.dimen.slider_particle_system_particle_min_size);
        this.c = context.getResources().getDimensionPixelSize(R.dimen.slider_particle_system_particle_max_size);
        this.d = context.getResources().getDimensionPixelSize(R.dimen.slider_particle_system_anchor_offset);
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new Rect();
        this.h = new TextPaint(1);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        a aVar = this.l;
        if (aVar != null) {
            aVar.d = (float) ((Math.sin(Math.toRadians(System.currentTimeMillis() / 8)) * 16.0d) - ((double) this.d));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.j != 0) {
            float f = (jCurrentTimeMillis - r0) / 500.0f;
            for (a aVar2 : this.e) {
                float f2 = aVar2.f + (1000.0f * f);
                aVar2.f = f2;
                float f3 = aVar2.c - (f2 * f);
                aVar2.c = f3;
                float f4 = getBounds().top;
                float f5 = aVar2.e;
                if (f3 < f4 - (2.0f * f5) || f5 < 0.0f) {
                    this.f.add(aVar2);
                }
            }
            if (!this.f.isEmpty()) {
                this.e.removeAll(this.f);
                this.f.clear();
            }
        }
        this.j = jCurrentTimeMillis;
        if (this.l == null && this.e.isEmpty()) {
            this.k = false;
        } else {
            Choreographer.getInstance().postFrameCallback(this);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "");
        a aVar = this.l;
        if (aVar != null) {
            a(canvas, aVar);
        }
        int size = this.e.size() - 1;
        if (size < 0) {
            return;
        }
        int i = 0;
        while (true) {
            int i2 = i + 1;
            a(canvas, this.e.get(i));
            if (i2 > size) {
                return;
            } else {
                i = i2;
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.h.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.h.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public final void a(Canvas canvas, a aVar) {
        this.i = b.a(this.a, aVar.a, aVar.e, Float.valueOf(aVar.g));
        float f = aVar.g;
        if (f >= -30.0f && f <= 30.0f) {
            float fWidth = aVar.b - (this.g.width() / 2.0f);
            if (fWidth < 50.0f) {
                fWidth = 50.0f;
            }
            float f2 = aVar.g;
            if (f2 < 0.0f) {
                fWidth += 100.0f;
            }
            canvas.rotate(f2, this.g.centerX(), aVar.c);
            canvas.translate(fWidth, ((aVar.c + aVar.d) - 150.0f) - (aVar.e / 2.0f));
            Drawable drawable = this.i;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        int i = ServerConfiguration.DEFAULT_MAX_BEACON_SIZE_KB_SAAS;
        if (f > 30.0f && f <= 90.0f) {
            i = -150;
        }
        float fWidth2 = aVar.b - (this.g.width() / 2.0f);
        canvas.translate(fWidth2 >= 100.0f ? fWidth2 : 100.0f, ((aVar.c + aVar.d) - i) - (aVar.e / 2.0f));
        Drawable drawable2 = this.i;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        canvas.rotate(aVar.g, this.g.exactCenterX(), aVar.c);
    }
}
