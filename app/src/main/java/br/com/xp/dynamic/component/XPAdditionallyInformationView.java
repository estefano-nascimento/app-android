package br.com.xp.dynamic.component;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.databinding.ViewAdditionallyInformationBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\fJ)\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\tJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\r¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\r¢\u0006\u0004\b\u001c\u0010\u001bJ\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0012R\"\u0010\u001f\u001a\u00020\u001e8\u0007@\u0007X\u0086.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010%\u001a\u00020\u000f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010\u0012"}, d2 = {"Lbr/com/xp/dynamic/component/XPAdditionallyInformationView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "attr", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "", "init", "", "value", "setAdditionallyInformation", "(Ljava/lang/String;)V", "Landroid/graphics/drawable/Drawable;", "drawable", "setAdditionallyDrawable", "(Landroid/graphics/drawable/Drawable;)V", "", "isEmpty", "()Z", "hide", "()V", "show", "iconName", "Lbr/com/xp/dynamic/databinding/ViewAdditionallyInformationBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewAdditionallyInformationBinding;", "getBinding", "()Lbr/com/xp/dynamic/databinding/ViewAdditionallyInformationBinding;", "setBinding", "(Lbr/com/xp/dynamic/databinding/ViewAdditionallyInformationBinding;)V", "oldValue", "Ljava/lang/String;", "getOldValue", "()Ljava/lang/String;", "setOldValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPAdditionallyInformationView extends LinearLayout {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public ViewAdditionallyInformationBinding binding;
    private String oldValue;

    public final ViewAdditionallyInformationBinding getBinding() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        ViewAdditionallyInformationBinding viewAdditionallyInformationBinding = this.binding;
        if (viewAdditionallyInformationBinding != null) {
            return viewAdditionallyInformationBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = IsEnabledMessage + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPAdditionallyInformationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.oldValue = "";
        init(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPAdditionallyInformationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        this.oldValue = "";
        init(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPAdditionallyInformationView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        this.oldValue = "";
        init(context, null, 0);
    }

    private final void init(Context context, AttributeSet attrs, int defStyleAttr) {
        ViewAdditionallyInformationBinding binding;
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        setBinding(ViewAdditionallyInformationBinding.IsEnabledMessageCompanion(LayoutInflater.from(context)));
        addView(getBinding().IsEnabledMessageCompanion());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.EdgeToEdgeApi30, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.FullyDrawnReporterExternalSyntheticLambda0);
        typedArrayObtainStyledAttributes.recycle();
        if (drawable != null) {
            int i4 = IsEnabledMessage + 89;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                getBinding().ColorUtils.setImageDrawable(drawable);
                binding = getBinding();
            } else {
                getBinding().ColorUtils.setImageDrawable(drawable);
                binding = getBinding();
            }
            binding.ColorUtils.setVisibility(0);
        }
    }

    public final void setAdditionallyInformation(String value) {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(value, "");
            getBinding().ColorUtilsCompanion.setText(value);
            this.oldValue = getBinding().ColorUtilsCompanion.getText().toString();
            throw null;
        }
        Intrinsics.checkNotNullParameter(value, "");
        getBinding().ColorUtilsCompanion.setText(value);
        this.oldValue = getBinding().ColorUtilsCompanion.getText().toString();
        int i3 = IsEnabledMessage + 25;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 98 / 0;
        }
    }

    public final void setAdditionallyDrawable(Drawable drawable) {
        ImageView imageView;
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 79;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(drawable, "");
            getBinding().ColorUtils.setImageDrawable(drawable);
            imageView = getBinding().ColorUtils;
            i = 1;
        } else {
            Intrinsics.checkNotNullParameter(drawable, "");
            getBinding().ColorUtils.setImageDrawable(drawable);
            imageView = getBinding().ColorUtils;
            i = 0;
        }
        imageView.setVisibility(i);
    }

    public final boolean isEmpty() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        CharSequence text = getBinding().ColorUtilsCompanion.getText();
        if (text == null || text.length() == 0) {
            return true;
        }
        int i4 = IsEnabledMessage;
        int i5 = i4 + 115;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 7;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final void hide() {
        ImageView imageView;
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 105;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            getBinding().ColorUtilsCompanion.setText(" - ");
            imageView = getBinding().ColorUtils;
            i = 70;
        } else {
            getBinding().ColorUtilsCompanion.setText(" - ");
            imageView = getBinding().ColorUtils;
            i = 8;
        }
        imageView.setVisibility(i);
        int i4 = FlutterError + 95;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void show() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        getBinding().ColorUtilsCompanion.setText(this.oldValue);
        getBinding().ColorUtils.setVisibility(0);
    }

    public final void setAdditionallyDrawable(String iconName) {
        Drawable drawableIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(iconName, "");
            int identifier = getContext().getResources().getIdentifier(iconName, "drawable", getContext().getPackageName());
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            drawableIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, identifier);
            int i3 = 3 / 0;
            if (drawableIsEnabledMessageCompanion == null) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(iconName, "");
            int identifier2 = getContext().getResources().getIdentifier(iconName, "drawable", getContext().getPackageName());
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            drawableIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context2, identifier2);
            if (drawableIsEnabledMessageCompanion == null) {
                return;
            }
        }
        setAdditionallyDrawable(drawableIsEnabledMessageCompanion);
        int i4 = IsEnabledMessage + 45;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 3 / 4;
        }
    }

    public final void setOldValue(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.oldValue = str;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setBinding(ViewAdditionallyInformationBinding viewAdditionallyInformationBinding) {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(viewAdditionallyInformationBinding, "");
        this.binding = viewAdditionallyInformationBinding;
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 29;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final String getOldValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 67;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.oldValue;
        int i5 = i2 + 77;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
