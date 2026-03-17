package br.com.xpinc.finance.financecomponents.error.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/error/model/ButtonType;", "", "<init>", "(Ljava/lang/String;I)V", "REQUEST_LOADING", "REQUEST_NAVIGATION"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ButtonType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ButtonType[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    public static final ButtonType REQUEST_LOADING = new ButtonType("REQUEST_LOADING", 0);
    public static final ButtonType REQUEST_NAVIGATION = new ButtonType("REQUEST_NAVIGATION", 1);

    private ButtonType(String str, int i) {
    }

    static {
        ButtonType[] buttonTypeArr$values = $values();
        $VALUES = buttonTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(buttonTypeArr$values);
        int i = ColorUtilsCompanion + 87;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            int i2 = 53 / 0;
        }
    }

    public static ButtonType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ButtonType buttonType = (ButtonType) Enum.valueOf(ButtonType.class, str);
        int i4 = ColorUtils + 83;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return buttonType;
    }

    public static ButtonType[] values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ButtonType[] buttonTypeArr = (ButtonType[]) $VALUES.clone();
        int i4 = ColorUtils + 5;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return buttonTypeArr;
        }
        throw null;
    }

    public static EnumEntries<ButtonType> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        EnumEntries<ButtonType> enumEntries = $ENTRIES;
        int i5 = i3 + 55;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ ButtonType[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        ButtonType[] buttonTypeArr = {REQUEST_LOADING, REQUEST_NAVIGATION};
        int i5 = i3 + 29;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return buttonTypeArr;
    }
}
