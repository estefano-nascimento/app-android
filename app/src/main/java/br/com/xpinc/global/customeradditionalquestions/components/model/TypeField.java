package br.com.xpinc.global.customeradditionalquestions.components.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/components/model/TypeField;", "", "<init>", "(Ljava/lang/String;I)V", "CURRENCY", "TEXT", "CPF", "CNPJ"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TypeField {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TypeField[] $VALUES;
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public static final TypeField CURRENCY = new TypeField("CURRENCY", 0);
    public static final TypeField TEXT = new TypeField("TEXT", 1);
    public static final TypeField CPF = new TypeField("CPF", 2);
    public static final TypeField CNPJ = new TypeField("CNPJ", 3);

    private TypeField(String str, int i) {
    }

    static {
        TypeField[] typeFieldArr$values = $values();
        $VALUES = typeFieldArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(typeFieldArr$values);
        int i = ColorUtils + 85;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static TypeField valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TypeField typeField = (TypeField) Enum.valueOf(TypeField.class, str);
        int i4 = FlutterError + 113;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return typeField;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static TypeField[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        TypeField[] typeFieldArr = (TypeField[]) $VALUES.clone();
        int i3 = FlutterError + 73;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 31 / 0;
        }
        return typeFieldArr;
    }

    public static EnumEntries<TypeField> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return $ENTRIES;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ TypeField[] $values() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return new TypeField[]{CURRENCY, TEXT, CPF, CNPJ};
        }
        TypeField[] typeFieldArr = new TypeField[3];
        typeFieldArr[1] = CURRENCY;
        typeFieldArr[1] = TEXT;
        typeFieldArr[4] = CPF;
        typeFieldArr[5] = CNPJ;
        return typeFieldArr;
    }
}
