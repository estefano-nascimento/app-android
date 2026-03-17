package br.com.xpinc.plugin.digital_wallet.model;

import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/plugin/digital_wallet/model/CardNetwork;", "", "<init>", "(Ljava/lang/String;I)V", "VISA", "MASTERCARD"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CardNetwork {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public static final CardNetwork VISA = new CardNetwork("VISA", 0);
    public static final CardNetwork MASTERCARD = new CardNetwork("MASTERCARD", 1);
    private static final /* synthetic */ CardNetwork[] $VALUES = $values();

    private CardNetwork(String str, int i) {
    }

    static {
        int i = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 23 / 0;
        }
    }

    public static CardNetwork[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CardNetwork[] cardNetworkArr = (CardNetwork[]) $VALUES.clone();
        int i4 = ColorUtils + 121;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return cardNetworkArr;
    }

    public static CardNetwork valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        CardNetwork cardNetwork = (CardNetwork) Enum.valueOf(CardNetwork.class, str);
        if (i3 != 0) {
            int i4 = 97 / 0;
        }
        int i5 = ColorUtilsCompanion + 43;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return cardNetwork;
    }

    private static final /* synthetic */ CardNetwork[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        CardNetwork[] cardNetworkArr = {VISA, MASTERCARD};
        int i5 = i3 + 67;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return cardNetworkArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
