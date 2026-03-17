package br.com.xpinc.stock.home.products.presentation.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.ViewModelProvider;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.home.products.R;
import br.com.xpinc.stock.home.products.databinding.ProductsErrorBinding;
import br.com.xpinc.stock.home.products.databinding.ProductsFragmentBinding;
import br.com.xpinc.stock.home.products.presentation.viewmodel.ProductsViewModel;
import br.com.xpinc.stock.home.products.presentation.viewmodel.ScreenState;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.typography.SomaTextView;
import io.ktor.client.request.BuildersKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u0017\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR\u001b\u0010\u0013\u001a\u00020\u001e8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u001f\u001a\u0004\b\u0017\u0010 R\u001b\u0010\u0014\u001a\u00020!8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\"\u001a\u0004\b\u001d\u0010#"}, d2 = {"Lbr/com/xpinc/stock/home/products/presentation/view/ProductsFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "Lbr/com/xpinc/stock/home/products/presentation/view/OnProductsItemClicked;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroy", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "ColorUtils", "WakelockPlusApi", "Lbr/com/xpinc/stock/home/products/presentation/model/ProductsUiModel;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/home/products/presentation/model/ProductsUiModel;)V", "", "(Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/stock/home/products/databinding/ProductsFragmentBinding;", "Lbr/com/xpinc/stock/home/products/databinding/ProductsFragmentBinding;", "FlutterError", "Lbr/com/xpinc/stock/home/products/presentation/viewmodel/ProductsViewModel;", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "()Lbr/com/xpinc/stock/home/products/presentation/viewmodel/ProductsViewModel;", "Lbr/com/xpinc/stock/home/products/presentation/view/ProductsAdapter;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/stock/home/products/presentation/view/ProductsAdapter;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProductsFragment extends BaseMvvmFragment implements OnProductsItemClicked {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    static final /* synthetic */ KProperty<Object>[] FlutterError = {Reflection.property1(new PropertyReference1Impl(ProductsFragment.class, "viewModel", "getViewModel()Lbr/com/xpinc/stock/home/products/presentation/viewmodel/ProductsViewModel;", 0))};
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private ProductsFragmentBinding FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.home.products.presentation.view.ProductsFragment$$ExternalSyntheticLambda2
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ProductsAdapter productsAdapterIsEnabledMessage;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 65;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                productsAdapterIsEnabledMessage = ProductsFragment.IsEnabledMessage(this.FlutterError);
                int i3 = 24 / 0;
            } else {
                productsAdapterIsEnabledMessage = ProductsFragment.IsEnabledMessage(this.FlutterError);
            }
            int i4 = IsEnabledMessageCompanion + 59;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return productsAdapterIsEnabledMessage;
        }
    });

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i6;
        int i8 = ~i2;
        int i9 = (~(i7 | i8)) | (~(i8 | i4));
        int i10 = ~i4;
        int i11 = i9 | (~(i10 | i6 | i2));
        int i12 = i6 | i2;
        int i13 = i10 | i12;
        int i14 = (~(i4 | i6)) | (~i12);
        int i15 = i6 + i2 + i5 + (1068639271 * i) + ((-1919980423) * i3);
        int i16 = i15 * i15;
        int i17 = ((i6 * 1648758371) - 594280448) + (1648758371 * i2) + (i11 * (-226102882)) + ((-226102882) * i13) + (226102882 * i14) + (1422655488 * i5) + ((-1693188096) * i) + (611057664 * i3) + ((-810221568) * i16);
        int i18 = (i6 * 982247175) + 1844138806 + (i2 * 982247175) + (i11 * (-762)) + (i13 * (-762)) + (i14 * 762) + (i5 * 982246413) + (i * 1533776379) + (i3 * 1016546853) + (i16 * (-1070530560));
        int i19 = i17 + (i18 * i18 * 1708326912);
        if (i19 == 1) {
            return ColorUtilsCompanion(objArr);
        }
        if (i19 == 2) {
            return IsEnabledMessage(objArr);
        }
        final ProductsFragment productsFragment = (ProductsFragment) objArr[0];
        int i20 = 2 % 2;
        productsFragment.IsEnabledMessage().ColorUtilsCompanion().observe(productsFragment.getViewLifecycleOwner(), new ProductsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.home.products.presentation.view.ProductsFragment$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i21 = 2 % 2;
                int i22 = IsEnabledMessageCompanion + 25;
                ColorUtils = i22 % 128;
                int i23 = i22 % 2;
                Unit unit = (Unit) ProductsFragment.ColorUtils(BuildersKt.IsEnabledMessage(), 1300707621, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), -1300707620, new Object[]{this.FlutterError, (ScreenState) obj});
                int i24 = ColorUtils + 103;
                IsEnabledMessageCompanion = i24 % 128;
                if (i24 % 2 != 0) {
                    return unit;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i21 = Messages_gKt + 15;
        IsEnabledMessage = i21 % 128;
        int i22 = i21 % 2;
        return null;
    }

    public ProductsFragment() {
        final ProductsFragment productsFragment = this;
        this.ColorUtilsCompanion = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(ProductsViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.stock.home.products.presentation.view.ProductsFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 99;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryColorUtils = ColorUtils();
                int i4 = IsEnabledMessage + 65;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return factoryColorUtils;
            }

            private ViewModelProvider.Factory ColorUtils() {
                int i = 2 % 2;
                int i2 = ColorUtils + 55;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    return productsFragment.requireBaseActivity().getVmFactory();
                }
                productsFragment.requireBaseActivity().getVmFactory();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ToggleMessage + 53;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    private final ProductsViewModel IsEnabledMessage() {
        ActivityVMFragmentDelegate activityVMFragmentDelegate;
        ProductsFragment productsFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            activityVMFragmentDelegate = this.ColorUtilsCompanion;
            productsFragment = this;
            kProperty = FlutterError[0];
        } else {
            activityVMFragmentDelegate = this.ColorUtilsCompanion;
            productsFragment = this;
            kProperty = FlutterError[0];
        }
        return (ProductsViewModel) activityVMFragmentDelegate.IsEnabledMessage(productsFragment, kProperty);
    }

    private final ProductsAdapter FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ProductsAdapter productsAdapter = (ProductsAdapter) this.ColorUtils.getValue();
        int i4 = IsEnabledMessage + 81;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return productsAdapter;
    }

    private static final ProductsAdapter IsEnabledMessageCompanion(ProductsFragment productsFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(productsFragment, "");
        ProductsAdapter productsAdapter = new ProductsAdapter(productsFragment);
        int i2 = IsEnabledMessage + 1;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 20 / 0;
        }
        return productsAdapter;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            ProductsFragmentBinding productsFragmentBindingColorUtils = ProductsFragmentBinding.ColorUtils(p0, p1);
            this.FlutterError = productsFragmentBindingColorUtils;
            Intrinsics.checkNotNullExpressionValue(productsFragmentBindingColorUtils.IsEnabledMessage(), "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        ProductsFragmentBinding productsFragmentBindingColorUtils2 = ProductsFragmentBinding.ColorUtils(p0, p1);
        this.FlutterError = productsFragmentBindingColorUtils2;
        ConstraintLayout constraintLayoutIsEnabledMessage = productsFragmentBindingColorUtils2.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutIsEnabledMessage, "");
        return constraintLayoutIsEnabledMessage;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        RecyclerView recyclerView;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        ColorUtils(BuildersKt.IsEnabledMessage(), 1759184595, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), -1759184593, new Object[]{this});
        ColorUtils(BuildersKt.IsEnabledMessage(), 1814355632, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), -1814355632, new Object[]{this});
        ProductsFragmentBinding productsFragmentBinding = this.FlutterError;
        if (productsFragmentBinding != null) {
            int i2 = IsEnabledMessage + 77;
            Messages_gKt = i2 % 128;
            if (i2 % 2 == 0) {
                SomaTextView somaTextView = productsFragmentBinding.FlutterError;
                throw null;
            }
            SomaTextView somaTextView2 = productsFragmentBinding.FlutterError;
            if (somaTextView2 != null) {
                int i3 = Messages_gKt + 107;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                somaTextView2.setText(getString(R.string.FlutterError));
                int i5 = IsEnabledMessage + 121;
                Messages_gKt = i5 % 128;
                int i6 = i5 % 2;
            }
        }
        ProductsFragmentBinding productsFragmentBinding2 = this.FlutterError;
        if (productsFragmentBinding2 == null || (recyclerView = productsFragmentBinding2.IsEnabledMessageCompanion) == null) {
            return;
        }
        recyclerView.setAdapter(FlutterError());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroy();
        this.FlutterError = null;
        int i4 = Messages_gKt + 85;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final void FlutterError(ProductsFragment productsFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(productsFragment, "");
            productsFragment.IsEnabledMessage().IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(productsFragment, "");
        productsFragment.IsEnabledMessage().IsEnabledMessage();
        int i3 = Messages_gKt + 105;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        ProductsErrorBinding productsErrorBinding;
        final ProductsFragment productsFragment = (ProductsFragment) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ProductsFragmentBinding productsFragmentBinding = productsFragment.FlutterError;
            throw null;
        }
        ProductsFragmentBinding productsFragmentBinding2 = productsFragment.FlutterError;
        if (productsFragmentBinding2 != null && (productsErrorBinding = productsFragmentBinding2.ColorUtilsCompanion) != null) {
            int i3 = Messages_gKt + 69;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                CardView cardView = productsErrorBinding.IsEnabledMessage;
                throw null;
            }
            CardView cardView2 = productsErrorBinding.IsEnabledMessage;
            if (cardView2 != null) {
                cardView2.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.home.products.presentation.view.ProductsFragment$$ExternalSyntheticLambda0
                    private static int ColorUtils = 1;
                    private static int FlutterError;

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4 = 2 % 2;
                        int i5 = ColorUtils + 9;
                        FlutterError = i5 % 128;
                        if (i5 % 2 != 0) {
                            ProductsFragment.ColorUtils(this.IsEnabledMessageCompanion, view);
                            throw null;
                        }
                        ProductsFragment.ColorUtils(this.IsEnabledMessageCompanion, view);
                        int i6 = ColorUtils + 41;
                        FlutterError = i6 % 128;
                        int i7 = i6 % 2;
                    }
                });
            }
        }
        int i4 = IsEnabledMessage + 113;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final Unit IsEnabledMessageCompanion(ProductsFragment productsFragment, ScreenState screenState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(productsFragment, "");
        if (Intrinsics.areEqual(screenState, ScreenState.Error.INSTANCE)) {
            int i2 = IsEnabledMessage + 101;
            Messages_gKt = i2 % 128;
            if (i2 % 2 == 0) {
                productsFragment.ColorUtils();
                int i3 = 91 / 0;
            } else {
                productsFragment.ColorUtils();
            }
        } else if (Intrinsics.areEqual(screenState, ScreenState.Loading.INSTANCE)) {
            productsFragment.WakelockPlusApi();
            int i4 = IsEnabledMessage + 43;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        } else {
            if (!(screenState instanceof ScreenState.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            productsFragment.IsEnabledMessage(((ScreenState.Success) screenState).IsEnabledMessage());
        }
        Unit unit = Unit.INSTANCE;
        int i6 = IsEnabledMessage + 29;
        Messages_gKt = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 47 / 0;
        }
        return unit;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        ProductsFragmentBinding productsFragmentBinding = this.FlutterError;
        if (productsFragmentBinding == null) {
            int i5 = i3 + 19;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return;
        }
        CardView cardView = productsFragmentBinding.ColorUtilsCompanion.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(cardView, "");
        KotlinExtensionsKt.ColorUtilsCompanion(cardView);
        SomaTextView somaTextView = productsFragmentBinding.FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        KotlinExtensionsKt.ColorUtilsCompanion(somaTextView);
        RecyclerView recyclerView = productsFragmentBinding.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "");
        KotlinExtensionsKt.IsEnabledMessageCompanion((View) recyclerView);
        LinearLayout linearLayout = productsFragmentBinding.IsEnabledMessage.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "");
        KotlinExtensionsKt.IsEnabledMessageCompanion((View) linearLayout);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
    
        r1 = r2.FlutterError;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "");
        br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion((android.view.View) r1);
        r1 = r2.IsEnabledMessageCompanion;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "");
        br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion((android.view.View) r1);
        r1 = r2.ColorUtilsCompanion.IsEnabledMessage;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "");
        br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion((android.view.View) r1);
        r1 = r2.IsEnabledMessage.ColorUtilsCompanion;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "");
        br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0050, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0015, code lost:
    
        if (r2 == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001a, code lost:
    
        if (r2 == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
    
        r3 = r3 + 69;
        br.com.xpinc.stock.home.products.presentation.view.ProductsFragment.Messages_gKt = r3 % 128;
        r3 = r3 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void WakelockPlusApi() {
        /*
            r5 = this;
            java.lang.String r0 = ""
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.stock.home.products.presentation.view.ProductsFragment.Messages_gKt
            int r2 = r2 + 71
            int r3 = r2 % 128
            br.com.xpinc.stock.home.products.presentation.view.ProductsFragment.IsEnabledMessage = r3
            int r2 = r2 % r1
            if (r2 == 0) goto L18
            br.com.xpinc.stock.home.products.databinding.ProductsFragmentBinding r2 = r5.FlutterError
            r4 = 7
            int r4 = r4 / 0
            if (r2 != 0) goto L24
            goto L1c
        L18:
            br.com.xpinc.stock.home.products.databinding.ProductsFragmentBinding r2 = r5.FlutterError
            if (r2 != 0) goto L24
        L1c:
            int r3 = r3 + 69
            int r0 = r3 % 128
            br.com.xpinc.stock.home.products.presentation.view.ProductsFragment.Messages_gKt = r0
            int r3 = r3 % r1
            return
        L24:
            com.xpinc.soma.typography.SomaTextView r1 = r2.FlutterError
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.view.View r1 = (android.view.View) r1
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion(r1)
            androidx.recyclerview.widget.RecyclerView r1 = r2.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.view.View r1 = (android.view.View) r1
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion(r1)
            br.com.xpinc.stock.home.products.databinding.ProductsErrorBinding r1 = r2.ColorUtilsCompanion
            androidx.cardview.widget.CardView r1 = r1.IsEnabledMessage
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.view.View r1 = (android.view.View) r1
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion(r1)
            br.com.xpinc.stock.home.products.databinding.ProductsLoadingBinding r1 = r2.IsEnabledMessage
            android.widget.LinearLayout r1 = r1.ColorUtilsCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.view.View r1 = (android.view.View) r1
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.products.presentation.view.ProductsFragment.WakelockPlusApi():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        r0 = r2.IsEnabledMessageCompanion;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "");
        br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r0);
        r0 = r2.FlutterError;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "");
        br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r0);
        r0 = r2.IsEnabledMessage.ColorUtilsCompanion;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "");
        br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion((android.view.View) r0);
        r0 = r2.ColorUtilsCompanion.IsEnabledMessage;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "");
        br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion((android.view.View) r0);
        r2.FlutterError.setText(r6.getTitle());
        FlutterError().ColorUtilsCompanion(r6.getProducts());
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0066, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r2 == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r2 == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r1 = r1 + 17;
        br.com.xpinc.stock.home.products.presentation.view.ProductsFragment.Messages_gKt = r1 % 128;
        r1 = r1 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessage(br.com.xpinc.stock.home.products.presentation.model.ProductsUiModel r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.home.products.presentation.view.ProductsFragment.IsEnabledMessage
            int r2 = r1 + 43
            int r3 = r2 % 128
            br.com.xpinc.stock.home.products.presentation.view.ProductsFragment.Messages_gKt = r3
            int r2 = r2 % r0
            r3 = 17
            if (r2 != 0) goto L17
            br.com.xpinc.stock.home.products.databinding.ProductsFragmentBinding r2 = r5.FlutterError
            int r4 = r3 / 0
            if (r2 != 0) goto L22
            goto L1b
        L17:
            br.com.xpinc.stock.home.products.databinding.ProductsFragmentBinding r2 = r5.FlutterError
            if (r2 != 0) goto L22
        L1b:
            int r1 = r1 + r3
            int r6 = r1 % 128
            br.com.xpinc.stock.home.products.presentation.view.ProductsFragment.Messages_gKt = r6
            int r1 = r1 % r0
            return
        L22:
            androidx.recyclerview.widget.RecyclerView r0 = r2.IsEnabledMessageCompanion
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.view.View r0 = (android.view.View) r0
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r0)
            com.xpinc.soma.typography.SomaTextView r0 = r2.FlutterError
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.view.View r0 = (android.view.View) r0
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r0)
            br.com.xpinc.stock.home.products.databinding.ProductsLoadingBinding r0 = r2.IsEnabledMessage
            android.widget.LinearLayout r0 = r0.ColorUtilsCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.view.View r0 = (android.view.View) r0
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion(r0)
            br.com.xpinc.stock.home.products.databinding.ProductsErrorBinding r0 = r2.ColorUtilsCompanion
            androidx.cardview.widget.CardView r0 = r0.IsEnabledMessage
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.view.View r0 = (android.view.View) r0
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion(r0)
            com.xpinc.soma.typography.SomaTextView r0 = r2.FlutterError
            java.lang.String r1 = r6.getTitle()
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r0.setText(r1)
            br.com.xpinc.stock.home.products.presentation.view.ProductsAdapter r0 = r5.FlutterError()
            java.util.List r6 = r6.getProducts()
            r0.ColorUtilsCompanion(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.products.presentation.view.ProductsFragment.IsEnabledMessage(br.com.xpinc.stock.home.products.presentation.model.ProductsUiModel):void");
    }

    @Override // br.com.xpinc.stock.home.products.presentation.view.OnProductsItemClicked
    public final void IsEnabledMessage(String p0, String p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        ProductsViewModel.IsEnabledMessageCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{IsEnabledMessage(), p1}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 671298950, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -671298950, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion());
        try {
            Intent intentColorUtils = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(p0));
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
            DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, contextRequireContext);
            int i4 = IsEnabledMessage + 97;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        } catch (Exception e) {
            IsEnabledMessage().FlutterError(e);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/home/products/presentation/view/ProductsFragment$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/home/products/presentation/view/ProductsFragment;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/home/products/presentation/view/ProductsFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static ProductsFragment IsEnabledMessageCompanion() {
            int i = 2 % 2;
            ProductsFragment productsFragment = new ProductsFragment();
            int i2 = ColorUtilsCompanion + 21;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return productsFragment;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        ProductsFragment productsFragment = (ProductsFragment) objArr[0];
        ScreenState screenState = (ScreenState) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(productsFragment, screenState);
        }
        IsEnabledMessageCompanion(productsFragment, screenState);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion() {
        ColorUtils(BuildersKt.IsEnabledMessage(), 1814355632, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), -1814355632, new Object[]{this});
    }

    private final void IsEnabledMessageCompanion() {
        ColorUtils(BuildersKt.IsEnabledMessage(), 1759184595, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), -1759184593, new Object[]{this});
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(ProductsFragment productsFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                FlutterError(productsFragment);
                return;
            }
            FlutterError(productsFragment);
            Callback.onClick_exit();
            Object obj = null;
            obj.hashCode();
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ ProductsAdapter IsEnabledMessage(ProductsFragment productsFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(productsFragment);
        }
        IsEnabledMessageCompanion(productsFragment);
        throw null;
    }

    public static /* synthetic */ void ColorUtils(ProductsFragment productsFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        IsEnabledMessageCompanion(productsFragment, view);
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 53;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(ProductsFragment productsFragment, ScreenState screenState) {
        return (Unit) ColorUtils(BuildersKt.IsEnabledMessage(), 1300707621, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), -1300707620, new Object[]{productsFragment, screenState});
    }
}
