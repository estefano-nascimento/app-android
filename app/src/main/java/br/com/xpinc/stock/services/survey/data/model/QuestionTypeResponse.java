package br.com.xpinc.stock.services.survey.data.model;

import br.com.xpinc.stock.services.survey.domain.model.QuestionType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b"}, d2 = {"Lbr/com/xpinc/stock/services/survey/data/model/QuestionTypeResponse;", "", "<init>", "(Ljava/lang/String;I)V", "Lbr/com/xpinc/stock/services/survey/domain/model/QuestionType;", "toDomain", "()Lbr/com/xpinc/stock/services/survey/domain/model/QuestionType;", "CHECKBOX", "RADIO"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuestionTypeResponse {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ QuestionTypeResponse[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    public static final QuestionTypeResponse CHECKBOX = new QuestionTypeResponse("CHECKBOX", 0);
    public static final QuestionTypeResponse RADIO = new QuestionTypeResponse("RADIO", 1);

    private QuestionTypeResponse(String str, int i) {
    }

    static {
        QuestionTypeResponse[] questionTypeResponseArr$values = $values();
        $VALUES = questionTypeResponseArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(questionTypeResponseArr$values);
        int i = ColorUtils + 97;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public final QuestionType toDomain() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i4 != 1) {
            int i5 = ColorUtilsCompanion;
            int i6 = i5 + 115;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            if (i4 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            int i8 = i5 + 51;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return QuestionType.SINGLE_ANSWER;
        }
        return QuestionType.MULTI_ANSWERS;
    }

    public static QuestionTypeResponse valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (QuestionTypeResponse) Enum.valueOf(QuestionTypeResponse.class, str);
        }
        throw null;
    }

    public static QuestionTypeResponse[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        QuestionTypeResponse[] questionTypeResponseArr = (QuestionTypeResponse[]) $VALUES.clone();
        int i4 = ColorUtilsCompanion + 33;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return questionTypeResponseArr;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        static {
            int[] iArr = new int[QuestionTypeResponse.values().length];
            try {
                iArr[QuestionTypeResponse.CHECKBOX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QuestionTypeResponse.RADIO.ordinal()] = 2;
                int i = FlutterError + 75;
                ColorUtils = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i3 = FlutterError + 125;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public static EnumEntries<QuestionTypeResponse> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 39;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<QuestionTypeResponse> enumEntries = $ENTRIES;
        int i5 = i2 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ QuestionTypeResponse[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return new QuestionTypeResponse[]{CHECKBOX, RADIO};
        }
        QuestionTypeResponse[] questionTypeResponseArr = new QuestionTypeResponse[5];
        questionTypeResponseArr[0] = CHECKBOX;
        questionTypeResponseArr[0] = RADIO;
        return questionTypeResponseArr;
    }
}
