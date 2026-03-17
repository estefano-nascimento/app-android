package br.com.xpinc.global.customeradditionalquestions;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\t\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bj\u0002\b\nj\u0002\b\t"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/QuestionsBrand;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "ColorUtilsCompanion", "I", "()I", "ColorUtils", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuestionsBrand {
    private static final /* synthetic */ QuestionsBrand[] IsEnabledMessage;
    private static final /* synthetic */ EnumEntries IsEnabledMessageCompanion;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int ColorUtils;
    public static final QuestionsBrand FlutterError = new QuestionsBrand("XP", 0, R.drawable.FlutterError);
    public static final QuestionsBrand ColorUtils = new QuestionsBrand("RICO", 1, R.drawable.FlutterError);

    private QuestionsBrand(String str, int i, int i2) {
        this.ColorUtils = i2;
    }

    static {
        QuestionsBrand[] questionsBrandArrIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        IsEnabledMessage = questionsBrandArrIsEnabledMessageCompanion;
        IsEnabledMessageCompanion = EnumEntriesKt.enumEntries(questionsBrandArrIsEnabledMessageCompanion);
        int i = ToggleMessage + 47;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static QuestionsBrand valueOf(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        QuestionsBrand questionsBrand = (QuestionsBrand) Enum.valueOf(QuestionsBrand.class, str);
        int i4 = WakelockPlusApi + 69;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return questionsBrand;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static QuestionsBrand[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 91;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        QuestionsBrand[] questionsBrandArr = (QuestionsBrand[]) IsEnabledMessage.clone();
        int i4 = WakelockPlusApi + 9;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return questionsBrandArr;
    }

    public final int ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 63;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.ColorUtils;
        int i6 = i2 + 59;
        WakelockPlusApi = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    private static final /* synthetic */ QuestionsBrand[] IsEnabledMessageCompanion() {
        QuestionsBrand[] questionsBrandArr;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        if (i2 % 2 != 0) {
            questionsBrandArr = new QuestionsBrand[3];
            questionsBrandArr[0] = FlutterError;
            questionsBrandArr[1] = ColorUtils;
        } else {
            questionsBrandArr = new QuestionsBrand[]{FlutterError, ColorUtils};
        }
        int i4 = i3 + 27;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return questionsBrandArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
