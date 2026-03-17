package br.com.xp.notificationcenter.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f"}, d2 = {"Lbr/com/xp/notificationcenter/domain/model/CentralVersion;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "V1", "V2", "UNKNOWN"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CentralVersion {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CentralVersion[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final int value;
    public static final CentralVersion V1 = new CentralVersion("V1", 0, 1);
    public static final CentralVersion V2 = new CentralVersion("V2", 1, 2);
    public static final CentralVersion UNKNOWN = new CentralVersion("UNKNOWN", 2, 0);

    private CentralVersion(String str, int i, int i2) {
        this.value = i2;
    }

    static {
        CentralVersion[] centralVersionArr$values = $values();
        $VALUES = centralVersionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(centralVersionArr$values);
        INSTANCE = new Companion(null);
        int i = IsEnabledMessageCompanion + 51;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/notificationcenter/domain/model/CentralVersion$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xp/notificationcenter/domain/model/CentralVersion;", "IsEnabledMessageCompanion", "(I)Lbr/com/xp/notificationcenter/domain/model/CentralVersion;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static CentralVersion IsEnabledMessageCompanion(int p0) {
            CentralVersion centralVersion;
            int i = 2 % 2;
            int i2 = FlutterError + 113;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            CentralVersion[] centralVersionArrValues = CentralVersion.values();
            int length = centralVersionArrValues.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    centralVersion = null;
                    break;
                }
                int i5 = FlutterError + 91;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                centralVersion = centralVersionArrValues[i4];
                if (centralVersion.getValue() == p0) {
                    break;
                }
                int i7 = FlutterError + 25;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                i4++;
            }
            if (centralVersion != null) {
                return centralVersion;
            }
            CentralVersion centralVersion2 = CentralVersion.UNKNOWN;
            int i9 = FlutterError + 109;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            return centralVersion2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static CentralVersion valueOf(String str) {
        CentralVersion centralVersion;
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            centralVersion = (CentralVersion) Enum.valueOf(CentralVersion.class, str);
            int i3 = 1 / 0;
        } else {
            centralVersion = (CentralVersion) Enum.valueOf(CentralVersion.class, str);
        }
        int i4 = ColorUtils + 65;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return centralVersion;
        }
        throw null;
    }

    public static CentralVersion[] values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        CentralVersion[] centralVersionArr = (CentralVersion[]) $VALUES.clone();
        int i4 = ColorUtilsCompanion + 87;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 24 / 0;
        }
        return centralVersionArr;
    }

    public final int getValue() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = this.value;
        int i5 = i3 + 41;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        throw null;
    }

    public static EnumEntries<CentralVersion> getEntries() {
        EnumEntries<CentralVersion> enumEntries;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            enumEntries = $ENTRIES;
            int i4 = 93 / 0;
        } else {
            enumEntries = $ENTRIES;
        }
        int i5 = i3 + 45;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ CentralVersion[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return new CentralVersion[]{V1, V2, UNKNOWN};
        }
        CentralVersion[] centralVersionArr = new CentralVersion[5];
        centralVersionArr[1] = V1;
        centralVersionArr[0] = V2;
        centralVersionArr[4] = UNKNOWN;
        return centralVersionArr;
    }
}
