package br.com.xpinc.commons.xpuzzle.dynamic.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleState;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "SUCCESS", "LOADING", "ERROR", "STATIC"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPuzzleState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ XPuzzleState[] $VALUES;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Json(name = FirebaseAnalytics.Param.SUCCESS)
    public static final XPuzzleState SUCCESS = new XPuzzleState("SUCCESS", 0);

    @Json(name = "loading")
    public static final XPuzzleState LOADING = new XPuzzleState("LOADING", 1);

    @Json(name = Constants.IPC_BUNDLE_KEY_SEND_ERROR)
    public static final XPuzzleState ERROR = new XPuzzleState("ERROR", 2);
    public static final XPuzzleState STATIC = new XPuzzleState("STATIC", 3);

    private XPuzzleState(String str, int i) {
    }

    static {
        XPuzzleState[] xPuzzleStateArr$values = $values();
        $VALUES = xPuzzleStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(xPuzzleStateArr$values);
        INSTANCE = new Companion(null);
        int i = FlutterError + 105;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 4 / 0;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleState$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleState;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleState;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState IsEnabledMessageCompanion(java.lang.String r8) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState.Companion.ColorUtils
                int r1 = r1 + 13
                int r2 = r1 % 128
                br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState.Companion.IsEnabledMessage = r2
                int r1 = r1 % r0
                if (r8 == 0) goto L4f
                int r2 = r2 + 3
                int r1 = r2 % 128
                br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState.Companion.ColorUtils = r1
                int r2 = r2 % r0
                br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState[] r1 = br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState.values()
                int r2 = r1.length
                r3 = 0
                r4 = r3
            L1c:
                if (r4 >= r2) goto L37
                r5 = r1[r4]
                java.lang.String r6 = r5.name()
                r7 = 1
                boolean r6 = kotlin.text.StringsKt.equals(r6, r8, r7)
                if (r6 != 0) goto L38
                int r4 = r4 + 1
                int r5 = br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState.Companion.ColorUtils
                int r5 = r5 + 77
                int r6 = r5 % 128
                br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState.Companion.IsEnabledMessage = r6
                int r5 = r5 % r0
                goto L1c
            L37:
                r5 = 0
            L38:
                if (r5 != 0) goto L4d
                int r8 = br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState.Companion.ColorUtils
                int r8 = r8 + 71
                int r1 = r8 % 128
                br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState.Companion.IsEnabledMessage = r1
                int r8 = r8 % r0
                if (r8 != 0) goto L4b
                br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState r5 = br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState.ERROR
                r8 = 38
                int r8 = r8 / r3
                goto L4d
            L4b:
                br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState r5 = br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState.ERROR
            L4d:
                if (r5 != 0) goto L51
            L4f:
                br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState r5 = br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState.STATIC
            L51:
                int r8 = br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState.Companion.ColorUtils
                int r8 = r8 + 53
                int r1 = r8 % 128
                br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState.Companion.IsEnabledMessage = r1
                int r8 = r8 % r0
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState.Companion.IsEnabledMessageCompanion(java.lang.String):br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static XPuzzleState valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        XPuzzleState xPuzzleState = (XPuzzleState) Enum.valueOf(XPuzzleState.class, str);
        int i4 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 33 / 0;
        }
        return xPuzzleState;
    }

    public static XPuzzleState[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        XPuzzleState[] xPuzzleStateArr = (XPuzzleState[]) $VALUES.clone();
        int i4 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return xPuzzleStateArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @JvmStatic
    public static final XPuzzleState getState(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return Companion.IsEnabledMessageCompanion(str);
        }
        Companion.IsEnabledMessageCompanion(str);
        throw null;
    }

    public static EnumEntries<XPuzzleState> getEntries() {
        EnumEntries<XPuzzleState> enumEntries;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            enumEntries = $ENTRIES;
            int i4 = 97 / 0;
        } else {
            enumEntries = $ENTRIES;
        }
        int i5 = i3 + 13;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ XPuzzleState[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        XPuzzleState[] xPuzzleStateArr = {SUCCESS, LOADING, ERROR, STATIC};
        int i5 = i3 + 39;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return xPuzzleStateArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
