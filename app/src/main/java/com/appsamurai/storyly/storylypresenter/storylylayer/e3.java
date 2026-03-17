package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e3 implements RequestListener<Drawable> {
    public final /* synthetic */ d3 a;

    public e3(d3 d3Var) {
        this.a = d3Var;
    }

    public static final void a(d3 d3Var) {
        Intrinsics.checkNotNullParameter(d3Var, "");
        d3Var.getOnLayerLoadFail$storyly_release().invoke();
    }

    @Override // com.bumptech.glide.request.RequestListener
    public final boolean onLoadFailed(GlideException glideException, Object obj, Target<Drawable> target, boolean z) {
        Handler handler = new Handler(Looper.getMainLooper());
        final d3 d3Var = this.a;
        handler.post(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.e3$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                e3.a(d3Var);
            }
        });
        return false;
    }

    @Override // com.bumptech.glide.request.RequestListener
    public final boolean onResourceReady(Drawable drawable, Object obj, Target<Drawable> target, DataSource dataSource, boolean z) {
        this.a.getOnImageReady$storyly_release().invoke();
        return false;
    }
}
