package br.com.xpinc.stock.home.automatedwallet.domain;

import br.com.xpinc.stock.home.automatedwallet.data.AutomatedWalletRepository;
import br.com.xpinc.stock.home.automatedwallet.data.model.AutomatedWallet;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/home/automatedwallet/domain/AutomatedWalletInteractorImpl;", "Lbr/com/xpinc/stock/home/automatedwallet/domain/AutomatedWalletInteractor;", "Lbr/com/xpinc/stock/home/automatedwallet/data/AutomatedWalletRepository;", "p0", "<init>", "(Lbr/com/xpinc/stock/home/automatedwallet/data/AutomatedWalletRepository;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/home/automatedwallet/data/model/AutomatedWallet;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "Lbr/com/xpinc/stock/home/automatedwallet/data/AutomatedWalletRepository;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AutomatedWalletInteractorImpl implements AutomatedWalletInteractor {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AutomatedWalletRepository FlutterError;

    @Inject
    public AutomatedWalletInteractorImpl(AutomatedWalletRepository automatedWalletRepository) {
        Intrinsics.checkNotNullParameter(automatedWalletRepository, "");
        this.FlutterError = automatedWalletRepository;
    }

    @Override // br.com.xpinc.stock.home.automatedwallet.domain.AutomatedWalletInteractor
    public final Single<AutomatedWallet> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError.IsEnabledMessage();
        }
        this.FlutterError.IsEnabledMessage();
        throw null;
    }
}
