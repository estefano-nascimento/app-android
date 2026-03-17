package br.com.rico.mobile.modules.shared.websocket.data.protoenum;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f"}, d2 = {"Lbr/com/rico/mobile/modules/shared/websocket/data/protoenum/Action;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "IsEnabledMessageCompanion", "I", "Companion", "ColorUtils", "IsEnabledMessage", "FlutterError", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Action {
    public static final Action ColorUtils;
    public static final Action ColorUtilsCompanion;
    public static final Action FlutterError;
    public static final Action IsEnabledMessage;
    private static final /* synthetic */ Action[] ToggleMessage;
    private static final /* synthetic */ EnumEntries WakelockPlusApiCompanion;
    public final int IsEnabledMessageCompanion;

    private Action(String str, int i, int i2) {
        this.IsEnabledMessageCompanion = i2;
    }

    static {
        Action action = new Action("UNKNOWN", 0, 0);
        ColorUtils = action;
        Action action2 = new Action("LIST", 1, 1);
        IsEnabledMessage = action2;
        Action action3 = new Action("REMOVE", 2, 2);
        FlutterError = action3;
        Action action4 = new Action("UPDATE", 3, 3);
        ColorUtilsCompanion = action4;
        Action[] actionArr = {action, action2, action3, action4};
        ToggleMessage = actionArr;
        WakelockPlusApiCompanion = EnumEntriesKt.enumEntries(actionArr);
        INSTANCE = new Companion(null);
    }

    public static Action valueOf(String str) {
        return (Action) Enum.valueOf(Action.class, str);
    }

    public static Action[] values() {
        return (Action[]) ToggleMessage.clone();
    }
}
