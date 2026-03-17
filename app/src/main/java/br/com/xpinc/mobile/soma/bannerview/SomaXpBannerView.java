package br.com.xpinc.mobile.soma.bannerview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.xpComponents.R;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpBannerBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR*\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R*\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016"}, d2 = {"Lbr/com/xpinc/mobile/soma/bannerview/SomaXpBannerView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpBannerBinding;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpBannerBinding;", "ColorUtils", "", "value", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "subtitle", "getSubtitle", "setSubtitle"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpBannerView extends ConstraintLayout {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ViewSomaXpBannerBinding ColorUtils;
    private String subtitle;
    private String title;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpBannerView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = FlutterError + 109;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i7 = FlutterError + 17;
            IsEnabledMessage = i7 % 128;
            i = i7 % 2 != 0 ? 1 : 0;
        }
        if ((i3 & 8) != 0) {
            i2 = R.style.FlutterError;
            int i8 = IsEnabledMessage + 41;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpBannerView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaXpBannerView somaXpBannerView = this;
        ViewSomaXpBannerBinding viewSomaXpBannerBindingFlutterError = ViewSomaXpBannerBinding.FlutterError(LayoutInflater.from(context), somaXpBannerView);
        Intrinsics.checkNotNullExpressionValue(viewSomaXpBannerBindingFlutterError, "");
        this.ColorUtils = viewSomaXpBannerBindingFlutterError;
        this.title = ExtentionsKt.FlutterError(context);
        this.subtitle = ExtentionsKt.FlutterError(context);
        LayoutInflater.from(context).inflate(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1, somaXpBannerView);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.onMenuItemSelected, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.onCreatePanelMenu);
        if (string != null) {
            viewSomaXpBannerBindingFlutterError.IsEnabledMessage.setText(string);
        }
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.onConfigurationChanged);
        if (string2 != null) {
            viewSomaXpBannerBindingFlutterError.IsEnabledMessageCompanion.setText(string2);
            int i3 = IsEnabledMessage + 69;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 2 % 2;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        int i5 = IsEnabledMessage + 125;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setTitle(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            this.title = str;
            this.ColorUtils.IsEnabledMessage.setText(str);
            int i3 = 4 / 0;
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            this.title = str;
            this.ColorUtils.IsEnabledMessage.setText(str);
        }
        int i4 = IsEnabledMessage + 55;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 48 / 0;
        }
    }

    public final void setSubtitle(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            this.subtitle = str;
            this.ColorUtils.IsEnabledMessageCompanion.setText(str);
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        this.subtitle = str;
        this.ColorUtils.IsEnabledMessageCompanion.setText(str);
        int i3 = IsEnabledMessage + 77;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 31;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.subtitle;
        int i5 = i3 + 25;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpBannerView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpBannerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpBannerView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
