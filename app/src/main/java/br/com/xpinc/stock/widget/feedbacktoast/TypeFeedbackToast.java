package br.com.xpinc.stock.widget.feedbacktoast;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/stock/widget/feedbacktoast/TypeFeedbackToast;", "", "<init>", "(Ljava/lang/String;I)V", "FlutterError", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TypeFeedbackToast {
    private static final /* synthetic */ EnumEntries ColorUtilsCompanion;
    private static int IsEnabledMessage = 0;
    private static final /* synthetic */ TypeFeedbackToast[] IsEnabledMessageCompanion;
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    public static final TypeFeedbackToast FlutterError = new TypeFeedbackToast("SUCCESS", 0);
    public static final TypeFeedbackToast ColorUtils = new TypeFeedbackToast("ERROR", 1);

    private TypeFeedbackToast(String str, int i) {
    }

    static {
        TypeFeedbackToast[] typeFeedbackToastArrFlutterError = FlutterError();
        IsEnabledMessageCompanion = typeFeedbackToastArrFlutterError;
        ColorUtilsCompanion = EnumEntriesKt.enumEntries(typeFeedbackToastArrFlutterError);
        int i = WakelockPlusApiCompanion + 39;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static TypeFeedbackToast valueOf(String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TypeFeedbackToast typeFeedbackToast = (TypeFeedbackToast) Enum.valueOf(TypeFeedbackToast.class, str);
        int i4 = IsEnabledMessage + 77;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return typeFeedbackToast;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static TypeFeedbackToast[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        TypeFeedbackToast[] typeFeedbackToastArr = (TypeFeedbackToast[]) IsEnabledMessageCompanion.clone();
        int i4 = Messages_gKt + 37;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return typeFeedbackToastArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ TypeFeedbackToast[] FlutterError() {
        TypeFeedbackToast[] typeFeedbackToastArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        if (i2 % 2 == 0) {
            typeFeedbackToastArr = new TypeFeedbackToast[3];
            typeFeedbackToastArr[0] = FlutterError;
            typeFeedbackToastArr[0] = ColorUtils;
        } else {
            typeFeedbackToastArr = new TypeFeedbackToast[]{FlutterError, ColorUtils};
        }
        int i4 = i3 + 45;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 89 / 0;
        }
        return typeFeedbackToastArr;
    }
}
