package com.appsamurai.storyly.util.ui;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends com.appsamurai.storyly.external.a {
    public final View a;
    public final Handler b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(View view, Context context) {
        super(context, null, 0, 6);
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(context, "");
        this.a = view;
        this.b = new Handler(context.getMainLooper());
    }

    public static final void a(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "");
        eVar.a.setVisibility(0);
    }

    @Override // com.appsamurai.storyly.external.a
    public final void b() {
        this.b.postDelayed(new Runnable() { // from class: com.appsamurai.storyly.util.ui.e$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                e.a(this.f$0);
            }
        }, 500L);
    }

    @Override // com.appsamurai.storyly.external.a
    public final void a() {
        this.b.removeCallbacksAndMessages(null);
        this.a.setVisibility(4);
    }
}
