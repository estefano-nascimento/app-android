package br.com.xpinc.stock.searchasset.domain;

import br.com.xpinc.stock.searchasset.data.SearchAssetRepository;
import br.com.xpinc.stock.searchasset.data.model.Asset;
import io.reactivex.Single;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/searchasset/domain/SearchAssetInteractorImpl;", "Lbr/com/xpinc/stock/searchasset/domain/SearchAssetInteractor;", "Lbr/com/xpinc/stock/searchasset/data/SearchAssetRepository;", "p0", "<init>", "(Lbr/com/xpinc/stock/searchasset/data/SearchAssetRepository;)V", "", "Lio/reactivex/Single;", "", "Lbr/com/xpinc/stock/searchasset/data/model/Asset;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtils", "Lbr/com/xpinc/stock/searchasset/data/SearchAssetRepository;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SearchAssetInteractorImpl implements SearchAssetInteractor {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SearchAssetRepository ColorUtilsCompanion;

    @Inject
    public SearchAssetInteractorImpl(SearchAssetRepository searchAssetRepository) {
        Intrinsics.checkNotNullParameter(searchAssetRepository, "");
        this.ColorUtilsCompanion = searchAssetRepository;
    }

    @Override // br.com.xpinc.stock.searchasset.domain.SearchAssetInteractor
    public final Single<List<Asset>> IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<List<Asset>> singleColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(p0);
        int i4 = IsEnabledMessage + 91;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return singleColorUtilsCompanion;
        }
        throw null;
    }
}
