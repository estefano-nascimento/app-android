package br.com.xpinc.credit.component.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.credit.component.R;
import br.com.xpinc.credit.component.databinding.ViewBulletBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\"\u0010\u000b\u001a\u00020\n8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R*\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R.\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u00188\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e"}, d2 = {"Lbr/com/xpinc/credit/component/ui/BulletView;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lbr/com/xpinc/credit/component/databinding/ViewBulletBinding;", "binding", "Lbr/com/xpinc/credit/component/databinding/ViewBulletBinding;", "getBinding", "()Lbr/com/xpinc/credit/component/databinding/ViewBulletBinding;", "setBinding", "(Lbr/com/xpinc/credit/component/databinding/ViewBulletBinding;)V", "value", "icon", "I", "getIcon", "()I", "setIcon", "(I)V", "", "text", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BulletView extends RelativeLayout {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private ViewBulletBinding binding;
    private int icon;
    private String text;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BulletView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = FlutterError;
            int i4 = i3 + 73;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            int i5 = i3 + 69;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 5 / 4;
            } else {
                int i7 = 2 % 2;
            }
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i8 = IsEnabledMessage + 87;
            FlutterError = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 2 % 2;
            }
            i = 0;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BulletView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.IsEnabledMessageCompanion, this, true);
        Intrinsics.checkNotNullExpressionValue(viewDataBindingInflate, "");
        this.binding = (ViewBulletBinding) viewDataBindingInflate;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ICustomTabsServiceStub, 0, 0);
        setText(typedArrayObtainStyledAttributes.getString(R.styleable.IEngagementSignalsCallbackDefault));
        Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R.styleable.ICustomTabsService_Parcel, 0));
        if (numValueOf.intValue() == 0) {
            int i2 = FlutterError + 57;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            numValueOf = null;
        }
        if (numValueOf != null) {
            int i5 = IsEnabledMessage + 85;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                setIcon(numValueOf.intValue());
                int i6 = 27 / 0;
            } else {
                setIcon(numValueOf.intValue());
            }
            int i7 = 2 % 2;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setIcon(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 105;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.icon = i;
        this.binding.FlutterError.setImageResource(i);
        int i5 = IsEnabledMessage + 65;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setText(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.text = str;
        this.binding.IsEnabledMessageCompanion.setText(str);
        int i4 = IsEnabledMessage + 69;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setBinding(ViewBulletBinding viewBulletBinding) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(viewBulletBinding, "");
        this.binding = viewBulletBinding;
        int i4 = FlutterError + 75;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 57;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.text;
        int i5 = i2 + 43;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getIcon() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.icon;
        int i6 = i3 + 69;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final ViewBulletBinding getBinding() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.binding;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BulletView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BulletView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
