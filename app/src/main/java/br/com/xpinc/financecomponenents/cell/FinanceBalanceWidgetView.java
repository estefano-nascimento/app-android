package br.com.xpinc.financecomponenents.cell;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.databinding.FinanceViewBalanceWidgetBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\r\u001a\u00020\n8\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\fR.\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R.\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R*\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00198\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c\"\u0004\b\u001d\u0010\u001eR.\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u001f\u0010\u0013\"\u0004\b \u0010\u0015R.\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u000f\u001a\u0004\u0018\u00010!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R.\u0010(\u001a\u0004\u0018\u00010!2\b\u0010\u000f\u001a\u0004\u0018\u00010!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010#\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R*\u0010+\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R*\u00101\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010,\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R*\u00104\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b4\u0010,\u001a\u0004\b5\u0010.\"\u0004\b6\u00100"}, d2 = {"Lbr/com/xpinc/financecomponenents/cell/FinanceBalanceWidgetView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrSet", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lbr/com/xpinc/financecomponenents/databinding/FinanceViewBalanceWidgetBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/financecomponenents/databinding/FinanceViewBalanceWidgetBinding;", "FlutterError", "", "value", "label", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "prefix", "getPrefix", "setPrefix", "", "isHide", "Z", "()Z", "setHide", "(Z)V", "getValue", "setValue", "Landroid/graphics/drawable/Drawable;", "containerBackground", "Landroid/graphics/drawable/Drawable;", "getContainerBackground", "()Landroid/graphics/drawable/Drawable;", "setContainerBackground", "(Landroid/graphics/drawable/Drawable;)V", "chevronIcon", "getChevronIcon", "setChevronIcon", "chevronColor", "I", "getChevronColor", "()I", "setChevronColor", "(I)V", "tvLabelColor", "getTvLabelColor", "setTvLabelColor", "tvValueColor", "getTvValueColor", "setTvValueColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinanceBalanceWidgetView extends LinearLayout {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final FinanceViewBalanceWidgetBinding FlutterError;
    private int chevronColor;
    private Drawable chevronIcon;
    private Drawable containerBackground;
    private boolean isHide;
    private String label;
    private String prefix;
    private int tvLabelColor;
    private int tvValueColor;
    private String value;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FinanceBalanceWidgetView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = IsEnabledMessage + 97;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i6 = ColorUtils + 119;
            IsEnabledMessage = i6 % 128;
            i = i6 % 2 != 0 ? 1 : 0;
            int i7 = 2 % 2;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinanceBalanceWidgetView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        FinanceViewBalanceWidgetBinding financeViewBalanceWidgetBindingColorUtils = FinanceViewBalanceWidgetBinding.ColorUtils(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(financeViewBalanceWidgetBindingColorUtils, "");
        this.FlutterError = financeViewBalanceWidgetBindingColorUtils;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaBrowserCompatCustomActionCallback);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.MediaBrowserCompatMediaBrowserImpl);
        if (string != null) {
            setLabel(string);
            int i2 = 2 % 2;
        }
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.MediaBrowserCompatMediaBrowserImplApi21);
        if (string2 != null) {
            int i3 = ColorUtils + 31;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            setValue(string2);
        }
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaBrowserCompatItemCallbackItemCallbackApi23);
        if (drawable != null) {
            setChevronIcon(drawable);
            int i5 = ColorUtils + 65;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 3 % 3;
            } else {
                int i7 = 2 % 2;
            }
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21);
        if (drawable2 != null) {
            setContainerBackground(drawable2);
        }
        setChevronColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaBrowserCompatItemCallback, 0));
        setTvLabelColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaBrowserCompatItemReceiver, 0));
        setTvValueColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaBrowserCompatMediaBrowserImplApi211, 0));
        typedArrayObtainStyledAttributes.recycle();
        this.label = "";
        this.prefix = "";
        this.isHide = true;
        this.value = "";
    }

    public final void setLabel(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            this.label = str;
            this.FlutterError.IsEnabledMessage.setText(this.label);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.label = str;
        this.FlutterError.IsEnabledMessage.setText(this.label);
        int i3 = IsEnabledMessage + 89;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setPrefix(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.prefix = str;
        this.FlutterError.ColorUtils.setPrefix(str);
        int i4 = ColorUtils + 99;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setHide(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.isHide = z;
        this.FlutterError.ColorUtils.setHide(z);
        int i4 = ColorUtils + 35;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setValue(java.lang.String r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            r4.value = r5
            br.com.xpinc.financecomponenents.databinding.FinanceViewBalanceWidgetBinding r1 = r4.FlutterError
            com.xpinc.soma.typography.SomaHideableTextView r1 = r1.ColorUtils
            if (r5 == 0) goto L32
            int r2 = br.com.xpinc.financecomponenents.cell.FinanceBalanceWidgetView.ColorUtils
            int r2 = r2 + 71
            int r3 = r2 % 128
            br.com.xpinc.financecomponenents.cell.FinanceBalanceWidgetView.IsEnabledMessage = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L28
            r2 = r5
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            int r2 = r2.length()
            if (r2 <= 0) goto L32
            br.com.xpinc.financecomponenents.databinding.FinanceViewBalanceWidgetBinding r0 = r4.FlutterError
            com.xpinc.soma.typography.SomaHideableTextView r0 = r0.ColorUtils
            r0.setCurrentText(r5)
            r5 = 0
            goto L3d
        L28:
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r5.length()
            r5 = 0
            r5.hashCode()
            throw r5
        L32:
            int r5 = br.com.xpinc.financecomponenents.cell.FinanceBalanceWidgetView.ColorUtils
            int r5 = r5 + 23
            int r2 = r5 % 128
            br.com.xpinc.financecomponenents.cell.FinanceBalanceWidgetView.IsEnabledMessage = r2
            int r5 = r5 % r0
            r5 = 8
        L3d:
            r1.setVisibility(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.cell.FinanceBalanceWidgetView.setValue(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setContainerBackground(android.graphics.drawable.Drawable r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financecomponenents.cell.FinanceBalanceWidgetView.IsEnabledMessage
            int r1 = r1 + 9
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.cell.FinanceBalanceWidgetView.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            r3.containerBackground = r4
            r1 = 95
            int r1 = r1 / 0
            if (r4 == 0) goto L22
            goto L1b
        L17:
            r3.containerBackground = r4
            if (r4 == 0) goto L22
        L1b:
            br.com.xpinc.financecomponenents.databinding.FinanceViewBalanceWidgetBinding r1 = r3.FlutterError
            androidx.constraintlayout.widget.ConstraintLayout r1 = r1.ColorUtilsCompanion
            r1.setBackground(r4)
        L22:
            int r4 = br.com.xpinc.financecomponenents.cell.FinanceBalanceWidgetView.IsEnabledMessage
            int r4 = r4 + 101
            int r1 = r4 % 128
            br.com.xpinc.financecomponenents.cell.FinanceBalanceWidgetView.ColorUtils = r1
            int r4 = r4 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.cell.FinanceBalanceWidgetView.setContainerBackground(android.graphics.drawable.Drawable):void");
    }

    public final void setChevronIcon(Drawable drawable) {
        int i = 2 % 2;
        this.chevronIcon = drawable;
        if (drawable != null) {
            int i2 = ColorUtils + 1;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            AppCompatImageView appCompatImageView = this.FlutterError.FlutterError;
            appCompatImageView.setVisibility(0);
            appCompatImageView.setImageDrawable(drawable);
            return;
        }
        this.FlutterError.FlutterError.setVisibility(8);
        int i4 = IsEnabledMessage + 85;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 2 / 0;
        }
    }

    public final void setChevronColor(int i) {
        int i2 = 2 % 2;
        this.chevronColor = i;
        this.FlutterError.FlutterError.setColorFilter(new PorterDuffColorFilter(this.chevronColor, PorterDuff.Mode.SRC_IN));
        int i3 = ColorUtils + 105;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setTvLabelColor(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 31;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.tvLabelColor = i;
        this.FlutterError.IsEnabledMessage.setTextColor(this.tvLabelColor);
        int i5 = ColorUtils + 59;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setTvValueColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 79;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.tvValueColor = i;
        this.FlutterError.IsEnabledMessage.setTextColor(this.tvValueColor);
        int i5 = IsEnabledMessage + 55;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final boolean isHide() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 59;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isHide;
        int i5 = i2 + 27;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 27 / 0;
        }
        return z;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 17;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getTvValueColor() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.tvValueColor;
        }
        throw null;
    }

    public final int getTvLabelColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.tvLabelColor;
        if (i3 == 0) {
            int i5 = 60 / 0;
        }
        return i4;
    }

    public final String getPrefix() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 29;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.prefix;
        int i5 = i2 + 91;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 15;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.label;
        int i4 = i2 + 61;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Drawable getContainerBackground() {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.containerBackground;
        }
        throw null;
    }

    public final Drawable getChevronIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 57;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Drawable drawable = this.chevronIcon;
        int i5 = i2 + 61;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return drawable;
        }
        throw null;
    }

    public final int getChevronColor() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 21;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 == 0) {
            i = this.chevronColor;
            int i5 = 81 / 0;
        } else {
            i = this.chevronColor;
        }
        int i6 = i4 + 61;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinanceBalanceWidgetView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinanceBalanceWidgetView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
