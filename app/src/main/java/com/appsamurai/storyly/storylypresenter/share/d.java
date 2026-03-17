package com.appsamurai.storyly.storylypresenter.share;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.ShareType;
import com.appsamurai.storyly.StoryType;
import com.appsamurai.storyly.StorylyLayoutDirection;
import com.appsamurai.storyly.config.StorylyShareConfig;
import com.appsamurai.storyly.databinding.q;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.storylypresenter.share.d;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends BottomSheetDialog {
    public final ShareType a;
    public final StoryType b;
    public final StorylyShareConfig c;
    public final com.appsamurai.storyly.localization.a d;
    public q e;
    public com.appsamurai.storyly.storylypresenter.share.a f;
    public Function1<? super c, Unit> g;
    public boolean h;

    public static final class a extends Lambda implements Function0<Unit> {
        public final void a() {
            Handler handler = new Handler(Looper.getMainLooper());
            final d dVar = d.this;
            handler.postDelayed(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.share.d$a$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    d.a.a(dVar);
                }
            }, 600L);
        }

        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }

        public static final void a(d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "");
            dVar.dismiss();
        }

        public a() {
            super(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ShareType shareType, StoryType storyType, Context context, StorylyShareConfig storylyShareConfig, StorylyLayoutDirection storylyLayoutDirection, com.appsamurai.storyly.localization.a aVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(storylyShareConfig, "");
        Intrinsics.checkNotNullParameter(storylyLayoutDirection, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        this.a = shareType;
        this.b = storyType;
        this.c = storylyShareConfig;
        this.d = aVar;
        q qVarA = q.a(LayoutInflater.from(getContext()));
        Intrinsics.checkNotNullExpressionValue(qVarA, "");
        this.e = qVarA;
        this.f = new com.appsamurai.storyly.storylypresenter.share.a();
        this.h = true;
        setContentView(this.e.a());
        this.e.k.setText(aVar.a(R.string.st_share_sheet_title_text, (2 & 2) != 0 ? new Object[0] : null));
        this.e.j.setText(aVar.a(R.string.st_share_sheet_screenshot_via, (2 & 2) != 0 ? new Object[0] : null));
        this.e.h.setText(aVar.a(R.string.st_share_sheet_link_via, (2 & 2) != 0 ? new Object[0] : null));
        this.e.d.setText(aVar.a(R.string.st_share_sheet_copy_text, (2 & 2) != 0 ? new Object[0] : null));
        this.e.a().setLayoutDirection(storylyLayoutDirection.getLayoutDirection$storyly_release());
    }

    public static final void a(d dVar, View view) {
        Intrinsics.checkNotNullParameter(dVar, "");
        Function1<? super c, Unit> function1 = dVar.g;
        if (function1 != null) {
            function1.invoke(c.CopyLink);
        }
        a aVar = dVar.new a();
        TextView textView = dVar.e.d;
        Intrinsics.checkNotNullExpressionValue(textView, "");
        a(dVar, textView, 300L, 0, new f(textView, dVar, 300L, aVar), 4);
        ImageView imageView = dVar.e.b;
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        a(dVar, imageView, 300L, 0, new g(imageView, dVar, 300L), 4);
    }

    public static final void b(d dVar, View view) {
        Intrinsics.checkNotNullParameter(dVar, "");
        Function1<? super c, Unit> function1 = dVar.g;
        if (function1 != null) {
            function1.invoke(c.ShareLinkVia);
        }
        dVar.dismiss();
    }

    public static final void c(d dVar, View view) {
        Intrinsics.checkNotNullParameter(dVar, "");
        Function1<? super c, Unit> function1 = dVar.g;
        if (function1 != null) {
            function1.invoke(c.ShareScreenshotVia);
        }
        dVar.dismiss();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ArrayList arrayList = new ArrayList();
        if (a(com.appsamurai.storyly.util.share.b.a("com.instagram.android", null, 2)) && Build.VERSION.SDK_INT >= 29 && this.c.getFacebookAppID$storyly_release() != null && !CollectionsKt.contains(CollectionsKt.listOf((Object[]) new StoryType[]{StoryType.LongVideo, StoryType.Live}), this.b)) {
            arrayList.add(new com.appsamurai.storyly.storylypresenter.share.b(R.drawable.st_insta_stories, "Instagram Stories", c.InstagramStories));
        }
        if (a(com.appsamurai.storyly.util.share.b.a("com.instagram.android", null, 2)) && this.a == ShareType.Link) {
            arrayList.add(new com.appsamurai.storyly.storylypresenter.share.b(R.drawable.st_insta_direct, "Instagram Direct", c.InstagramDirect));
        }
        if (a(com.appsamurai.storyly.util.share.b.a("com.whatsapp", null, 2)) && this.a == ShareType.Link) {
            arrayList.add(new com.appsamurai.storyly.storylypresenter.share.b(R.drawable.st_whatsapp, "WhatsApp", c.WhatsApp));
        }
        if (a(com.appsamurai.storyly.util.share.b.a("com.twitter.android", null, 2)) && this.a == ShareType.Link) {
            arrayList.add(new com.appsamurai.storyly.storylypresenter.share.b(R.drawable.st_x, CoreConstants.Wrapper.Type.XAMARIN, c.X));
        }
        if (a(com.appsamurai.storyly.util.share.b.a("com.facebook.katana", null, 2)) && this.a == ShareType.Link) {
            arrayList.add(new com.appsamurai.storyly.storylypresenter.share.b(R.drawable.st_facebook, "Facebook", c.Facebook));
        }
        TextView textView = this.e.k;
        Intrinsics.checkNotNullExpressionValue(textView, "");
        textView.setVisibility(this.h ? 0 : 8);
        StoryType storyType = StoryType.Video;
        StoryType storyType2 = StoryType.LongVideo;
        StoryType storyType3 = StoryType.Live;
        if (CollectionsKt.contains(CollectionsKt.listOf((Object[]) new StoryType[]{storyType, storyType2, storyType3}), this.b) || Build.VERSION.SDK_INT < 29) {
            this.e.i.setVisibility(8);
            LinearLayout linearLayout = this.e.g;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "");
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(0, 24, 0, 0);
            linearLayout.setLayoutParams(marginLayoutParams);
        }
        ShareType shareType = this.a;
        ShareType shareType2 = ShareType.Screenshot;
        if (shareType == shareType2) {
            this.e.c.setVisibility(8);
            this.e.g.setVisibility(8);
        }
        if ((CollectionsKt.contains(CollectionsKt.listOf((Object[]) new StoryType[]{storyType, storyType2, storyType3}), this.b) && this.a == shareType2) || arrayList.isEmpty()) {
            this.e.e.setVisibility(8);
        }
        if (arrayList.isEmpty()) {
            this.e.f.setVisibility(8);
        }
        this.e.c.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.share.d$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.m650instrumented$0$onAttachedToWindow$V(this.f$0, view);
            }
        });
        this.e.g.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.share.d$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.m651instrumented$1$onAttachedToWindow$V(this.f$0, view);
            }
        });
        this.e.i.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.share.d$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.m652instrumented$2$onAttachedToWindow$V(this.f$0, view);
            }
        });
        RecyclerView recyclerView = this.e.f;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setAdapter(this.f);
        this.f.b = new b();
        com.appsamurai.storyly.storylypresenter.share.a aVar = this.f;
        Intrinsics.checkNotNullParameter(arrayList, "");
        aVar.a = arrayList;
        aVar.notifyDataSetChanged();
    }

    public final boolean a(Intent intent) {
        ActivityInfo activityInfoResolveActivityInfo = intent.resolveActivityInfo(getContext().getPackageManager(), C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if (activityInfoResolveActivityInfo == null) {
            return false;
        }
        return activityInfoResolveActivityInfo.exported;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void a(d dVar, View view, long j, int i, Function0 function0, int i2) {
        if ((i2 & 2) != 0) {
            j = 300;
        }
        long j2 = j;
        if ((i2 & 4) != 0) {
            i = 4;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            function0 = null;
        }
        dVar.a(view, j2, i3, function0);
    }

    public final void a(final View view, long j, final int i, final Function0<Unit> function0) {
        view.animate().alpha(0.0f).setDuration(j).withEndAction(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.share.d$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                d.a(view, i, function0);
            }
        });
    }

    public static final void a(View view, int i, Function0 function0) {
        Intrinsics.checkNotNullParameter(view, "");
        view.setVisibility(i);
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void a(View view, long j, final Function0<Unit> function0) {
        view.setAlpha(0.0f);
        view.setVisibility(0);
        view.animate().alpha(1.0f).setDuration(j).withEndAction(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.share.d$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                d.a(function0);
            }
        });
    }

    public static final void a(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$2$onAttachedToWindow$--V, reason: not valid java name */
    public static /* synthetic */ void m652instrumented$2$onAttachedToWindow$V(d dVar, View view) {
        Callback.onClick_enter(view);
        try {
            c(dVar, view);
        } finally {
            Callback.onClick_exit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$1$onAttachedToWindow$--V, reason: not valid java name */
    public static /* synthetic */ void m651instrumented$1$onAttachedToWindow$V(d dVar, View view) {
        Callback.onClick_enter(view);
        try {
            b(dVar, view);
        } finally {
            Callback.onClick_exit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$onAttachedToWindow$--V, reason: not valid java name */
    public static /* synthetic */ void m650instrumented$0$onAttachedToWindow$V(d dVar, View view) {
        Callback.onClick_enter(view);
        try {
            a(dVar, view);
        } finally {
            Callback.onClick_exit();
        }
    }

    public static final class b extends Lambda implements Function1<com.appsamurai.storyly.storylypresenter.share.b, Unit> {
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(com.appsamurai.storyly.storylypresenter.share.b bVar) {
            com.appsamurai.storyly.storylypresenter.share.b bVar2 = bVar;
            Intrinsics.checkNotNullParameter(bVar2, "");
            Function1<? super c, Unit> function1 = d.this.g;
            if (function1 != null) {
                function1.invoke(bVar2.c);
            }
            d.this.dismiss();
            return Unit.INSTANCE;
        }

        public b() {
            super(1);
        }
    }
}
