package br.com.xp.push.pendingItem.fragments.editOrder.presentation;

import androidx.fragment.app.Fragment;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001JX\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007H&JX\u0010\u0012\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007H&¨\u0006\u0013"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/editOrder/presentation/EditOrderViewNavigation;", "", "goToAcquisition", "", "fragment", "Landroidx/fragment/app/Fragment;", "investmentId", "", "productTypes", "", "productNickname", "showError", "", "previousAmount", "", "notificationId", "codeRequest", "scheduled", "goToRedemption", "push_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface EditOrderViewNavigation {
    void ColorUtils(Fragment fragment, String str, int i, String str2, double d, String str3, int i2, String str4);

    void ColorUtilsCompanion(Fragment fragment, String str, int i, String str2, boolean z, double d, String str3, int i2, String str4);

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        public static /* synthetic */ void goToAcquisition$default(EditOrderViewNavigation editOrderViewNavigation, Fragment fragment, String str, int i, String str2, boolean z, double d, String str3, int i2, String str4, int i3, Object obj) {
            String str5;
            int i4 = 2 % 2;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToAcquisition");
            }
            int i5 = IsEnabledMessage;
            int i6 = i5 + 41;
            ColorUtils = i6 % 128;
            double d2 = (i6 % 2 != 0 ? (i3 & 32) == 0 : (i3 & 53) == 0) ? d : 0.0d;
            if ((i3 & 256) != 0) {
                int i7 = i5 + 101;
                ColorUtils = i7 % 128;
                if (i7 % 2 == 0) {
                    int i8 = 60 / 0;
                }
                str5 = null;
            } else {
                str5 = str4;
            }
            editOrderViewNavigation.ColorUtilsCompanion(fragment, str, i, str2, z, d2, str3, i2, str5);
        }

        public static /* synthetic */ void goToRedemption$default(EditOrderViewNavigation editOrderViewNavigation, Fragment fragment, String str, int i, String str2, boolean z, double d, String str3, int i2, String str4, int i3, Object obj) {
            double d2;
            int i4 = 2 % 2;
            int i5 = ColorUtils;
            int i6 = i5 + 121;
            IsEnabledMessage = i6 % 128;
            Object obj2 = null;
            if (i6 % 2 != 0) {
                obj2.hashCode();
                throw null;
            }
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToRedemption");
            }
            if ((i3 & 32) != 0) {
                int i7 = i5 + 51;
                IsEnabledMessage = i7 % 128;
                d2 = i7 % 2 != 0 ? 1.0d : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            } else {
                d2 = d;
            }
            editOrderViewNavigation.ColorUtils(fragment, str, i, str2, d2, str3, i2, (i3 & 256) != 0 ? null : str4);
        }
    }
}
