package com.appsamurai.storyly.util.ui.blur;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.renderscript.Allocation;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements b {
    public final c a;
    public final ViewGroup b;
    public int c;
    public final Lazy d;
    public float e;
    public d f;
    public Bitmap g;
    public final int[] h;
    public final int[] i;
    public final ViewTreeObserver.OnPreDrawListener j;
    public boolean k;
    public boolean l;
    public final Paint m;

    public a(c cVar, ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(cVar, "");
        Intrinsics.checkNotNullParameter(viewGroup, "");
        this.a = cVar;
        this.b = viewGroup;
        this.c = i;
        this.d = LazyKt.lazy(new C0207a());
        this.e = 16.0f;
        this.h = new int[2];
        this.i = new int[2];
        this.j = new ViewTreeObserver.OnPreDrawListener() { // from class: com.appsamurai.storyly.util.ui.blur.a$$ExternalSyntheticLambda0
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                return a.a(this.f$0);
            }
        };
        this.k = true;
        this.m = new Paint(2);
        a(cVar.getMeasuredWidth(), cVar.getMeasuredHeight());
    }

    public static final boolean a(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "");
        aVar.d();
        return true;
    }

    @Override // com.appsamurai.storyly.util.ui.blur.b
    public final void b() {
        a(this.a.getMeasuredWidth(), this.a.getMeasuredHeight());
    }

    public final e c() {
        return (e) this.d.getValue();
    }

    public final void a(int i, int i2) {
        c();
        float f = i2;
        if (((int) Math.ceil(f / 8.0f)) != 0) {
            double d = i / 8.0f;
            if (((int) Math.ceil(d)) != 0) {
                this.a.setWillNotDraw(false);
                int iCeil = (int) Math.ceil(d);
                int i3 = iCeil % 64;
                if (i3 != 0) {
                    iCeil = (iCeil - i3) + 64;
                }
                int iCeil2 = (int) Math.ceil(f / (r6 / iCeil));
                c();
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
                this.g = bitmapCreateBitmap;
                this.f = bitmapCreateBitmap == null ? null : new d(bitmapCreateBitmap);
                this.l = true;
                return;
            }
        }
        this.a.setWillNotDraw(true);
    }

    @Override // com.appsamurai.storyly.util.ui.blur.b
    public final void b(boolean z) {
        this.b.getViewTreeObserver().removeOnPreDrawListener(this.j);
        if (z) {
            this.b.getViewTreeObserver().addOnPreDrawListener(this.j);
        }
    }

    public final void d() {
        d dVar;
        if (this.k && this.l && (dVar = this.f) != null) {
            Bitmap bitmap = this.g;
            if (bitmap != null) {
                bitmap.eraseColor(0);
            }
            dVar.save();
            this.b.getLocationOnScreen(this.h);
            this.a.getLocationOnScreen(this.i);
            int[] iArr = this.i;
            int i = iArr[0];
            int[] iArr2 = this.h;
            int i2 = iArr2[0];
            int i3 = iArr[1];
            int i4 = iArr2[1];
            float height = this.a.getHeight();
            Intrinsics.checkNotNull(this.g);
            float height2 = height / r6.getHeight();
            float width = this.a.getWidth();
            Intrinsics.checkNotNull(this.g);
            float width2 = width / r7.getWidth();
            float f = (-(i - i2)) / width2;
            float f2 = (-(i3 - i4)) / height2;
            d dVar2 = this.f;
            if (dVar2 != null) {
                dVar2.translate(f, f2);
            }
            d dVar3 = this.f;
            if (dVar3 != null) {
                dVar3.scale(1.0f / width2, 1.0f / height2);
            }
            this.b.draw(dVar);
            dVar.restore();
            Bitmap bitmap2 = this.g;
            if (bitmap2 == null) {
                bitmap2 = null;
            } else {
                e eVarC = c();
                float f3 = this.e;
                Intrinsics.checkNotNullParameter(bitmap2, "");
                Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(eVarC.b(), bitmap2);
                if (bitmap2.getHeight() != eVarC.e || bitmap2.getWidth() != eVarC.d) {
                    Allocation allocation = eVarC.c;
                    if (allocation != null) {
                        allocation.destroy();
                    }
                    eVarC.c = Allocation.createTyped(eVarC.b(), allocationCreateFromBitmap.getType());
                    eVarC.d = bitmap2.getWidth();
                    eVarC.e = bitmap2.getHeight();
                }
                eVarC.a().setRadius(f3);
                eVarC.a().setInput(allocationCreateFromBitmap);
                eVarC.a().forEach(eVarC.c);
                Allocation allocation2 = eVarC.c;
                if (allocation2 != null) {
                    allocation2.copyTo(bitmap2);
                }
                allocationCreateFromBitmap.destroy();
                Unit unit = Unit.INSTANCE;
            }
            this.g = bitmap2;
            c();
        }
    }

    @Override // com.appsamurai.storyly.util.ui.blur.b
    public final boolean a(Canvas canvas) {
        if (!this.k || !this.l) {
            return true;
        }
        if (canvas == null || (canvas instanceof d)) {
            return false;
        }
        d();
        Bitmap bitmap = this.g;
        if (bitmap == null) {
            return false;
        }
        float width = this.a.getWidth() / bitmap.getWidth();
        canvas.save();
        canvas.scale(width, this.a.getHeight() / bitmap.getHeight());
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.m);
        canvas.restore();
        int i = this.c;
        if (i != 0) {
            canvas.drawColor(i);
        }
        return true;
    }

    @Override // com.appsamurai.storyly.util.ui.blur.b
    public final void a() {
        b(false);
        e eVarC = c();
        eVarC.a().destroy();
        eVarC.b().destroy();
        Allocation allocation = eVarC.c;
        if (allocation != null) {
            allocation.destroy();
        }
        this.l = false;
    }

    @Override // com.appsamurai.storyly.util.ui.blur.b
    public final void a(boolean z) {
        this.k = z;
        b(z);
        this.a.invalidate();
    }

    @Override // com.appsamurai.storyly.util.ui.blur.b
    public final void a(int i) {
        if (this.c != i) {
            this.c = i;
            this.a.invalidate();
        }
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.util.ui.blur.a$a, reason: collision with other inner class name */
    public static final class C0207a extends Lambda implements Function0<e> {
        @Override // kotlin.jvm.functions.Function0
        public final e invoke() {
            return new e(a.this.a.getContext());
        }

        public C0207a() {
            super(0);
        }
    }

    @Override // com.appsamurai.storyly.util.ui.blur.b
    public final void a(float f) {
        this.e = f;
    }
}
