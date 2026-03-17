package br.com.xpinc.acquisition.components.model.types;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentActionType;", "", "", "type", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "Companion", "DEEPLINK", "WEB_VIEW", "WHATS_APP", "NAVIGATION", "BOTTOM_SHEET", "SIGNATURE", "TRY_AGAIN", "REDIRECT", "POP_OR_DISMISS", "DOCUMENT", "UNKNOWN"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionComponentActionType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AcquisitionComponentActionType[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String type;
    public static final AcquisitionComponentActionType DEEPLINK = new AcquisitionComponentActionType("DEEPLINK", 0, "deeplink");
    public static final AcquisitionComponentActionType WEB_VIEW = new AcquisitionComponentActionType("WEB_VIEW", 1, "webview");
    public static final AcquisitionComponentActionType WHATS_APP = new AcquisitionComponentActionType("WHATS_APP", 2, "whatsapp");
    public static final AcquisitionComponentActionType NAVIGATION = new AcquisitionComponentActionType("NAVIGATION", 3, "navigation");
    public static final AcquisitionComponentActionType BOTTOM_SHEET = new AcquisitionComponentActionType("BOTTOM_SHEET", 4, "bottomSheet");
    public static final AcquisitionComponentActionType SIGNATURE = new AcquisitionComponentActionType("SIGNATURE", 5, "signature");
    public static final AcquisitionComponentActionType TRY_AGAIN = new AcquisitionComponentActionType("TRY_AGAIN", 6, "tryAgain");
    public static final AcquisitionComponentActionType REDIRECT = new AcquisitionComponentActionType("REDIRECT", 7, "redirect");
    public static final AcquisitionComponentActionType POP_OR_DISMISS = new AcquisitionComponentActionType("POP_OR_DISMISS", 8, "popOrDismiss");
    public static final AcquisitionComponentActionType DOCUMENT = new AcquisitionComponentActionType("DOCUMENT", 9, "document");
    public static final AcquisitionComponentActionType UNKNOWN = new AcquisitionComponentActionType("UNKNOWN", 10, "");

    private AcquisitionComponentActionType(String str, int i, String str2) {
        this.type = str2;
    }

    static {
        AcquisitionComponentActionType[] acquisitionComponentActionTypeArr$values = $values();
        $VALUES = acquisitionComponentActionTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(acquisitionComponentActionTypeArr$values);
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtils + 65;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentActionType$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentActionType;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentActionType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static AcquisitionComponentActionType ColorUtilsCompanion(String p0) {
            AcquisitionComponentActionType acquisitionComponentActionType;
            int i = 2 % 2;
            AcquisitionComponentActionType[] acquisitionComponentActionTypeArrValues = AcquisitionComponentActionType.values();
            int length = acquisitionComponentActionTypeArrValues.length;
            int i2 = IsEnabledMessageCompanion + 105;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 5 / 2;
            }
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    acquisitionComponentActionType = null;
                    break;
                }
                acquisitionComponentActionType = acquisitionComponentActionTypeArrValues[i4];
                if (Intrinsics.areEqual(acquisitionComponentActionType.getType(), p0)) {
                    int i5 = IsEnabledMessage + 9;
                    IsEnabledMessageCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        int i6 = 4 % 5;
                    }
                } else {
                    i4++;
                }
            }
            if (acquisitionComponentActionType != null) {
                return acquisitionComponentActionType;
            }
            int i7 = IsEnabledMessage + 59;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                return AcquisitionComponentActionType.UNKNOWN;
            }
            AcquisitionComponentActionType acquisitionComponentActionType2 = AcquisitionComponentActionType.UNKNOWN;
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static AcquisitionComponentActionType valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionComponentActionType acquisitionComponentActionType = (AcquisitionComponentActionType) Enum.valueOf(AcquisitionComponentActionType.class, str);
        int i4 = FlutterError + 87;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 11 / 0;
        }
        return acquisitionComponentActionType;
    }

    public static AcquisitionComponentActionType[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionComponentActionType[] acquisitionComponentActionTypeArr = (AcquisitionComponentActionType[]) $VALUES.clone();
        int i4 = FlutterError + 9;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionComponentActionTypeArr;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.type;
        int i5 = i3 + 5;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<AcquisitionComponentActionType> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 39;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<AcquisitionComponentActionType> enumEntries = $ENTRIES;
        int i5 = i2 + 111;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ AcquisitionComponentActionType[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionComponentActionType[] acquisitionComponentActionTypeArr = {DEEPLINK, WEB_VIEW, WHATS_APP, NAVIGATION, BOTTOM_SHEET, SIGNATURE, TRY_AGAIN, REDIRECT, POP_OR_DISMISS, DOCUMENT, UNKNOWN};
        int i5 = i2 + 7;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionComponentActionTypeArr;
    }
}
