package br.com.xpinc.stock.services.cancellation.presentation.viewmodel;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\n"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/CancellationReasonType;", "", "", "p0", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "ToggleMessage", "Ljava/lang/String;", "FlutterError", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Companion", "ColorUtils", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CancellationReasonType {
    private static final /* synthetic */ CancellationReasonType[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final /* synthetic */ EnumEntries FlutterError;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;
    public static final CancellationReasonType ColorUtils = new CancellationReasonType("BASIC", 0, "BASIC");
    public static final CancellationReasonType IsEnabledMessage = new CancellationReasonType("TEXT", 1, "TEXT");
    public static final CancellationReasonType IsEnabledMessageCompanion = new CancellationReasonType("BANNER", 2, "BANNER");

    private CancellationReasonType(String str, int i, String str2) {
        this.IsEnabledMessageCompanion = str2;
    }

    static {
        CancellationReasonType[] cancellationReasonTypeArrIsEnabledMessage = IsEnabledMessage();
        ColorUtilsCompanion = cancellationReasonTypeArrIsEnabledMessage;
        FlutterError = EnumEntriesKt.enumEntries(cancellationReasonTypeArrIsEnabledMessage);
        INSTANCE = new Companion(null);
        int i = ToggleMessageCompanion + 45;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/CancellationReasonType$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/CancellationReasonType;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/stock/services/cancellation/presentation/viewmodel/CancellationReasonType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
        
            r9 = br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationReasonType.Companion.IsEnabledMessage + 95;
            br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationReasonType.Companion.ColorUtils = r9 % 128;
            r9 = r9 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0041, code lost:
        
            return r4;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationReasonType IsEnabledMessageCompanion(java.lang.String r9) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationReasonType.Companion.ColorUtils
                int r1 = r1 + 79
                int r2 = r1 % 128
                br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationReasonType.Companion.IsEnabledMessage = r2
                int r1 = r1 % r0
                br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationReasonType[] r1 = br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationReasonType.values()
                int r2 = r1.length
                r3 = 0
            L12:
                r4 = 0
                if (r3 >= r2) goto L38
                r5 = r1[r3]
                java.lang.String r6 = r5.FlutterError()
                java.lang.CharSequence r6 = (java.lang.CharSequence) r6
                r7 = r9
                java.lang.CharSequence r7 = (java.lang.CharSequence) r7
                r8 = 1
                boolean r6 = kotlin.text.StringsKt.contentEquals(r6, r7, r8)
                if (r6 == 0) goto L35
                int r9 = br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationReasonType.Companion.IsEnabledMessage
                int r9 = r9 + 51
                int r1 = r9 % 128
                br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationReasonType.Companion.ColorUtils = r1
                int r9 = r9 % r0
                if (r9 != 0) goto L34
                r4 = r5
                goto L38
            L34:
                throw r4
            L35:
                int r3 = r3 + 1
                goto L12
            L38:
                int r9 = br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationReasonType.Companion.IsEnabledMessage
                int r9 = r9 + 95
                int r1 = r9 % 128
                br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationReasonType.Companion.ColorUtils = r1
                int r9 = r9 % r0
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationReasonType.Companion.IsEnabledMessageCompanion(java.lang.String):br.com.xpinc.stock.services.cancellation.presentation.viewmodel.CancellationReasonType");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static CancellationReasonType valueOf(String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 91;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return (CancellationReasonType) Enum.valueOf(CancellationReasonType.class, str);
        }
        throw null;
    }

    public static CancellationReasonType[] values() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return (CancellationReasonType[]) ColorUtilsCompanion.clone();
        }
        int i3 = 48 / 0;
        return (CancellationReasonType[]) ColorUtilsCompanion.clone();
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 43;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        String str = this.IsEnabledMessageCompanion;
        int i5 = i3 + 97;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    private static final /* synthetic */ CancellationReasonType[] IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        CancellationReasonType[] cancellationReasonTypeArr = {ColorUtils, IsEnabledMessage, IsEnabledMessageCompanion};
        int i5 = i3 + 97;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return cancellationReasonTypeArr;
    }
}
