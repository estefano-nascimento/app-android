package com.appsamurai.storyly.storylylist;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.appsamurai.storyly.config.StorylyConfig;
import com.appsamurai.storyly.config.styling.group.StoryGroupView;
import com.appsamurai.storyly.config.styling.group.StoryGroupViewFactory;
import com.appsamurai.storyly.data.i0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
public final class b0 extends FrameLayout {
    public static final /* synthetic */ KProperty<Object>[] e = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(b0.class, "storylyGroupItem", "getStorylyGroupItem()Lcom/appsamurai/storyly/data/StorylyGroupItem;", 0))};
    public final StorylyConfig a;
    public final j b;
    public StoryGroupView c;
    public final ReadWriteProperty d;

    public static final class b extends ObservableProperty<i0> {
        public final /* synthetic */ b0 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Object obj, b0 b0Var) {
            super(null);
            this.a = b0Var;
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
    public b0(Context context, AttributeSet attributeSet, int i, StorylyConfig storylyConfig, j jVar) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(storylyConfig, "");
        Intrinsics.checkNotNullParameter(jVar, "");
        this.a = storylyConfig;
        this.b = jVar;
        Delegates delegates = Delegates.INSTANCE;
        this.d = new b(null, this);
        StoryGroupViewFactory groupViewFactory$storyly_release = storylyConfig.getGroup().getGroupViewFactory$storyly_release();
        if (groupViewFactory$storyly_release == null) {
            groupViewFactory$storyly_release = a.$EnumSwitchMapping$0[jVar.d().ordinal()] == 1 ? new i(context, jVar) : new d(context, jVar);
        }
        StoryGroupView storyGroupViewCreateView = groupViewFactory$storyly_release.createView();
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

    public final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[l.values().length];
            iArr[1] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final j getSetting() {
        return this.b;
    }

    public final StorylyConfig getConfig() {
        return this.a;
    }
}
