package br.com.xpinc.antifraud;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\bj\u0002\b\r"}, d2 = {"Lbr/com/xpinc/antifraud/PreTransactionStatus;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "ToggleMessageCompanion", "I", "ColorUtilsCompanion", "()I", "IsEnabledMessageCompanion", "Companion", "ColorUtils", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreTransactionStatus {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final /* synthetic */ EnumEntries FlutterError;
    private static final /* synthetic */ PreTransactionStatus[] IsEnabledMessageCompanion;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;
    public static final PreTransactionStatus ColorUtils = new PreTransactionStatus("NONE", 0, -1);
    public static final PreTransactionStatus ColorUtilsCompanion = new PreTransactionStatus("SUCCESS", 1, 0);
    public static final PreTransactionStatus IsEnabledMessage = new PreTransactionStatus("FAILED", 2, 1);

    private PreTransactionStatus(String str, int i, int i2) {
        this.IsEnabledMessageCompanion = i2;
    }

    static {
        PreTransactionStatus[] preTransactionStatusArrFlutterError = FlutterError();
        IsEnabledMessageCompanion = preTransactionStatusArrFlutterError;
        FlutterError = EnumEntriesKt.enumEntries(preTransactionStatusArrFlutterError);
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCompanion + 77;
        WakelockPlusApi = i % 128;
        if (i % 2 != 0) {
            int i2 = 36 / 0;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/antifraud/PreTransactionStatus$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/antifraud/PreTransactionStatus;", "ColorUtils", "(I)Lbr/com/xpinc/antifraud/PreTransactionStatus;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static PreTransactionStatus ColorUtils(int p0) {
            PreTransactionStatus preTransactionStatus;
            int i = 2 % 2;
            PreTransactionStatus[] preTransactionStatusArrValues = PreTransactionStatus.values();
            int length = preTransactionStatusArrValues.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    int i3 = ColorUtils + 37;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    preTransactionStatus = null;
                    break;
                }
                int i5 = ColorUtils + 109;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                preTransactionStatus = preTransactionStatusArrValues[i2];
                if (preTransactionStatus.ColorUtilsCompanion() == p0) {
                    break;
                }
                i2++;
                int i7 = IsEnabledMessage + 79;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
            }
            return preTransactionStatus == null ? PreTransactionStatus.ColorUtils : preTransactionStatus;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static PreTransactionStatus valueOf(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        PreTransactionStatus preTransactionStatus = (PreTransactionStatus) Enum.valueOf(PreTransactionStatus.class, str);
        int i3 = ToggleMessage + 125;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return preTransactionStatus;
    }

    public static PreTransactionStatus[] values() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 9;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        PreTransactionStatus[] preTransactionStatusArr = (PreTransactionStatus[]) IsEnabledMessageCompanion.clone();
        int i4 = Messages_gKt + 117;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 70 / 0;
        }
        return preTransactionStatusArr;
    }

    public final int ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 71;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.IsEnabledMessageCompanion;
        int i6 = i2 + 121;
        Messages_gKt = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    private static final /* synthetic */ PreTransactionStatus[] FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        PreTransactionStatus[] preTransactionStatusArr = {ColorUtils, ColorUtilsCompanion, IsEnabledMessage};
        int i5 = i3 + 31;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return preTransactionStatusArr;
    }
}
