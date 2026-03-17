package com.appsamurai.storyly.storylylist;

import android.content.Context;
import com.appsamurai.storyly.StoryGroup;
import com.appsamurai.storyly.config.styling.group.StoryGroupView;
import com.appsamurai.storyly.data.i0;
import com.appsamurai.storyly.exoplayer2.common.video.VideoSize;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public class o extends StoryGroupView {
    public i0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public void a() {
    }

    public void a(VideoSize videoSize) {
    }

    public boolean a(ExoPlayer exoPlayer) {
        return false;
    }

    public void b() {
    }

    public void c() {
    }

    public void d() {
    }

    public void e() {
    }

    public void f() {
    }

    @Override // com.appsamurai.storyly.config.styling.group.StoryGroupView
    public void populateView(StoryGroup storyGroup) {
    }

    public void setStorylyGroupItem(i0 i0Var) {
        this.a = i0Var;
    }

    public i0 getStorylyGroupItem() {
        return this.a;
    }
}
