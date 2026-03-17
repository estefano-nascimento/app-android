package com.appsamurai.storyly.util.animation;

import android.content.res.Resources;
import android.graphics.Paint;
import com.appsamurai.storyly.util.animation.models.d;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public d a;
    public final com.appsamurai.storyly.util.animation.models.b b;
    public long c;
    public final boolean d;
    public d e;
    public d f;
    public final boolean g;
    public final float h;
    public final float i;
    public float j;
    public final Paint k;
    public float l;
    public float m;
    public float n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f106o;
    public int p;

    public a(d dVar, int i, com.appsamurai.storyly.util.animation.models.c cVar, com.appsamurai.storyly.util.animation.models.b bVar, long j, boolean z, d dVar2, d dVar3, boolean z2, boolean z3, float f) {
        Intrinsics.checkNotNullParameter(dVar, "");
        Intrinsics.checkNotNullParameter(cVar, "");
        Intrinsics.checkNotNullParameter(bVar, "");
        Intrinsics.checkNotNullParameter(dVar2, "");
        Intrinsics.checkNotNullParameter(dVar3, "");
        this.a = dVar;
        this.b = bVar;
        this.c = j;
        this.d = z;
        this.e = dVar2;
        this.f = dVar3;
        this.g = z3;
        this.h = f;
        this.i = cVar.a();
        this.j = cVar.b();
        Paint paint = new Paint();
        this.k = paint;
        this.n = this.j;
        this.f106o = 60.0f;
        this.p = 255;
        float f2 = Resources.getSystem().getDisplayMetrics().density * 0.29f;
        if (z2) {
            this.l = (3.0f * f2 * Random.INSTANCE.nextFloat()) + f2;
        }
        paint.setColor(i);
    }
}
