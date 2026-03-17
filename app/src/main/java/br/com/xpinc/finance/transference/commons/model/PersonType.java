package br.com.xpinc.finance.transference.commons.model;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b"}, d2 = {"Lbr/com/xpinc/finance/transference/commons/model/PersonType;", "", "<init>", "(Ljava/lang/String;I)V", "", "toString", "()Ljava/lang/String;", "NATURAL", "LEGAL"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PersonType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PersonType[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 1;
    public static final PersonType NATURAL = new PersonType("NATURAL", 0);
    public static final PersonType LEGAL = new PersonType("LEGAL", 1);

    private PersonType(String str, int i) {
    }

    static {
        PersonType[] personTypeArr$values = $values();
        $VALUES = personTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(personTypeArr$values);
        int i = FlutterError + 31;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // java.lang.Enum
    public final String toString() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i4 == 1) {
            return CoreConstants.Wrapper.Type.FLUTTER;
        }
        int i5 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0 ? i4 != 2 : i4 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return "J";
    }

    public static PersonType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PersonType personType = (PersonType) Enum.valueOf(PersonType.class, str);
        int i4 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return personType;
    }

    public static PersonType[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (PersonType[]) $VALUES.clone();
        }
        int i3 = 52 / 0;
        return (PersonType[]) $VALUES.clone();
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        static {
            int[] iArr = new int[PersonType.values().length];
            try {
                iArr[PersonType.NATURAL.ordinal()] = 1;
                int i = ColorUtilsCompanion + 75;
                ColorUtils = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PersonType.LEGAL.ordinal()] = 2;
                int i3 = ColorUtilsCompanion + 23;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i5 = ColorUtilsCompanion + 29;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public static EnumEntries<PersonType> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 3;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<PersonType> enumEntries = $ENTRIES;
        int i5 = i2 + 97;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 96 / 0;
        }
        return enumEntries;
    }

    private static final /* synthetic */ PersonType[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        PersonType[] personTypeArr = {NATURAL, LEGAL};
        int i5 = i3 + 19;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return personTypeArr;
    }
}
