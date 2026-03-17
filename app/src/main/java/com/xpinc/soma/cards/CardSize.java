package com.xpinc.soma.cards;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lcom/xpinc/soma/cards/CardSize;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessage", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CardSize {
    private static final /* synthetic */ CardSize[] ColorUtils;
    public static final CardSize ColorUtilsCompanion;
    public static final CardSize IsEnabledMessage;
    private static final /* synthetic */ EnumEntries IsEnabledMessageCompanion;

    private CardSize(String str, int i) {
    }

    static {
        CardSize cardSize = new CardSize("SM", 0);
        IsEnabledMessage = cardSize;
        CardSize cardSize2 = new CardSize("MD", 1);
        ColorUtilsCompanion = cardSize2;
        CardSize[] cardSizeArr = {cardSize, cardSize2};
        ColorUtils = cardSizeArr;
        IsEnabledMessageCompanion = EnumEntriesKt.enumEntries(cardSizeArr);
    }

    public static CardSize valueOf(String str) {
        return (CardSize) Enum.valueOf(CardSize.class, str);
    }

    public static CardSize[] values() {
        return (CardSize[]) ColorUtils.clone();
    }
}
