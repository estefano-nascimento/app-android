package com.xpinc.soma.cards.account.sm;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.cards.databinding.SomaCardAccountSmSkeletonBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lcom/xpinc/soma/cards/account/sm/SomaCardAccountSMSkeleton;", "Lcom/facebook/shimmer/ShimmerFrameLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "IsEnabledMessageCompanion", "I", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardAccountSMSkeleton extends ShimmerFrameLayout {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int FlutterError;

    public /* synthetic */ SomaCardAccountSMSkeleton(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.IsEnabledMessageCompanion : i, (i3 & 8) != 0 ? R.style.ColorUtils : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaCardAccountSMSkeleton(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        int dimension = (int) getResources().getDimension(R.dimen.ColorUtilsCompanion);
        this.FlutterError = dimension;
        SomaCardAccountSmSkeletonBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
        startShimmer();
        setContentDescription(context.getString(R.string.IsEnabledMessage));
        setPadding(dimension, dimension, dimension, dimension);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardAccountSMSkeleton(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardAccountSMSkeleton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardAccountSMSkeleton(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
