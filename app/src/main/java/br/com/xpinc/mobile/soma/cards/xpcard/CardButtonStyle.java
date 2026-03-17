package br.com.xpinc.mobile.soma.cards.xpcard;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lbr/com/xpinc/mobile/soma/cards/xpcard/CardButtonStyle;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "ColorUtils", "FlutterError", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CardButtonStyle {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final /* synthetic */ EnumEntries IsEnabledMessage;
    private static final /* synthetic */ CardButtonStyle[] IsEnabledMessageCompanion;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion = 1;
    public static final CardButtonStyle ColorUtils = new CardButtonStyle("PRIMARY", 0);
    public static final CardButtonStyle FlutterError = new CardButtonStyle("SECONDARY", 1);
    public static final CardButtonStyle ColorUtilsCompanion = new CardButtonStyle("LOCKED", 2);

    private CardButtonStyle(String str, int i) {
    }

    static {
        CardButtonStyle[] cardButtonStyleArrIsEnabledMessage = IsEnabledMessage();
        IsEnabledMessageCompanion = cardButtonStyleArrIsEnabledMessage;
        IsEnabledMessage = EnumEntriesKt.enumEntries(cardButtonStyleArrIsEnabledMessage);
        INSTANCE = new Companion(null);
        int i = ToggleMessageCompanion + 25;
        WakelockPlusApi = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/soma/cards/xpcard/CardButtonStyle$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static CardButtonStyle valueOf(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 99;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        CardButtonStyle cardButtonStyle = (CardButtonStyle) Enum.valueOf(CardButtonStyle.class, str);
        int i4 = WakelockPlusApiCompanion + 101;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return cardButtonStyle;
    }

    public static CardButtonStyle[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 87;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        CardButtonStyle[] cardButtonStyleArr = (CardButtonStyle[]) IsEnabledMessageCompanion.clone();
        int i4 = Messages_gKt + 93;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return cardButtonStyleArr;
        }
        throw null;
    }

    private static final /* synthetic */ CardButtonStyle[] IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 59;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        CardButtonStyle[] cardButtonStyleArr = {ColorUtils, FlutterError, ColorUtilsCompanion};
        int i5 = i3 + 23;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return cardButtonStyleArr;
        }
        throw null;
    }
}
