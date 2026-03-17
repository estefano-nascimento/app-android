package br.com.xpinc.mobile.soma.cardalert;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.xpComponents.R;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCardAlertSmNormalBinding;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rR.\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R.\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R.\u0010\u0019\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R*\u0010%\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R*\u0010)\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010(8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R*\u0010/\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010(8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010*\u001a\u0004\b0\u0010,\"\u0004\b1\u0010.R\u0014\u0010\f\u001a\u0002028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b3\u00104"}, d2 = {"Lbr/com/xpinc/mobile/soma/cardalert/SomaXpCardAlertSMNormal;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "IsEnabledMessageCompanion", "()V", "", "value", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "action", "getAction", "setAction", "iconColor", "Ljava/lang/Integer;", "getIconColor", "()Ljava/lang/Integer;", "setIconColor", "(Ljava/lang/Integer;)V", "background", "I", "getBackground", "()I", "setBackground", "(I)V", "icon", "getIcon", "setIcon", "Lkotlin/Function0;", "onCardClick", "Lkotlin/jvm/functions/Function0;", "getOnCardClick", "()Lkotlin/jvm/functions/Function0;", "setOnCardClick", "(Lkotlin/jvm/functions/Function0;)V", "onButtonClick", "getOnButtonClick", "setOnButtonClick", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpCardAlertSmNormalBinding;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpCardAlertSmNormalBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpCardAlertSMNormal extends LinearLayout {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ViewSomaXpCardAlertSmNormalBinding IsEnabledMessageCompanion;
    private String action;
    private int background;
    private int icon;
    private Integer iconColor;
    private Function0<Unit> onButtonClick;
    private Function0<Unit> onCardClick;
    private String title;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpCardAlertSMNormal(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = ColorUtils;
            int i5 = i4 + 21;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
            int i6 = i4 + 79;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 2 % 2;
            }
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i8 = ColorUtils + 31;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = R.attr.ToggleMessageCompanion;
                throw null;
            }
            i = R.attr.ToggleMessageCompanion;
            int i10 = 2 % 2;
        }
        this(context, attributeSet, i, (i3 & 8) != 0 ? R.style.ColorUtilsCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpCardAlertSMNormal(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.title = ExtentionsKt.FlutterError(context);
        this.action = ExtentionsKt.FlutterError(context);
        this.iconColor = 0;
        ViewSomaXpCardAlertSmNormalBinding viewSomaXpCardAlertSmNormalBindingIsEnabledMessageCompanion = ViewSomaXpCardAlertSmNormalBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewSomaXpCardAlertSmNormalBindingIsEnabledMessageCompanion, "");
        this.IsEnabledMessageCompanion = viewSomaXpCardAlertSmNormalBindingIsEnabledMessageCompanion;
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        IsEnabledMessageCompanion();
    }

    public final void setTitle(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.title = str;
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setText(str);
        int i4 = ColorUtilsCompanion + 91;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setAction(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.action = str;
        this.IsEnabledMessageCompanion.ColorUtils.setText(str);
        int i4 = ColorUtilsCompanion + 75;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setIconColor(Integer num) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.iconColor = num;
        if (num != null && num.intValue() != 0) {
            int i4 = ColorUtilsCompanion + 83;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                AppCompatImageView appCompatImageView = this.IsEnabledMessageCompanion.IsEnabledMessage;
                Intrinsics.checkNotNull(appCompatImageView);
                ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, ContextCompat.getColor(appCompatImageView.getContext(), num.intValue()));
                int i5 = 97 / 0;
            } else {
                AppCompatImageView appCompatImageView2 = this.IsEnabledMessageCompanion.IsEnabledMessage;
                Intrinsics.checkNotNull(appCompatImageView2);
                ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView2, ContextCompat.getColor(appCompatImageView2.getContext(), num.intValue()));
            }
        }
        int i6 = ColorUtils + 33;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setBackground(int i) {
        int i2 = 2 % 2;
        this.background = i;
        if (i != 0) {
            int i3 = ColorUtils + 37;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            this.IsEnabledMessageCompanion.FlutterError.setBackground(ContextCompat.getDrawable(getContext(), i));
            int i5 = ColorUtils + 7;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    public final void setIcon(int i) {
        int i2 = 2 % 2;
        this.icon = i;
        if (i != 0) {
            int i3 = ColorUtils + 97;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            this.IsEnabledMessageCompanion.IsEnabledMessage.setImageDrawable(ContextCompat.getDrawable(getContext(), i));
        }
        int i5 = ColorUtilsCompanion + 45;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    private static final void IsEnabledMessageCompanion(SomaXpCardAlertSMNormal somaXpCardAlertSMNormal) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaXpCardAlertSMNormal, "");
        Function0<Unit> function0 = somaXpCardAlertSMNormal.onButtonClick;
        if (function0 != null) {
            int i2 = ColorUtils + 49;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            function0.invoke();
        }
        int i4 = ColorUtilsCompanion + 113;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.cardalert.SomaXpCardAlertSMNormal$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 111;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    SomaXpCardAlertSMNormal.IsEnabledMessageCompanion(this.ColorUtilsCompanion, view);
                    throw null;
                }
                SomaXpCardAlertSMNormal.IsEnabledMessageCompanion(this.ColorUtilsCompanion, view);
                int i4 = IsEnabledMessageCompanion + 79;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 18 / 0;
                }
            }
        });
        this.IsEnabledMessageCompanion.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.cardalert.SomaXpCardAlertSMNormal$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 63;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SomaXpCardAlertSMNormal.ColorUtils(this.FlutterError, view);
                int i5 = IsEnabledMessage + 101;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = ColorUtilsCompanion + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final void IsEnabledMessage(SomaXpCardAlertSMNormal somaXpCardAlertSMNormal) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaXpCardAlertSMNormal, "");
        Function0<Unit> function0 = somaXpCardAlertSMNormal.onCardClick;
        if (function0 != null) {
            int i2 = ColorUtilsCompanion + 99;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            function0.invoke();
            int i4 = ColorUtils + 57;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final void setOnCardClick(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 27;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.onCardClick = function0;
        int i5 = i2 + 3;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setOnButtonClick(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 93;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.onButtonClick = function0;
        int i5 = i2 + 103;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 85;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Function0<Unit> getOnCardClick() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Function0<Unit> function0 = this.onCardClick;
        int i5 = i3 + 81;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 76 / 0;
        }
        return function0;
    }

    public final Function0<Unit> getOnButtonClick() {
        Function0<Unit> function0;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            function0 = this.onButtonClick;
            int i4 = 54 / 0;
        } else {
            function0 = this.onButtonClick;
        }
        int i5 = i2 + 33;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return function0;
    }

    public final Integer getIconColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Integer num = this.iconColor;
        int i5 = i3 + 79;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        throw null;
    }

    public final int getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.icon;
        int i6 = i3 + 1;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    @Override // android.view.View
    public final int getBackground() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 37;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.background;
        int i6 = i2 + 33;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.action;
        if (i3 != 0) {
            int i4 = 70 / 0;
        }
        return str;
    }

    private static /* synthetic */ void IsEnabledMessage(SomaXpCardAlertSMNormal somaXpCardAlertSMNormal, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessage(somaXpCardAlertSMNormal);
                Callback.onClick_exit();
                int i4 = 63 / 0;
            } else {
                IsEnabledMessage(somaXpCardAlertSMNormal);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void FlutterError(SomaXpCardAlertSMNormal somaXpCardAlertSMNormal, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessageCompanion(somaXpCardAlertSMNormal);
            } else {
                IsEnabledMessageCompanion(somaXpCardAlertSMNormal);
                Callback.onClick_exit();
                throw null;
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardAlertSMNormal(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardAlertSMNormal(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardAlertSMNormal(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SomaXpCardAlertSMNormal somaXpCardAlertSMNormal, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(somaXpCardAlertSMNormal, view);
        if (i3 == 0) {
            int i4 = 28 / 0;
        }
        int i5 = ColorUtils + 27;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ void ColorUtils(SomaXpCardAlertSMNormal somaXpCardAlertSMNormal, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(somaXpCardAlertSMNormal, view);
        int i4 = ColorUtils + 95;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
