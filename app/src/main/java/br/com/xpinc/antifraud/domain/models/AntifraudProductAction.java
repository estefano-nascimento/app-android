package br.com.xpinc.antifraud.domain.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/AntifraudProductAction;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "CREATE_FRAUD_REPORT", "NOTIFY_MANUAL_ANALYSIS", "ENCOURAGE_FACIAL_REGISTER", "REQUEST_IDENTIFICATION_DOCUMENTS"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudProductAction {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AntifraudProductAction[] $VALUES;
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final int value;
    public static final AntifraudProductAction CREATE_FRAUD_REPORT = new AntifraudProductAction("CREATE_FRAUD_REPORT", 0, 2);
    public static final AntifraudProductAction NOTIFY_MANUAL_ANALYSIS = new AntifraudProductAction("NOTIFY_MANUAL_ANALYSIS", 1, 4);
    public static final AntifraudProductAction ENCOURAGE_FACIAL_REGISTER = new AntifraudProductAction("ENCOURAGE_FACIAL_REGISTER", 2, 5);
    public static final AntifraudProductAction REQUEST_IDENTIFICATION_DOCUMENTS = new AntifraudProductAction("REQUEST_IDENTIFICATION_DOCUMENTS", 3, 8);

    private AntifraudProductAction(String str, int i, int i2) {
        this.value = i2;
    }

    static {
        AntifraudProductAction[] antifraudProductActionArr$values = $values();
        $VALUES = antifraudProductActionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(antifraudProductActionArr$values);
        INSTANCE = new Companion(null);
        int i = ColorUtils + 57;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/AntifraudProductAction$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/antifraud/domain/models/AntifraudProductAction;", "IsEnabledMessage", "(I)Lbr/com/xpinc/antifraud/domain/models/AntifraudProductAction;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static AntifraudProductAction IsEnabledMessage(int p0) {
            AntifraudProductAction[] antifraudProductActionArrValues;
            int length;
            int i;
            int i2 = 2 % 2;
            int i3 = ColorUtils + 5;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                antifraudProductActionArrValues = AntifraudProductAction.values();
                length = antifraudProductActionArrValues.length;
                i = 1;
            } else {
                antifraudProductActionArrValues = AntifraudProductAction.values();
                length = antifraudProductActionArrValues.length;
                i = 0;
            }
            while (i < length) {
                int i4 = IsEnabledMessage + 117;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                AntifraudProductAction antifraudProductAction = antifraudProductActionArrValues[i];
                if (antifraudProductAction.getValue() == p0) {
                    return antifraudProductAction;
                }
                int i6 = IsEnabledMessage + 33;
                ColorUtils = i6 % 128;
                i = i6 % 2 != 0 ? i + 43 : i + 1;
            }
            return null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static AntifraudProductAction valueOf(String str) {
        AntifraudProductAction antifraudProductAction;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            antifraudProductAction = (AntifraudProductAction) Enum.valueOf(AntifraudProductAction.class, str);
            int i3 = 87 / 0;
        } else {
            antifraudProductAction = (AntifraudProductAction) Enum.valueOf(AntifraudProductAction.class, str);
        }
        int i4 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return antifraudProductAction;
    }

    public static AntifraudProductAction[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AntifraudProductAction[] antifraudProductActionArr = (AntifraudProductAction[]) $VALUES.clone();
        int i4 = IsEnabledMessageCompanion + 47;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return antifraudProductActionArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getValue() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 75;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            i = this.value;
            int i5 = 53 / 0;
        } else {
            i = this.value;
        }
        int i6 = i3 + 37;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return i;
        }
        throw null;
    }

    public static EnumEntries<AntifraudProductAction> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return $ENTRIES;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ AntifraudProductAction[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 121;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        AntifraudProductAction[] antifraudProductActionArr = {CREATE_FRAUD_REPORT, NOTIFY_MANUAL_ANALYSIS, ENCOURAGE_FACIAL_REGISTER, REQUEST_IDENTIFICATION_DOCUMENTS};
        int i5 = i2 + 17;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 74 / 0;
        }
        return antifraudProductActionArr;
    }
}
