package br.com.xpinc.soma.assetcard.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import br.com.xpinc.soma.assetcard.R;
import br.com.xpinc.soma.assetcard.databinding.SomaAssetCardSkeletonViewBinding;
import com.facebook.shimmer.ShimmerFrameLayout;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u0000  2\u00020\u0001:\u0001 B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R*\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00068\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/SomaAssetCardSkeletonView;", "Lcom/facebook/shimmer/ShimmerFrameLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "FlutterError", "()V", "Lbr/com/xpinc/soma/assetcard/databinding/SomaAssetCardSkeletonViewBinding;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/soma/assetcard/databinding/SomaAssetCardSkeletonViewBinding;", "ColorUtils", "value", "padding", "I", "getPadding", "()I", "setPadding", "(I)V", "", "shouldShowIcons", "Z", "getShouldShowIcons", "()Z", "setShouldShowIcons", "(Z)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaAssetCardSkeletonView extends ShimmerFrameLayout {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static final Companion Companion = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SomaAssetCardSkeletonViewBinding ColorUtils;
    private int padding;
    private boolean shouldShowIcons;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaAssetCardSkeletonView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        attributeSet = (i3 & 2) != 0 ? null : attributeSet;
        if ((i3 & 4) != 0) {
            int i4 = FlutterError + 117;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            i = R.attr.FlutterError;
            int i6 = 2 % 2;
        }
        if ((i3 & 8) != 0) {
            int i7 = FlutterError + 77;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 != 0) {
                i2 = R.style.FlutterError;
                int i8 = 68 / 0;
            } else {
                i2 = R.style.FlutterError;
            }
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaAssetCardSkeletonView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaAssetCardSkeletonViewBinding somaAssetCardSkeletonViewBindingIsEnabledMessageCompanion = SomaAssetCardSkeletonViewBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaAssetCardSkeletonViewBindingIsEnabledMessageCompanion, "");
        this.ColorUtils = somaAssetCardSkeletonViewBindingIsEnabledMessageCompanion;
        FlutterError();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraCallback, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setPadding((int) typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatTransportControls, 0.0f));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void FlutterError() {
        int i = 2 % 2;
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        int i2 = FlutterError + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/SomaAssetCardSkeletonView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setPadding(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 123;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.padding = i;
        View root = this.ColorUtils.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
        if (layoutParams == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        int i5 = FlutterError + 27;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            setPadding(i, i, i, i);
            root.setLayoutParams(layoutParams);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        setPadding(i, i, i, i);
        root.setLayoutParams(layoutParams);
        int i6 = IsEnabledMessage + 69;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setShouldShowIcons(boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.shouldShowIcons = z;
        SomaAssetCardSkeletonViewBinding somaAssetCardSkeletonViewBinding = this.ColorUtils;
        View view = somaAssetCardSkeletonViewBinding.ToggleMessage;
        Intrinsics.checkNotNullExpressionValue(view, "");
        int i4 = 0;
        view.setVisibility(z ? 0 : 8);
        View view2 = somaAssetCardSkeletonViewBinding.WakelockPlusApiCompanioncodec2;
        Intrinsics.checkNotNullExpressionValue(view2, "");
        if (!z) {
            int i5 = FlutterError + 61;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            i4 = 8;
        }
        view2.setVisibility(i4);
    }

    public final boolean getShouldShowIcons() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.shouldShowIcons;
        int i5 = i3 + 17;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getPadding() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 31;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.padding;
        int i6 = i2 + 99;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetCardSkeletonView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetCardSkeletonView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetCardSkeletonView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = ColorUtils + 73;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 46 / 0;
        }
    }
}
