package br.com.xpinc.stock.home.products.data.repository;

import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.home.products.data.model.ProductsResponse;
import br.com.xpinc.stock.home.products.data.service.ProductsService;
import br.com.xpinc.stock.home.products.di.ApigeeProductsService;
import br.com.xpinc.stock.home.products.domain.models.ProductsModel;
import br.com.xpinc.stock.home.products.domain.repository.ProductsRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/home/products/data/repository/ProductsRepositoryImpl;", "Lbr/com/xpinc/stock/home/products/domain/repository/ProductsRepository;", "Lbr/com/xpinc/stock/home/products/data/service/ProductsService;", "p0", "p1", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p2", "<init>", "(Lbr/com/xpinc/stock/home/products/data/service/ProductsService;Lbr/com/xpinc/stock/home/products/data/service/ProductsService;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/home/products/domain/models/ProductsModel;", "FlutterError", "()Lio/reactivex/Single;", "Lbr/com/xpinc/stock/home/products/data/service/ProductsService;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProductsRepositoryImpl implements ProductsRepository {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ProductsService FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ProductsService ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final RemoteConfigRepository ColorUtils;

    @Inject
    public ProductsRepositoryImpl(ProductsService productsService, @ApigeeProductsService ProductsService productsService2, RemoteConfigRepository remoteConfigRepository) {
        Intrinsics.checkNotNullParameter(productsService, "");
        Intrinsics.checkNotNullParameter(productsService2, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        this.ColorUtilsCompanion = productsService;
        this.FlutterError = productsService2;
        this.ColorUtils = remoteConfigRepository;
    }

    private static final ProductsModel ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (ProductsModel) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    private static final ProductsModel IsEnabledMessage(ProductsResponse productsResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(productsResponse, "");
        ProductsModel domain = productsResponse.toDomain();
        int i4 = ColorUtils + 75;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return domain;
        }
        throw null;
    }

    private static final ProductsModel FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ProductsModel productsModel = (ProductsModel) function1.invoke(obj);
        int i3 = IsEnabledMessage + 123;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 80 / 0;
        }
        return productsModel;
    }

    private static final ProductsModel IsEnabledMessageCompanion(ProductsResponse productsResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(productsResponse, "");
        ProductsModel domain = productsResponse.toDomain();
        int i4 = IsEnabledMessage + 69;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return domain;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003e, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003f, code lost:
    
        r1 = r5.ColorUtilsCompanion.IsEnabledMessageCompanion();
        r4 = new br.com.xpinc.stock.home.products.data.repository.ProductsRepositoryImpl$$ExternalSyntheticLambda2();
        r1 = r1.map(new br.com.xpinc.stock.home.products.data.repository.ProductsRepositoryImpl$$ExternalSyntheticLambda3(r4));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "");
        r2 = br.com.xpinc.stock.home.products.data.repository.ProductsRepositoryImpl.IsEnabledMessage + 87;
        br.com.xpinc.stock.home.products.data.repository.ProductsRepositoryImpl.ColorUtils = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x005f, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001c, code lost:
    
        if (r5.ColorUtils.IsEnabledMessage("stocks_home_services_products_use_apigee") != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0025, code lost:
    
        if (r5.ColorUtils.IsEnabledMessage("stocks_home_services_products_use_apigee") != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        r0 = r5.FlutterError.IsEnabledMessageCompanion();
        r3 = new br.com.xpinc.stock.home.products.data.repository.ProductsRepositoryImpl$$ExternalSyntheticLambda0();
        r0 = r0.map(new br.com.xpinc.stock.home.products.data.repository.ProductsRepositoryImpl$$ExternalSyntheticLambda1(r3));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "");
     */
    @Override // br.com.xpinc.stock.home.products.domain.repository.ProductsRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.reactivex.Single<br.com.xpinc.stock.home.products.domain.models.ProductsModel> FlutterError() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.home.products.data.repository.ProductsRepositoryImpl.IsEnabledMessage
            int r1 = r1 + 45
            int r2 = r1 % 128
            br.com.xpinc.stock.home.products.data.repository.ProductsRepositoryImpl.ColorUtils = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            java.lang.String r3 = "stocks_home_services_products_use_apigee"
            if (r1 != 0) goto L1f
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository r1 = r5.ColorUtils
            boolean r1 = r1.IsEnabledMessage(r3)
            r3 = 19
            int r3 = r3 / 0
            if (r1 == 0) goto L3f
            goto L27
        L1f:
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository r1 = r5.ColorUtils
            boolean r1 = r1.IsEnabledMessage(r3)
            if (r1 == 0) goto L3f
        L27:
            br.com.xpinc.stock.home.products.data.service.ProductsService r0 = r5.FlutterError
            io.reactivex.Single r0 = r0.IsEnabledMessageCompanion()
            br.com.xpinc.stock.home.products.data.repository.ProductsRepositoryImpl$$ExternalSyntheticLambda1 r1 = new br.com.xpinc.stock.home.products.data.repository.ProductsRepositoryImpl$$ExternalSyntheticLambda1
            br.com.xpinc.stock.home.products.data.repository.ProductsRepositoryImpl$$ExternalSyntheticLambda0 r3 = new br.com.xpinc.stock.home.products.data.repository.ProductsRepositoryImpl$$ExternalSyntheticLambda0
            r3.<init>()
            r1.<init>()
            io.reactivex.Single r0 = r0.map(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            return r0
        L3f:
            br.com.xpinc.stock.home.products.data.service.ProductsService r1 = r5.ColorUtilsCompanion
            io.reactivex.Single r1 = r1.IsEnabledMessageCompanion()
            br.com.xpinc.stock.home.products.data.repository.ProductsRepositoryImpl$$ExternalSyntheticLambda3 r3 = new br.com.xpinc.stock.home.products.data.repository.ProductsRepositoryImpl$$ExternalSyntheticLambda3
            br.com.xpinc.stock.home.products.data.repository.ProductsRepositoryImpl$$ExternalSyntheticLambda2 r4 = new br.com.xpinc.stock.home.products.data.repository.ProductsRepositoryImpl$$ExternalSyntheticLambda2
            r4.<init>()
            r3.<init>()
            io.reactivex.Single r1 = r1.map(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            int r2 = br.com.xpinc.stock.home.products.data.repository.ProductsRepositoryImpl.IsEnabledMessage
            int r2 = r2 + 87
            int r3 = r2 % 128
            br.com.xpinc.stock.home.products.data.repository.ProductsRepositoryImpl.ColorUtils = r3
            int r2 = r2 % r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.products.data.repository.ProductsRepositoryImpl.FlutterError():io.reactivex.Single");
    }

    public static /* synthetic */ ProductsModel FlutterError(ProductsResponse productsResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ProductsModel productsModelIsEnabledMessage = IsEnabledMessage(productsResponse);
        int i4 = IsEnabledMessage + 113;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return productsModelIsEnabledMessage;
    }

    public static /* synthetic */ ProductsModel ColorUtilsCompanion(ProductsResponse productsResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ProductsModel productsModelIsEnabledMessageCompanion = IsEnabledMessageCompanion(productsResponse);
        int i4 = IsEnabledMessage + 11;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return productsModelIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ProductsModel IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(function1, obj);
        }
        FlutterError(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ ProductsModel ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ProductsModel productsModelColorUtils = ColorUtils(function1, obj);
        if (i3 != 0) {
            int i4 = 42 / 0;
        }
        return productsModelColorUtils;
    }
}
