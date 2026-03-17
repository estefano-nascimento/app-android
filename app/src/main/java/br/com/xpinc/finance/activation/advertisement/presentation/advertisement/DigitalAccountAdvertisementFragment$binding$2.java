package br.com.xpinc.finance.activation.advertisement.presentation.advertisement;

import android.view.LayoutInflater;
import br.com.xpinc.finance.activation.advertisement.databinding.FragmentDigitalAccountAdvertisementBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountAdvertisementFragment$binding$2 extends FunctionReferenceImpl implements Function1<LayoutInflater, FragmentDigitalAccountAdvertisementBinding> {
    public static final DigitalAccountAdvertisementFragment$binding$2 ColorUtils = new DigitalAccountAdvertisementFragment$binding$2();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    public final FragmentDigitalAccountAdvertisementBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        FragmentDigitalAccountAdvertisementBinding fragmentDigitalAccountAdvertisementBindingFlutterError;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(layoutInflater, "");
            fragmentDigitalAccountAdvertisementBindingFlutterError = FragmentDigitalAccountAdvertisementBinding.FlutterError(layoutInflater);
            int i3 = 97 / 0;
        } else {
            Intrinsics.checkNotNullParameter(layoutInflater, "");
            fragmentDigitalAccountAdvertisementBindingFlutterError = FragmentDigitalAccountAdvertisementBinding.FlutterError(layoutInflater);
        }
        int i4 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return fragmentDigitalAccountAdvertisementBindingFlutterError;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ FragmentDigitalAccountAdvertisementBinding invoke(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessage = i2 % 128;
        LayoutInflater layoutInflater2 = layoutInflater;
        if (i2 % 2 == 0) {
            IsEnabledMessage(layoutInflater2);
            throw null;
        }
        FragmentDigitalAccountAdvertisementBinding fragmentDigitalAccountAdvertisementBindingIsEnabledMessage = IsEnabledMessage(layoutInflater2);
        int i3 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return fragmentDigitalAccountAdvertisementBindingIsEnabledMessage;
    }

    DigitalAccountAdvertisementFragment$binding$2() {
        super(1, FragmentDigitalAccountAdvertisementBinding.class, "FlutterError", "FlutterError(Landroid/view/LayoutInflater;)Lbr/com/xpinc/finance/activation/advertisement/databinding/FragmentDigitalAccountAdvertisementBinding;", 0);
    }

    static {
        int i = IsEnabledMessageCompanion + 27;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 70 / 0;
        }
    }
}
