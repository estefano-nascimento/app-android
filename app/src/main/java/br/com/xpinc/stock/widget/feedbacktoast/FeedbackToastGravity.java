package br.com.xpinc.stock.widget.feedbacktoast;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/stock/widget/feedbacktoast/FeedbackToastGravity;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtilsCompanion", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FeedbackToastGravity {
    private static int ColorUtils = 0;
    private static final /* synthetic */ FeedbackToastGravity[] FlutterError;
    private static final /* synthetic */ EnumEntries IsEnabledMessage;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    public static final FeedbackToastGravity ColorUtilsCompanion = new FeedbackToastGravity("TOP", 0);
    public static final FeedbackToastGravity IsEnabledMessageCompanion = new FeedbackToastGravity("BOTTOM", 1);

    private FeedbackToastGravity(String str, int i) {
    }

    static {
        FeedbackToastGravity[] feedbackToastGravityArrColorUtils = ColorUtils();
        FlutterError = feedbackToastGravityArrColorUtils;
        IsEnabledMessage = EnumEntriesKt.enumEntries(feedbackToastGravityArrColorUtils);
        int i = Messages_gKt + 63;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static FeedbackToastGravity valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        FeedbackToastGravity feedbackToastGravity = (FeedbackToastGravity) Enum.valueOf(FeedbackToastGravity.class, str);
        int i3 = ToggleMessage + 47;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 74 / 0;
        }
        return feedbackToastGravity;
    }

    public static FeedbackToastGravity[] values() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FeedbackToastGravity[] feedbackToastGravityArr = (FeedbackToastGravity[]) FlutterError.clone();
        int i4 = ToggleMessage + 89;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return feedbackToastGravityArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ FeedbackToastGravity[] ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        FeedbackToastGravity[] feedbackToastGravityArr = {ColorUtilsCompanion, IsEnabledMessageCompanion};
        int i5 = i3 + 15;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return feedbackToastGravityArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
