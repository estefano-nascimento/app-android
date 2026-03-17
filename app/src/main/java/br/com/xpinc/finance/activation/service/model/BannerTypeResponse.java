package br.com.xpinc.finance.activation.service.model;

import com.samsung.android.sdk.samsungpay.v2.payment.sheet.AmountConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t"}, d2 = {"Lbr/com/xpinc/finance/activation/service/model/BannerTypeResponse;", "", "<init>", "(Ljava/lang/String;I)V", "Gone", "OfferAwaitingList", "AlreadyInAwaitingList", "Activation", "AlreadyActive", AmountConstants.FORMAT_TOTAL_PENDING_TEXT_ONLY}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BannerTypeResponse {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BannerTypeResponse[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public static final BannerTypeResponse Gone = new BannerTypeResponse("Gone", 0);
    public static final BannerTypeResponse OfferAwaitingList = new BannerTypeResponse("OfferAwaitingList", 1);
    public static final BannerTypeResponse AlreadyInAwaitingList = new BannerTypeResponse("AlreadyInAwaitingList", 2);
    public static final BannerTypeResponse Activation = new BannerTypeResponse("Activation", 3);
    public static final BannerTypeResponse AlreadyActive = new BannerTypeResponse("AlreadyActive", 4);
    public static final BannerTypeResponse Pending = new BannerTypeResponse(AmountConstants.FORMAT_TOTAL_PENDING_TEXT_ONLY, 5);

    private BannerTypeResponse(String str, int i) {
    }

    static {
        BannerTypeResponse[] bannerTypeResponseArr$values = $values();
        $VALUES = bannerTypeResponseArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(bannerTypeResponseArr$values);
        int i = ColorUtilsCompanion + 33;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    public static BannerTypeResponse valueOf(String str) {
        BannerTypeResponse bannerTypeResponse;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            bannerTypeResponse = (BannerTypeResponse) Enum.valueOf(BannerTypeResponse.class, str);
            int i3 = 85 / 0;
        } else {
            bannerTypeResponse = (BannerTypeResponse) Enum.valueOf(BannerTypeResponse.class, str);
        }
        int i4 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 76 / 0;
        }
        return bannerTypeResponse;
    }

    public static BannerTypeResponse[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        BannerTypeResponse[] bannerTypeResponseArr = (BannerTypeResponse[]) $VALUES.clone();
        int i4 = IsEnabledMessageCompanion + 89;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return bannerTypeResponseArr;
    }

    public static EnumEntries<BannerTypeResponse> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 3;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        EnumEntries<BannerTypeResponse> enumEntries = $ENTRIES;
        int i4 = i2 + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return enumEntries;
        }
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ BannerTypeResponse[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return new BannerTypeResponse[]{Gone, OfferAwaitingList, AlreadyInAwaitingList, Activation, AlreadyActive, Pending};
        }
        BannerTypeResponse[] bannerTypeResponseArr = new BannerTypeResponse[76];
        bannerTypeResponseArr[1] = Gone;
        bannerTypeResponseArr[1] = OfferAwaitingList;
        bannerTypeResponseArr[5] = AlreadyInAwaitingList;
        bannerTypeResponseArr[3] = Activation;
        bannerTypeResponseArr[5] = AlreadyActive;
        bannerTypeResponseArr[2] = Pending;
        return bannerTypeResponseArr;
    }
}
