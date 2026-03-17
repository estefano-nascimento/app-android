package br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsform/QuestionsNavigation;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessage", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuestionsNavigation {
    private static final /* synthetic */ EnumEntries ColorUtils;
    private static final /* synthetic */ QuestionsNavigation[] ColorUtilsCompanion;
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion = 1;
    public static final QuestionsNavigation IsEnabledMessage = new QuestionsNavigation("SUCCESS", 0);
    public static final QuestionsNavigation FlutterError = new QuestionsNavigation("CANCELED", 1);

    private QuestionsNavigation(String str, int i) {
    }

    static {
        QuestionsNavigation[] questionsNavigationArrColorUtilsCompanion = ColorUtilsCompanion();
        ColorUtilsCompanion = questionsNavigationArrColorUtilsCompanion;
        ColorUtils = EnumEntriesKt.enumEntries(questionsNavigationArrColorUtilsCompanion);
        int i = Messages_gKt + 93;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    public static QuestionsNavigation valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        QuestionsNavigation questionsNavigation = (QuestionsNavigation) Enum.valueOf(QuestionsNavigation.class, str);
        int i4 = WakelockPlusApiCompanion + 55;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return questionsNavigation;
    }

    public static QuestionsNavigation[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        QuestionsNavigation[] questionsNavigationArr = (QuestionsNavigation[]) ColorUtilsCompanion.clone();
        int i3 = WakelockPlusApiCompanion + 19;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 64 / 0;
        }
        return questionsNavigationArr;
    }

    private static final /* synthetic */ QuestionsNavigation[] ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 31;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        QuestionsNavigation[] questionsNavigationArr = {IsEnabledMessage, FlutterError};
        int i5 = i2 + 77;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return questionsNavigationArr;
    }
}
