package br.com.xpinc.finance.digitalaccount.biometry.presentation;

import android.view.LayoutInflater;
import br.com.xpinc.finance.digitalaccount.databinding.FragmentBiometryRegistrationIncentiveBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class BiometryRegistrationIncentiveFragment$binding$2 extends FunctionReferenceImpl implements Function1<LayoutInflater, FragmentBiometryRegistrationIncentiveBinding> {
    public static final BiometryRegistrationIncentiveFragment$binding$2 ColorUtils = new BiometryRegistrationIncentiveFragment$binding$2();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    public final FragmentBiometryRegistrationIncentiveBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(layoutInflater, "");
        FragmentBiometryRegistrationIncentiveBinding fragmentBiometryRegistrationIncentiveBindingFlutterError = FragmentBiometryRegistrationIncentiveBinding.FlutterError(layoutInflater);
        int i4 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 93 / 0;
        }
        return fragmentBiometryRegistrationIncentiveBindingFlutterError;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ FragmentBiometryRegistrationIncentiveBinding invoke(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentBiometryRegistrationIncentiveBinding fragmentBiometryRegistrationIncentiveBindingIsEnabledMessage = IsEnabledMessage(layoutInflater);
        int i4 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 63 / 0;
        }
        return fragmentBiometryRegistrationIncentiveBindingIsEnabledMessage;
    }

    BiometryRegistrationIncentiveFragment$binding$2() {
        super(1, FragmentBiometryRegistrationIncentiveBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lbr/com/xpinc/finance/digitalaccount/databinding/FragmentBiometryRegistrationIncentiveBinding;", 0);
    }

    static {
        int i = IsEnabledMessageCompanion + 111;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
