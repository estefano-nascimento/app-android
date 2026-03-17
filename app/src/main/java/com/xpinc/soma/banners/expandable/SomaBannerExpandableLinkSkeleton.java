package com.xpinc.soma.banners.expandable;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.banners.R;
import com.xpinc.soma.banners.databinding.SomaBannerExpandableLinkSkeletonBinding;
import com.xpinc.soma.banners.expandable.SomaBannerExpandable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011"}, d2 = {"Lcom/xpinc/soma/banners/expandable/SomaBannerExpandableLinkSkeleton;", "Lcom/facebook/shimmer/ShimmerFrameLayout;", "Lcom/xpinc/soma/banners/expandable/SomaBannerExpandable;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroidx/constraintlayout/motion/widget/MotionLayout;", "ColorUtils", "()Landroidx/constraintlayout/motion/widget/MotionLayout;", "IsEnabledMessage", "Lcom/xpinc/soma/banners/databinding/SomaBannerExpandableLinkSkeletonBinding;", "Lcom/xpinc/soma/banners/databinding/SomaBannerExpandableLinkSkeletonBinding;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBannerExpandableLinkSkeleton extends ShimmerFrameLayout implements SomaBannerExpandable {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SomaBannerExpandableLinkSkeletonBinding FlutterError;

    @Override // com.xpinc.soma.banners.expandable.SomaBannerExpandable
    public final void IsEnabledMessage(boolean z) {
        SomaBannerExpandable.DefaultImpls.IsEnabledMessage(this, z);
    }

    public /* synthetic */ SomaBannerExpandableLinkSkeleton(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? R.style.IsEnabledMessage : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaBannerExpandableLinkSkeleton(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaBannerExpandableLinkSkeletonBinding somaBannerExpandableLinkSkeletonBindingIsEnabledMessageCompanion = SomaBannerExpandableLinkSkeletonBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaBannerExpandableLinkSkeletonBindingIsEnabledMessageCompanion, "");
        this.FlutterError = somaBannerExpandableLinkSkeletonBindingIsEnabledMessageCompanion;
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IMediaSessionDefault, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        somaBannerExpandableLinkSkeletonBindingIsEnabledMessageCompanion.ColorUtils.setCardBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSessionStubProxy, 0));
        somaBannerExpandableLinkSkeletonBindingIsEnabledMessageCompanion.WakelockPlusApiCompanion.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallback, 0));
        somaBannerExpandableLinkSkeletonBindingIsEnabledMessageCompanion.FlutterError.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallback, 0));
        somaBannerExpandableLinkSkeletonBindingIsEnabledMessageCompanion.WakelockPlusApi.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallback, 0));
        somaBannerExpandableLinkSkeletonBindingIsEnabledMessageCompanion.ColorUtilsCompanion.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallback, 0));
        somaBannerExpandableLinkSkeletonBindingIsEnabledMessageCompanion.ToggleMessageCompanion.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallback, 0));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.xpinc.soma.banners.expandable.SomaBannerExpandable
    public final MotionLayout ColorUtils() {
        MotionLayout motionLayout = this.FlutterError.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(motionLayout, "");
        return motionLayout;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBannerExpandableLinkSkeleton(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBannerExpandableLinkSkeleton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBannerExpandableLinkSkeleton(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
