package br.com.xpinc.finance.transference.service.model;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/PersonType;", "", "<init>", "(Ljava/lang/String;I)V", CoreConstants.Wrapper.Type.FLUTTER, "J"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PersonType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PersonType[] $VALUES;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public static final PersonType F = new PersonType(CoreConstants.Wrapper.Type.FLUTTER, 0);
    public static final PersonType J = new PersonType("J", 1);

    private PersonType(String str, int i) {
    }

    static {
        PersonType[] personTypeArr$values = $values();
        $VALUES = personTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(personTypeArr$values);
        int i = FlutterError + 51;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 86 / 0;
        }
    }

    public static PersonType valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (PersonType) Enum.valueOf(PersonType.class, str);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PersonType[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PersonType[] personTypeArr = (PersonType[]) $VALUES.clone();
        int i4 = IsEnabledMessage + 31;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return personTypeArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<PersonType> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return $ENTRIES;
        }
        throw null;
    }

    private static final /* synthetic */ PersonType[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return new PersonType[]{F, J};
        }
        PersonType[] personTypeArr = new PersonType[3];
        personTypeArr[0] = F;
        personTypeArr[1] = J;
        return personTypeArr;
    }
}
