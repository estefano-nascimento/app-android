package br.com.xpinc.stock.widget.xpviewcomponents;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.commons.extensions.ContextExtensionKt;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.databinding.ComponentBannerStatusBinding;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u000f\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPSnackBarView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "text", "", "setText", "(Ljava/lang/String;)V", "Landroid/graphics/drawable/Drawable;", "icon", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "", "(Ljava/lang/Integer;)V", TtmlNode.ATTR_TTS_COLOR, "setBackgroundSnack", "(I)V", "setTextColor", "onDetachedFromWindow", "()V", "Lbr/com/xpinc/stock/widget/databinding/ComponentBannerStatusBinding;", "FlutterError", "Lbr/com/xpinc/stock/widget/databinding/ComponentBannerStatusBinding;", "Lio/reactivex/disposables/CompositeDisposable;", "IsEnabledMessage", "Lio/reactivex/disposables/CompositeDisposable;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPSnackBarView extends LinearLayout {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private ComponentBannerStatusBinding FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CompositeDisposable ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPSnackBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        String str = "";
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = new CompositeDisposable();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.IntentSenderRequestCompanionCREATOR1, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.PickVisualMediaRequest, ContextCompat.getColor(context, ContextExtensionKt.IsEnabledMessage(context, R.attr.ToggleMessage)));
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.IntentSenderRequestBuilderFlag);
        if (string == null) {
            int i = ColorUtils + 107;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 5 / 2;
            } else {
                int i3 = 2 % 2;
            }
        } else {
            str = string;
        }
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.PickVisualMediaRequestBuilder);
        typedArrayObtainStyledAttributes.recycle();
        this.FlutterError = ComponentBannerStatusBinding.ColorUtils(ExtentionsKt.ColorUtils(context), this);
        setBackgroundColor(color);
        setText(str);
        setIcon(drawable);
        int i4 = IsEnabledMessageCompanion + 55;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setText(String text) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(text, "");
            this.FlutterError.IsEnabledMessageCompanion.setText(text);
        } else {
            Intrinsics.checkNotNullParameter(text, "");
            this.FlutterError.IsEnabledMessageCompanion.setText(text);
            throw null;
        }
    }

    public final void setIcon(Drawable icon) {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (icon != null) {
            this.FlutterError.IsEnabledMessage.setImageDrawable(icon);
        }
        int i4 = IsEnabledMessageCompanion + 55;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setIcon(Integer icon) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (icon != null) {
            this.FlutterError.IsEnabledMessage.setImageDrawable(ContextCompat.getDrawable(getContext(), icon.intValue()));
            int i3 = ColorUtils + 109;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = IsEnabledMessageCompanion + 115;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setBackgroundSnack(int color) {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.FlutterError.ColorUtilsCompanion;
        Context context = getContext();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        constraintLayout.setBackgroundColor(ContextCompat.getColor(context, ContextExtensionKt.IsEnabledMessage(context2, color)));
        int i4 = IsEnabledMessageCompanion + 119;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setTextColor(int color) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        TextView textView = this.FlutterError.IsEnabledMessageCompanion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        textView.setTextColor(com.xpinc.soma.utils.ContextExtensionKt.IsEnabledMessageCompanion(context, color));
        int i4 = ColorUtils + 57;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils.ColorUtilsCompanion();
            super.onDetachedFromWindow();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.ColorUtils.ColorUtilsCompanion();
        super.onDetachedFromWindow();
        int i3 = IsEnabledMessageCompanion + 7;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 95 / 0;
        }
    }
}
