package com.xpinc.soma.tablayout;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.accessibility.AccessibilityNodeInfo;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.android.material.tabs.TabLayout;
import com.xpinc.soma.analytics.SomaAnalyticsAction;
import com.xpinc.soma.analytics.SomaAnalyticsManager;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lcom/xpinc/soma/tablayout/SomaTabLayout;", "Lcom/google/android/material/tabs/TabLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/view/accessibility/AccessibilityNodeInfo;", "", "onInitializeAccessibilityNodeInfo", "(Landroid/view/accessibility/AccessibilityNodeInfo;)V", "", "IsEnabledMessage", "Z", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaTabLayout extends TabLayout {
    private boolean IsEnabledMessage;

    public /* synthetic */ SomaTabLayout(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.IsEnabledMessageCompanion : i, (i3 & 8) != 0 ? R.style.ColorUtils : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaTabLayout(final Context context, AttributeSet attributeSet, int i, int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessage = true;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.RatingCompat1, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.IsEnabledMessage = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaMetadataCompatBuilder, true);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.xpinc.soma.tablayout.SomaTabLayout.2
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void onTabReselected(TabLayout.Tab p0) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void onTabUnselected(TabLayout.Tab p0) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void onTabSelected(TabLayout.Tab p0) {
                if (SomaTabLayout.this.IsEnabledMessage) {
                    SomaAnalyticsManager.Companion companion = SomaAnalyticsManager.INSTANCE;
                    SomaAnalyticsManager.Companion.FlutterError(context, "tab_layout", TtmlNode.RUBY_BASE, SomaAnalyticsAction.IsEnabledMessageCompanion, String.valueOf(p0 != null ? p0.getText() : null));
                }
            }
        });
    }

    @Override // com.google.android.material.tabs.TabLayout, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        super.onInitializeAccessibilityNodeInfo(p0);
        Iterator<Integer> it = RangesKt.until(0, getTabCount()).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            TabLayout.Tab tabAt = getTabAt(iNextInt);
            if (tabAt != null) {
                Resources resources = getResources();
                int i = R.plurals.ColorUtils;
                int i2 = iNextInt + 1;
                Object[] objArr = new Object[3];
                CharSequence text = tabAt.getText();
                if (text == null) {
                }
                objArr[0] = text;
                objArr[1] = Integer.valueOf(i2);
                objArr[2] = Integer.valueOf(getTabCount());
                tabAt.setContentDescription(resources.getQuantityString(i, i2, objArr));
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaTabLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaTabLayout(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
