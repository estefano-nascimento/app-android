package br.com.xpinc.financecomponenents.bottomsheet.transferenceoptions.domain;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/financecomponenents/bottomsheet/transferenceoptions/domain/SelectedTransferType;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessageCompanion", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SelectedTransferType {
    private static final /* synthetic */ SelectedTransferType[] ColorUtilsCompanion;
    private static int FlutterError = 0;
    private static final /* synthetic */ EnumEntries IsEnabledMessage;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    public static final SelectedTransferType IsEnabledMessageCompanion = new SelectedTransferType("Pix", 0);
    public static final SelectedTransferType ColorUtils = new SelectedTransferType("Ted", 1);

    private SelectedTransferType(String str, int i) {
    }

    static {
        SelectedTransferType[] selectedTransferTypeArrIsEnabledMessage = IsEnabledMessage();
        ColorUtilsCompanion = selectedTransferTypeArrIsEnabledMessage;
        IsEnabledMessage = EnumEntriesKt.enumEntries(selectedTransferTypeArrIsEnabledMessage);
        int i = ToggleMessageCompanion + 77;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    public static SelectedTransferType valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        SelectedTransferType selectedTransferType = (SelectedTransferType) Enum.valueOf(SelectedTransferType.class, str);
        int i4 = FlutterError + 67;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return selectedTransferType;
    }

    public static SelectedTransferType[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (SelectedTransferType[]) ColorUtilsCompanion.clone();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ SelectedTransferType[] IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        SelectedTransferType[] selectedTransferTypeArr = {IsEnabledMessageCompanion, ColorUtils};
        int i5 = i3 + 95;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return selectedTransferTypeArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
