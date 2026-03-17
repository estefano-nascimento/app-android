package com.appsamurai.storyly.storylypresenter.share;

import android.graphics.Color;
import android.widget.ImageView;
import androidx.appcompat.content.res.AppCompatResources;
import com.appsamurai.storyly.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends Lambda implements Function0<Unit> {
    public final /* synthetic */ ImageView a;
    public final /* synthetic */ d b;
    public final /* synthetic */ long c;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        this.a.setColorFilter(Color.parseColor("#01EA85"));
        ImageView imageView = this.a;
        imageView.setImageDrawable(AppCompatResources.ColorUtilsCompanion(imageView.getContext(), R.drawable.st_copied));
        d dVar = this.b;
        ImageView imageView2 = this.a;
        Intrinsics.checkNotNullExpressionValue(imageView2, "");
        dVar.a(imageView2, this.c, (Function0<Unit>) null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(ImageView imageView, d dVar, long j) {
        super(0);
        this.a = imageView;
        this.b = dVar;
        this.c = j;
    }
}
