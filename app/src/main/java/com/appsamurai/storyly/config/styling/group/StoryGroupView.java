package com.appsamurai.storyly.config.styling.group;

import android.content.Context;
import android.widget.FrameLayout;
import com.appsamurai.storyly.StoryGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lcom/appsamurai/storyly/config/styling/group/StoryGroupView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/appsamurai/storyly/StoryGroup;", "storyGroup", "", "populateView", "(Lcom/appsamurai/storyly/StoryGroup;)V"}, k = 1, mv = {1, 5, 1})
public abstract class StoryGroupView extends FrameLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryGroupView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public abstract void populateView(StoryGroup storyGroup);
}
