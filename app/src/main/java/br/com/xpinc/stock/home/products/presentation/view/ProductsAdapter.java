package br.com.xpinc.stock.home.products.presentation.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.commons.util.DiffUtilDelegate;
import br.com.xpinc.stock.home.products.R;
import br.com.xpinc.stock.home.products.databinding.ProductsItemBinding;
import br.com.xpinc.stock.home.products.presentation.model.ProductUiModel;
import br.com.xpinc.stock.home.products.presentation.view.ProductsAdapter;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.xpinc.soma.cells.cell.SomaCellControlType;
import com.xpinc.soma.cells.cell.SomaCellImageType;
import com.xpinc.soma.cells.cell.SomaCellVO;
import com.xpinc.soma.view.StateComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001\u001aB\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\f\u001a\u00020\u000e2\n\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R7\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00152\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00158W@WX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0018\"\u0004\b\u0016\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/home/products/presentation/view/ProductsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/home/products/presentation/view/ProductsAdapter$ProductsViewHolder;", "Lbr/com/xpinc/stock/commons/util/DiffUtilDelegate;", "Lbr/com/xpinc/stock/home/products/presentation/model/ProductUiModel;", "Lbr/com/xpinc/stock/home/products/presentation/view/OnProductsItemClicked;", "p0", "<init>", "(Lbr/com/xpinc/stock/home/products/presentation/view/OnProductsItemClicked;)V", "Landroid/view/ViewGroup;", "", "p1", "FlutterError", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/home/products/presentation/view/ProductsAdapter$ProductsViewHolder;", "", "(Lbr/com/xpinc/stock/home/products/presentation/view/ProductsAdapter$ProductsViewHolder;I)V", "getItemCount", "()I", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/home/products/presentation/view/OnProductsItemClicked;", "ColorUtils", "", "ColorUtilsCompanion", "Lkotlin/properties/ReadWriteProperty;", "()Ljava/util/List;", "(Ljava/util/List;)V", "ProductsViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProductsAdapter extends RecyclerView.Adapter<ProductsViewHolder> implements DiffUtilDelegate<ProductUiModel> {
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(ProductsAdapter.class, FirebaseAnalytics.Param.ITEMS, "getItems()Ljava/util/List;", 0))};
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ReadWriteProperty FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final OnProductsItemClicked ColorUtils;

    @Override // br.com.xpinc.stock.commons.util.DiffUtilDelegate
    public final <T> void FlutterError(RecyclerView.Adapter<?> adapter, List<? extends T> list, List<? extends T> list2, Function2<? super T, ? super T, Boolean> function2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        DiffUtilDelegate.DefaultImpls.IsEnabledMessage(adapter, list, list2, function2);
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApi + 51;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 71;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        FlutterError((ProductsViewHolder) viewHolder, i);
        if (i4 != 0) {
            int i5 = 84 / 0;
        }
        int i6 = Messages_gKt + 49;
        WakelockPlusApi = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 81;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        ProductsViewHolder productsViewHolderFlutterError = FlutterError(viewGroup);
        int i5 = WakelockPlusApi + 25;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return productsViewHolderFlutterError;
    }

    public ProductsAdapter(OnProductsItemClicked onProductsItemClicked) {
        Intrinsics.checkNotNullParameter(onProductsItemClicked, "");
        this.ColorUtils = onProductsItemClicked;
        Delegates delegates = Delegates.INSTANCE;
        final List listEmptyList = CollectionsKt.emptyList();
        this.FlutterError = new ObservableProperty<List<? extends ProductUiModel>>(listEmptyList) { // from class: br.com.xpinc.stock.home.products.presentation.view.ProductsAdapter$special$$inlined$observable$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> p0, List<? extends ProductUiModel> p1, List<? extends ProductUiModel> p2) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 123;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                ProductsAdapter productsAdapter = this;
                ProductsAdapter productsAdapter2 = productsAdapter;
                productsAdapter.FlutterError(productsAdapter2, p1, p2, new Function2<ProductUiModel, ProductUiModel, Boolean>() { // from class: br.com.xpinc.stock.home.products.presentation.view.ProductsAdapter$items$2$1
                    private static int ColorUtils = 1;
                    private static int ColorUtilsCompanion = 0;
                    private static int FlutterError = 0;
                    private static int IsEnabledMessage = 1;

                    private static Boolean IsEnabledMessage(ProductUiModel productUiModel, ProductUiModel productUiModel2) {
                        int i4 = 2 % 2;
                        int i5 = ColorUtilsCompanion + 117;
                        ColorUtils = i5 % 128;
                        if (i5 % 2 != 0) {
                            Intrinsics.checkNotNullParameter(productUiModel, "");
                            Intrinsics.checkNotNullParameter(productUiModel2, "");
                            return Boolean.valueOf(Intrinsics.areEqual(productUiModel, productUiModel2));
                        }
                        Intrinsics.checkNotNullParameter(productUiModel, "");
                        Intrinsics.checkNotNullParameter(productUiModel2, "");
                        Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(productUiModel, productUiModel2));
                        int i6 = 68 / 0;
                        return boolValueOf;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final /* synthetic */ Boolean invoke(ProductUiModel productUiModel, ProductUiModel productUiModel2) {
                        Boolean boolIsEnabledMessage;
                        int i4 = 2 % 2;
                        int i5 = ColorUtils + 35;
                        ColorUtilsCompanion = i5 % 128;
                        ProductUiModel productUiModel3 = productUiModel;
                        ProductUiModel productUiModel4 = productUiModel2;
                        if (i5 % 2 != 0) {
                            boolIsEnabledMessage = IsEnabledMessage(productUiModel3, productUiModel4);
                            int i6 = 65 / 0;
                        } else {
                            boolIsEnabledMessage = IsEnabledMessage(productUiModel3, productUiModel4);
                        }
                        int i7 = ColorUtilsCompanion + 89;
                        ColorUtils = i7 % 128;
                        int i8 = i7 % 2;
                        return boolIsEnabledMessage;
                    }

                    static {
                        int i4 = IsEnabledMessage + 107;
                        FlutterError = i4 % 128;
                        int i5 = i4 % 2;
                    }
                });
                int i4 = ColorUtils + 29;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        };
    }

    private ProductsViewHolder FlutterError(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        ProductsItemBinding productsItemBindingIsEnabledMessage = ProductsItemBinding.IsEnabledMessage(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(productsItemBindingIsEnabledMessage, "");
        ProductsViewHolder productsViewHolder = new ProductsViewHolder(this, productsItemBindingIsEnabledMessage, this.ColorUtils);
        int i2 = Messages_gKt + 21;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 38 / 0;
        }
        return productsViewHolder;
    }

    private void FlutterError(ProductsViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 39;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.IsEnabledMessageCompanion(ColorUtils().get(p1));
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.IsEnabledMessageCompanion(ColorUtils().get(p1));
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils().size();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int size = ColorUtils().size();
        int i3 = Messages_gKt + 73;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return size;
    }

    static {
        int i = FlutterError + 31;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 20 / 0;
        }
    }

    private List<ProductUiModel> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 107;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        List<ProductUiModel> list = (List) this.FlutterError.getValue(this, ColorUtils[0]);
        int i4 = Messages_gKt + 107;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.commons.util.DiffUtilDelegate
    public final void ColorUtilsCompanion(List<? extends ProductUiModel> list) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.FlutterError.setValue(this, ColorUtils[0], list);
        int i4 = Messages_gKt + 45;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/home/products/presentation/view/ProductsAdapter$ProductsViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/home/products/databinding/ProductsItemBinding;", "p0", "Lbr/com/xpinc/stock/home/products/presentation/view/OnProductsItemClicked;", "p1", "<init>", "(Lbr/com/xpinc/stock/home/products/presentation/view/ProductsAdapter;Lbr/com/xpinc/stock/home/products/databinding/ProductsItemBinding;Lbr/com/xpinc/stock/home/products/presentation/view/OnProductsItemClicked;)V", "Lbr/com/xpinc/stock/home/products/presentation/model/ProductUiModel;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/home/products/presentation/model/ProductUiModel;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/home/products/databinding/ProductsItemBinding;", "ColorUtils", "Lbr/com/xpinc/stock/home/products/presentation/view/OnProductsItemClicked;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class ProductsViewHolder extends RecyclerView.ViewHolder {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final OnProductsItemClicked FlutterError;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final ProductsItemBinding ColorUtils;
        final /* synthetic */ ProductsAdapter FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductsViewHolder(ProductsAdapter productsAdapter, ProductsItemBinding productsItemBinding, OnProductsItemClicked onProductsItemClicked) {
            super(productsItemBinding.IsEnabledMessage());
            Intrinsics.checkNotNullParameter(productsItemBinding, "");
            Intrinsics.checkNotNullParameter(onProductsItemClicked, "");
            this.FlutterError = productsAdapter;
            this.ColorUtils = productsItemBinding;
            this.FlutterError = onProductsItemClicked;
        }

        public final void IsEnabledMessageCompanion(final ProductUiModel p0) {
            SomaCellImageType.Icon icon;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 5;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                this.ColorUtils.FlutterError.getContext();
                p0.getIcon();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Context context = this.ColorUtils.FlutterError.getContext();
            if (p0.getIcon() == null) {
                icon = SomaCellImageType.TextOnly.INSTANCE;
                int i3 = IsEnabledMessage + 41;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
            } else {
                Intrinsics.checkNotNull(context);
                icon = new SomaCellImageType.Icon(ExtentionsKt.IsEnabledMessage(context, p0.getIcon()), 0, null, 6, null);
            }
            SomaCellImageType somaCellImageType = icon;
            this.ColorUtils.FlutterError.setCurrentState(StateComponent.State.ColorUtilsCompanion);
            this.ColorUtils.FlutterError.setSomaCellVO(new SomaCellVO(p0.getTitle(), p0.getDescription(), p0.getTag(), true, new SomaCellControlType.ChevronRight(context.getString(R.string.IsEnabledMessageCompanion)), somaCellImageType, new Function1() { // from class: br.com.xpinc.stock.home.products.presentation.view.ProductsAdapter$ProductsViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    int i5 = 2 % 2;
                    int i6 = ColorUtilsCompanion + 71;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                    Unit unitIsEnabledMessageCompanion = ProductsAdapter.ProductsViewHolder.IsEnabledMessageCompanion(this.IsEnabledMessage, p0);
                    int i8 = ColorUtilsCompanion + 35;
                    FlutterError = i8 % 128;
                    if (i8 % 2 == 0) {
                        return unitIsEnabledMessageCompanion;
                    }
                    throw null;
                }
            }));
        }

        private static final Unit ColorUtils(ProductsViewHolder productsViewHolder, ProductUiModel productUiModel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 53;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(productsViewHolder, "");
                Intrinsics.checkNotNullParameter(productUiModel, "");
                productsViewHolder.FlutterError.IsEnabledMessage(productUiModel.getUrl(), productUiModel.getTitle());
                return Unit.INSTANCE;
            }
            Intrinsics.checkNotNullParameter(productsViewHolder, "");
            Intrinsics.checkNotNullParameter(productUiModel, "");
            productsViewHolder.FlutterError.IsEnabledMessage(productUiModel.getUrl(), productUiModel.getTitle());
            Unit unit = Unit.INSTANCE;
            throw null;
        }

        public static /* synthetic */ Unit IsEnabledMessageCompanion(ProductsViewHolder productsViewHolder, ProductUiModel productUiModel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 45;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                ColorUtils(productsViewHolder, productUiModel);
                throw null;
            }
            Unit unitColorUtils = ColorUtils(productsViewHolder, productUiModel);
            int i3 = IsEnabledMessageCompanion + 111;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                return unitColorUtils;
            }
            throw null;
        }
    }
}
