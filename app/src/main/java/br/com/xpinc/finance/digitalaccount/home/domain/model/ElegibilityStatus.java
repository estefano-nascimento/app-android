package br.com.xpinc.finance.digitalaccount.home.domain.model;

import br.com.xpinc.finance.digitalaccount.service.model.ElegibilityStatusResponse;
import com.samsung.android.sdk.samsungpay.v2.card.Card;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ElegibilityStatus;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "OFFER", "REQUESTED", Card.ACTIVE, "DENIED", "CANCELED", "UNKNOWN"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ElegibilityStatus extends Enum<ElegibilityStatus> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ElegibilityStatus[] $VALUES;
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public static final ElegibilityStatus OFFER = new ElegibilityStatus("OFFER", 0);
    public static final ElegibilityStatus REQUESTED = new ElegibilityStatus("REQUESTED", 1);
    public static final ElegibilityStatus ACTIVE = new ElegibilityStatus(Card.ACTIVE, 2);
    public static final ElegibilityStatus DENIED = new ElegibilityStatus("DENIED", 3);
    public static final ElegibilityStatus CANCELED = new ElegibilityStatus("CANCELED", 4);
    public static final ElegibilityStatus UNKNOWN = new ElegibilityStatus("UNKNOWN", 5);

    private ElegibilityStatus(String str, int i) {
        super(str, i);
    }

    static {
        ElegibilityStatus[] elegibilityStatusArr$values = $values();
        $VALUES = elegibilityStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(elegibilityStatusArr$values);
        INSTANCE = new Companion(null);
        int i = FlutterError + 25;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ElegibilityStatus$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ElegibilityStatus;", "ColorUtils", "(I)Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ElegibilityStatus;", "Lbr/com/xpinc/finance/digitalaccount/service/model/ElegibilityStatusResponse;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/digitalaccount/service/model/ElegibilityStatusResponse;)Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ElegibilityStatus;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static ElegibilityStatus ColorUtils(int p0) {
            ElegibilityStatus elegibilityStatus;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 25;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                elegibilityStatus = ElegibilityStatus.values()[p0];
                int i3 = 37 / 0;
            } else {
                elegibilityStatus = ElegibilityStatus.values()[p0];
            }
            int i4 = FlutterError + 113;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return elegibilityStatus;
            }
            throw null;
        }

        public static ElegibilityStatus IsEnabledMessageCompanion(ElegibilityStatusResponse p0) {
            ElegibilityStatus elegibilityStatus;
            int i;
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 47;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            switch (WhenMappings.$EnumSwitchMapping$0[p0.ordinal()]) {
                case 1:
                    return ElegibilityStatus.OFFER;
                case 2:
                    return ElegibilityStatus.REQUESTED;
                case 3:
                    ElegibilityStatus elegibilityStatus2 = ElegibilityStatus.ACTIVE;
                    int i5 = IsEnabledMessageCompanion + 45;
                    FlutterError = i5 % 128;
                    if (i5 % 2 != 0) {
                        return elegibilityStatus2;
                    }
                    int i6 = 5 % 4;
                    return elegibilityStatus2;
                case 4:
                    return ElegibilityStatus.DENIED;
                case 5:
                    elegibilityStatus = ElegibilityStatus.CANCELED;
                    i = FlutterError + 29;
                    break;
                case 6:
                    elegibilityStatus = ElegibilityStatus.UNKNOWN;
                    i = FlutterError + 17;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            IsEnabledMessageCompanion = i % 128;
            int i7 = i % 2;
            return elegibilityStatus;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            static {
                int[] iArr = new int[ElegibilityStatusResponse.values().length];
                try {
                    iArr[ElegibilityStatusResponse.OFFER.ordinal()] = 1;
                } catch (Exception e) {
                    throw e;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ElegibilityStatusResponse.REQUESTED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ElegibilityStatusResponse.ACTIVE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ElegibilityStatusResponse.DENIED.ordinal()] = 4;
                    int i = IsEnabledMessage + 71;
                    FlutterError = i % 128;
                    if (i % 2 != 0) {
                        int i2 = 2 % 4;
                    } else {
                        int i3 = 2 % 2;
                    }
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ElegibilityStatusResponse.CANCELED.ordinal()] = 5;
                    int i4 = IsEnabledMessage + 13;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    int i6 = 2 % 2;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[ElegibilityStatusResponse.UNKNOWN.ordinal()] = 6;
                    int i7 = FlutterError + 85;
                    IsEnabledMessage = i7 % 128;
                    int i8 = i7 % 2;
                    int i9 = 2 % 2;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static ElegibilityStatus valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        ElegibilityStatus elegibilityStatus = (ElegibilityStatus) Enum.valueOf(ElegibilityStatus.class, str);
        int i3 = IsEnabledMessage + 15;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return elegibilityStatus;
    }

    public static ElegibilityStatus[] values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ElegibilityStatus[] elegibilityStatusArr = (ElegibilityStatus[]) $VALUES.clone();
        int i4 = IsEnabledMessage + 73;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return elegibilityStatusArr;
    }

    public static EnumEntries<ElegibilityStatus> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        EnumEntries<ElegibilityStatus> enumEntries = $ENTRIES;
        int i5 = i3 + 13;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ ElegibilityStatus[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 31;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        ElegibilityStatus[] elegibilityStatusArr = {OFFER, REQUESTED, ACTIVE, DENIED, CANCELED, UNKNOWN};
        int i5 = i2 + 23;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return elegibilityStatusArr;
        }
        throw null;
    }
}
