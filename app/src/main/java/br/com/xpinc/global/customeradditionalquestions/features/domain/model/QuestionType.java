package br.com.xpinc.global.customeradditionalquestions.features.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/QuestionType;", "", "<init>", "(Ljava/lang/String;I)V", "Radio", "Multi", "CNPJ", "CPF", "CurrencyField", "TextField"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuestionType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ QuestionType[] $VALUES;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public static final QuestionType Radio = new QuestionType("Radio", 0);
    public static final QuestionType Multi = new QuestionType("Multi", 1);
    public static final QuestionType CNPJ = new QuestionType("CNPJ", 2);
    public static final QuestionType CPF = new QuestionType("CPF", 3);
    public static final QuestionType CurrencyField = new QuestionType("CurrencyField", 4);
    public static final QuestionType TextField = new QuestionType("TextField", 5);

    private QuestionType(String str, int i) {
    }

    static {
        QuestionType[] questionTypeArr$values = $values();
        $VALUES = questionTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(questionTypeArr$values);
        int i = FlutterError + 73;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static QuestionType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        QuestionType questionType = (QuestionType) Enum.valueOf(QuestionType.class, str);
        int i3 = IsEnabledMessageCompanion + 63;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return questionType;
    }

    public static QuestionType[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        QuestionType[] questionTypeArr = (QuestionType[]) $VALUES.clone();
        int i4 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return questionTypeArr;
    }

    public static EnumEntries<QuestionType> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        EnumEntries<QuestionType> enumEntries = $ENTRIES;
        int i4 = i3 + 51;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ QuestionType[] $values() {
        QuestionType[] questionTypeArr;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            questionTypeArr = new QuestionType[9];
            questionTypeArr[0] = Radio;
            questionTypeArr[0] = Multi;
            questionTypeArr[2] = CNPJ;
            questionTypeArr[2] = CPF;
            questionTypeArr[5] = CurrencyField;
            questionTypeArr[3] = TextField;
        } else {
            questionTypeArr = new QuestionType[]{Radio, Multi, CNPJ, CPF, CurrencyField, TextField};
        }
        int i4 = i3 + 45;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return questionTypeArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
