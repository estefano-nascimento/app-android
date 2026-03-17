package br.com.xpinc.financecomponenents.recycler;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/InputMoneyType;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "IsEnabledMessage", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InputMoneyType {
    private static final /* synthetic */ EnumEntries ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final /* synthetic */ InputMoneyType[] FlutterError;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    public static final InputMoneyType IsEnabledMessage = new InputMoneyType("Billet", 0);
    public static final InputMoneyType ColorUtils = new InputMoneyType("GeneralMoney", 1);

    private InputMoneyType(String str, int i) {
    }

    static {
        InputMoneyType[] inputMoneyTypeArrIsEnabledMessage = IsEnabledMessage();
        FlutterError = inputMoneyTypeArrIsEnabledMessage;
        ColorUtilsCompanion = EnumEntriesKt.enumEntries(inputMoneyTypeArrIsEnabledMessage);
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ToggleMessageCompanion + 63;
        ToggleMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/InputMoneyType$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/financecomponenents/recycler/InputMoneyType;", "ColorUtils", "(Ljava/lang/Integer;)Lbr/com/xpinc/financecomponenents/recycler/InputMoneyType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        public static InputMoneyType ColorUtils(Integer p0) {
            InputMoneyType inputMoneyType;
            int i = 2 % 2;
            Object obj = null;
            if (p0 == null || p0.intValue() != 0) {
                inputMoneyType = (p0 == null || p0.intValue() != 1) ? null : InputMoneyType.ColorUtils;
            } else {
                int i2 = ColorUtils + 65;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    inputMoneyType = InputMoneyType.IsEnabledMessage;
                } else {
                    InputMoneyType inputMoneyType2 = InputMoneyType.IsEnabledMessage;
                    throw null;
                }
            }
            int i3 = ColorUtilsCompanion + 31;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                return inputMoneyType;
            }
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static InputMoneyType valueOf(String str) {
        InputMoneyType inputMoneyType;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            inputMoneyType = (InputMoneyType) Enum.valueOf(InputMoneyType.class, str);
            int i3 = 35 / 0;
        } else {
            inputMoneyType = (InputMoneyType) Enum.valueOf(InputMoneyType.class, str);
        }
        int i4 = IsEnabledMessageCompanion + 5;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return inputMoneyType;
        }
        throw null;
    }

    public static InputMoneyType[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        InputMoneyType[] inputMoneyTypeArr = (InputMoneyType[]) FlutterError.clone();
        int i4 = WakelockPlusApi + 35;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return inputMoneyTypeArr;
    }

    private static final /* synthetic */ InputMoneyType[] IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 59;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        InputMoneyType[] inputMoneyTypeArr = {IsEnabledMessage, ColorUtils};
        int i5 = i2 + 3;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return inputMoneyTypeArr;
    }
}
