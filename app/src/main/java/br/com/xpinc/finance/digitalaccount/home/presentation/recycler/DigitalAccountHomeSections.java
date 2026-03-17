package br.com.xpinc.finance.digitalaccount.home.presentation.recycler;

import br.com.xpinc.financecomponenents.recycler.home.model.IHomeSections;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/recycler/DigitalAccountHomeSections;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSections;", "", "<init>", "(Ljava/lang/String;I)V", "ToggleMessage", "Messages_gKt", "WakelockPlusApiCompanion", "ColorUtils", "ColorUtilsCompanion", "WakelockPlusApi", "IsEnabledMessageCompanion", "FlutterError", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountHomeSections implements IHomeSections {
    private static int ArtificialStackFrames = 1;
    private static final /* synthetic */ EnumEntries ToggleMessageCompanion;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private static final /* synthetic */ DigitalAccountHomeSections[] WakelockPlusApiCompanionExternalSyntheticLambda1;
    private static int WakelockPlusApiCompanioncodec2;
    public static final DigitalAccountHomeSections ToggleMessage = new DigitalAccountHomeSections("TITLE", 0);
    public static final DigitalAccountHomeSections Messages_gKt = new DigitalAccountHomeSections("SHORTCUT", 1);
    public static final DigitalAccountHomeSections WakelockPlusApiCompanion = new DigitalAccountHomeSections("SERVICE", 2);
    public static final DigitalAccountHomeSections ColorUtils = new DigitalAccountHomeSections("BANK_CARD", 3);
    public static final DigitalAccountHomeSections ColorUtilsCompanion = new DigitalAccountHomeSections("ASSISTANCE", 4);
    public static final DigitalAccountHomeSections WakelockPlusApi = new DigitalAccountHomeSections("TRANSACTION", 5);
    public static final DigitalAccountHomeSections IsEnabledMessageCompanion = new DigitalAccountHomeSections("BANK_CARD_PORTABILITY", 6);
    public static final DigitalAccountHomeSections FlutterError = new DigitalAccountHomeSections("BANNER", 7);
    public static final DigitalAccountHomeSections IsEnabledMessage = new DigitalAccountHomeSections("BANNER_EXPANDABLE", 8);

    private DigitalAccountHomeSections(String str, int i) {
    }

    static {
        DigitalAccountHomeSections[] digitalAccountHomeSectionsArrIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        WakelockPlusApiCompanionExternalSyntheticLambda1 = digitalAccountHomeSectionsArrIsEnabledMessageCompanion;
        ToggleMessageCompanion = EnumEntriesKt.enumEntries(digitalAccountHomeSectionsArrIsEnabledMessageCompanion);
        int i = ArtificialStackFrames + 119;
        WakelockPlusApiCompanioncodec2 = i % 128;
        if (i % 2 != 0) {
            int i2 = 2 / 0;
        }
    }

    public static DigitalAccountHomeSections valueOf(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 95;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return (DigitalAccountHomeSections) Enum.valueOf(DigitalAccountHomeSections.class, str);
        }
        int i3 = 17 / 0;
        return (DigitalAccountHomeSections) Enum.valueOf(DigitalAccountHomeSections.class, str);
    }

    public static DigitalAccountHomeSections[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountHomeSections[] digitalAccountHomeSectionsArr = (DigitalAccountHomeSections[]) WakelockPlusApiCompanionExternalSyntheticLambda1.clone();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountHomeSectionsArr;
    }

    private static final /* synthetic */ DigitalAccountHomeSections[] IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 51;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        DigitalAccountHomeSections[] digitalAccountHomeSectionsArr = {ToggleMessage, Messages_gKt, WakelockPlusApiCompanion, ColorUtils, ColorUtilsCompanion, WakelockPlusApi, IsEnabledMessageCompanion, FlutterError, IsEnabledMessage};
        int i5 = i3 + 89;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        return digitalAccountHomeSectionsArr;
    }
}
