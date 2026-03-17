package com.appsamurai.storyly.storylypresenter.product.variant;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.appsamurai.storyly.config.STRConfig;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends RecyclerView.Adapter<a> {
    public final STRConfig a;
    public String b;
    public int c;

    public static final class a extends RecyclerView.ViewHolder {
        public final TextView a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "");
            this.a = (TextView) view;
        }
    }

    public c(STRConfig sTRConfig) {
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        this.a = sTRConfig;
        this.b = "";
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        Intrinsics.checkNotNullParameter(aVar, "");
        String str = this.b;
        Intrinsics.checkNotNullParameter(str, "");
        TextView textView = aVar.a;
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "");
        TextView textView = new TextView(viewGroup.getContext());
        textView.setTextSize(0, (float) (((double) this.c) * 0.35d));
        textView.setGravity(17);
        textView.setAllCaps(true);
        textView.setTypeface(this.a.getStory().getInteractiveTypeface$storyly_release());
        int i2 = this.c;
        Class cls = Integer.TYPE;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, Integer.valueOf(i2));
        Intrinsics.checkNotNullExpressionValue(layoutParams, "");
        Unit unit = Unit.INSTANCE;
        textView.setLayoutParams(layoutParams);
        return new a(textView);
    }
}
