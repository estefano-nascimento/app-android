package br.com.xpinc.mobile.soma.feedback;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/mobile/soma/feedback/FeedbackEvaluationOption;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessage", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FeedbackEvaluationOption {
    private static final /* synthetic */ FeedbackEvaluationOption[] ColorUtilsCompanion;
    private static int FlutterError = 0;
    private static final /* synthetic */ EnumEntries IsEnabledMessageCompanion;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    public static final FeedbackEvaluationOption IsEnabledMessage = new FeedbackEvaluationOption("THUMBS_UP", 0);
    public static final FeedbackEvaluationOption ColorUtils = new FeedbackEvaluationOption("THUMBS_DOWN", 1);

    private FeedbackEvaluationOption(String str, int i) {
    }

    static {
        FeedbackEvaluationOption[] feedbackEvaluationOptionArrIsEnabledMessage = IsEnabledMessage();
        ColorUtilsCompanion = feedbackEvaluationOptionArrIsEnabledMessage;
        IsEnabledMessageCompanion = EnumEntriesKt.enumEntries(feedbackEvaluationOptionArrIsEnabledMessage);
        int i = ToggleMessageCompanion + 71;
        ToggleMessage = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static FeedbackEvaluationOption valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return (FeedbackEvaluationOption) Enum.valueOf(FeedbackEvaluationOption.class, str);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static FeedbackEvaluationOption[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FeedbackEvaluationOption[] feedbackEvaluationOptionArr = (FeedbackEvaluationOption[]) ColorUtilsCompanion.clone();
        int i4 = FlutterError + 65;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 11 / 0;
        }
        return feedbackEvaluationOptionArr;
    }

    private static final /* synthetic */ FeedbackEvaluationOption[] IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        WakelockPlusApi = i2 % 128;
        FeedbackEvaluationOption[] feedbackEvaluationOptionArr = new FeedbackEvaluationOption[2];
        if (i2 % 2 == 0) {
            feedbackEvaluationOptionArr[0] = IsEnabledMessage;
            feedbackEvaluationOptionArr[0] = ColorUtils;
        } else {
            feedbackEvaluationOptionArr[0] = IsEnabledMessage;
            feedbackEvaluationOptionArr[1] = ColorUtils;
        }
        return feedbackEvaluationOptionArr;
    }
}
