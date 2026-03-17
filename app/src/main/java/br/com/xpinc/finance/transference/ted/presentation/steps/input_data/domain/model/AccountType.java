package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\n"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/AccountType;", "", "<init>", "(Ljava/lang/String;I)V", "", "toString", "()Ljava/lang/String;", "Companion", "CC", "CP", "CI"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AccountType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AccountType[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public static final AccountType CC = new AccountType("CC", 0);
    public static final AccountType CP = new AccountType("CP", 1);
    public static final AccountType CI = new AccountType("CI", 2);

    private AccountType(String str, int i) {
    }

    static {
        AccountType[] accountTypeArr$values = $values();
        $VALUES = accountTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(accountTypeArr$values);
        INSTANCE = new Companion(null);
        int i = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    @Override // java.lang.Enum
    public final String toString() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 5;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0 ? (i = WhenMappings.$EnumSwitchMapping$0[ordinal()]) == 1 : (i = WhenMappings.$EnumSwitchMapping$0[ordinal()]) == 1) {
            return "Conta corrente";
        }
        if (i == 2) {
            return "Conta poupança";
        }
        int i4 = ColorUtils + 119;
        int i5 = i4 % 128;
        ColorUtilsCompanion = i5;
        int i6 = i4 % 2;
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        int i7 = i5 + 37;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return "Conta pagamento";
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/AccountType$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/AccountType;", "ColorUtilsCompanion", "(I)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/AccountType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        public static AccountType ColorUtilsCompanion(int p0) {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 83;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            if (p0 == 0) {
                return AccountType.CC;
            }
            int i5 = i2 + 49;
            int i6 = i5 % 128;
            FlutterError = i6;
            if (i5 % 2 != 0 ? p0 == 1 : p0 == 1) {
                return AccountType.CP;
            }
            int i7 = i6 + 41;
            ColorUtils = i7 % 128;
            if (i7 % 2 == 0 ? p0 == 2 : p0 == 3) {
                return AccountType.CI;
            }
            StringBuilder sb = new StringBuilder("Unknown Account Type {");
            sb.append(p0);
            sb.append("}");
            throw new IllegalArgumentException(sb.toString());
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static AccountType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AccountType accountType = (AccountType) Enum.valueOf(AccountType.class, str);
        int i4 = ColorUtilsCompanion + 65;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return accountType;
    }

    public static AccountType[] values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AccountType[] accountTypeArr = (AccountType[]) $VALUES.clone();
        int i4 = ColorUtils + 61;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return accountTypeArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[AccountType.values().length];
            try {
                iArr[AccountType.CC.ordinal()] = 1;
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AccountType.CP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AccountType.CI.ordinal()] = 3;
                int i = IsEnabledMessage + 29;
                FlutterError = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i3 = FlutterError + 11;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    public static EnumEntries<AccountType> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 21;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<AccountType> enumEntries = $ENTRIES;
        int i5 = i2 + 115;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ AccountType[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return new AccountType[]{CC, CP, CI};
        }
        AccountType[] accountTypeArr = new AccountType[2];
        accountTypeArr[0] = CC;
        accountTypeArr[0] = CP;
        accountTypeArr[4] = CI;
        return accountTypeArr;
    }
}
