package br.com.xpinc.plugin.digital_wallet.model;

import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b"}, d2 = {"Lbr/com/xpinc/plugin/digital_wallet/model/WalletSdkState;", "", "<init>", "(Ljava/lang/String;I)V", "REQUIRE_UPDATE", "REQUIRE_ACTIVATE", "READY", "NOT_SUPPORTED", "FEATURE_DISABLED"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class WalletSdkState {
    private static int ColorUtils = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    public static final WalletSdkState REQUIRE_UPDATE = new WalletSdkState("REQUIRE_UPDATE", 0);
    public static final WalletSdkState REQUIRE_ACTIVATE = new WalletSdkState("REQUIRE_ACTIVATE", 1);
    public static final WalletSdkState READY = new WalletSdkState("READY", 2);
    public static final WalletSdkState NOT_SUPPORTED = new WalletSdkState("NOT_SUPPORTED", 3);
    public static final WalletSdkState FEATURE_DISABLED = new WalletSdkState("FEATURE_DISABLED", 4);
    private static final /* synthetic */ WalletSdkState[] $VALUES = $values();

    private WalletSdkState(String str, int i) {
    }

    static {
        int i = IsEnabledMessageCompanion + 105;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    public static WalletSdkState[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        WalletSdkState[] walletSdkStateArr = (WalletSdkState[]) $VALUES.clone();
        int i4 = FlutterError + 27;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 8 / 0;
        }
        return walletSdkStateArr;
    }

    public static WalletSdkState valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        WalletSdkState walletSdkState = (WalletSdkState) Enum.valueOf(WalletSdkState.class, str);
        if (i3 != 0) {
            return walletSdkState;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ WalletSdkState[] $values() {
        WalletSdkState[] walletSdkStateArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 17;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            walletSdkStateArr = new WalletSdkState[2];
            walletSdkStateArr[1] = REQUIRE_UPDATE;
            walletSdkStateArr[1] = REQUIRE_ACTIVATE;
            walletSdkStateArr[2] = READY;
            walletSdkStateArr[3] = NOT_SUPPORTED;
            walletSdkStateArr[3] = FEATURE_DISABLED;
        } else {
            walletSdkStateArr = new WalletSdkState[]{REQUIRE_UPDATE, REQUIRE_ACTIVATE, READY, NOT_SUPPORTED, FEATURE_DISABLED};
        }
        int i4 = i2 + 109;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return walletSdkStateArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
