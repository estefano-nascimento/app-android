package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation;

import android.content.res.Resources;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ToOtherOwnershipTransferenceUIModel_Factory implements Factory<ToOtherOwnershipTransferenceUIModel> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<Resources> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ToOtherOwnershipTransferenceUIModel toOtherOwnershipTransferenceUIModelIsEnabledMessage = IsEnabledMessage();
        if (i3 != 0) {
            int i4 = 41 / 0;
        }
        return toOtherOwnershipTransferenceUIModelIsEnabledMessage;
    }

    private ToOtherOwnershipTransferenceUIModel_Factory(Provider<Resources> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private ToOtherOwnershipTransferenceUIModel IsEnabledMessage() {
        int i = 2 % 2;
        ToOtherOwnershipTransferenceUIModel toOtherOwnershipTransferenceUIModel = new ToOtherOwnershipTransferenceUIModel(this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return toOtherOwnershipTransferenceUIModel;
    }

    public static ToOtherOwnershipTransferenceUIModel_Factory IsEnabledMessageCompanion(Provider<Resources> provider) {
        int i = 2 % 2;
        ToOtherOwnershipTransferenceUIModel_Factory toOtherOwnershipTransferenceUIModel_Factory = new ToOtherOwnershipTransferenceUIModel_Factory(provider);
        int i2 = FlutterError + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return toOtherOwnershipTransferenceUIModel_Factory;
        }
        throw null;
    }
}
