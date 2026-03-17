package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/Platform;", "", "<init>", "(Ljava/lang/String;I)V", "", "toString", "()Ljava/lang/String;", "Undefined", "Portal", "Intranet", "Mobile"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Platform {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Platform[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public static final Platform Undefined = new Platform("Undefined", 0);
    public static final Platform Portal = new Platform("Portal", 1);
    public static final Platform Intranet = new Platform("Intranet", 2);
    public static final Platform Mobile = new Platform("Mobile", 3);

    private Platform(String str, int i) {
    }

    static {
        Platform[] platformArr$values = $values();
        $VALUES = platformArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(platformArr$values);
        int i = FlutterError + 125;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // java.lang.Enum
    public final String toString() {
        String str;
        int i = 2 % 2;
        int i2 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i2 == 1) {
            str = "Indefinido";
        } else if (i2 == 2) {
            str = "Portal";
        } else if (i2 != 3) {
            int i3 = IsEnabledMessage + 5;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            int i6 = i4 + 67;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str = "Mobile";
        } else {
            str = "Intranet";
        }
        int i8 = ColorUtilsCompanion + 109;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        return str;
    }

    public static Platform valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Platform platform = (Platform) Enum.valueOf(Platform.class, str);
        int i4 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return platform;
    }

    public static Platform[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Platform[] platformArr = (Platform[]) $VALUES.clone();
        int i4 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 15 / 0;
        }
        return platformArr;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[Platform.values().length];
            try {
                iArr[Platform.Undefined.ordinal()] = 1;
                int i = FlutterError + 63;
                IsEnabledMessage = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Platform.Portal.ordinal()] = 2;
                int i3 = IsEnabledMessage + 47;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Platform.Intranet.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Platform.Mobile.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i5 = FlutterError + 3;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    public static EnumEntries<Platform> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        EnumEntries<Platform> enumEntries = $ENTRIES;
        int i5 = i3 + 75;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return enumEntries;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ Platform[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 17;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Platform[] platformArr = {Undefined, Portal, Intranet, Mobile};
        int i5 = i2 + 7;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 16 / 0;
        }
        return platformArr;
    }
}
