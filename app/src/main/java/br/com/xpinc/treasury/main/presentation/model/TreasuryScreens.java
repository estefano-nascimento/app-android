package br.com.xpinc.treasury.main.presentation.model;

import com.dynatrace.android.agent.Global;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r"}, d2 = {"Lbr/com/xpinc/treasury/main/presentation/model/TreasuryScreens;", "", "", "type", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "Companion", "CONFIRMATION", "SUCCESS", "SCHEDULER", "UNKNOWN"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasuryScreens {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TreasuryScreens[] $VALUES;
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String type;
    public static final TreasuryScreens CONFIRMATION = new TreasuryScreens("CONFIRMATION", 0, "confirmation");
    public static final TreasuryScreens SUCCESS = new TreasuryScreens("SUCCESS", 1, FirebaseAnalytics.Param.SUCCESS);
    public static final TreasuryScreens SCHEDULER = new TreasuryScreens("SCHEDULER", 2, "scheduler");
    public static final TreasuryScreens UNKNOWN = new TreasuryScreens("UNKNOWN", 3, Global.UNKNOWN);

    private TreasuryScreens(String str, int i, String str2) {
        this.type = str2;
    }

    static {
        TreasuryScreens[] treasuryScreensArr$values = $values();
        $VALUES = treasuryScreensArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(treasuryScreensArr$values);
        INSTANCE = new Companion(null);
        int i = ColorUtils + 59;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/treasury/main/presentation/model/TreasuryScreens$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/treasury/main/presentation/model/TreasuryScreens;", "ColorUtils", "(Ljava/lang/String;)Lbr/com/xpinc/treasury/main/presentation/model/TreasuryScreens;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static TreasuryScreens ColorUtils(String p0) {
            TreasuryScreens[] treasuryScreensArrValues;
            int length;
            TreasuryScreens treasuryScreens;
            int i = 2 % 2;
            int i2 = ColorUtils + 109;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                treasuryScreensArrValues = TreasuryScreens.values();
                length = treasuryScreensArrValues.length;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                treasuryScreensArrValues = TreasuryScreens.values();
                length = treasuryScreensArrValues.length;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    treasuryScreens = null;
                    break;
                }
                treasuryScreens = treasuryScreensArrValues[i3];
                if (!Intrinsics.areEqual(treasuryScreens.getType(), p0)) {
                    i3++;
                } else {
                    int i4 = ColorUtils + 87;
                    IsEnabledMessageCompanion = i4 % 128;
                    if (i4 % 2 != 0) {
                        int i5 = 84 / 0;
                    }
                }
            }
            if (treasuryScreens == null) {
                int i6 = IsEnabledMessageCompanion + 125;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                treasuryScreens = TreasuryScreens.UNKNOWN;
                if (i7 == 0) {
                    int i8 = 51 / 0;
                }
            }
            return treasuryScreens;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static TreasuryScreens valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TreasuryScreens treasuryScreens = (TreasuryScreens) Enum.valueOf(TreasuryScreens.class, str);
        int i4 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return treasuryScreens;
    }

    public static TreasuryScreens[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (TreasuryScreens[]) $VALUES.clone();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.type;
        int i4 = i3 + 39;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static EnumEntries<TreasuryScreens> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        EnumEntries<TreasuryScreens> enumEntries = $ENTRIES;
        if (i3 != 0) {
            int i4 = 58 / 0;
        }
        return enumEntries;
    }

    private static final /* synthetic */ TreasuryScreens[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 7;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        TreasuryScreens[] treasuryScreensArr = {CONFIRMATION, SUCCESS, SCHEDULER, UNKNOWN};
        int i5 = i2 + 97;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 77 / 0;
        }
        return treasuryScreensArr;
    }
}
