package com.appsamurai.storyly.storylypresenter.cart.list;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements RequestListener<Drawable> {
    public final /* synthetic */ Function1<Drawable, Unit> a;

    /* JADX WARN: Multi-variable type inference failed */
    public e(Function1<? super Drawable, Unit> function1) {
        this.a = function1;
    }

    @Override // com.bumptech.glide.request.RequestListener
    public final boolean onLoadFailed(GlideException glideException, Object obj, Target<Drawable> target, boolean z) {
        this.a.invoke(null);
        return false;
    }

    @Override // com.bumptech.glide.request.RequestListener
    public final boolean onResourceReady(Drawable drawable, Object obj, Target<Drawable> target, DataSource dataSource, boolean z) {
        this.a.invoke(drawable);
        return false;
    }
}
