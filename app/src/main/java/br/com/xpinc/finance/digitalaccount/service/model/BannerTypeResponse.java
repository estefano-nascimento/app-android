package br.com.xpinc.finance.digitalaccount.service.model;

import com.samsung.android.sdk.samsungpay.v2.payment.sheet.AmountConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/service/model/BannerTypeResponse;", "", "<init>", "(Ljava/lang/String;I)V", "Gone", "OfferAwaitingList", "AlreadyInAwaitingList", "Activation", "AlreadyActive", AmountConstants.FORMAT_TOTAL_PENDING_TEXT_ONLY}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BannerTypeResponse {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BannerTypeResponse[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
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
        int i = IsEnabledMessageCompanion + 35;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    public static BannerTypeResponse valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        BannerTypeResponse bannerTypeResponse = (BannerTypeResponse) Enum.valueOf(BannerTypeResponse.class, str);
        int i4 = ColorUtilsCompanion + 75;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return bannerTypeResponse;
    }

    public static BannerTypeResponse[] values() {
        BannerTypeResponse[] bannerTypeResponseArr;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            bannerTypeResponseArr = (BannerTypeResponse[]) $VALUES.clone();
            int i3 = 40 / 0;
        } else {
            bannerTypeResponseArr = (BannerTypeResponse[]) $VALUES.clone();
        }
        int i4 = ColorUtils + 19;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bannerTypeResponseArr;
    }

    public static EnumEntries<BannerTypeResponse> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        EnumEntries<BannerTypeResponse> enumEntries = $ENTRIES;
        if (i3 != 0) {
            int i4 = 98 / 0;
        }
        return enumEntries;
    }

    private static final /* synthetic */ BannerTypeResponse[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        BannerTypeResponse[] bannerTypeResponseArr = {Gone, OfferAwaitingList, AlreadyInAwaitingList, Activation, AlreadyActive, Pending};
        int i5 = i3 + 25;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return bannerTypeResponseArr;
    }
}
