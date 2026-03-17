package br.com.xpinc.stock.services.survey.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/stock/services/survey/domain/model/QuestionType;", "", "<init>", "(Ljava/lang/String;I)V", "SINGLE_ANSWER", "MULTI_ANSWERS"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuestionType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ QuestionType[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public static final QuestionType SINGLE_ANSWER = new QuestionType("SINGLE_ANSWER", 0);
    public static final QuestionType MULTI_ANSWERS = new QuestionType("MULTI_ANSWERS", 1);

    private QuestionType(String str, int i) {
    }

    static {
        QuestionType[] questionTypeArr$values = $values();
        $VALUES = questionTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(questionTypeArr$values);
        int i = ColorUtils + 95;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static QuestionType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (QuestionType) Enum.valueOf(QuestionType.class, str);
        }
        throw null;
    }

    public static QuestionType[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (QuestionType[]) $VALUES.clone();
        }
        int i3 = 97 / 0;
        return (QuestionType[]) $VALUES.clone();
    }

    public static EnumEntries<QuestionType> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return $ENTRIES;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ QuestionType[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        QuestionType[] questionTypeArr = {SINGLE_ANSWER, MULTI_ANSWERS};
        int i5 = i3 + 121;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return questionTypeArr;
        }
        throw null;
    }
}
