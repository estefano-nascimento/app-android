package br.com.xpinc.stock.services.list.data;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/services/list/data/BannerRepository;", "", "", "count", "", "saveShowBanner", "(I)V", "getLocalShowBanner", "()I"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface BannerRepository {
    int getLocalShowBanner();

    void saveShowBanner(int count);
}
