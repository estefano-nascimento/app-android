package com.appsamurai.storyly.verticalfeed.reelslist;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.appsamurai.storyly.config.styling.group.StoryGroupView;
import com.appsamurai.storyly.data.i0;
import com.appsamurai.storyly.verticalfeed.config.StorylyVerticalFeedConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes9.dex */
public final class n extends FrameLayout {
    public static final /* synthetic */ KProperty<Object>[] e = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(n.class, "storylyGroupItem", "getStorylyGroupItem()Lcom/appsamurai/storyly/data/StorylyGroupItem;", 0))};
    public final StorylyVerticalFeedConfig a;
    public final g b;
    public StoryGroupView c;
    public final ReadWriteProperty d;

    public static final class a extends ObservableProperty<i0> {
        public final /* synthetic */ n a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object obj, n nVar) {
            super(null);
            this.a = nVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, i0 i0Var, i0 i0Var2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            StoryGroupView storyGroupView$storyly_release = this.a.getStoryGroupView$storyly_release();
            if (storyGroupView$storyly_release != null) {
                i0 storylyGroupItem = this.a.getStorylyGroupItem();
                storyGroupView$storyly_release.populateView(storylyGroupItem == null ? null : storylyGroupItem.e());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context context, AttributeSet attributeSet, int i, StorylyVerticalFeedConfig storylyVerticalFeedConfig, g gVar) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(storylyVerticalFeedConfig, "");
        Intrinsics.checkNotNullParameter(gVar, "");
        this.a = storylyVerticalFeedConfig;
        this.b = gVar;
        Delegates delegates = Delegates.INSTANCE;
        this.d = new a(null, this);
        StoryGroupView storyGroupViewCreateView = new b(context, gVar).createView();
        this.c = storyGroupViewCreateView;
        addView(storyGroupViewCreateView, new FrameLayout.LayoutParams(-2, -2));
    }

    public final i0 getStorylyGroupItem() {
        return (i0) this.d.getValue(this, e[0]);
    }

    public final void setStorylyGroupItem(i0 i0Var) {
        this.d.setValue(this, e[0], i0Var);
    }

    public final void setStoryGroupView$storyly_release(StoryGroupView storyGroupView) {
        this.c = storyGroupView;
    }

    public final StoryGroupView getStoryGroupView$storyly_release() {
        return this.c;
    }

    public final g getSetting() {
        return this.b;
    }

    public final StorylyVerticalFeedConfig getConfig() {
        return this.a;
    }
}
