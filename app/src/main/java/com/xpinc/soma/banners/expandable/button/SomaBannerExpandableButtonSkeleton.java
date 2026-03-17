package com.xpinc.soma.banners.expandable.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.banners.R;
import com.xpinc.soma.banners.databinding.SomaBannerExpandableButtonSkeletonBinding;
import com.xpinc.soma.banners.expandable.SomaBannerExpandable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lcom/xpinc/soma/banners/expandable/button/SomaBannerExpandableButtonSkeleton;", "Lcom/facebook/shimmer/ShimmerFrameLayout;", "Lcom/xpinc/soma/banners/expandable/SomaBannerExpandable;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroidx/constraintlayout/motion/widget/MotionLayout;", "ColorUtils", "()Landroidx/constraintlayout/motion/widget/MotionLayout;", "IsEnabledMessage", "Lcom/xpinc/soma/banners/databinding/SomaBannerExpandableButtonSkeletonBinding;", "IsEnabledMessageCompanion", "Lcom/xpinc/soma/banners/databinding/SomaBannerExpandableButtonSkeletonBinding;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBannerExpandableButtonSkeleton extends ShimmerFrameLayout implements SomaBannerExpandable {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SomaBannerExpandableButtonSkeletonBinding ColorUtilsCompanion;

    @Override // com.xpinc.soma.banners.expandable.SomaBannerExpandable
    public final void IsEnabledMessage(boolean z) {
        SomaBannerExpandable.DefaultImpls.IsEnabledMessage(this, z);
    }

    public /* synthetic */ SomaBannerExpandableButtonSkeleton(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.IsEnabledMessage : i, (i3 & 8) != 0 ? R.style.ColorUtilsCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaBannerExpandableButtonSkeleton(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaBannerExpandableButtonSkeletonBinding somaBannerExpandableButtonSkeletonBindingColorUtilsCompanion = SomaBannerExpandableButtonSkeletonBinding.ColorUtilsCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaBannerExpandableButtonSkeletonBindingColorUtilsCompanion, "");
        this.ColorUtilsCompanion = somaBannerExpandableButtonSkeletonBindingColorUtilsCompanion;
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IMediaControllerCallbackDefault, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        somaBannerExpandableButtonSkeletonBindingColorUtilsCompanion.FlutterError.setCardBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallbackStubProxy, 0));
        somaBannerExpandableButtonSkeletonBindingColorUtilsCompanion.Messages_gKt.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallback_Parcel, 0));
        somaBannerExpandableButtonSkeletonBindingColorUtilsCompanion.IsEnabledMessage.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallback_Parcel, 0));
        somaBannerExpandableButtonSkeletonBindingColorUtilsCompanion.WakelockPlusApi.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallback_Parcel, 0));
        somaBannerExpandableButtonSkeletonBindingColorUtilsCompanion.ColorUtils.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallback_Parcel, 0));
        somaBannerExpandableButtonSkeletonBindingColorUtilsCompanion.WakelockPlusApiCompanion.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallback_Parcel, 0));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.xpinc.soma.banners.expandable.SomaBannerExpandable
    public final MotionLayout ColorUtils() {
        MotionLayout motionLayout = this.ColorUtilsCompanion.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(motionLayout, "");
        return motionLayout;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBannerExpandableButtonSkeleton(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBannerExpandableButtonSkeleton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBannerExpandableButtonSkeleton(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
