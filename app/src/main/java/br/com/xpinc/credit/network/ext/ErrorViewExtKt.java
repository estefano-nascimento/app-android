package br.com.xpinc.credit.network.ext;

import android.content.Context;
import android.view.View;
import androidx.core.content.ContextCompat;
import br.com.xpinc.credit.network.R;
import br.com.xpinc.credit.network.databinding.CreditNetworkCommonErrorViewBinding;
import br.com.xpinc.credit.network.model.NetworkErrorType;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.feedback.SomaFeedback;
import com.xpinc.soma.feedback.model.SomaFeedbackVO;
import com.xpinc.soma.utils.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a+\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/credit/network/databinding/CreditNetworkCommonErrorViewBinding;", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "p0", "Lkotlin/Function0;", "", "p1", "ColorUtilsCompanion", "(Lbr/com/xpinc/credit/network/databinding/CreditNetworkCommonErrorViewBinding;Lbr/com/xpinc/credit/network/model/NetworkErrorType;Lkotlin/jvm/functions/Function0;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ErrorViewExtKt {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    private static final void FlutterError(Function0 function0) {
        int i = 2 % 2;
        if (function0 != null) {
            int i2 = IsEnabledMessage + 67;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            function0.invoke();
        }
        int i4 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final void ColorUtilsCompanion(CreditNetworkCommonErrorViewBinding creditNetworkCommonErrorViewBinding, NetworkErrorType networkErrorType, final Function0<Unit> function0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(creditNetworkCommonErrorViewBinding, "");
        creditNetworkCommonErrorViewBinding.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.credit.network.ext.ErrorViewExtKt$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 37;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    ErrorViewExtKt.IsEnabledMessageCompanion(function0, view);
                    int i4 = 82 / 0;
                } else {
                    ErrorViewExtKt.IsEnabledMessageCompanion(function0, view);
                }
                int i5 = ColorUtils + 87;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 29 / 0;
                }
            }
        });
        if (networkErrorType instanceof NetworkErrorType.Response) {
            NetworkErrorType.Response response = (NetworkErrorType.Response) networkErrorType;
            creditNetworkCommonErrorViewBinding.ColorUtilsCompanion.setViewObject(new SomaFeedbackVO(response.getTitle(), response.getSubtitle(), Integer.valueOf(R.drawable.IsEnabledMessage), null, 8, null));
            creditNetworkCommonErrorViewBinding.ColorUtilsCompanion.setIconColor(Integer.valueOf(ContextCompat.getColor(creditNetworkCommonErrorViewBinding.ColorUtilsCompanion.getContext(), R.color.ColorUtilsCompanion)));
            creditNetworkCommonErrorViewBinding.IsEnabledMessage.setText(creditNetworkCommonErrorViewBinding.ColorUtilsCompanion().getContext().getString(R.string.IsEnabledMessage));
            return;
        }
        if (networkErrorType instanceof NetworkErrorType.Network) {
            creditNetworkCommonErrorViewBinding.ColorUtilsCompanion.setViewObject(new SomaFeedbackVO(creditNetworkCommonErrorViewBinding.ColorUtilsCompanion().getContext().getString(R.string.IsEnabledMessageCompanion), creditNetworkCommonErrorViewBinding.ColorUtilsCompanion().getContext().getString(R.string.ColorUtils), Integer.valueOf(R.drawable.ColorUtils), null, 8, null));
            return;
        }
        if (!(networkErrorType instanceof NetworkErrorType.Custom)) {
            creditNetworkCommonErrorViewBinding.ColorUtilsCompanion.setViewObject(new SomaFeedbackVO(creditNetworkCommonErrorViewBinding.ColorUtilsCompanion().getContext().getString(R.string.FlutterError), creditNetworkCommonErrorViewBinding.ColorUtilsCompanion().getContext().getString(R.string.ColorUtilsCompanion), Integer.valueOf(R.drawable.ColorUtils), null, 8, null));
            return;
        }
        SomaFeedback somaFeedback = creditNetworkCommonErrorViewBinding.ColorUtilsCompanion;
        NetworkErrorType.Custom custom = (NetworkErrorType.Custom) networkErrorType;
        String title = custom.getTitle();
        String subtitle = custom.getSubtitle();
        Context context = creditNetworkCommonErrorViewBinding.ColorUtilsCompanion().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        somaFeedback.setViewObject(new SomaFeedbackVO(title, subtitle, Integer.valueOf(ContextExtensionKt.IsEnabledMessageCompanion(context, custom.getImageResource())), null, 8, null));
        int i2 = WhenMappings.$EnumSwitchMapping$0[custom.getType().ordinal()];
        if (i2 != 1) {
            int i3 = IsEnabledMessage;
            int i4 = i3 + 15;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0 ? i2 != 2 : i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            int i5 = i3 + 27;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            creditNetworkCommonErrorViewBinding.ColorUtilsCompanion.setIconColor(Integer.valueOf(ContextCompat.getColor(creditNetworkCommonErrorViewBinding.ColorUtilsCompanion.getContext(), R.color.IsEnabledMessage)));
        } else {
            creditNetworkCommonErrorViewBinding.ColorUtilsCompanion.setIconColor(Integer.valueOf(ContextCompat.getColor(creditNetworkCommonErrorViewBinding.ColorUtilsCompanion.getContext(), R.color.ColorUtilsCompanion)));
        }
        creditNetworkCommonErrorViewBinding.IsEnabledMessage.setText(custom.getButtonTitle());
        int i7 = IsEnabledMessage + 61;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[NetworkErrorType.Type.values().length];
            try {
                iArr[NetworkErrorType.Type.INFO.ordinal()] = 1;
                int i = IsEnabledMessageCompanion + 95;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NetworkErrorType.Type.ERROR.ordinal()] = 2;
                int i4 = IsEnabledMessageCompanion + 77;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i7 = IsEnabledMessageCompanion + 23;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        }
    }

    private static /* synthetic */ void FlutterError(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(function0);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 65;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function0, view);
        if (i3 != 0) {
            int i4 = 45 / 0;
        }
    }
}
