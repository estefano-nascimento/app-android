package br.com.xpinc.credit.component.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.credit.component.R;
import br.com.xpinc.credit.component.databinding.ViewLoadingIconButtonBinding;
import com.xpinc.soma.buttons.SomaIconButton;
import com.xpinc.soma.progress.SomaProgressView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\"\u0010\u000b\u001a\u00020\n8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R*\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00188\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001d"}, d2 = {"Lbr/com/xpinc/credit/component/ui/LoadingIconButton;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lbr/com/xpinc/credit/component/databinding/ViewLoadingIconButtonBinding;", "binding", "Lbr/com/xpinc/credit/component/databinding/ViewLoadingIconButtonBinding;", "getBinding", "()Lbr/com/xpinc/credit/component/databinding/ViewLoadingIconButtonBinding;", "setBinding", "(Lbr/com/xpinc/credit/component/databinding/ViewLoadingIconButtonBinding;)V", "value", "icon", "I", "getIcon", "()I", "setIcon", "(I)V", "", "isLoading", "Z", "()Z", "setLoading", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LoadingIconButton extends ConstraintLayout {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private ViewLoadingIconButtonBinding binding;
    private int icon;
    private boolean isLoading;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LoadingIconButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = ColorUtils + 17;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i6 = ColorUtils;
            int i7 = i6 + 51;
            FlutterError = i7 % 128;
            int i8 = i7 % 2 != 0 ? 1 : 0;
            int i9 = i6 + 21;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            int i11 = 2 % 2;
            i = i8;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingIconButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.ToggleMessage, this, true);
        Intrinsics.checkNotNullExpressionValue(viewDataBindingInflate, "");
        ViewLoadingIconButtonBinding viewLoadingIconButtonBinding = (ViewLoadingIconButtonBinding) viewDataBindingInflate;
        this.binding = viewLoadingIconButtonBinding;
        viewLoadingIconButtonBinding.IsEnabledMessage.setAutoStart(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaBrowserCompatMediaBrowserImplApi23, 0, 0);
        Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaBrowserCompatMediaBrowserImplBase6, 0));
        if (numValueOf.intValue() == 0) {
            int i2 = 2 % 2;
            numValueOf = null;
        }
        if (numValueOf != null) {
            int i3 = FlutterError + 67;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            setIcon(numValueOf.intValue());
            int i5 = FlutterError + 57;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setIcon(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 61;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.icon = i;
        this.binding.ColorUtilsCompanion.setIconResource(this.icon);
        int i5 = FlutterError + 31;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setLoading(boolean z) {
        int i;
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 75;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        this.isLoading = z;
        int i6 = 0;
        if (z) {
            int i7 = i3 + 97;
            ColorUtils = i7 % 128;
            if (i7 % 2 == 0) {
                this.binding.IsEnabledMessage.FlutterError();
                int i8 = 36 / 0;
            } else {
                this.binding.IsEnabledMessage.FlutterError();
            }
        } else {
            this.binding.IsEnabledMessage.IsEnabledMessage = true;
        }
        SomaProgressView somaProgressView = this.binding.IsEnabledMessage;
        if (!z) {
            int i9 = ColorUtils + 73;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            i = 8;
        } else {
            i = 0;
        }
        somaProgressView.setVisibility(i);
        SomaIconButton somaIconButton = this.binding.ColorUtilsCompanion;
        if (z) {
            int i11 = ColorUtils + 47;
            FlutterError = i11 % 128;
            i6 = i11 % 2 != 0 ? 11 : 8;
        }
        somaIconButton.setVisibility(i6);
    }

    public final void setBinding(ViewLoadingIconButtonBinding viewLoadingIconButtonBinding) {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(viewLoadingIconButtonBinding, "");
        this.binding = viewLoadingIconButtonBinding;
        int i4 = FlutterError + 43;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean isLoading() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 37;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.isLoading;
        int i4 = i2 + 111;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final int getIcon() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.icon;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ViewLoadingIconButtonBinding getBinding() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        ViewLoadingIconButtonBinding viewLoadingIconButtonBinding = this.binding;
        int i5 = i3 + 75;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return viewLoadingIconButtonBinding;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoadingIconButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoadingIconButton(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
