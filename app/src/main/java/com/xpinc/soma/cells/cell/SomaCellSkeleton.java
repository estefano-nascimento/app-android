package com.xpinc.soma.cells.cell;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.cells.R;
import com.xpinc.soma.cells.databinding.SomaCellSkeletonBinding;
import com.xpinc.soma.utils.AttrExtensionKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0015\u0010\u000e\u001a\u00020\u00108CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0011\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R*\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c"}, d2 = {"Lcom/xpinc/soma/cells/cell/SomaCellSkeleton;", "Lcom/facebook/shimmer/ShimmerFrameLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/view/View;", "Landroid/graphics/drawable/Drawable;", "", "FlutterError", "(Landroid/view/View;ILandroid/graphics/drawable/Drawable;)V", "Lcom/xpinc/soma/cells/databinding/SomaCellSkeletonBinding;", "ColorUtilsCompanion", "Lkotlin/Lazy;", "ColorUtils", "I", "Lcom/xpinc/soma/cells/cell/SomaCellSkeletonVO;", "value", "somaCellSkeletonVO", "Lcom/xpinc/soma/cells/cell/SomaCellSkeletonVO;", "getSomaCellSkeletonVO", "()Lcom/xpinc/soma/cells/cell/SomaCellSkeletonVO;", "setSomaCellSkeletonVO", "(Lcom/xpinc/soma/cells/cell/SomaCellSkeletonVO;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCellSkeleton extends ShimmerFrameLayout {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy FlutterError;
    private SomaCellSkeletonVO somaCellSkeletonVO;

    public /* synthetic */ SomaCellSkeleton(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.IsEnabledMessage : i, (i3 & 8) != 0 ? R.style.FlutterError : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaCellSkeleton(final Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.cells.cell.SomaCellSkeleton$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaCellSkeleton.IsEnabledMessage(context, this);
            }
        });
        this.FlutterError = lazy;
        this.somaCellSkeletonVO = new SomaCellSkeletonVO(null, 1, null);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IMediaSession, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        ((SomaCellSkeletonBinding) lazy.getValue()).FlutterError.setBackgroundColor(AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.PlaybackStateCompatMediaKeyAction));
        this.ColorUtilsCompanion = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.PlaybackStateCompatState);
        setSomaCellSkeletonVO(SomaCellSkeletonVO.IsEnabledMessage(SomaCellSkeletonType.values()[AttrExtensionKt.ColorUtils(typedArrayObtainStyledAttributes, R.styleable.IResultReceiver, SomaCellSkeletonType.FlutterError.ordinal())]));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void FlutterError(View p0, int p1, Drawable p2) {
        ViewGroup.LayoutParams layoutParams = p0.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = p1;
            layoutParams.width = p1;
            p0.setLayoutParams(layoutParams);
        }
        if (p2 != null) {
            p2.setTint(this.ColorUtilsCompanion);
        }
        p0.setBackground(p2);
    }

    public static /* synthetic */ SomaCellSkeletonBinding IsEnabledMessage(Context context, SomaCellSkeleton somaCellSkeleton) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(somaCellSkeleton, "");
        return SomaCellSkeletonBinding.IsEnabledMessage(LayoutInflater.from(context), somaCellSkeleton);
    }

    public final void setSomaCellSkeletonVO(SomaCellSkeletonVO somaCellSkeletonVO) {
        Intrinsics.checkNotNullParameter(somaCellSkeletonVO, "");
        this.somaCellSkeletonVO = somaCellSkeletonVO;
        SomaCellSkeletonBinding somaCellSkeletonBinding = (SomaCellSkeletonBinding) this.FlutterError.getValue();
        int i = WhenMappings.$EnumSwitchMapping$0[this.somaCellSkeletonVO.ColorUtils.ordinal()];
        if (i == 1) {
            View view = somaCellSkeletonBinding.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(view, "");
            ViewExtentionKt.IsEnabledMessageCompanion(view);
            return;
        }
        if (i == 2) {
            View view2 = somaCellSkeletonBinding.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(view2, "");
            ViewExtentionKt.FlutterError(view2);
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.IsEnabledMessageCompanion);
            Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.IsEnabledMessageCompanion);
            View view3 = somaCellSkeletonBinding.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(view3, "");
            FlutterError(view3, dimensionPixelSize, drawable);
            return;
        }
        if (i == 3) {
            View view4 = somaCellSkeletonBinding.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(view4, "");
            ViewExtentionKt.FlutterError(view4);
            int dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(R.dimen.FlutterError);
            Drawable drawable2 = ContextCompat.getDrawable(getContext(), R.drawable.IsEnabledMessageCompanion);
            View view5 = somaCellSkeletonBinding.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(view5, "");
            FlutterError(view5, dimensionPixelSize2, drawable2);
            return;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        View view6 = somaCellSkeletonBinding.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(view6, "");
        ViewExtentionKt.FlutterError(view6);
        int dimensionPixelSize3 = getContext().getResources().getDimensionPixelSize(R.dimen.Messages_gKt);
        Drawable drawable3 = ContextCompat.getDrawable(getContext(), R.drawable.WakelockPlusApiCompanion);
        View view7 = somaCellSkeletonBinding.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(view7, "");
        FlutterError(view7, dimensionPixelSize3, drawable3);
    }

    public final SomaCellSkeletonVO getSomaCellSkeletonVO() {
        return this.somaCellSkeletonVO;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCellSkeleton(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCellSkeleton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SomaCellSkeletonType.values().length];
            try {
                iArr[SomaCellSkeletonType.IsEnabledMessageCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SomaCellSkeletonType.FlutterError.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SomaCellSkeletonType.ColorUtilsCompanion.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SomaCellSkeletonType.ColorUtils.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCellSkeleton(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
