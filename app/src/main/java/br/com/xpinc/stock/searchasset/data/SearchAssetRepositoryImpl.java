package br.com.xpinc.stock.searchasset.data;

import br.com.xpinc.stock.searchasset.data.model.Asset;
import br.com.xpinc.stock.searchasset.data.model.AssetResponse;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\n\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\t*\b\u0012\u0004\u0012\u00020\t0\b0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/searchasset/data/SearchAssetRepositoryImpl;", "Lbr/com/xpinc/stock/searchasset/data/SearchAssetRepository;", "Lbr/com/xpinc/stock/searchasset/data/SearchAssetService;", "p0", "<init>", "(Lbr/com/xpinc/stock/searchasset/data/SearchAssetService;)V", "", "Lio/reactivex/Single;", "", "Lbr/com/xpinc/stock/searchasset/data/model/Asset;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "FlutterError", "Lbr/com/xpinc/stock/searchasset/data/SearchAssetService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SearchAssetRepositoryImpl implements SearchAssetRepository {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SearchAssetService ColorUtilsCompanion;

    @Inject
    public SearchAssetRepositoryImpl(SearchAssetService searchAssetService) {
        Intrinsics.checkNotNullParameter(searchAssetService, "");
        this.ColorUtilsCompanion = searchAssetService;
    }

    private static final List IsEnabledMessageCompanion(Function1 function1, Object obj) {
        List list;
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            list = (List) function1.invoke(obj);
            int i3 = 48 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            list = (List) function1.invoke(obj);
        }
        int i4 = ColorUtils + 25;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    @Override // br.com.xpinc.stock.searchasset.data.SearchAssetRepository
    public final Single<List<Asset>> ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<List<AssetResponse>> singleIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.searchasset.data.SearchAssetRepositoryImpl$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 47;
                IsEnabledMessage = i3 % 128;
                List list = (List) obj;
                if (i3 % 2 != 0) {
                    SearchAssetRepositoryImpl.IsEnabledMessage(list);
                    throw null;
                }
                List listIsEnabledMessage = SearchAssetRepositoryImpl.IsEnabledMessage(list);
                int i4 = IsEnabledMessage + 99;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return listIsEnabledMessage;
            }
        };
        Single map = singleIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.stock.searchasset.data.SearchAssetRepositoryImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 91;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    SearchAssetRepositoryImpl.ColorUtilsCompanion(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                List listColorUtilsCompanion = SearchAssetRepositoryImpl.ColorUtilsCompanion(function1, obj);
                int i4 = IsEnabledMessageCompanion + 49;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return listColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtilsCompanion + 23;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final List IsEnabledMessageCompanion(List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        int i2 = ColorUtilsCompanion + 75;
        ColorUtils = i2 % 128;
        while (true) {
            int i3 = i2 % 2;
            if (!it.hasNext()) {
                return arrayList;
            }
            int i4 = ColorUtilsCompanion + 75;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            arrayList.add(((AssetResponse) it.next()).toDomain());
            i2 = ColorUtils + 91;
            ColorUtilsCompanion = i2 % 128;
        }
    }

    public static /* synthetic */ List IsEnabledMessage(List list) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(list);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List listIsEnabledMessageCompanion = IsEnabledMessageCompanion(list);
        int i3 = ColorUtilsCompanion + 63;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return listIsEnabledMessageCompanion;
    }

    public static /* synthetic */ List ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        List listIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i3 = ColorUtils + 79;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return listIsEnabledMessageCompanion;
    }
}
