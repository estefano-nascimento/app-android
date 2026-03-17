package br.com.xpinc.acquisition.checkout.fixedincome.main.presentation.model;

import com.dynatrace.android.agent.Global;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeScreens;", "", "", "type", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "Companion", "CONFIRMATION", "TERM", "SUCCESS", "UNKNOWN"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FixedIncomeScreens {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FixedIncomeScreens[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final String type;
    public static final FixedIncomeScreens CONFIRMATION = new FixedIncomeScreens("CONFIRMATION", 0, "confirmation");
    public static final FixedIncomeScreens TERM = new FixedIncomeScreens("TERM", 1, FirebaseAnalytics.Param.TERM);
    public static final FixedIncomeScreens SUCCESS = new FixedIncomeScreens("SUCCESS", 2, FirebaseAnalytics.Param.SUCCESS);
    public static final FixedIncomeScreens UNKNOWN = new FixedIncomeScreens("UNKNOWN", 3, Global.UNKNOWN);

    private FixedIncomeScreens(String str, int i, String str2) {
        this.type = str2;
    }

    static {
        FixedIncomeScreens[] fixedIncomeScreensArr$values = $values();
        $VALUES = fixedIncomeScreensArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(fixedIncomeScreensArr$values);
        INSTANCE = new Companion(null);
        int i = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeScreens$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeScreens;", "ColorUtils", "(Ljava/lang/String;)Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeScreens;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static FixedIncomeScreens ColorUtils(String p0) {
            FixedIncomeScreens fixedIncomeScreens;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            FixedIncomeScreens[] fixedIncomeScreensArrValues = FixedIncomeScreens.values();
            int length = fixedIncomeScreensArrValues.length;
            int i2 = 0;
            while (true) {
                fixedIncomeScreens = null;
                if (i2 >= length) {
                    break;
                }
                int i3 = FlutterError + 89;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    Intrinsics.areEqual(fixedIncomeScreensArrValues[i2].getType(), p0);
                    fixedIncomeScreens.hashCode();
                    throw null;
                }
                fixedIncomeScreens = fixedIncomeScreensArrValues[i2];
                if (Intrinsics.areEqual(fixedIncomeScreens.getType(), p0)) {
                    break;
                }
                i2++;
            }
            if (fixedIncomeScreens != null) {
                return fixedIncomeScreens;
            }
            int i4 = IsEnabledMessageCompanion + 15;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return FixedIncomeScreens.UNKNOWN;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static FixedIncomeScreens valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        FixedIncomeScreens fixedIncomeScreens = (FixedIncomeScreens) Enum.valueOf(FixedIncomeScreens.class, str);
        int i3 = FlutterError + 25;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return fixedIncomeScreens;
    }

    public static FixedIncomeScreens[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return (FixedIncomeScreens[]) $VALUES.clone();
        }
        throw null;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 33;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.type;
        int i5 = i2 + 49;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static EnumEntries<FixedIncomeScreens> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 99;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<FixedIncomeScreens> enumEntries = $ENTRIES;
        int i5 = i2 + 13;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return enumEntries;
        }
        throw null;
    }

    private static final /* synthetic */ FixedIncomeScreens[] $values() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 107;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        FixedIncomeScreens[] fixedIncomeScreensArr = {CONFIRMATION, TERM, SUCCESS, UNKNOWN};
        int i5 = i2 + 15;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return fixedIncomeScreensArr;
    }
}
