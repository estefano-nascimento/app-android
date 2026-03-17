package br.com.xpinc.stock.widget.feedback.p001enum;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/stock/widget/feedback/enum/FeedbackCallback;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessage", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FeedbackCallback {
    private static final /* synthetic */ FeedbackCallback[] ColorUtils;
    private static final /* synthetic */ EnumEntries ColorUtilsCompanion;
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi = 1;
    public static final FeedbackCallback IsEnabledMessage = new FeedbackCallback("PRIMARY_BUTTON_CALLBACK", 0);
    public static final FeedbackCallback FlutterError = new FeedbackCallback("SECONDARY_BUTTON_CALLBACK", 1);

    private FeedbackCallback(String str, int i) {
    }

    static {
        FeedbackCallback[] feedbackCallbackArrColorUtilsCompanion = ColorUtilsCompanion();
        ColorUtils = feedbackCallbackArrColorUtilsCompanion;
        ColorUtilsCompanion = EnumEntriesKt.enumEntries(feedbackCallbackArrColorUtilsCompanion);
        int i = Messages_gKt + 93;
        ToggleMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 56 / 0;
        }
    }

    public static FeedbackCallback valueOf(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FeedbackCallback feedbackCallback = (FeedbackCallback) Enum.valueOf(FeedbackCallback.class, str);
        int i4 = IsEnabledMessageCompanion + 87;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return feedbackCallback;
    }

    public static FeedbackCallback[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FeedbackCallback[] feedbackCallbackArr = (FeedbackCallback[]) ColorUtils.clone();
        int i4 = WakelockPlusApi + 45;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return feedbackCallbackArr;
        }
        throw null;
    }

    private static final /* synthetic */ FeedbackCallback[] ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return new FeedbackCallback[]{IsEnabledMessage, FlutterError};
        }
        FeedbackCallback[] feedbackCallbackArr = new FeedbackCallback[5];
        feedbackCallbackArr[0] = IsEnabledMessage;
        feedbackCallbackArr[0] = FlutterError;
        return feedbackCallbackArr;
    }
}
