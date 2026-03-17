package br.com.xpinc.acquisition.base.domain.model;

import com.google.android.gms.wallet.WalletConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/model/AcquisitionHttpCode;", "", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "getCode", "()I", "Companion", "CUSTOM_ERROR", "UNAUTHORIZED", "REDIRECT_ACTION", "UNKNOWN"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionHttpCode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AcquisitionHttpCode[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final int code;
    public static final AcquisitionHttpCode CUSTOM_ERROR = new AcquisitionHttpCode("CUSTOM_ERROR", 0, WalletConstants.ERROR_CODE_SPENDING_LIMIT_EXCEEDED);
    public static final AcquisitionHttpCode UNAUTHORIZED = new AcquisitionHttpCode("UNAUTHORIZED", 1, 401);
    public static final AcquisitionHttpCode REDIRECT_ACTION = new AcquisitionHttpCode("REDIRECT_ACTION", 2, 417);
    public static final AcquisitionHttpCode UNKNOWN = new AcquisitionHttpCode("UNKNOWN", 3, 0);

    private AcquisitionHttpCode(String str, int i, int i2) {
        this.code = i2;
    }

    static {
        AcquisitionHttpCode[] acquisitionHttpCodeArr$values = $values();
        $VALUES = acquisitionHttpCodeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(acquisitionHttpCodeArr$values);
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = FlutterError + 59;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/model/AcquisitionHttpCode$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/acquisition/base/domain/model/AcquisitionHttpCode;", "IsEnabledMessage", "(Ljava/lang/Integer;)Lbr/com/xpinc/acquisition/base/domain/model/AcquisitionHttpCode;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static AcquisitionHttpCode IsEnabledMessage(Integer p0) {
            AcquisitionHttpCode acquisitionHttpCode;
            int i = 2 % 2;
            AcquisitionHttpCode[] acquisitionHttpCodeArrValues = AcquisitionHttpCode.values();
            int length = acquisitionHttpCodeArrValues.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    acquisitionHttpCode = null;
                    break;
                }
                acquisitionHttpCode = acquisitionHttpCodeArrValues[i2];
                int code = acquisitionHttpCode.getCode();
                if (p0 != null && code == p0.intValue()) {
                    break;
                }
                i2++;
            }
            if (acquisitionHttpCode == null) {
                acquisitionHttpCode = AcquisitionHttpCode.UNKNOWN;
                int i3 = IsEnabledMessage + 107;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
            }
            int i5 = IsEnabledMessage + 103;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return acquisitionHttpCode;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static AcquisitionHttpCode valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (AcquisitionHttpCode) Enum.valueOf(AcquisitionHttpCode.class, str);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static AcquisitionHttpCode[] values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionHttpCode[] acquisitionHttpCodeArr = (AcquisitionHttpCode[]) $VALUES.clone();
        int i3 = IsEnabledMessage + 41;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionHttpCodeArr;
    }

    public final int getCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 77;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.code;
        int i6 = i2 + 7;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public static EnumEntries<AcquisitionHttpCode> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        EnumEntries<AcquisitionHttpCode> enumEntries = $ENTRIES;
        int i5 = i3 + 41;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return enumEntries;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ AcquisitionHttpCode[] $values() {
        AcquisitionHttpCode[] acquisitionHttpCodeArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 77;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            acquisitionHttpCodeArr = new AcquisitionHttpCode[2];
            acquisitionHttpCodeArr[1] = CUSTOM_ERROR;
            acquisitionHttpCodeArr[1] = UNAUTHORIZED;
            acquisitionHttpCodeArr[2] = REDIRECT_ACTION;
            acquisitionHttpCodeArr[4] = UNKNOWN;
        } else {
            acquisitionHttpCodeArr = new AcquisitionHttpCode[]{CUSTOM_ERROR, UNAUTHORIZED, REDIRECT_ACTION, UNKNOWN};
        }
        int i4 = i2 + 77;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return acquisitionHttpCodeArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
