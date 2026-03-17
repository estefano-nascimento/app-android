package com.xpinc.soma.shortcuts.lg;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.shortcuts.R;
import com.xpinc.soma.shortcuts.databinding.SomaShortcutLgSkeletonBinding;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.AttrExtensionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lcom/xpinc/soma/shortcuts/lg/SomaShortcutLGSkeleton;", "Lcom/facebook/shimmer/ShimmerFrameLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/xpinc/soma/shortcuts/databinding/SomaShortcutLgSkeletonBinding;", "FlutterError", "Lcom/xpinc/soma/shortcuts/databinding/SomaShortcutLgSkeletonBinding;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaShortcutLGSkeleton extends ShimmerFrameLayout {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private SomaShortcutLgSkeletonBinding ColorUtils;

    public /* synthetic */ SomaShortcutLGSkeleton(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? R.style.FlutterError : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaShortcutLGSkeleton(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaShortcutLgSkeletonBinding somaShortcutLgSkeletonBindingFlutterError = SomaShortcutLgSkeletonBinding.FlutterError(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaShortcutLgSkeletonBindingFlutterError, "");
        this.ColorUtils = somaShortcutLgSkeletonBindingFlutterError;
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaControllerCompatCallbackStubCompat, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.ColorUtils.ColorUtils.getLayoutParams().height = AttrExtensionKt.ColorUtilsCompanion(typedArrayObtainStyledAttributes, R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraBinderRequestResultReceiver);
        int iIsEnabledMessage = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaControllerCompatTransportControls);
        SomaTextView somaTextView = this.ColorUtils.ColorUtils;
        if (somaTextView != null) {
            somaTextView.setBackgroundColor(iIsEnabledMessage);
        }
        CardView cardView = this.ColorUtils.IsEnabledMessageCompanion;
        if (cardView != null) {
            cardView.setCardBackgroundColor(iIsEnabledMessage);
        }
        CardView cardView2 = this.ColorUtils.IsEnabledMessageCompanion;
        if (cardView2 != null) {
            cardView2.setRadius(AttrExtensionKt.IsEnabledMessageCompanion(typedArrayObtainStyledAttributes, R.styleable.MediaControllerCompatMediaControllerImpl));
        }
        int iColorUtilsCompanion = AttrExtensionKt.ColorUtilsCompanion(typedArrayObtainStyledAttributes, R.styleable.MediaControllerCompatMediaControllerImplApi21);
        this.ColorUtils.IsEnabledMessageCompanion.getLayoutParams().width = iColorUtilsCompanion;
        this.ColorUtils.IsEnabledMessageCompanion.getLayoutParams().height = iColorUtilsCompanion;
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaShortcutLGSkeleton(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaShortcutLGSkeleton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaShortcutLGSkeleton(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
