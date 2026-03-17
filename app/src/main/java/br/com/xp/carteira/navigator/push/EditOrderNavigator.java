package br.com.xp.carteira.navigator.push;

import androidx.fragment.app.Fragment;
import br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity;
import br.com.xp.productoperations.redemption.presentation.RedemptionFlowActivity;
import br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewNavigation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J[\u0010\u0013\u001a\u00020\u00122\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J[\u0010\u0015\u001a\u00020\u00122\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xp/carteira/navigator/push/EditOrderNavigator;", "Lbr/com/xp/push/pendingItem/fragments/editOrder/presentation/EditOrderViewNavigation;", "<init>", "()V", "Landroidx/fragment/app/Fragment;", "p0", "", "p1", "", "p2", "p3", "", "p4", "", "p5", "p6", "p7", "p8", "", "ColorUtilsCompanion", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;ILjava/lang/String;ZDLjava/lang/String;ILjava/lang/String;)V", "ColorUtils", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;ILjava/lang/String;DLjava/lang/String;ILjava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EditOrderNavigator implements EditOrderViewNavigation {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    @Override // br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewNavigation
    public final void ColorUtilsCompanion(Fragment p0, String p1, int p2, String p3, boolean p4, double p5, String p6, int p7, String p8) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p3, "");
        Intrinsics.checkNotNullParameter(p6, "");
        if (p0 != null) {
            p0.startActivityForResult(AcquisitionFlowActivity.Companion.newInstance$default(AcquisitionFlowActivity.ColorUtils, p0.requireContext(), p1, p2, p3, p4, null, p5, p6, p8, null, 544, null), p7);
        }
        int i4 = ColorUtils + 17;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 19 / 0;
        }
    }

    @Override // br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewNavigation
    public final void ColorUtils(Fragment fragment, String str, int i, String str2, double d, String str3, int i2, String str4) {
        int i3 = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        if (fragment != null) {
            int i4 = IsEnabledMessage + 51;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                RedemptionFlowActivity.Companion companion = RedemptionFlowActivity.INSTANCE;
                fragment.startActivityForResult(RedemptionFlowActivity.Companion.IsEnabledMessageCompanion(fragment.requireContext(), str, i, str2, d, str3, str4), i2);
                int i5 = 5 / 0;
            } else {
                RedemptionFlowActivity.Companion companion2 = RedemptionFlowActivity.INSTANCE;
                fragment.startActivityForResult(RedemptionFlowActivity.Companion.IsEnabledMessageCompanion(fragment.requireContext(), str, i, str2, d, str3, str4), i2);
            }
        }
        int i6 = IsEnabledMessage + 77;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }
}
