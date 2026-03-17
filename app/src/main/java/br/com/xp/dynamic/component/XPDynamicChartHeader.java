package br.com.xp.dynamic.component;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.databinding.ViewDynamicChartHeaderBinding;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.robinhood.ticker.TickerUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0010\u0010\fJ\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u0016J\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u0016J\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u0016J\r\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u0016J\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010\u001fR\"\u0010\"\u001a\u00020!8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicChartHeader;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "header", "", "setHeader", "(Ljava/lang/String;)V", "value", "setValue", "additionallyInformation", "setAdditionallyValue", "Landroid/graphics/drawable/Drawable;", "drawable", "setAdditionallyDrawable", "(Landroid/graphics/drawable/Drawable;)V", "showArrow", "()V", "removeArrow", "hideHeaderText", "showHeaderText", "hideAdditionalInformation", "showAdditionalInformation", "updateSubViewsVisibility", "", "isAdditionalInformationEmpty", "()Z", "isTextHeaderEmpty", "Lbr/com/xp/dynamic/databinding/ViewDynamicChartHeaderBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicChartHeaderBinding;", "getBinding", "()Lbr/com/xp/dynamic/databinding/ViewDynamicChartHeaderBinding;", "setBinding", "(Lbr/com/xp/dynamic/databinding/ViewDynamicChartHeaderBinding;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicChartHeader extends LinearLayout {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private ViewDynamicChartHeaderBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicChartHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDynamicChartHeaderBinding viewDynamicChartHeaderBindingFlutterError = ViewDynamicChartHeaderBinding.FlutterError(ExtentionsKt.ColorUtils(context));
        this.binding = viewDynamicChartHeaderBindingFlutterError;
        addView(viewDynamicChartHeaderBindingFlutterError.ColorUtilsCompanion());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.handleOnBackCancelled, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.addCancellable, true);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.getEnabledChangedCallbackactivity_release);
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(R.styleable.handleOnBackProgressed);
        float dimension = typedArrayObtainStyledAttributes.getDimension(R.styleable.handleOnBackPressed, getResources().getDimension(R.dimen.ToggleMessage));
        typedArrayObtainStyledAttributes.recycle();
        this.binding.ColorUtilsCompanion.setCharacterLists(TickerUtils.IsEnabledMessage());
        this.binding.ColorUtilsCompanion.setTypeface(Typeface.create("sans-serif-light", 0));
        if (z) {
            this.binding.IsEnabledMessage.setGravity(8388611);
        } else {
            this.binding.IsEnabledMessage.setGravity(8388613);
            int i = 2 % 2;
        }
        if (drawable != null) {
            this.binding.ColorUtils.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
            int i2 = ColorUtilsCompanion + 81;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 2;
            }
        }
        if (drawable2 != null) {
            int i4 = ColorUtilsCompanion + 59;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            this.binding.ColorUtils.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        this.binding.ColorUtilsCompanion.setTextSize(dimension);
        updateSubViewsVisibility();
    }

    public final void setHeader(String header) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(header, "");
            this.binding.ColorUtils.setText(header);
            updateSubViewsVisibility();
            throw null;
        }
        Intrinsics.checkNotNullParameter(header, "");
        this.binding.ColorUtils.setText(header);
        updateSubViewsVisibility();
        int i3 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    public final void setValue(String value) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(value, "");
        this.binding.ColorUtilsCompanion.setText(value);
        int i4 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 65 / 0;
        }
    }

    public final void setAdditionallyValue(String additionallyInformation) {
        int i = 2 % 2;
        if (additionallyInformation != null) {
            int i2 = IsEnabledMessage + 115;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                this.binding.IsEnabledMessageCompanion.setAdditionallyInformation(additionallyInformation);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            this.binding.IsEnabledMessageCompanion.setAdditionallyInformation(additionallyInformation);
        }
        updateSubViewsVisibility();
        int i3 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setAdditionallyDrawable(Drawable drawable) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(drawable, "");
        this.binding.IsEnabledMessageCompanion.setAdditionallyDrawable(drawable);
        int i4 = ColorUtilsCompanion + 1;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void showArrow() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtilsCompanion = i2 % 128;
        (i2 % 2 == 0 ? this.binding : this.binding).FlutterError.setVisibility(0);
    }

    public final void removeArrow() {
        ImageView imageView;
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 115;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            imageView = this.binding.FlutterError;
            i = 12;
        } else {
            imageView = this.binding.FlutterError;
            i = 8;
        }
        imageView.setVisibility(i);
        int i4 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void hideHeaderText() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            TextView textView = this.binding.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(textView, "");
            ExtentionsKt.FlutterError(textView);
        } else {
            TextView textView2 = this.binding.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(textView2, "");
            ExtentionsKt.FlutterError(textView2);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private final void showHeaderText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        TextView textView = this.binding.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(textView, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{textView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        int i4 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void hideAdditionalInformation() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            XPAdditionallyInformationView xPAdditionallyInformationView = this.binding.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(xPAdditionallyInformationView, "");
            ExtentionsKt.FlutterError(xPAdditionallyInformationView);
            throw null;
        }
        XPAdditionallyInformationView xPAdditionallyInformationView2 = this.binding.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(xPAdditionallyInformationView2, "");
        ExtentionsKt.FlutterError(xPAdditionallyInformationView2);
        int i3 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void showAdditionalInformation() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        XPAdditionallyInformationView xPAdditionallyInformationView = this.binding.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(xPAdditionallyInformationView, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{xPAdditionallyInformationView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        int i4 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void updateSubViewsVisibility() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (isAdditionalInformationEmpty()) {
            hideAdditionalInformation();
        } else {
            showAdditionalInformation();
            int i4 = IsEnabledMessage + 25;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        if (isTextHeaderEmpty()) {
            hideHeaderText();
        } else {
            showHeaderText();
        }
    }

    private final boolean isAdditionalInformationEmpty() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEmpty = this.binding.IsEnabledMessageCompanion.isEmpty();
        int i4 = ColorUtilsCompanion + 49;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return zIsEmpty;
        }
        throw null;
    }

    private final boolean isTextHeaderEmpty() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.binding.ColorUtils.getText();
            throw null;
        }
        CharSequence text = this.binding.ColorUtils.getText();
        if (text != null && text.length() != 0) {
            return false;
        }
        int i3 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return true;
    }

    public final void setBinding(ViewDynamicChartHeaderBinding viewDynamicChartHeaderBinding) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(viewDynamicChartHeaderBinding, "");
        this.binding = viewDynamicChartHeaderBinding;
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final ViewDynamicChartHeaderBinding getBinding() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.binding;
        }
        throw null;
    }
}
