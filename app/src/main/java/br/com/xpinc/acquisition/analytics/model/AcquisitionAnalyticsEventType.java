package br.com.xpinc.acquisition.analytics.model;

import com.dynatrace.android.agent.Global;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f"}, d2 = {"Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventType;", "", "", "id", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Companion", "SCREEN_VIEW", "BEGIN_CHECKOUT", "PURCHASE", "SELECT_CONTENT", "ERROR", "UNKNOWN"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionAnalyticsEventType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AcquisitionAnalyticsEventType[] $VALUES;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    private final String id;
    public static final AcquisitionAnalyticsEventType SCREEN_VIEW = new AcquisitionAnalyticsEventType("SCREEN_VIEW", 0, FirebaseAnalytics.Event.SCREEN_VIEW);
    public static final AcquisitionAnalyticsEventType BEGIN_CHECKOUT = new AcquisitionAnalyticsEventType("BEGIN_CHECKOUT", 1, FirebaseAnalytics.Event.BEGIN_CHECKOUT);
    public static final AcquisitionAnalyticsEventType PURCHASE = new AcquisitionAnalyticsEventType("PURCHASE", 2, "purchase");
    public static final AcquisitionAnalyticsEventType SELECT_CONTENT = new AcquisitionAnalyticsEventType("SELECT_CONTENT", 3, FirebaseAnalytics.Event.SELECT_CONTENT);
    public static final AcquisitionAnalyticsEventType ERROR = new AcquisitionAnalyticsEventType("ERROR", 4, Constants.IPC_BUNDLE_KEY_SEND_ERROR);
    public static final AcquisitionAnalyticsEventType UNKNOWN = new AcquisitionAnalyticsEventType("UNKNOWN", 5, Global.UNKNOWN);

    private AcquisitionAnalyticsEventType(String str, int i, String str2) {
        this.id = str2;
    }

    static {
        AcquisitionAnalyticsEventType[] acquisitionAnalyticsEventTypeArr$values = $values();
        $VALUES = acquisitionAnalyticsEventTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(acquisitionAnalyticsEventTypeArr$values);
        INSTANCE = new Companion(null);
        int i = IsEnabledMessageCompanion + 107;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 24 / 0;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventType$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventType;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static AcquisitionAnalyticsEventType IsEnabledMessageCompanion(String p0) {
            Object obj;
            AcquisitionAnalyticsEventType acquisitionAnalyticsEventType;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            AcquisitionAnalyticsEventType[] acquisitionAnalyticsEventTypeArrValues = AcquisitionAnalyticsEventType.values();
            int length = acquisitionAnalyticsEventTypeArrValues.length;
            int i2 = 0;
            while (true) {
                obj = null;
                if (i2 >= length) {
                    acquisitionAnalyticsEventType = null;
                    break;
                }
                acquisitionAnalyticsEventType = acquisitionAnalyticsEventTypeArrValues[i2];
                if (Intrinsics.areEqual(acquisitionAnalyticsEventType.getId(), p0)) {
                    int i3 = IsEnabledMessage + 91;
                    ColorUtilsCompanion = i3 % 128;
                    if (i3 % 2 == 0) {
                        throw null;
                    }
                } else {
                    i2++;
                }
            }
            if (acquisitionAnalyticsEventType == null) {
                acquisitionAnalyticsEventType = AcquisitionAnalyticsEventType.UNKNOWN;
            }
            int i4 = IsEnabledMessage + 95;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return acquisitionAnalyticsEventType;
            }
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static AcquisitionAnalyticsEventType valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionAnalyticsEventType acquisitionAnalyticsEventType = (AcquisitionAnalyticsEventType) Enum.valueOf(AcquisitionAnalyticsEventType.class, str);
        int i4 = IsEnabledMessage + 119;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionAnalyticsEventType;
    }

    public static AcquisitionAnalyticsEventType[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (AcquisitionAnalyticsEventType[]) $VALUES.clone();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 89;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<AcquisitionAnalyticsEventType> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 75;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<AcquisitionAnalyticsEventType> enumEntries = $ENTRIES;
        int i5 = i2 + 27;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ AcquisitionAnalyticsEventType[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return new AcquisitionAnalyticsEventType[]{SCREEN_VIEW, BEGIN_CHECKOUT, PURCHASE, SELECT_CONTENT, ERROR, UNKNOWN};
        }
        AcquisitionAnalyticsEventType[] acquisitionAnalyticsEventTypeArr = new AcquisitionAnalyticsEventType[55];
        acquisitionAnalyticsEventTypeArr[0] = SCREEN_VIEW;
        acquisitionAnalyticsEventTypeArr[1] = BEGIN_CHECKOUT;
        acquisitionAnalyticsEventTypeArr[3] = PURCHASE;
        acquisitionAnalyticsEventTypeArr[4] = SELECT_CONTENT;
        acquisitionAnalyticsEventTypeArr[3] = ERROR;
        acquisitionAnalyticsEventTypeArr[5] = UNKNOWN;
        return acquisitionAnalyticsEventTypeArr;
    }
}
