package com.appsamurai.storyly.storylypresenter.share;

import android.graphics.Color;
import android.widget.TextView;
import com.appsamurai.storyly.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends Lambda implements Function0<Unit> {
    public final /* synthetic */ TextView a;
    public final /* synthetic */ d b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Function0<Unit> d;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        this.a.setText(this.b.d.a(R.string.st_share_sheet_copied_text, (2 & 2) != 0 ? new Object[0] : null));
        this.a.setTextColor(Color.parseColor("#01EA85"));
        d dVar = this.b;
        TextView textView = this.a;
        Intrinsics.checkNotNullExpressionValue(textView, "");
        dVar.a(textView, this.c, new e(this.d));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(TextView textView, d dVar, long j, Function0<Unit> function0) {
        super(0);
        this.a = textView;
        this.b = dVar;
        this.c = j;
        this.d = function0;
    }
}
