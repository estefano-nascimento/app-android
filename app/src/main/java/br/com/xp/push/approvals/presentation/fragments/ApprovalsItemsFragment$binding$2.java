package br.com.xp.push.approvals.presentation.fragments;

import android.view.LayoutInflater;
import br.com.xp.push.databinding.FragmentApprovalsItemsBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class ApprovalsItemsFragment$binding$2 extends FunctionReferenceImpl implements Function1<LayoutInflater, FragmentApprovalsItemsBinding> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    public static final ApprovalsItemsFragment$binding$2 FlutterError = new ApprovalsItemsFragment$binding$2();
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    public final FragmentApprovalsItemsBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        FragmentApprovalsItemsBinding fragmentApprovalsItemsBindingFlutterError;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(layoutInflater, "");
            fragmentApprovalsItemsBindingFlutterError = FragmentApprovalsItemsBinding.FlutterError(layoutInflater);
            int i3 = 54 / 0;
        } else {
            Intrinsics.checkNotNullParameter(layoutInflater, "");
            fragmentApprovalsItemsBindingFlutterError = FragmentApprovalsItemsBinding.FlutterError(layoutInflater);
        }
        int i4 = ColorUtils + 37;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return fragmentApprovalsItemsBindingFlutterError;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ FragmentApprovalsItemsBinding invoke(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FragmentApprovalsItemsBinding fragmentApprovalsItemsBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater);
        int i4 = IsEnabledMessageCompanion + 85;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return fragmentApprovalsItemsBindingIsEnabledMessageCompanion;
    }

    ApprovalsItemsFragment$binding$2() {
        super(1, FragmentApprovalsItemsBinding.class, "FlutterError", "FlutterError(Landroid/view/LayoutInflater;)Lbr/com/xp/push/databinding/FragmentApprovalsItemsBinding;", 0);
    }

    static {
        int i = ColorUtilsCompanion + 103;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
