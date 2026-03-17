package br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsform/QuestionsState;", "", "<init>", "(Ljava/lang/String;I)V", "FlutterError", "IsEnabledMessageCompanion", "IsEnabledMessage", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuestionsState {
    private static final /* synthetic */ EnumEntries ColorUtilsCompanion;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private static final /* synthetic */ QuestionsState[] WakelockPlusApiCompanion;
    public static final QuestionsState FlutterError = new QuestionsState("READY", 0);
    public static final QuestionsState IsEnabledMessageCompanion = new QuestionsState("LOADING", 1);
    public static final QuestionsState IsEnabledMessage = new QuestionsState("ERROR", 2);
    public static final QuestionsState ColorUtils = new QuestionsState("CLOSE", 3);

    private QuestionsState(String str, int i) {
    }

    static {
        QuestionsState[] questionsStateArrIsEnabledMessage = IsEnabledMessage();
        WakelockPlusApiCompanion = questionsStateArrIsEnabledMessage;
        ColorUtilsCompanion = EnumEntriesKt.enumEntries(questionsStateArrIsEnabledMessage);
        int i = ToggleMessageCompanion + 85;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public static QuestionsState valueOf(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 1;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return (QuestionsState) Enum.valueOf(QuestionsState.class, str);
        }
        throw null;
    }

    public static QuestionsState[] values() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        QuestionsState[] questionsStateArr = (QuestionsState[]) WakelockPlusApiCompanion.clone();
        int i4 = Messages_gKt + 105;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return questionsStateArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ QuestionsState[] IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        QuestionsState[] questionsStateArr = {FlutterError, IsEnabledMessageCompanion, IsEnabledMessage, ColorUtils};
        int i5 = i3 + 3;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return questionsStateArr;
    }
}
