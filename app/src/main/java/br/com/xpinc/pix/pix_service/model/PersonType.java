package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PersonType;", "", "<init>", "(Ljava/lang/String;I)V", "NATURAL_PERSON", "JURIDIC_PERSON", "UNDEFINED"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PersonType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PersonType[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public static final PersonType NATURAL_PERSON = new PersonType("NATURAL_PERSON", 0);
    public static final PersonType JURIDIC_PERSON = new PersonType("JURIDIC_PERSON", 1);
    public static final PersonType UNDEFINED = new PersonType("UNDEFINED", 2);

    private PersonType(String str, int i) {
    }

    static {
        PersonType[] personTypeArr$values = $values();
        $VALUES = personTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(personTypeArr$values);
        int i = FlutterError + 63;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static PersonType valueOf(String str) {
        PersonType personType;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            personType = (PersonType) Enum.valueOf(PersonType.class, str);
            int i3 = 58 / 0;
        } else {
            personType = (PersonType) Enum.valueOf(PersonType.class, str);
        }
        int i4 = ColorUtilsCompanion + 25;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return personType;
    }

    public static PersonType[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PersonType[] personTypeArr = (PersonType[]) $VALUES.clone();
        int i4 = ColorUtils + 59;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return personTypeArr;
    }

    public static EnumEntries<PersonType> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return $ENTRIES;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ PersonType[] $values() {
        PersonType[] personTypeArr;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 93;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            personTypeArr = new PersonType[3];
            personTypeArr[1] = NATURAL_PERSON;
            personTypeArr[0] = JURIDIC_PERSON;
            personTypeArr[3] = UNDEFINED;
        } else {
            personTypeArr = new PersonType[]{NATURAL_PERSON, JURIDIC_PERSON, UNDEFINED};
        }
        int i4 = i2 + 45;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return personTypeArr;
    }
}
