package br.com.xp.push.pendingItem.fragments.order.presentation;

import android.view.LayoutInflater;
import br.com.xp.push.databinding.FragmentOrderViewBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class OrderViewFragment$binding$2 extends FunctionReferenceImpl implements Function1<LayoutInflater, FragmentOrderViewBinding> {
    public static final OrderViewFragment$binding$2 ColorUtils = new OrderViewFragment$binding$2();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public final FragmentOrderViewBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(layoutInflater, "");
            FragmentOrderViewBinding.FlutterError(layoutInflater);
            throw null;
        }
        Intrinsics.checkNotNullParameter(layoutInflater, "");
        FragmentOrderViewBinding fragmentOrderViewBindingFlutterError = FragmentOrderViewBinding.FlutterError(layoutInflater);
        int i3 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return fragmentOrderViewBindingFlutterError;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ FragmentOrderViewBinding invoke(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentOrderViewBinding fragmentOrderViewBindingFlutterError = FlutterError(layoutInflater);
        int i4 = ColorUtilsCompanion + 17;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return fragmentOrderViewBindingFlutterError;
        }
        throw null;
    }

    OrderViewFragment$binding$2() {
        super(1, FragmentOrderViewBinding.class, "FlutterError", "FlutterError(Landroid/view/LayoutInflater;)Lbr/com/xp/push/databinding/FragmentOrderViewBinding;", 0);
    }

    static {
        int i = FlutterError + 13;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 43 / 0;
        }
    }
}
