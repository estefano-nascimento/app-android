package com.appsamurai.storyly.storylypresenter.sponsored;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.data.a0;
import com.appsamurai.storyly.databinding.s;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends BottomSheetDialog {
    public final STRConfig a;
    public final a0 b;
    public s c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, STRConfig sTRConfig, a0 a0Var) {
        super(context, R.style.StorylySponsoredSheetTheme);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        Intrinsics.checkNotNullParameter(a0Var, "");
        this.a = sTRConfig;
        this.b = a0Var;
        s sVarA = s.a(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(sVarA, "");
        this.c = sVarA;
        setContentView(sVarA.a());
        a();
    }

    public final void a() {
        s sVar = this.c;
        sVar.d.setTypeface(this.a.getStory().getInteractiveTypeface$storyly_release());
        sVar.d.setText(this.b.a);
        sVar.c.setTypeface(this.a.getStory().getInteractiveTypeface$storyly_release());
        sVar.c.setText(this.b.b);
        sVar.b.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.sponsored.a$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.m654instrumented$0$a$V(this.f$0, view);
            }
        });
    }

    public static final void a(a aVar, View view) {
        Intrinsics.checkNotNullParameter(aVar, "");
        aVar.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$a$--V, reason: not valid java name */
    public static /* synthetic */ void m654instrumented$0$a$V(a aVar, View view) {
        Callback.onClick_enter(view);
        try {
            a(aVar, view);
        } finally {
            Callback.onClick_exit();
        }
    }
}
