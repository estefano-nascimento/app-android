package com.appsamurai.storyly.storylypresenter.product.imagelist;

import android.graphics.Bitmap;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements RequestListener<Bitmap> {
    public final /* synthetic */ Function1<Float, Unit> a;

    /* JADX WARN: Multi-variable type inference failed */
    public g(Function1<? super Float, Unit> function1) {
        this.a = function1;
    }

    @Override // com.bumptech.glide.request.RequestListener
    public final boolean onLoadFailed(GlideException glideException, Object obj, Target<Bitmap> target, boolean z) {
        this.a.invoke(null);
        return false;
    }

    @Override // com.bumptech.glide.request.RequestListener
    public final boolean onResourceReady(Bitmap bitmap, Object obj, Target<Bitmap> target, DataSource dataSource, boolean z) {
        Bitmap bitmap2 = bitmap;
        Float fValueOf = bitmap2 == null ? null : Float.valueOf(bitmap2.getWidth());
        Float fValueOf2 = bitmap2 == null ? null : Float.valueOf(bitmap2.getHeight());
        if (fValueOf == null || fValueOf2 == null || Intrinsics.areEqual(fValueOf, 0.0f)) {
            this.a.invoke(null);
            return false;
        }
        this.a.invoke(Float.valueOf(fValueOf2.floatValue() / fValueOf.floatValue()));
        return false;
    }
}
