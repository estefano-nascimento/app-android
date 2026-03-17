package com.appsamurai.storyly.verticalfeed.reelslist;

import android.content.Context;
import com.appsamurai.storyly.config.styling.group.StoryGroupView;
import com.appsamurai.storyly.config.styling.group.StoryGroupViewFactory;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends StoryGroupViewFactory {
    public final Context a;
    public final g b;

    public b(Context context, g gVar) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(gVar, "");
        this.a = context;
        this.b = gVar;
    }

    @Override // com.appsamurai.storyly.config.styling.group.StoryGroupViewFactory
    public final StoryGroupView createView() {
        return new a(this.a, this.b);
    }
}
