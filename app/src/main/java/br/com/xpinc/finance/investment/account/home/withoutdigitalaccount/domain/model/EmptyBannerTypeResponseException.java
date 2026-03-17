package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/EmptyBannerTypeResponseException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EmptyBannerTypeResponseException extends Exception {
    private static int ColorUtils = 1;
    public static final EmptyBannerTypeResponseException INSTANCE = new EmptyBannerTypeResponseException();
    private static int IsEnabledMessageCompanion;

    private EmptyBannerTypeResponseException() {
        super("You shall not pass! We must have a banner type here!");
    }

    static {
        int i = ColorUtils + 61;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
