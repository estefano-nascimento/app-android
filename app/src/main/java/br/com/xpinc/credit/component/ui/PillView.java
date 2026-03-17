package br.com.xpinc.credit.component.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.credit.component.R;
import br.com.xpinc.credit.component.databinding.ViewInfoPillBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\"\u0010\u000b\u001a\u00020\n8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R.\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R.\u0010\u0019\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e"}, d2 = {"Lbr/com/xpinc/credit/component/ui/PillView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lbr/com/xpinc/credit/component/databinding/ViewInfoPillBinding;", "binding", "Lbr/com/xpinc/credit/component/databinding/ViewInfoPillBinding;", "getBinding", "()Lbr/com/xpinc/credit/component/databinding/ViewInfoPillBinding;", "setBinding", "(Lbr/com/xpinc/credit/component/databinding/ViewInfoPillBinding;)V", "", "value", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "icon", "Ljava/lang/Integer;", "getIcon", "()Ljava/lang/Integer;", "setIcon", "(Ljava/lang/Integer;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PillView extends LinearLayout {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private ViewInfoPillBinding binding;
    private Integer icon;
    private String title;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PillView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = IsEnabledMessage;
            int i4 = i3 + 69;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 70 / 0;
            }
            int i6 = i3 + 113;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            attributeSet = null;
        }
        this(context, attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PillView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.WakelockPlusApi, this, true);
        Intrinsics.checkNotNullExpressionValue(viewDataBindingInflate, "");
        this.binding = (ViewInfoPillBinding) viewDataBindingInflate;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.IMediaSessionStub, 0, 0);
        setTitle(typedArrayObtainStyledAttributes.getString(R.styleable.IMediaSessionDefault));
        Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R.styleable.IMediaControllerCallback_Parcel, 0));
        if (numValueOf.intValue() == 0) {
            int i2 = IsEnabledMessage + 29;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 2;
            }
            numValueOf = null;
        }
        if (numValueOf != null) {
            setIcon(Integer.valueOf(numValueOf.intValue()));
            int i4 = IsEnabledMessage + 31;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setTitle(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.title = str;
        this.binding.IsEnabledMessage.setText(str);
        int i4 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setIcon(Integer num) {
        ImageView imageView;
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 121;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        this.icon = num;
        if (num != null) {
            int i6 = i3 + 75;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                this.binding.ColorUtilsCompanion.setImageResource(num.intValue());
                imageView = this.binding.ColorUtilsCompanion;
                i = 1;
            } else {
                this.binding.ColorUtilsCompanion.setImageResource(num.intValue());
                imageView = this.binding.ColorUtilsCompanion;
                i = 0;
            }
            imageView.setVisibility(i);
        }
    }

    public final void setBinding(ViewInfoPillBinding viewInfoPillBinding) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(viewInfoPillBinding, "");
        this.binding = viewInfoPillBinding;
        int i4 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 119;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Integer num = this.icon;
        int i4 = i2 + 71;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return num;
        }
        throw null;
    }

    public final ViewInfoPillBinding getBinding() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        ViewInfoPillBinding viewInfoPillBinding = this.binding;
        int i5 = i3 + 77;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 41 / 0;
        }
        return viewInfoPillBinding;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PillView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PillView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
