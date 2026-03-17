package br.com.xpinc.finance.transference.commons.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t"}, d2 = {"Lbr/com/xpinc/finance/transference/commons/model/IntentOptions;", "", "<init>", "(Ljava/lang/String;I)V", "WITH_PIX_ACCOUNT", "WITH_PIX_KEY", "WITH_PIX_TEF", "WITH_COMING_SOON_PIX", "WITH_COMING_SOON_TEF", "WITH_MAINTENANCE_SCREEN_BLOCKER"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class IntentOptions {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ IntentOptions[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessage;
    public static final IntentOptions WITH_PIX_ACCOUNT = new IntentOptions("WITH_PIX_ACCOUNT", 0);
    public static final IntentOptions WITH_PIX_KEY = new IntentOptions("WITH_PIX_KEY", 1);
    public static final IntentOptions WITH_PIX_TEF = new IntentOptions("WITH_PIX_TEF", 2);
    public static final IntentOptions WITH_COMING_SOON_PIX = new IntentOptions("WITH_COMING_SOON_PIX", 3);
    public static final IntentOptions WITH_COMING_SOON_TEF = new IntentOptions("WITH_COMING_SOON_TEF", 4);
    public static final IntentOptions WITH_MAINTENANCE_SCREEN_BLOCKER = new IntentOptions("WITH_MAINTENANCE_SCREEN_BLOCKER", 5);

    private IntentOptions(String str, int i) {
    }

    static {
        IntentOptions[] intentOptionsArr$values = $values();
        $VALUES = intentOptionsArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(intentOptionsArr$values);
        int i = IsEnabledMessage + 31;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public static IntentOptions valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return (IntentOptions) Enum.valueOf(IntentOptions.class, str);
        }
        throw null;
    }

    public static IntentOptions[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IntentOptions[] intentOptionsArr = (IntentOptions[]) $VALUES.clone();
        int i4 = FlutterError + 119;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return intentOptionsArr;
    }

    public static EnumEntries<IntentOptions> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 1;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<IntentOptions> enumEntries = $ENTRIES;
        int i5 = i2 + 55;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ IntentOptions[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return new IntentOptions[]{WITH_PIX_ACCOUNT, WITH_PIX_KEY, WITH_PIX_TEF, WITH_COMING_SOON_PIX, WITH_COMING_SOON_TEF, WITH_MAINTENANCE_SCREEN_BLOCKER};
        }
        IntentOptions[] intentOptionsArr = new IntentOptions[64];
        intentOptionsArr[1] = WITH_PIX_ACCOUNT;
        intentOptionsArr[1] = WITH_PIX_KEY;
        intentOptionsArr[2] = WITH_PIX_TEF;
        intentOptionsArr[4] = WITH_COMING_SOON_PIX;
        intentOptionsArr[5] = WITH_COMING_SOON_TEF;
        intentOptionsArr[5] = WITH_MAINTENANCE_SCREEN_BLOCKER;
        return intentOptionsArr;
    }
}
