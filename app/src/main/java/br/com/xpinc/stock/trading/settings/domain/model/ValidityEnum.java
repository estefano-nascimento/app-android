package br.com.xpinc.stock.trading.settings.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000b"}, d2 = {"Lbr/com/xpinc/stock/trading/settings/domain/model/ValidityEnum;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "Companion", "fillOrKill", "immediateOrCancel"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ValidityEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ValidityEnum[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public static final ValidityEnum fillOrKill = new ValidityEnum("fillOrKill", 0, "fillOrKill");
    public static final ValidityEnum immediateOrCancel = new ValidityEnum("immediateOrCancel", 1, "immediateOrCancel");
    private final String value;

    private ValidityEnum(String str, int i, String str2) {
        this.value = str2;
    }

    static {
        ValidityEnum[] validityEnumArr$values = $values();
        $VALUES = validityEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(validityEnumArr$values);
        INSTANCE = new Companion(null);
        int i = IsEnabledMessageCompanion + 63;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/trading/settings/domain/model/ValidityEnum$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/stock/trading/settings/domain/model/ValidityEnum;", "FlutterError", "(Ljava/lang/String;)Lbr/com/xpinc/stock/trading/settings/domain/model/ValidityEnum;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static ValidityEnum FlutterError(String p0) {
            ValidityEnum[] validityEnumArrValues;
            int length;
            ValidityEnum validityEnum;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 85;
            IsEnabledMessage = i2 % 128;
            int i3 = 0;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                validityEnumArrValues = ValidityEnum.values();
                length = validityEnumArrValues.length;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                validityEnumArrValues = ValidityEnum.values();
                length = validityEnumArrValues.length;
            }
            while (true) {
                if (i3 >= length) {
                    validityEnum = null;
                    break;
                }
                validityEnum = validityEnumArrValues[i3];
                if (Intrinsics.areEqual(validityEnum.getValue(), p0)) {
                    int i4 = IsEnabledMessage + 29;
                    int i5 = i4 % 128;
                    IsEnabledMessageCompanion = i5;
                    int i6 = i4 % 2;
                    int i7 = i5 + 5;
                    IsEnabledMessage = i7 % 128;
                    int i8 = i7 % 2;
                    break;
                }
                i3++;
            }
            return validityEnum == null ? ValidityEnum.fillOrKill : validityEnum;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static ValidityEnum valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ValidityEnum validityEnum = (ValidityEnum) Enum.valueOf(ValidityEnum.class, str);
        int i4 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return validityEnum;
    }

    public static ValidityEnum[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (ValidityEnum[]) $VALUES.clone();
        }
        throw null;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.value;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<ValidityEnum> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 1;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        EnumEntries<ValidityEnum> enumEntries = $ENTRIES;
        int i4 = i2 + 125;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 82 / 0;
        }
        return enumEntries;
    }

    private static final /* synthetic */ ValidityEnum[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 95;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        ValidityEnum[] validityEnumArr = {fillOrKill, immediateOrCancel};
        int i5 = i2 + 65;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return validityEnumArr;
    }
}
