package br.com.xpinc.plugin.digital_wallet.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/plugin/digital_wallet/model/WalletException;", "Ljava/lang/RuntimeException;", "Lbr/com/xpinc/plugin/digital_wallet/model/WalletSdkInfo;", "walletSdkInfo", "<init>", "(Lbr/com/xpinc/plugin/digital_wallet/model/WalletSdkInfo;)V", "Lbr/com/xpinc/plugin/digital_wallet/model/WalletSdkInfo;", "getWalletSdkInfo", "()Lbr/com/xpinc/plugin/digital_wallet/model/WalletSdkInfo;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class WalletException extends RuntimeException {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final WalletSdkInfo walletSdkInfo;

    public WalletException(WalletSdkInfo walletSdkInfo) {
        Intrinsics.checkNotNullParameter(walletSdkInfo, "");
        this.walletSdkInfo = walletSdkInfo;
    }

    public final WalletSdkInfo getWalletSdkInfo() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        WalletSdkInfo walletSdkInfo = this.walletSdkInfo;
        int i5 = i3 + 125;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 87 / 0;
        }
        return walletSdkInfo;
    }
}
