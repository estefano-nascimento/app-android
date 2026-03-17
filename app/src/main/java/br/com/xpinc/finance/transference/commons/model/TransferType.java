package br.com.xpinc.finance.transference.commons.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lbr/com/xpinc/finance/transference/commons/model/TransferType;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "MY_SELF", "THIRD_PERSON", "BETWEEN_MY_ACCOUNTS"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TransferType[] $VALUES;
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public static final TransferType MY_SELF = new TransferType("MY_SELF", 0);
    public static final TransferType THIRD_PERSON = new TransferType("THIRD_PERSON", 1);
    public static final TransferType BETWEEN_MY_ACCOUNTS = new TransferType("BETWEEN_MY_ACCOUNTS", 2);

    private TransferType(String str, int i) {
    }

    static {
        TransferType[] transferTypeArr$values = $values();
        $VALUES = transferTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(transferTypeArr$values);
        INSTANCE = new Companion(null);
        int i = IsEnabledMessage + 103;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/transference/commons/model/TransferType$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/finance/transference/commons/model/TransferType;", "IsEnabledMessage", "(I)Lbr/com/xpinc/finance/transference/commons/model/TransferType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static TransferType IsEnabledMessage(int p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 5;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (p0 == TransferType.MY_SELF.ordinal()) {
                int i4 = ColorUtils + 57;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return TransferType.MY_SELF;
                }
                int i5 = 19 / 0;
                return TransferType.MY_SELF;
            }
            if (p0 == TransferType.THIRD_PERSON.ordinal()) {
                return TransferType.THIRD_PERSON;
            }
            if (p0 != TransferType.BETWEEN_MY_ACCOUNTS.ordinal()) {
                throw new IllegalArgumentException("TransferType not recognized");
            }
            int i6 = IsEnabledMessageCompanion + 103;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return TransferType.BETWEEN_MY_ACCOUNTS;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static TransferType valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return (TransferType) Enum.valueOf(TransferType.class, str);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static TransferType[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        TransferType[] transferTypeArr = (TransferType[]) $VALUES.clone();
        int i4 = ColorUtils + 95;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return transferTypeArr;
    }

    public static EnumEntries<TransferType> getEntries() {
        EnumEntries<TransferType> enumEntries;
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            enumEntries = $ENTRIES;
            int i4 = 45 / 0;
        } else {
            enumEntries = $ENTRIES;
        }
        int i5 = i3 + 75;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ TransferType[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 111;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        TransferType[] transferTypeArr = {MY_SELF, THIRD_PERSON, BETWEEN_MY_ACCOUNTS};
        int i5 = i2 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return transferTypeArr;
        }
        throw null;
    }
}
