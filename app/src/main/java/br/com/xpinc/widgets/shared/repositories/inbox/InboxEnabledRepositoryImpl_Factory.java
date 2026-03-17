package br.com.xpinc.widgets.shared.repositories.inbox;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class InboxEnabledRepositoryImpl_Factory implements Factory<InboxEnabledRepositoryImpl> {
    private static int FlutterError = 0;
    private static int Messages_gKt = 1;
    private final Provider<RemoteConfig> ColorUtils;
    private final Provider<XpIncBrandsRepository> ColorUtilsCompanion;
    private final Provider<SelectedFlavor> IsEnabledMessage;
    private final Provider<CustomerCache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        InboxEnabledRepositoryImpl inboxEnabledRepositoryImplIsEnabledMessage = IsEnabledMessage();
        int i4 = Messages_gKt + 63;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return inboxEnabledRepositoryImplIsEnabledMessage;
    }

    private InboxEnabledRepositoryImpl IsEnabledMessage() {
        int i = 2 % 2;
        InboxEnabledRepositoryImpl inboxEnabledRepositoryImpl = new InboxEnabledRepositoryImpl(this.ColorUtils.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i2 = Messages_gKt + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return inboxEnabledRepositoryImpl;
    }
}
