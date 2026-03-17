package br.com.xpinc.financecomponenents.cell;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.databinding.FinanceViewCellListOneLineDefaultBinding;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\"\u0010\u000b\u001a\u00020\n8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R*\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R.\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR.\u0010 \u001a\u0004\u0018\u00010\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR*\u0010#\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R*\u0010)\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R*\u0010,\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010$\u001a\u0004\b-\u0010&\"\u0004\b.\u0010("}, d2 = {"Lbr/com/xpinc/financecomponenents/cell/FinanceCellListOneLineDefaultView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrSet", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lbr/com/xpinc/financecomponenents/databinding/FinanceViewCellListOneLineDefaultBinding;", "binding", "Lbr/com/xpinc/financecomponenents/databinding/FinanceViewCellListOneLineDefaultBinding;", "getBinding", "()Lbr/com/xpinc/financecomponenents/databinding/FinanceViewCellListOneLineDefaultBinding;", "setBinding", "(Lbr/com/xpinc/financecomponenents/databinding/FinanceViewCellListOneLineDefaultBinding;)V", "", "value", "label", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "Landroid/graphics/drawable/Drawable;", "chevronIcon", "Landroid/graphics/drawable/Drawable;", "getChevronIcon", "()Landroid/graphics/drawable/Drawable;", "setChevronIcon", "(Landroid/graphics/drawable/Drawable;)V", "icon", "getIcon", "setIcon", "chevronColor", "I", "getChevronColor", "()I", "setChevronColor", "(I)V", "iconColor", "getIconColor", "setIconColor", "tvLabelColor", "getTvLabelColor", "setTvLabelColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinanceCellListOneLineDefaultView extends LinearLayout {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private FinanceViewCellListOneLineDefaultBinding binding;
    private int chevronColor;
    private Drawable chevronIcon;
    private Drawable icon;
    private int iconColor;
    private String label;
    private int tvLabelColor;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FinanceCellListOneLineDefaultView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = FlutterError + 33;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i6 = FlutterError + 41;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 2 % 2;
            }
            i = 0;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinanceCellListOneLineDefaultView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        FinanceViewCellListOneLineDefaultBinding financeViewCellListOneLineDefaultBindingIsEnabledMessage = FinanceViewCellListOneLineDefaultBinding.IsEnabledMessage(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(financeViewCellListOneLineDefaultBindingIsEnabledMessage, "");
        this.binding = financeViewCellListOneLineDefaultBindingIsEnabledMessage;
        this.label = (String) ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{context}, 1738735734, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1738735734);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaBrowserCompatMediaBrowserImplBase6);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection1);
        if (string != null) {
            setLabel(string);
        }
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaBrowserCompatMediaItem);
        if (drawable != null) {
            int i2 = FlutterError + 83;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                setIcon(drawable);
                int i3 = 90 / 0;
            } else {
                setIcon(drawable);
            }
            int i4 = 2 % 2;
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaBrowserCompatMediaItem);
        if (drawable2 != null) {
            int i5 = ColorUtilsCompanion + 51;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                setChevronIcon(drawable2);
                throw null;
            }
            setChevronIcon(drawable2);
            int i6 = 2 % 2;
        }
        setChevronColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaBrowserCompatMediaBrowserImplBase3, 0));
        setIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaBrowserCompatMediaBrowserServiceCallbackImpl, 0));
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaBrowserCompatMediaBrowserImplBase4);
        if (drawable3 != null) {
            int i7 = FlutterError + 69;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            setChevronIcon(drawable3);
        }
        setTvLabelColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setLabel(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.label = str;
        this.binding.FlutterError.setText(this.label);
        int i4 = FlutterError + 5;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setChevronIcon(Drawable drawable) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            this.chevronIcon = drawable;
            throw null;
        }
        this.chevronIcon = drawable;
        if (drawable != null) {
            this.binding.ColorUtilsCompanion.setImageDrawable(drawable);
            int i3 = ColorUtilsCompanion + 95;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    public final void setIcon(Drawable drawable) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            this.icon = drawable;
            throw null;
        }
        this.icon = drawable;
        if (drawable == null) {
            this.binding.IsEnabledMessageCompanion.setVisibility(8);
            int i4 = ColorUtilsCompanion + 39;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return;
        }
        int i6 = i3 + 91;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        this.binding.IsEnabledMessageCompanion.setVisibility(0);
        this.binding.IsEnabledMessageCompanion.setImageDrawable(drawable);
        SomaTextView somaTextView = this.binding.FlutterError;
        ViewGroup.LayoutParams layoutParams = this.binding.FlutterError.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        layoutParams2.leftMargin = (int) getResources().getDimension(R.dimen.FlutterError);
        somaTextView.setLayoutParams(layoutParams2);
    }

    public final void setChevronColor(int i) {
        int i2 = 2 % 2;
        this.chevronColor = i;
        this.binding.ColorUtilsCompanion.setColorFilter(new PorterDuffColorFilter(this.chevronColor, PorterDuff.Mode.SRC_IN));
        int i3 = ColorUtilsCompanion + 47;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setIconColor(int i) {
        int i2 = 2 % 2;
        this.iconColor = i;
        this.binding.IsEnabledMessageCompanion.setColorFilter(new PorterDuffColorFilter(this.iconColor, PorterDuff.Mode.SRC_IN));
        int i3 = FlutterError + 79;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setTvLabelColor(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 117;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            this.tvLabelColor = i;
            this.binding.FlutterError.setTextColor(this.tvLabelColor);
        } else {
            this.tvLabelColor = i;
            this.binding.FlutterError.setTextColor(this.tvLabelColor);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setBinding(FinanceViewCellListOneLineDefaultBinding financeViewCellListOneLineDefaultBinding) {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(financeViewCellListOneLineDefaultBinding, "");
        this.binding = financeViewCellListOneLineDefaultBinding;
        int i4 = FlutterError + 79;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final int getTvLabelColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.tvLabelColor;
        }
        throw null;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.label;
        }
        throw null;
    }

    public final int getIconColor() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.iconColor;
        int i6 = i3 + 119;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final Drawable getIcon() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        Drawable drawable = this.icon;
        int i4 = i3 + 49;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return drawable;
        }
        throw null;
    }

    public final Drawable getChevronIcon() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Drawable drawable = this.chevronIcon;
        int i5 = i3 + 11;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return drawable;
    }

    public final int getChevronColor() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 5;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.chevronColor;
        int i6 = i2 + 59;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final FinanceViewCellListOneLineDefaultBinding getBinding() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        FinanceViewCellListOneLineDefaultBinding financeViewCellListOneLineDefaultBinding = this.binding;
        int i5 = i3 + 41;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return financeViewCellListOneLineDefaultBinding;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinanceCellListOneLineDefaultView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinanceCellListOneLineDefaultView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
