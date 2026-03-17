package br.com.xpinc.finance.transference.scheduled_list.presentation;

import br.com.xpinc.mobile.commons.signatureprovider.SignatureProvider;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class TransferenceScheduledListActivity_MembersInjector implements MembersInjector<TransferenceScheduledListActivity> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public static void ColorUtils(TransferenceScheduledListActivity transferenceScheduledListActivity, SignatureProvider signatureProvider) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        transferenceScheduledListActivity.signatureView = signatureProvider;
        int i4 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
