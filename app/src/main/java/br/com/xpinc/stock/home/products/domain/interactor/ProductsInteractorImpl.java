package br.com.xpinc.stock.home.products.domain.interactor;

import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.home.products.domain.models.ProductModel;
import br.com.xpinc.stock.home.products.domain.models.ProductsModel;
import br.com.xpinc.stock.home.products.domain.repository.ProductsRepository;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/home/products/domain/interactor/ProductsInteractorImpl;", "Lbr/com/xpinc/stock/home/products/domain/interactor/ProductsInteractor;", "Lbr/com/xpinc/stock/home/products/domain/repository/ProductsRepository;", "p0", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p1", "<init>", "(Lbr/com/xpinc/stock/home/products/domain/repository/ProductsRepository;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/home/products/domain/models/ProductsModel;", "IsEnabledMessage", "()Lio/reactivex/Single;", "FlutterError", "Lbr/com/xpinc/stock/home/products/domain/repository/ProductsRepository;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProductsInteractorImpl implements ProductsInteractor {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ProductsRepository IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final RemoteConfigRepository ColorUtils;

    @Inject
    public ProductsInteractorImpl(ProductsRepository productsRepository, RemoteConfigRepository remoteConfigRepository) {
        Intrinsics.checkNotNullParameter(productsRepository, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        this.IsEnabledMessageCompanion = productsRepository;
        this.ColorUtils = remoteConfigRepository;
    }

    private static final ProductsModel ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ProductsModel productsModel = (ProductsModel) function1.invoke(obj);
        int i4 = ColorUtils + 59;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return productsModel;
    }

    @Override // br.com.xpinc.stock.home.products.domain.interactor.ProductsInteractor
    public final Single<ProductsModel> IsEnabledMessage() {
        int i = 2 % 2;
        Single<ProductsModel> singleFlutterError = this.IsEnabledMessageCompanion.FlutterError();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.home.products.domain.interactor.ProductsInteractorImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 13;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                ProductsModel productsModelIsEnabledMessageCompanion = ProductsInteractorImpl.IsEnabledMessageCompanion(this.FlutterError, (ProductsModel) obj);
                int i5 = ColorUtilsCompanion + 15;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return productsModelIsEnabledMessageCompanion;
            }
        };
        Single map = singleFlutterError.map(new Function() { // from class: br.com.xpinc.stock.home.products.domain.interactor.ProductsInteractorImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 31;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                ProductsModel productsModelIsEnabledMessage = ProductsInteractorImpl.IsEnabledMessage(function1, obj);
                int i5 = ColorUtilsCompanion + 91;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return productsModelIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtilsCompanion + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final ProductsModel IsEnabledMessage(ProductsInteractorImpl productsInteractorImpl, ProductsModel productsModel) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(productsInteractorImpl, "");
        Intrinsics.checkNotNullParameter(productsModel, "");
        if (!productsInteractorImpl.ColorUtils.IsEnabledMessage("stocks_show_product")) {
            String strColorUtils = productsInteractorImpl.ColorUtils.ColorUtils("stocks_show_product_with_name");
            List<ProductModel> products = productsModel.getProducts();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = products.iterator();
            int i4 = ColorUtils + 7;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            while (!(!it.hasNext())) {
                int i6 = ColorUtils + 47;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                Object next = it.next();
                if (!StringsKt.equals(((ProductModel) next).getTitle(), strColorUtils, true)) {
                    int i8 = ColorUtilsCompanion + 95;
                    ColorUtils = i8 % 128;
                    int i9 = i8 % 2;
                    arrayList.add(next);
                }
            }
            productsModel = ProductsModel.copy$default(productsModel, null, arrayList, 1, null);
        }
        int i10 = ColorUtilsCompanion + 41;
        ColorUtils = i10 % 128;
        int i11 = i10 % 2;
        return productsModel;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/products/domain/interactor/ProductsInteractorImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 21;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ ProductsModel IsEnabledMessageCompanion(ProductsInteractorImpl productsInteractorImpl, ProductsModel productsModel) {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(productsInteractorImpl, productsModel);
        }
        IsEnabledMessage(productsInteractorImpl, productsModel);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ProductsModel IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ProductsModel productsModelColorUtils = ColorUtils(function1, obj);
        int i4 = ColorUtils + 33;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return productsModelColorUtils;
    }
}
