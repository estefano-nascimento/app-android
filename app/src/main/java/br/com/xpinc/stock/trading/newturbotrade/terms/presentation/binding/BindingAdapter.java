package br.com.xpinc.stock.trading.newturbotrade.terms.presentation.binding;

import android.content.Context;
import android.widget.TextView;
import br.com.xpinc.stock.commons.extensions.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/terms/presentation/binding/BindingAdapter;", "", "<init>", "()V", "Landroid/widget/TextView;", "p0", "", "p1", "", "ColorUtils", "(Landroid/widget/TextView;Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BindingAdapter {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    public static final BindingAdapter INSTANCE = new BindingAdapter();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    private BindingAdapter() {
    }

    @androidx.databinding.BindingAdapter({"long_text"})
    @JvmStatic
    public static final void ColorUtils(TextView p0, String p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Context context = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            p0.setText(ContextExtensionKt.IsEnabledMessageCompanion(context, p1));
            return;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Context context2 = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        p0.setText(ContextExtensionKt.IsEnabledMessageCompanion(context2, p1));
        int i3 = 43 / 0;
    }

    static {
        int i = IsEnabledMessage + 79;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
