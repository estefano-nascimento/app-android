package br.com.xpinc.finance.financecomponents.error;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.content.ContextCompat;
import br.com.xpinc.finance.financecomponents.error.databinding.ErrorViewBinding;
import br.com.xpinc.finance.financecomponents.error.model.ButtonVO;
import br.com.xpinc.finance.financecomponents.error.model.CallToActionVO;
import br.com.xpinc.finance.financecomponents.error.model.ErrorVO;
import br.com.xpinc.finance.financecomponents.error.model.TextVO;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.messaging.Constants;
import com.google.zxing.oned.rss.expanded.decoders.DecodedChar;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.cells.SomaCellCardView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\r\u0010\u0014J\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0011\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u0016R.\u0010\u001b\u001a\u0004\u0018\u00010\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u00158\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010\u0016R:\u0010!\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010 2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010 8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R:\u0010'\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010 2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010 8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R\u0014\u0010+\u001a\u00020*8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b+\u0010,"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/error/ErrorView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lbr/com/xpinc/finance/financecomponents/error/model/ButtonVO;", "p0", "", "ColorUtils", "(Lbr/com/xpinc/finance/financecomponents/error/model/ButtonVO;)V", "Lbr/com/xpinc/finance/financecomponents/error/model/TextVO;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/financecomponents/error/model/TextVO;)Ljava/lang/String;", "Lbr/com/xpinc/finance/financecomponents/error/model/CallToActionVO;", "(Lbr/com/xpinc/finance/financecomponents/error/model/CallToActionVO;)V", "Lbr/com/xpinc/finance/financecomponents/error/model/ErrorVO;", "(Lbr/com/xpinc/finance/financecomponents/error/model/ErrorVO;)V", "ColorUtilsCompanion", "()V", "IsEnabledMessage", "value", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lbr/com/xpinc/finance/financecomponents/error/model/ErrorVO;", "getError", "()Lbr/com/xpinc/finance/financecomponents/error/model/ErrorVO;", "setError", "Lkotlin/Function0;", "setOnButtonClickListener", "Lkotlin/jvm/functions/Function0;", "getSetOnButtonClickListener", "()Lkotlin/jvm/functions/Function0;", "setSetOnButtonClickListener", "(Lkotlin/jvm/functions/Function0;)V", "setOnCallToActionClickLister", "getSetOnCallToActionClickLister", "setSetOnCallToActionClickLister", "Lbr/com/xpinc/finance/financecomponents/error/databinding/ErrorViewBinding;", "FlutterError", "Lbr/com/xpinc/finance/financecomponents/error/databinding/ErrorViewBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ErrorView extends LinearLayout {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final ErrorViewBinding FlutterError;
    private ErrorVO error;
    private Function0<Unit> setOnButtonClickListener;
    private Function0<Unit> setOnCallToActionClickLister;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i;
        int i8 = (~(i7 | i4)) | i2;
        int i9 = i4 | i2 | i7;
        int i10 = i2 + i + i5 + (1159740906 * i3) + ((-617157175) * i6);
        int i11 = i10 * i10;
        int i12 = ((i2 * 934236018) - 2089811968) + (934236018 * i) + (i8 * (-953110385)) + ((-953110385) * i9) + (953110385 * i7) + ((-18874368) * i5) + (1488977920 * i3) + (2111832064 * i6) + (2070937600 * i11);
        int i13 = (i2 * (-824977050)) + 1921657099 + (i * (-824977050)) + (i8 * (-923)) + (i9 * (-923)) + (i7 * 923) + (i5 * (-824977973)) + (i3 * (-135083378)) + (i6 * 1125239651) + (i11 * 298844160);
        return i12 + ((i13 * i13) * 2098200576) != 1 ? IsEnabledMessage(objArr) : ColorUtils(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ErrorView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = IsEnabledMessageCompanion + 119;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            int i6 = i4 + 57;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i9 = ColorUtilsCompanion + 7;
            IsEnabledMessageCompanion = i9 % 128;
            i = i9 % 2 != 0 ? 1 : 0;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ErrorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ErrorViewBinding errorViewBindingIsEnabledMessage = ErrorViewBinding.IsEnabledMessage(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(errorViewBindingIsEnabledMessage, "");
        this.FlutterError = errorViewBindingIsEnabledMessage;
    }

    public final void setError(ErrorVO errorVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.error = errorVO;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.error = errorVO;
        if (errorVO != null) {
            IsEnabledMessageCompanion(errorVO);
            IsEnabledMessage(errorVO);
            ButtonVO buttonVO = errorVO.getButtonVO();
            if (buttonVO != null) {
                int i3 = ColorUtilsCompanion + 69;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                ColorUtils(buttonVO);
            }
            CallToActionVO callToActionVO = errorVO.getCallToActionVO();
            if (callToActionVO != null) {
                int i5 = ColorUtilsCompanion + 49;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                ColorUtils(callToActionVO);
            }
        }
        int i7 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function0 function0 = (Function0) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        int i4 = IsEnabledMessageCompanion + 61;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setSetOnButtonClickListener(final kotlin.jvm.functions.Function0<kotlin.Unit> r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.financecomponents.error.ErrorView.IsEnabledMessageCompanion
            int r1 = r1 + 33
            int r2 = r1 % 128
            br.com.xpinc.finance.financecomponents.error.ErrorView.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            r3.setOnButtonClickListener = r4
            r1 = 97
            int r1 = r1 / 0
            if (r4 == 0) goto L27
            goto L1b
        L17:
            r3.setOnButtonClickListener = r4
            if (r4 == 0) goto L27
        L1b:
            br.com.xpinc.finance.financecomponents.error.databinding.ErrorViewBinding r1 = r3.FlutterError
            com.xpinc.soma.buttons.SomaButton r1 = r1.FlutterError
            br.com.xpinc.finance.financecomponents.error.ErrorView$$ExternalSyntheticLambda0 r2 = new br.com.xpinc.finance.financecomponents.error.ErrorView$$ExternalSyntheticLambda0
            r2.<init>()
            r1.setOnClickListener(r2)
        L27:
            int r4 = br.com.xpinc.finance.financecomponents.error.ErrorView.IsEnabledMessageCompanion
            int r4 = r4 + 119
            int r1 = r4 % 128
            br.com.xpinc.finance.financecomponents.error.ErrorView.ColorUtilsCompanion = r1
            int r4 = r4 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.error.ErrorView.setSetOnButtonClickListener(kotlin.jvm.functions.Function0):void");
    }

    private static final void FlutterError(Function0 function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
        } else {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
            int i3 = 61 / 0;
        }
    }

    public final void setSetOnCallToActionClickLister(final Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.setOnCallToActionClickLister = function0;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.setOnCallToActionClickLister = function0;
        if (function0 != null) {
            this.FlutterError.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.finance.financecomponents.error.ErrorView$$ExternalSyntheticLambda1
                private static int ColorUtils = 1;
                private static int ColorUtilsCompanion;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = 2 % 2;
                    int i4 = ColorUtilsCompanion + 99;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    ErrorView.FlutterError(-1824966625, 1824966626, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), new Object[]{function0, view});
                    int i6 = ColorUtilsCompanion + 53;
                    ColorUtils = i6 % 128;
                    int i7 = i6 % 2;
                }
            });
        }
        int i3 = ColorUtilsCompanion + 25;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 57 / 0;
        }
    }

    private final void ColorUtils(ButtonVO p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i2 % 128;
        SomaButton somaButton = (i2 % 2 != 0 ? this.FlutterError : this.FlutterError).FlutterError;
        somaButton.setVisibility(0);
        somaButton.setText(IsEnabledMessageCompanion(p0.getTextVO()));
        int i3 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private final String IsEnabledMessageCompanion(TextVO p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 47;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (p0 instanceof TextVO.TextResVO) {
            int i5 = i2 + 65;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                String string = getResources().getString(((TextVO.TextResVO) p0).getValueRes());
                Intrinsics.checkNotNullExpressionValue(string, "");
                return string;
            }
            String string2 = getResources().getString(((TextVO.TextResVO) p0).getValueRes());
            Intrinsics.checkNotNullExpressionValue(string2, "");
            int i6 = 21 / 0;
            return string2;
        }
        if (p0 instanceof TextVO.TextStringVO) {
            return ((TextVO.TextStringVO) p0).getValue();
        }
        throw new NoWhenBranchMatchedException();
    }

    private final void ColorUtils(CallToActionVO p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaCellCardView somaCellCardView = this.FlutterError.ColorUtilsCompanion;
        somaCellCardView.setVisibility(0);
        somaCellCardView.setHasAction(true);
        somaCellCardView.setHasDivider(false);
        somaCellCardView.setTitle(IsEnabledMessageCompanion(p0.getMessage()));
        somaCellCardView.setIconDrawable(ContextCompat.getDrawable(somaCellCardView.getContext(), p0.getIcon()));
        int i4 = ColorUtilsCompanion + 121;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessageCompanion(ErrorVO p0) {
        int i = 2 % 2;
        AppCompatImageView appCompatImageView = this.FlutterError.IsEnabledMessage;
        Drawable drawable = ContextCompat.getDrawable(appCompatImageView.getContext(), p0.getIcon().getValueRes());
        appCompatImageView.setLayoutParams(new ConstraintLayout.LayoutParams(appCompatImageView.getResources().getDimensionPixelOffset(p0.getIcon().getHeightRes()), appCompatImageView.getResources().getDimensionPixelSize(p0.getIcon().getWidthRes())));
        appCompatImageView.setImageDrawable(drawable);
        Integer colorRes = p0.getIcon().getColorRes();
        if (colorRes != null) {
            appCompatImageView.setColorFilter(new PorterDuffColorFilter(ContextCompat.getColor(appCompatImageView.getContext(), colorRes.intValue()), PorterDuff.Mode.SRC_IN));
        }
        ColorUtilsCompanion();
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.ColorUtils(this.FlutterError.ColorUtils);
        constraintSet.FlutterError(this.FlutterError.IsEnabledMessage.getId(), 6, 0, 6);
        constraintSet.FlutterError(this.FlutterError.IsEnabledMessage.getId(), 7, 0, 7);
        constraintSet.IsEnabledMessageCompanion(this.FlutterError.ColorUtils);
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage(ErrorVO p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ErrorViewBinding errorViewBinding = this.FlutterError;
            errorViewBinding.Messages_gKt.setText(IsEnabledMessageCompanion(p0.getHeading()));
            errorViewBinding.IsEnabledMessageCompanion.setText(IsEnabledMessageCompanion(p0.getDescription()));
            throw null;
        }
        ErrorViewBinding errorViewBinding2 = this.FlutterError;
        errorViewBinding2.Messages_gKt.setText(IsEnabledMessageCompanion(p0.getHeading()));
        errorViewBinding2.IsEnabledMessageCompanion.setText(IsEnabledMessageCompanion(p0.getDescription()));
        int i3 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function0 function0 = (Function0) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function0, view);
        int i4 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    public final Function0<Unit> getSetOnCallToActionClickLister() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Function0<Unit> function0 = this.setOnCallToActionClickLister;
        int i5 = i3 + 109;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return function0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Function0<Unit> getSetOnButtonClickListener() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.setOnButtonClickListener;
        }
        throw null;
    }

    public final ErrorVO getError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.error;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ void ColorUtilsCompanion(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                FlutterError(function0);
                Callback.onClick_exit();
                int i4 = 62 / 0;
            } else {
                FlutterError(function0);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                FlutterError(1697546677, -1697546677, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), new Object[]{function0});
            } else {
                FlutterError(1697546677, -1697546677, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), new Object[]{function0});
                Callback.onClick_exit();
                throw null;
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    private static final void IsEnabledMessage(Function0 function0) {
        FlutterError(1697546677, -1697546677, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), new Object[]{function0});
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ErrorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ErrorView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void FlutterError(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function0, view);
        if (i3 == 0) {
            int i4 = 36 / 0;
        }
    }
}
