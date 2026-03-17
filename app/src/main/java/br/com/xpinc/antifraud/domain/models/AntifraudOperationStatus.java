package br.com.xpinc.antifraud.domain.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationStatus;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "PENDING", "APPROVED", "DENIED", "ERROR", "NOTHING_TO_DO"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudOperationStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AntifraudOperationStatus[] $VALUES;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    private final int value;
    public static final AntifraudOperationStatus PENDING = new AntifraudOperationStatus("PENDING", 0, 1);
    public static final AntifraudOperationStatus APPROVED = new AntifraudOperationStatus("APPROVED", 1, 2);
    public static final AntifraudOperationStatus DENIED = new AntifraudOperationStatus("DENIED", 2, 3);
    public static final AntifraudOperationStatus ERROR = new AntifraudOperationStatus("ERROR", 3, 4);
    public static final AntifraudOperationStatus NOTHING_TO_DO = new AntifraudOperationStatus("NOTHING_TO_DO", 4, 5);

    private AntifraudOperationStatus(String str, int i, int i2) {
        this.value = i2;
    }

    static {
        AntifraudOperationStatus[] antifraudOperationStatusArr$values = $values();
        $VALUES = antifraudOperationStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(antifraudOperationStatusArr$values);
        INSTANCE = new Companion(null);
        int i = FlutterError + 45;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationStatus$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationStatus;", "ColorUtils", "(I)Lbr/com/xpinc/antifraud/domain/models/AntifraudOperationStatus;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static AntifraudOperationStatus ColorUtils(int p0) {
            Object obj;
            AntifraudOperationStatus antifraudOperationStatus;
            int i = 2 % 2;
            AntifraudOperationStatus[] antifraudOperationStatusArrValues = AntifraudOperationStatus.values();
            int length = antifraudOperationStatusArrValues.length;
            int i2 = FlutterError + 31;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 0;
            while (true) {
                obj = null;
                if (i4 >= length) {
                    antifraudOperationStatus = null;
                    break;
                }
                int i5 = FlutterError + 117;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    antifraudOperationStatusArrValues[i4].getValue();
                    throw null;
                }
                antifraudOperationStatus = antifraudOperationStatusArrValues[i4];
                if (antifraudOperationStatus.getValue() == p0) {
                    break;
                }
                i4++;
            }
            if (antifraudOperationStatus == null) {
                int i6 = FlutterError + 103;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    AntifraudOperationStatus antifraudOperationStatus2 = AntifraudOperationStatus.NOTHING_TO_DO;
                    obj.hashCode();
                    throw null;
                }
                antifraudOperationStatus = AntifraudOperationStatus.NOTHING_TO_DO;
            }
            int i7 = FlutterError + 37;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return antifraudOperationStatus;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static AntifraudOperationStatus valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (AntifraudOperationStatus) Enum.valueOf(AntifraudOperationStatus.class, str);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static AntifraudOperationStatus[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AntifraudOperationStatus[] antifraudOperationStatusArr = (AntifraudOperationStatus[]) $VALUES.clone();
        int i4 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return antifraudOperationStatusArr;
        }
        throw null;
    }

    public final int getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 69;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        int i4 = this.value;
        int i5 = i2 + 95;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 47 / 0;
        }
        return i4;
    }

    public static EnumEntries<AntifraudOperationStatus> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        EnumEntries<AntifraudOperationStatus> enumEntries = $ENTRIES;
        if (i3 == 0) {
            int i4 = 67 / 0;
        }
        return enumEntries;
    }

    private static final /* synthetic */ AntifraudOperationStatus[] $values() {
        AntifraudOperationStatus[] antifraudOperationStatusArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            antifraudOperationStatusArr = new AntifraudOperationStatus[5];
            antifraudOperationStatusArr[0] = PENDING;
            antifraudOperationStatusArr[1] = APPROVED;
            antifraudOperationStatusArr[2] = DENIED;
            antifraudOperationStatusArr[3] = ERROR;
            antifraudOperationStatusArr[3] = NOTHING_TO_DO;
        } else {
            antifraudOperationStatusArr = new AntifraudOperationStatus[]{PENDING, APPROVED, DENIED, ERROR, NOTHING_TO_DO};
        }
        int i4 = i3 + 13;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 93 / 0;
        }
        return antifraudOperationStatusArr;
    }
}
