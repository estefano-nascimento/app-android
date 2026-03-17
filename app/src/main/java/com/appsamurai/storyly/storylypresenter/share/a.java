package com.appsamurai.storyly.storylypresenter.share;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBindings;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.databinding.r;
import com.appsamurai.storyly.storylypresenter.share.a;
import com.dynatrace.android.callback.Callback;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends RecyclerView.Adapter<C0185a> {
    public List<b> a = CollectionsKt.emptyList();
    public Function1<? super b, Unit> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C0185a c0185a = (C0185a) viewHolder;
        Intrinsics.checkNotNullParameter(c0185a, "");
        b bVar = this.a.get(i);
        Intrinsics.checkNotNullParameter(bVar, "");
        c0185a.a.c.setText(bVar.b);
        c0185a.a.b.setImageDrawable(AppCompatResources.ColorUtilsCompanion(c0185a.itemView.getContext(), bVar.a));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.st_share_list_item, viewGroup, false);
        int i2 = R.id.st_icon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i2);
        if (imageView != null) {
            i2 = R.id.st_title;
            TextView textView = (TextView) ViewBindings.findChildViewById(viewInflate, i2);
            if (textView != null) {
                r rVar = new r((LinearLayout) viewInflate, imageView, textView);
                Intrinsics.checkNotNullExpressionValue(rVar, "");
                return new C0185a(this, rVar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.share.a$a, reason: collision with other inner class name */
    public final class C0185a extends RecyclerView.ViewHolder {
        public final r a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0185a(final a aVar, r rVar) {
            super(rVar.a());
            Intrinsics.checkNotNullParameter(aVar, "");
            Intrinsics.checkNotNullParameter(rVar, "");
            this.a = rVar;
            rVar.a().setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.share.a$a$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.C0185a.m649x949e9e80(aVar, this, view);
                }
            });
        }

        public static final void a(a aVar, C0185a c0185a, View view) {
            Intrinsics.checkNotNullParameter(aVar, "");
            Intrinsics.checkNotNullParameter(c0185a, "");
            Function1<? super b, Unit> function1 = aVar.b;
            if (function1 != null) {
                function1.invoke(aVar.a.get(c0185a.getBindingAdapterPosition()));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: instrumented$0$new$-Lcom-appsamurai-storyly-storylypresenter-share-a-Lcom-appsamurai-storyly-databinding-r--V, reason: not valid java name */
        public static /* synthetic */ void m649x949e9e80(a aVar, C0185a c0185a, View view) {
            Callback.onClick_enter(view);
            try {
                a(aVar, c0185a, view);
            } finally {
                Callback.onClick_exit();
            }
        }
    }
}
