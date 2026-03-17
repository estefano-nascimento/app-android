package br.com.xpinc.stock.services.feedback.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/stock/services/feedback/domain/model/FeedbackType;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "SUITABILITY_ERROR", "ERROR"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FeedbackType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FeedbackType[] $VALUES;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public static final FeedbackType SUCCESS = new FeedbackType("SUCCESS", 0);
    public static final FeedbackType SUITABILITY_ERROR = new FeedbackType("SUITABILITY_ERROR", 1);
    public static final FeedbackType ERROR = new FeedbackType("ERROR", 2);

    private FeedbackType(String str, int i) {
    }

    static {
        FeedbackType[] feedbackTypeArr$values = $values();
        $VALUES = feedbackTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(feedbackTypeArr$values);
        int i = FlutterError + 41;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static FeedbackType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FeedbackType feedbackType = (FeedbackType) Enum.valueOf(FeedbackType.class, str);
        int i4 = IsEnabledMessage + 105;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return feedbackType;
    }

    public static FeedbackType[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (FeedbackType[]) $VALUES.clone();
        }
        throw null;
    }

    public static EnumEntries<FeedbackType> getEntries() {
        EnumEntries<FeedbackType> enumEntries;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            enumEntries = $ENTRIES;
            int i4 = 62 / 0;
        } else {
            enumEntries = $ENTRIES;
        }
        int i5 = i3 + 125;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return enumEntries;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ FeedbackType[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        FeedbackType[] feedbackTypeArr = {SUCCESS, SUITABILITY_ERROR, ERROR};
        int i5 = i3 + 43;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return feedbackTypeArr;
        }
        throw null;
    }
}
