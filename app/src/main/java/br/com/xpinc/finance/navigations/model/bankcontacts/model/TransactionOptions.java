package br.com.xpinc.finance.navigations.model.bankcontacts.model;

import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/TransactionOptions;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "XP", "PIX", "TED", "UNKNOWN"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransactionOptions {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TransactionOptions[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public static final TransactionOptions XP = new TransactionOptions("XP", 0);
    public static final TransactionOptions PIX = new TransactionOptions("PIX", 1);
    public static final TransactionOptions TED = new TransactionOptions("TED", 2);
    public static final TransactionOptions UNKNOWN = new TransactionOptions("UNKNOWN", 3);

    private TransactionOptions(String str, int i) {
    }

    static {
        TransactionOptions[] transactionOptionsArr$values = $values();
        $VALUES = transactionOptionsArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(transactionOptionsArr$values);
        INSTANCE = new Companion(null);
        int i = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/TransactionOptions$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/TransactionOptions;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/TransactionOptions;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static TransactionOptions ColorUtilsCompanion(String p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            for (TransactionOptions transactionOptions : TransactionOptions.values()) {
                int i2 = FlutterError + 33;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                Locale locale = Locale.getDefault();
                String strName = transactionOptions.name();
                Intrinsics.checkNotNull(locale);
                String lowerCase = strName.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "");
                String lowerCase2 = p0.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "");
                if (Intrinsics.areEqual(lowerCase, lowerCase2)) {
                    int i4 = IsEnabledMessageCompanion + 101;
                    FlutterError = i4 % 128;
                    if (i4 % 2 != 0) {
                        return transactionOptions;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static TransactionOptions valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TransactionOptions transactionOptions = (TransactionOptions) Enum.valueOf(TransactionOptions.class, str);
        int i4 = IsEnabledMessage + 13;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return transactionOptions;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static TransactionOptions[] values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (TransactionOptions[]) $VALUES.clone();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<TransactionOptions> getEntries() {
        EnumEntries<TransactionOptions> enumEntries;
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            enumEntries = $ENTRIES;
            int i4 = 86 / 0;
        } else {
            enumEntries = $ENTRIES;
        }
        int i5 = i3 + 79;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ TransactionOptions[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 113;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        TransactionOptions[] transactionOptionsArr = {XP, PIX, TED, UNKNOWN};
        int i5 = i2 + 41;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return transactionOptionsArr;
    }
}
