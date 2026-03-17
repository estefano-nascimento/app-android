package br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsform/QuestionsFormDirection;", "", "<init>", "(Ljava/lang/String;I)V", "FlutterError", "ColorUtilsCompanion", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuestionsFormDirection {
    private static final /* synthetic */ QuestionsFormDirection[] ColorUtils;
    private static final /* synthetic */ EnumEntries IsEnabledMessage;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    public static final QuestionsFormDirection FlutterError = new QuestionsFormDirection("PREVIOUS", 0);
    public static final QuestionsFormDirection ColorUtilsCompanion = new QuestionsFormDirection("NEXT", 1);
    public static final QuestionsFormDirection IsEnabledMessageCompanion = new QuestionsFormDirection("NONE", 2);

    private QuestionsFormDirection(String str, int i) {
    }

    static {
        QuestionsFormDirection[] questionsFormDirectionArrFlutterError = FlutterError();
        ColorUtils = questionsFormDirectionArrFlutterError;
        IsEnabledMessage = EnumEntriesKt.enumEntries(questionsFormDirectionArrFlutterError);
        int i = ToggleMessageCompanion + 69;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public static QuestionsFormDirection valueOf(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 103;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        QuestionsFormDirection questionsFormDirection = (QuestionsFormDirection) Enum.valueOf(QuestionsFormDirection.class, str);
        int i4 = WakelockPlusApiCompanion + 31;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return questionsFormDirection;
        }
        throw null;
    }

    public static QuestionsFormDirection[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 115;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        QuestionsFormDirection[] questionsFormDirectionArr = (QuestionsFormDirection[]) ColorUtils.clone();
        int i3 = WakelockPlusApiCompanion + 53;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 46 / 0;
        }
        return questionsFormDirectionArr;
    }

    private static final /* synthetic */ QuestionsFormDirection[] FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 105;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        QuestionsFormDirection[] questionsFormDirectionArr = {FlutterError, ColorUtilsCompanion, IsEnabledMessageCompanion};
        int i5 = i3 + 99;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return questionsFormDirectionArr;
        }
        throw null;
    }
}
