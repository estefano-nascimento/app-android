package br.com.xpinc.soma.assetcard.components.vo;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/vo/CardButtonStyle;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "IsEnabledMessage", "ColorUtilsCompanion", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CardButtonStyle {
    private static final /* synthetic */ EnumEntries ColorUtils;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final /* synthetic */ CardButtonStyle[] FlutterError;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    public static final CardButtonStyle IsEnabledMessage = new CardButtonStyle("PRIMARY", 0);
    public static final CardButtonStyle ColorUtilsCompanion = new CardButtonStyle("SECONDARY", 1);
    public static final CardButtonStyle IsEnabledMessageCompanion = new CardButtonStyle("LOCKED", 2);

    private CardButtonStyle(String str, int i) {
    }

    static {
        CardButtonStyle[] cardButtonStyleArrIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        FlutterError = cardButtonStyleArrIsEnabledMessageCompanion;
        ColorUtils = EnumEntriesKt.enumEntries(cardButtonStyleArrIsEnabledMessageCompanion);
        INSTANCE = new Companion(null);
        int i = WakelockPlusApi + 109;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/vo/CardButtonStyle$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static CardButtonStyle valueOf(String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (CardButtonStyle) Enum.valueOf(CardButtonStyle.class, str);
        }
        int i3 = 9 / 0;
        return (CardButtonStyle) Enum.valueOf(CardButtonStyle.class, str);
    }

    public static CardButtonStyle[] values() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 73;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        CardButtonStyle[] cardButtonStyleArr = (CardButtonStyle[]) FlutterError.clone();
        int i4 = WakelockPlusApiCompanion + 57;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return cardButtonStyleArr;
    }

    private static final /* synthetic */ CardButtonStyle[] IsEnabledMessageCompanion() {
        CardButtonStyle[] cardButtonStyleArr;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 47;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        if (i2 % 2 != 0) {
            cardButtonStyleArr = new CardButtonStyle[5];
            cardButtonStyleArr[0] = IsEnabledMessage;
            cardButtonStyleArr[0] = ColorUtilsCompanion;
            cardButtonStyleArr[5] = IsEnabledMessageCompanion;
        } else {
            cardButtonStyleArr = new CardButtonStyle[]{IsEnabledMessage, ColorUtilsCompanion, IsEnabledMessageCompanion};
        }
        int i4 = i3 + 23;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return cardButtonStyleArr;
    }
}
