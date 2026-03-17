package com.appsamurai.storyly.verticalfeed.reelslist;

import com.appsamurai.storyly.data.i0;
import com.appsamurai.storyly.exoplayer2.common.video.VideoSize;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class l extends Lambda implements Function2<i0, VideoSize, Unit> {
    public final /* synthetic */ ReelsListRecyclerView a;

    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(i0 i0Var, VideoSize videoSize) {
        VideoSize videoSize2 = videoSize;
        a aVarA = ReelsListRecyclerView.a(this.a, i0Var);
        if (aVarA != null) {
            aVarA.a(videoSize2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(ReelsListRecyclerView reelsListRecyclerView) {
        super(2);
        this.a = reelsListRecyclerView;
    }
}
