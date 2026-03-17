package br.com.xpinc.finance.transference.lobby.di;

import br.com.xpinc.finance.transference.lobby.presentation.BankTransferLobbyActivity;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Module;
import dagger.android.ContributesAndroidInjector;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/finance/transference/lobby/di/BankTransferLobbyModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/finance/transference/lobby/presentation/BankTransferLobbyActivity;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/finance/transference/lobby/presentation/BankTransferLobbyActivity;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class BankTransferLobbyModuleBuilder {
    @ContributesAndroidInjector
    @ActivityScope
    public abstract BankTransferLobbyActivity IsEnabledMessageCompanion();
}
