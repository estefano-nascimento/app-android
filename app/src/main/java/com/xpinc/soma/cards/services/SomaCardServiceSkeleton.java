package com.xpinc.soma.cards.services;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.cards.databinding.SomaCardServiceSkeletonBinding;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR.\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0001@AX\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lcom/xpinc/soma/cards/services/SomaCardServiceSkeleton;", "Lcom/facebook/shimmer/ShimmerFrameLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "value", "loadingContentDescription", "Ljava/lang/String;", "getLoadingContentDescription$cards_release", "()Ljava/lang/String;", "setLoadingContentDescription$cards_release", "(Ljava/lang/String;)V", "Lcom/xpinc/soma/cards/databinding/SomaCardServiceSkeletonBinding;", "FlutterError", "Lcom/xpinc/soma/cards/databinding/SomaCardServiceSkeletonBinding;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardServiceSkeleton extends ShimmerFrameLayout {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SomaCardServiceSkeletonBinding IsEnabledMessage;
    private String loadingContentDescription;

    public /* synthetic */ SomaCardServiceSkeleton(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtils : i, (i3 & 8) != 0 ? R.style.WakelockPlusApiCompanionExternalSyntheticLambda0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaCardServiceSkeleton(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, null, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaCardServiceSkeletonBinding somaCardServiceSkeletonBindingIsEnabledMessageCompanion = SomaCardServiceSkeletonBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaCardServiceSkeletonBindingIsEnabledMessageCompanion, "");
        this.IsEnabledMessage = somaCardServiceSkeletonBindingIsEnabledMessageCompanion;
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.getDefaultViewModelCreationExtras, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setLoadingContentDescription$cards_release(typedArrayObtainStyledAttributes.getString(R.styleable.onBackPressed));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setLoadingContentDescription$cards_release(String str) {
        this.loadingContentDescription = str;
        if (str == null) {
            str = getContext().getString(R.string.ToggleMessageCompanion);
            Intrinsics.checkNotNullExpressionValue(str, "");
        }
        View root = this.IsEnabledMessage.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(root, false, false, str, 3);
    }

    /* JADX INFO: renamed from: getLoadingContentDescription$cards_release, reason: from getter */
    public final String getLoadingContentDescription() {
        return this.loadingContentDescription;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardServiceSkeleton(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardServiceSkeleton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardServiceSkeleton(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
