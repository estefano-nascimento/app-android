package br.com.xpinc.mobile.soma.cardalert;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.xpComponents.R;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCardAlertSmErrorBinding;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rR*\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000e8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R.\u0010\u0017\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR.\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010#\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R*\u0010)\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R\u0014\u0010\f\u001a\u00020,8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\f\u0010-"}, d2 = {"Lbr/com/xpinc/mobile/soma/cardalert/SomaXpCardAlertSMError;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "IsEnabledMessageCompanion", "()V", "Lkotlin/Function0;", "onRetry", "Lkotlin/jvm/functions/Function0;", "getOnRetry", "()Lkotlin/jvm/functions/Function0;", "setOnRetry", "(Lkotlin/jvm/functions/Function0;)V", "", "value", "message", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "iconColor", "Ljava/lang/Integer;", "getIconColor", "()Ljava/lang/Integer;", "setIconColor", "(Ljava/lang/Integer;)V", "icon", "I", "getIcon", "()I", "setIcon", "(I)V", "background", "getBackground", "setBackground", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpCardAlertSmErrorBinding;", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpCardAlertSmErrorBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpCardAlertSMError extends LinearLayout {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final ViewSomaXpCardAlertSmErrorBinding IsEnabledMessageCompanion;
    private int background;
    private int icon;
    private Integer iconColor;
    private String message;
    private Function0<Unit> onRetry;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpCardAlertSMError(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = ColorUtils + 27;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            int i5 = 2 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i6 = ColorUtilsCompanion + 103;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            i = R.attr.ToggleMessageCompanion;
            int i8 = 2 % 2;
        }
        this(context, attributeSet, i, (i3 & 8) != 0 ? R.style.ColorUtilsCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpCardAlertSMError(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.message = ExtentionsKt.FlutterError(context);
        this.iconColor = 0;
        ViewSomaXpCardAlertSmErrorBinding viewSomaXpCardAlertSmErrorBindingIsEnabledMessageCompanion = ViewSomaXpCardAlertSmErrorBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewSomaXpCardAlertSmErrorBindingIsEnabledMessageCompanion, "");
        this.IsEnabledMessageCompanion = viewSomaXpCardAlertSmErrorBindingIsEnabledMessageCompanion;
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        IsEnabledMessageCompanion();
    }

    public final void setMessage(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.message = str;
            this.IsEnabledMessageCompanion.IsEnabledMessage.setText(str);
            obj.hashCode();
            throw null;
        }
        this.message = str;
        this.IsEnabledMessageCompanion.IsEnabledMessage.setText(str);
        int i3 = ColorUtils + 37;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setIconColor(Integer num) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 119;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.iconColor = num;
        if (num != null) {
            int i5 = i2 + 101;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            if (num.intValue() != 0) {
                int i7 = ColorUtilsCompanion + 29;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                ImageView imageView = this.IsEnabledMessageCompanion.ColorUtils;
                Intrinsics.checkNotNull(imageView);
                ImageViewExtensionsKt.IsEnabledMessage(imageView, ContextCompat.getColor(imageView.getContext(), num.intValue()));
            }
        }
        int i9 = ColorUtilsCompanion + 65;
        ColorUtils = i9 % 128;
        int i10 = i9 % 2;
    }

    public final void setIcon(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 73;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            this.icon = i;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.icon = i;
        if (i != 0) {
            this.IsEnabledMessageCompanion.ColorUtils.setImageDrawable(ContextCompat.getDrawable(getContext(), i));
            int i4 = ColorUtils + 3;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 5;
            }
        }
    }

    public final void setBackground(int i) {
        int i2 = 2 % 2;
        this.background = i;
        if (i != 0) {
            int i3 = ColorUtilsCompanion + 11;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                this.IsEnabledMessageCompanion.ColorUtilsCompanion.setBackground(ContextCompat.getDrawable(getContext(), i));
                int i4 = 62 / 0;
            } else {
                this.IsEnabledMessageCompanion.ColorUtilsCompanion.setBackground(ContextCompat.getDrawable(getContext(), i));
            }
            int i5 = ColorUtilsCompanion + 29;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.cardalert.SomaXpCardAlertSMError$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 73;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SomaXpCardAlertSMError.IsEnabledMessageCompanion(this.ColorUtils, view);
                int i5 = ColorUtilsCompanion + 31;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = ColorUtils + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 53 / 0;
        }
    }

    private static final void FlutterError(SomaXpCardAlertSMError somaXpCardAlertSMError) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaXpCardAlertSMError, "");
        Function0<Unit> function0 = somaXpCardAlertSMError.onRetry;
        if (function0 != null) {
            int i2 = ColorUtilsCompanion + 15;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            function0.invoke();
        }
        int i4 = ColorUtilsCompanion + 11;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setOnRetry(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.onRetry = function0;
        if (i3 != 0) {
            int i4 = 22 / 0;
        }
    }

    public final Function0<Unit> getOnRetry() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Function0<Unit> function0 = this.onRetry;
        int i5 = i3 + 45;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 78 / 0;
        }
        return function0;
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.message;
        if (i3 == 0) {
            int i4 = 96 / 0;
        }
        return str;
    }

    public final Integer getIconColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.iconColor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 119;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.icon;
        int i6 = i2 + 95;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 5 / 0;
        }
        return i5;
    }

    @Override // android.view.View
    public final int getBackground() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 67;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.background;
        int i5 = i2 + 69;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 51 / 0;
        }
        return i4;
    }

    private static /* synthetic */ void FlutterError(SomaXpCardAlertSMError somaXpCardAlertSMError, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(somaXpCardAlertSMError);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 99;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardAlertSMError(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardAlertSMError(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardAlertSMError(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SomaXpCardAlertSMError somaXpCardAlertSMError, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(somaXpCardAlertSMError, view);
        int i4 = ColorUtilsCompanion + 9;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}
