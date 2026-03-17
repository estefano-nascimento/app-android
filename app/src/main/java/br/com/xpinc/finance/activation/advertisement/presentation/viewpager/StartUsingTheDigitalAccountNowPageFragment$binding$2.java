package br.com.xpinc.finance.activation.advertisement.presentation.viewpager;

import android.view.LayoutInflater;
import br.com.xpinc.finance.activation.advertisement.databinding.FragmentStartUsingTheDigitalAccountNowHorizontalBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StartUsingTheDigitalAccountNowPageFragment$binding$2 extends FunctionReferenceImpl implements Function1<LayoutInflater, FragmentStartUsingTheDigitalAccountNowHorizontalBinding> {
    private static int ColorUtils = 0;
    public static final StartUsingTheDigitalAccountNowPageFragment$binding$2 ColorUtilsCompanion = new StartUsingTheDigitalAccountNowPageFragment$binding$2();
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public final FragmentStartUsingTheDigitalAccountNowHorizontalBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(layoutInflater, "");
            return FragmentStartUsingTheDigitalAccountNowHorizontalBinding.ColorUtilsCompanion(layoutInflater);
        }
        Intrinsics.checkNotNullParameter(layoutInflater, "");
        FragmentStartUsingTheDigitalAccountNowHorizontalBinding.ColorUtilsCompanion(layoutInflater);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ FragmentStartUsingTheDigitalAccountNowHorizontalBinding invoke(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FragmentStartUsingTheDigitalAccountNowHorizontalBinding fragmentStartUsingTheDigitalAccountNowHorizontalBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater);
        int i4 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return fragmentStartUsingTheDigitalAccountNowHorizontalBindingIsEnabledMessageCompanion;
        }
        throw null;
    }

    StartUsingTheDigitalAccountNowPageFragment$binding$2() {
        super(1, FragmentStartUsingTheDigitalAccountNowHorizontalBinding.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Landroid/view/LayoutInflater;)Lbr/com/xpinc/finance/activation/advertisement/databinding/FragmentStartUsingTheDigitalAccountNowHorizontalBinding;", 0);
    }

    static {
        int i = FlutterError + 55;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
