package br.com.xpinc.mobile.soma.cardalert;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.mobile.soma.xpComponents.R;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCardAlertSmSkeletonBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR*\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00068\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/mobile/soma/cardalert/SomaXpCardAlertSMSkeleton;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "value", "background", "I", "getBackground", "()I", "setBackground", "(I)V", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpCardAlertSmSkeletonBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpCardAlertSmSkeletonBinding;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpCardAlertSMSkeleton extends LinearLayout {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ViewSomaXpCardAlertSmSkeletonBinding IsEnabledMessage;
    private int background;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpCardAlertSMSkeleton(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = IsEnabledMessage + 87;
            FlutterError = i4 % 128;
            Object obj = null;
            if (i4 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i5 = 2 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i6 = IsEnabledMessage + 119;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            i = R.attr.ToggleMessageCompanion;
            int i8 = FlutterError + 61;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
        }
        if ((i3 & 8) != 0) {
            int i11 = FlutterError + 85;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
            i2 = R.style.ColorUtilsCompanion;
            int i13 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpCardAlertSMSkeleton(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ViewSomaXpCardAlertSmSkeletonBinding viewSomaXpCardAlertSmSkeletonBindingIsEnabledMessageCompanion = ViewSomaXpCardAlertSmSkeletonBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewSomaXpCardAlertSmSkeletonBindingIsEnabledMessageCompanion, "");
        this.IsEnabledMessage = viewSomaXpCardAlertSmSkeletonBindingIsEnabledMessageCompanion;
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
    }

    public final void setBackground(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 99;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        this.background = i;
        if (i != 0) {
            int i6 = i4 + 23;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            this.IsEnabledMessage.IsEnabledMessageCompanion.getBackground();
            setBackground(ContextCompat.getDrawable(getContext(), i));
        }
    }

    @Override // android.view.View
    public final int getBackground() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.background;
        if (i3 == 0) {
            int i5 = 15 / 0;
        }
        return i4;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardAlertSMSkeleton(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardAlertSMSkeleton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardAlertSMSkeleton(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
