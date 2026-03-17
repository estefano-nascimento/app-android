package br.com.xpinc.mobile.commons.flavor;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\u0007j\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0005j\u0002\b\u0010j\u0002\b\u0011"}, d2 = {"Lbr/com/xpinc/mobile/commons/flavor/Flavor;", "", "<init>", "(Ljava/lang/String;I)V", "", "ColorUtils", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Companion", "WakelockPlusApiCompanioncodec2", "Messages_gKt", "WakelockPlusApi", "WakelockPlusApiCompanion", "ColorUtilsCompanion", "IsEnabledMessage", "FlutterError", "ToggleMessageCompanion", "ToggleMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Flavor {
    private static int ArtificialStackFrames = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final /* synthetic */ Flavor[] WakelockPlusApiCodec;
    private static final /* synthetic */ EnumEntries WakelockPlusApiCompanionExternalSyntheticLambda0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int _BOUNDARY = 1;
    private static int _CREATION;
    public static final Flavor WakelockPlusApiCompanioncodec2 = new Flavor("XP", 0);
    public static final Flavor Messages_gKt = new Flavor("WHG", 1);
    public static final Flavor WakelockPlusApi = new Flavor("PJ", 2);
    public static final Flavor WakelockPlusApiCompanion = new Flavor("TALER", 3);
    public static final Flavor IsEnabledMessageCompanion = new Flavor("AZIMUT", 4);
    public static final Flavor ColorUtilsCompanion = new Flavor("CLEAR", 5);
    public static final Flavor IsEnabledMessage = new Flavor("MODAL", 6);
    public static final Flavor FlutterError = new Flavor("HUB", 7);
    public static final Flavor ColorUtils = new Flavor("MONTEBRAVO", 8);
    public static final Flavor ToggleMessageCompanion = new Flavor("ORIZ", 9);
    public static final Flavor ToggleMessage = new Flavor("RICO", 10);

    private Flavor(String str, int i) {
    }

    static {
        Flavor[] flavorArrIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        WakelockPlusApiCodec = flavorArrIsEnabledMessageCompanion;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = EnumEntriesKt.enumEntries(flavorArrIsEnabledMessageCompanion);
        INSTANCE = new Companion(null);
        int i = _BOUNDARY + 115;
        _CREATION = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public final String ColorUtils() {
        int i = 2 % 2;
        if (!Intrinsics.areEqual(name(), "PJ")) {
            String strName = name();
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 93;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            return strName;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 49;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return "XP";
        }
        int i5 = 26 / 0;
        return "XP";
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/flavor/Flavor$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static Flavor valueOf(String str) {
        Flavor flavor;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            flavor = (Flavor) Enum.valueOf(Flavor.class, str);
            int i3 = 29 / 0;
        } else {
            flavor = (Flavor) Enum.valueOf(Flavor.class, str);
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 57;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return flavor;
    }

    public static Flavor[] values() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        Flavor[] flavorArr = (Flavor[]) WakelockPlusApiCodec.clone();
        int i3 = ArtificialStackFrames + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        return flavorArr;
    }

    private static final /* synthetic */ Flavor[] IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 21;
        int i3 = i2 % 128;
        ArtificialStackFrames = i3;
        int i4 = i2 % 2;
        Flavor[] flavorArr = {WakelockPlusApiCompanioncodec2, Messages_gKt, WakelockPlusApi, WakelockPlusApiCompanion, IsEnabledMessageCompanion, ColorUtilsCompanion, IsEnabledMessage, FlutterError, ColorUtils, ToggleMessageCompanion, ToggleMessage};
        int i5 = i3 + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 == 0) {
            return flavorArr;
        }
        throw null;
    }
}
