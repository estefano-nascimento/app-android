package br.com.xpinc.finance.transference.scheduled_list.data.repository;

import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class TransferenceScheduledListRepository_Factory implements Factory<TransferenceScheduledListRepository> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<ITransferenceRequestHandler> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        TransferenceScheduledListRepository transferenceScheduledListRepositoryIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 39;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return transferenceScheduledListRepositoryIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private TransferenceScheduledListRepository_Factory(Provider<ITransferenceRequestHandler> provider) {
        this.IsEnabledMessage = provider;
    }

    private TransferenceScheduledListRepository IsEnabledMessage() {
        int i = 2 % 2;
        TransferenceScheduledListRepository transferenceScheduledListRepository = new TransferenceScheduledListRepository(this.IsEnabledMessage.get());
        int i2 = ColorUtils + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return transferenceScheduledListRepository;
    }

    public static TransferenceScheduledListRepository_Factory IsEnabledMessage(Provider<ITransferenceRequestHandler> provider) {
        int i = 2 % 2;
        TransferenceScheduledListRepository_Factory transferenceScheduledListRepository_Factory = new TransferenceScheduledListRepository_Factory(provider);
        int i2 = ColorUtilsCompanion + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return transferenceScheduledListRepository_Factory;
    }
}
