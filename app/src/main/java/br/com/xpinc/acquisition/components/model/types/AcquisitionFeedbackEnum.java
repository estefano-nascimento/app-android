package br.com.xpinc.acquisition.components.model.types;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/types/AcquisitionFeedbackEnum;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "warning", FirebaseAnalytics.Param.SUCCESS, Constants.IPC_BUNDLE_KEY_SEND_ERROR, "info"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionFeedbackEnum extends Enum<AcquisitionFeedbackEnum> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AcquisitionFeedbackEnum[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public static final AcquisitionFeedbackEnum warning = new AcquisitionFeedbackEnum("warning", 0);
    public static final AcquisitionFeedbackEnum success = new AcquisitionFeedbackEnum(FirebaseAnalytics.Param.SUCCESS, 1);
    public static final AcquisitionFeedbackEnum error = new AcquisitionFeedbackEnum(Constants.IPC_BUNDLE_KEY_SEND_ERROR, 2);
    public static final AcquisitionFeedbackEnum info = new AcquisitionFeedbackEnum("info", 3);

    private AcquisitionFeedbackEnum(String str, int i) {
        super(str, i);
    }

    static {
        AcquisitionFeedbackEnum[] acquisitionFeedbackEnumArr$values = $values();
        $VALUES = acquisitionFeedbackEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(acquisitionFeedbackEnumArr$values);
        INSTANCE = new Companion(null);
        int i = ColorUtilsCompanion + 65;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/types/AcquisitionFeedbackEnum$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/acquisition/components/model/types/AcquisitionFeedbackEnum;", "ColorUtils", "(Ljava/lang/String;)Lbr/com/xpinc/acquisition/components/model/types/AcquisitionFeedbackEnum;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static AcquisitionFeedbackEnum ColorUtils(String p0) {
            AcquisitionFeedbackEnum[] acquisitionFeedbackEnumArrValues;
            int length;
            int i;
            int i2 = 2 % 2;
            int i3 = FlutterError + 35;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                acquisitionFeedbackEnumArrValues = AcquisitionFeedbackEnum.values();
                length = acquisitionFeedbackEnumArrValues.length;
                i = 1;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                acquisitionFeedbackEnumArrValues = AcquisitionFeedbackEnum.values();
                length = acquisitionFeedbackEnumArrValues.length;
                i = 0;
            }
            while (i < length) {
                AcquisitionFeedbackEnum acquisitionFeedbackEnum = acquisitionFeedbackEnumArrValues[i];
                if (StringsKt.equals(acquisitionFeedbackEnum.name(), p0, true)) {
                    int i4 = IsEnabledMessage + 85;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    return acquisitionFeedbackEnum;
                }
                i++;
            }
            return null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static AcquisitionFeedbackEnum valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionFeedbackEnum acquisitionFeedbackEnum = (AcquisitionFeedbackEnum) Enum.valueOf(AcquisitionFeedbackEnum.class, str);
        int i4 = IsEnabledMessage + 37;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return acquisitionFeedbackEnum;
        }
        throw null;
    }

    public static AcquisitionFeedbackEnum[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        AcquisitionFeedbackEnum[] acquisitionFeedbackEnumArr = (AcquisitionFeedbackEnum[]) $VALUES.clone();
        int i3 = FlutterError + 119;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionFeedbackEnumArr;
    }

    public static EnumEntries<AcquisitionFeedbackEnum> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 111;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<AcquisitionFeedbackEnum> enumEntries = $ENTRIES;
        int i5 = i2 + 17;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return enumEntries;
        }
        throw null;
    }

    private static final /* synthetic */ AcquisitionFeedbackEnum[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 119;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionFeedbackEnum[] acquisitionFeedbackEnumArr = {warning, success, error, info};
        int i5 = i2 + 29;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 95 / 0;
        }
        return acquisitionFeedbackEnumArr;
    }
}
