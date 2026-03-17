package br.com.xpinc.stock.presentation;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.view.ViewModelProvider;
import androidx.viewpager.widget.ViewPager;
import br.com.topaz.heartbeat.sensors.a;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import br.com.xpinc.stock.R;
import br.com.xpinc.stock.commons.extensions.FragmentExtensionsKt;
import br.com.xpinc.stock.databinding.FragmentStockMarketTabBinding;
import br.com.xpinc.stock.home.presentation.view.HomeFragment;
import br.com.xpinc.stock.presentation.StockMarketAction;
import br.com.xpinc.stock.presentation.StockMarketState;
import br.com.xpinc.stock.widget.xpviewcomponents.XPViewPager;
import com.dynatrace.android.callback.Callback;
import com.qualtrics.digital.AbstractC0374c;
import com.xpinc.soma.tablayout.SomaTabLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 '2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J%\u0010\u0013\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u000b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0013\u0010\u0018J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u0012\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001b\u0010\"\u001a\u00020\u001e8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u001f\u001a\u0004\b \u0010!R\u0016\u0010 \u001a\u00020#8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0013\u0010$R\u001b\u0010\u0014\u001a\u00020\u00178CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010%\u001a\u0004\b\"\u0010&"}, d2 = {"Lbr/com/xpinc/stock/presentation/StockMarketFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "ColorUtilsCompanion", "ColorUtils", "FlutterError", "", "Lbr/com/xpinc/stock/presentation/StockMarketTabModel;", "", "(Ljava/util/List;I)V", "", "(Ljava/lang/String;)V", "", "onHiddenChanged", "(Z)V", "Lbr/com/xpinc/stock/presentation/StockMarketViewModel;", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/presentation/StockMarketViewModel;", "IsEnabledMessage", "Lbr/com/xpinc/stock/databinding/FragmentStockMarketTabBinding;", "Lbr/com/xpinc/stock/databinding/FragmentStockMarketTabBinding;", "Lkotlin/Lazy;", "()I", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockMarketFragment extends BaseMvvmFragment {
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion = {Reflection.property1(new PropertyReference1Impl(StockMarketFragment.class, "vm", "getVm()Lbr/com/xpinc/stock/presentation/StockMarketViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private FragmentStockMarketTabBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.presentation.StockMarketFragment$$ExternalSyntheticLambda4
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 11;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iColorUtilsCompanion = StockMarketFragment.ColorUtilsCompanion(this.ColorUtils);
            if (i3 == 0) {
                return Integer.valueOf(iColorUtilsCompanion);
            }
            Integer.valueOf(iColorUtilsCompanion);
            throw null;
        }
    });

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i5;
        int i8 = ~i3;
        int i9 = ~(i7 | i8);
        int i10 = ~(i5 | i3);
        int i11 = i9 | i10 | (~(i5 | i6));
        int i12 = i8 | i5;
        int i13 = (~((~i6) | i5)) | i10;
        int i14 = i5 + i3 + i4 + (111814883 * i2) + (1975835455 * i);
        int i15 = i14 * i14;
        int i16 = (((-1960851331) * i5) - 1583611904) + (47848387 * i3) + (i11 * (-2101222338)) + ((-92522620) * i12) + ((-2101222338) * i13) + ((-2053373952) * i4) + ((-648806400) * i2) + (1432616960 * i) + (442957824 * i15);
        int i17 = ((i5 * 961080817) - 60187382) + (i3 * 961079119) + (i11 * 566) + (i12 * (-1132)) + (i13 * 566) + (i4 * 961079685) + (i2 * 1618335983) + (i * 193609403) + (i15 * 1988296704);
        int i18 = i16 + (i17 * i17 * 176226304);
        return i18 != 1 ? i18 != 2 ? i18 != 3 ? i18 != 4 ? ColorUtils(objArr) : FlutterError(objArr) : IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr);
    }

    public StockMarketFragment() {
        final StockMarketFragment stockMarketFragment = this;
        this.IsEnabledMessage = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(StockMarketViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.stock.presentation.StockMarketFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory factoryFlutterError;
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 61;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    factoryFlutterError = FlutterError();
                    int i3 = 20 / 0;
                } else {
                    factoryFlutterError = FlutterError();
                }
                int i4 = ColorUtils + 13;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return factoryFlutterError;
                }
                throw null;
            }

            private ViewModelProvider.Factory FlutterError() {
                int i = 2 % 2;
                int i2 = ColorUtils + 31;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = stockMarketFragment.requireBaseActivity().getVmFactory();
                int i4 = ColorUtils + 49;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }
        });
    }

    public static final /* synthetic */ StockMarketViewModel IsEnabledMessage(StockMarketFragment stockMarketFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockMarketViewModel stockMarketViewModelIsEnabledMessageCompanion = stockMarketFragment.IsEnabledMessageCompanion();
        int i4 = Messages_gKt + 95;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return stockMarketViewModelIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/presentation/StockMarketFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = WakelockPlusApiCompanion + 67;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    private final StockMarketViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        StockMarketViewModel stockMarketViewModel = (StockMarketViewModel) this.IsEnabledMessage.IsEnabledMessage(this, ColorUtilsCompanion[0]);
        int i4 = IsEnabledMessageCompanion + 117;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return stockMarketViewModel;
    }

    private static final int ColorUtils(StockMarketFragment stockMarketFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockMarketFragment, "");
            return FragmentExtensionsKt.ColorUtils(stockMarketFragment, "tab_index");
        }
        Intrinsics.checkNotNullParameter(stockMarketFragment, "");
        int i3 = 16 / 0;
        return FragmentExtensionsKt.ColorUtils(stockMarketFragment, "tab_index");
    }

    private final int IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return ((Number) this.FlutterError.getValue()).intValue();
        }
        ((Number) this.FlutterError.getValue()).intValue();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        ColorUtils();
        IsEnabledMessageCompanion().ColorUtilsCompanion(IsEnabledMessage());
        int i4 = IsEnabledMessageCompanion + 11;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        Messages_gKt = i2 % 128;
        FragmentStockMarketTabBinding fragmentStockMarketTabBinding = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessageCompanion = FragmentStockMarketTabBinding.FlutterError(p0, p1);
            fragmentStockMarketTabBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentStockMarketTabBinding fragmentStockMarketTabBindingFlutterError = FragmentStockMarketTabBinding.FlutterError(p0, p1);
        this.IsEnabledMessageCompanion = fragmentStockMarketTabBindingFlutterError;
        if (fragmentStockMarketTabBindingFlutterError == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = Messages_gKt + 81;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            fragmentStockMarketTabBinding = fragmentStockMarketTabBindingFlutterError;
        }
        View root = fragmentStockMarketTabBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 81;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            int iIsEnabledMessage = AbstractC0374c.IsEnabledMessage();
            int iIsEnabledMessage2 = AbstractC0374c.IsEnabledMessage();
            FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1518588794, iIsEnabledMessage2, -1518588791, iIsEnabledMessage, new Object[]{this});
            StockMarketViewModel.FlutterError(1683915122, new Object[]{IsEnabledMessageCompanion()}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -1683915121);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        int iIsEnabledMessage3 = AbstractC0374c.IsEnabledMessage();
        int iIsEnabledMessage4 = AbstractC0374c.IsEnabledMessage();
        FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1518588794, iIsEnabledMessage4, -1518588791, iIsEnabledMessage3, new Object[]{this});
        StockMarketViewModel.FlutterError(1683915122, new Object[]{IsEnabledMessageCompanion()}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -1683915121);
        int i3 = IsEnabledMessageCompanion + 121;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessageCompanion(java.lang.Object[] r7) {
        /*
            r0 = 0
            r7 = r7[r0]
            br.com.xpinc.stock.presentation.StockMarketFragment r7 = (br.com.xpinc.stock.presentation.StockMarketFragment) r7
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.stock.presentation.StockMarketFragment.IsEnabledMessageCompanion
            int r2 = r2 + 111
            int r3 = r2 % 128
            br.com.xpinc.stock.presentation.StockMarketFragment.Messages_gKt = r3
            int r2 = r2 % r1
            r3 = 0
            java.lang.String r4 = ""
            if (r2 != 0) goto L25
            br.com.xpinc.stock.presentation.StockMarketViewModel r2 = r7.IsEnabledMessageCompanion()
            r2.WakelockPlusApiCompanion()
            br.com.xpinc.stock.databinding.FragmentStockMarketTabBinding r2 = r7.IsEnabledMessageCompanion
            r5 = 81
            int r5 = r5 / r0
            if (r2 != 0) goto L34
            goto L30
        L25:
            br.com.xpinc.stock.presentation.StockMarketViewModel r2 = r7.IsEnabledMessageCompanion()
            r2.WakelockPlusApiCompanion()
            br.com.xpinc.stock.databinding.FragmentStockMarketTabBinding r2 = r7.IsEnabledMessageCompanion
            if (r2 != 0) goto L34
        L30:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r2 = r3
        L34:
            com.xpinc.soma.toolbar.SomaToolbar r2 = r2.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
            br.com.xpinc.mobile.commons.base.BaseMvvmActivity r5 = r7.requireBaseActivity()
            androidx.appcompat.app.AppCompatActivity r5 = (androidx.appcompat.app.AppCompatActivity) r5
            int r6 = br.com.xpinc.stock.R.string.ColorUtilsCompanion
            java.lang.String r7 = r7.getString(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r4)
            br.com.xpinc.stock.widget.xpviewcomponents.extensions.SomaToolbarExtensionsKt.ColorUtilsCompanion(r2, r5, r7, r0)
            int r7 = br.com.xpinc.stock.presentation.StockMarketFragment.Messages_gKt
            int r7 = r7 + 113
            int r0 = r7 % 128
            br.com.xpinc.stock.presentation.StockMarketFragment.IsEnabledMessageCompanion = r0
            int r7 = r7 % r1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.presentation.StockMarketFragment.IsEnabledMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    private static final Unit ColorUtils(StockMarketFragment stockMarketFragment, StockMarketState stockMarketState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockMarketFragment, "");
        if (stockMarketState instanceof StockMarketState.OpenScreen) {
            StockMarketState.OpenScreen openScreen = (StockMarketState.OpenScreen) stockMarketState;
            stockMarketFragment.ColorUtils(openScreen.ColorUtils(), openScreen.FlutterError());
        } else if (stockMarketState instanceof StockMarketState.OpenHomeScreen) {
            int i2 = IsEnabledMessageCompanion + 25;
            Messages_gKt = i2 % 128;
            if (i2 % 2 == 0) {
                int iIsEnabledMessage = AbstractC0374c.IsEnabledMessage();
                int iIsEnabledMessage2 = AbstractC0374c.IsEnabledMessage();
                FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 2065139869, iIsEnabledMessage2, -2065139867, iIsEnabledMessage, new Object[]{stockMarketFragment});
                int i3 = 24 / 0;
            } else {
                int iIsEnabledMessage3 = AbstractC0374c.IsEnabledMessage();
                int iIsEnabledMessage4 = AbstractC0374c.IsEnabledMessage();
                FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 2065139869, iIsEnabledMessage4, -2065139867, iIsEnabledMessage3, new Object[]{stockMarketFragment});
            }
        } else {
            if (!(stockMarketState instanceof StockMarketState.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            Object[] objArr = {stockMarketFragment, ((StockMarketState.Error) stockMarketState).FlutterError()};
            int iIsEnabledMessage5 = AbstractC0374c.IsEnabledMessage();
            FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1391096118, AbstractC0374c.IsEnabledMessage(), -1391096118, iIsEnabledMessage5, objArr);
            int i4 = Messages_gKt + 49;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        return Unit.INSTANCE;
    }

    private static final Unit ColorUtilsCompanion(StockMarketFragment stockMarketFragment, StockMarketAction stockMarketAction) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockMarketFragment, "");
        if (!(stockMarketAction instanceof StockMarketAction.NavigateDeeplink)) {
            throw new NoWhenBranchMatchedException();
        }
        int i4 = IsEnabledMessageCompanion + 39;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            Intent intentColorUtils = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(((StockMarketAction.NavigateDeeplink) stockMarketAction).IsEnabledMessage()));
            Context contextRequireContext = stockMarketFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
            DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, contextRequireContext);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intent intentColorUtils2 = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(((StockMarketAction.NavigateDeeplink) stockMarketAction).IsEnabledMessage()));
        Context contextRequireContext2 = stockMarketFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "");
        DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils2, contextRequireContext2);
        Unit unit2 = Unit.INSTANCE;
        int i5 = IsEnabledMessageCompanion + 41;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return unit2;
    }

    private static final Unit ColorUtilsCompanion(StockMarketFragment stockMarketFragment, Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockMarketFragment, "");
        FragmentStockMarketTabBinding fragmentStockMarketTabBinding = stockMarketFragment.IsEnabledMessageCompanion;
        if (fragmentStockMarketTabBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = IsEnabledMessageCompanion + 79;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            fragmentStockMarketTabBinding = null;
        }
        fragmentStockMarketTabBinding.IsEnabledMessage.setCurrentItem(num.intValue());
        return Unit.INSTANCE;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        StockMarketFragment stockMarketFragment = this;
        IsEnabledMessageCompanion().IsEnabledMessage().observe(stockMarketFragment, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.presentation.StockMarketFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 31;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StockMarketFragment.ColorUtilsCompanion(this.ColorUtilsCompanion, (StockMarketState) obj);
                if (i4 != 0) {
                    int i5 = 34 / 0;
                }
                return unitColorUtilsCompanion;
            }
        }));
        IsEnabledMessageCompanion().IsEnabledMessageCompanion().observe(stockMarketFragment, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.presentation.StockMarketFragment$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 125;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockMarketFragment.IsEnabledMessage(this.FlutterError, (StockMarketAction) obj);
                int i5 = ColorUtilsCompanion + 69;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        }));
        IsEnabledMessageCompanion().ColorUtils().observe(stockMarketFragment, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.presentation.StockMarketFragment$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 1;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {this.ColorUtilsCompanion, (Integer) obj};
                int iIsEnabledMessage = AbstractC0374c.IsEnabledMessage();
                Unit unit = (Unit) StockMarketFragment.FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 674100744, AbstractC0374c.IsEnabledMessage(), -674100740, iIsEnabledMessage, objArr);
                int i5 = ColorUtils + 95;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        }));
        IsEnabledMessageCompanion().ColorUtilsCompanion().observe(stockMarketFragment, new StockMarketFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.presentation.StockMarketFragment$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitColorUtils;
                int i2 = 2 % 2;
                int i3 = FlutterError + 111;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    unitColorUtils = StockMarketFragment.ColorUtils(this.IsEnabledMessage, (String) obj);
                    int i4 = 69 / 0;
                } else {
                    unitColorUtils = StockMarketFragment.ColorUtils(this.IsEnabledMessage, (String) obj);
                }
                int i5 = ColorUtilsCompanion + 75;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        }));
        int i2 = IsEnabledMessageCompanion + 91;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtilsCompanion(String str, StockMarketFragment stockMarketFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockMarketFragment, "");
        Intrinsics.checkNotNull(str);
        Intent intentColorUtils = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(str));
        Context contextRequireContext = stockMarketFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, contextRequireContext);
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 15;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit FlutterError(final StockMarketFragment stockMarketFragment, final String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockMarketFragment, "");
        FragmentStockMarketTabBinding fragmentStockMarketTabBinding = stockMarketFragment.IsEnabledMessageCompanion;
        if (fragmentStockMarketTabBinding == null) {
            int i4 = IsEnabledMessageCompanion + 57;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentStockMarketTabBinding = null;
        }
        fragmentStockMarketTabBinding.IsEnabledMessageCompanion.setRightActionIcon(ContextCompat.getDrawable(stockMarketFragment.requireContext(), R.drawable.IsEnabledMessageCompanion), new Function0() { // from class: br.com.xpinc.stock.presentation.StockMarketFragment$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 33;
                FlutterError = i6 % 128;
                if (i6 % 2 == 0) {
                    Object[] objArr = {str, stockMarketFragment};
                    int iIsEnabledMessage = AbstractC0374c.IsEnabledMessage();
                    return (Unit) StockMarketFragment.FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 510334315, AbstractC0374c.IsEnabledMessage(), -510334314, iIsEnabledMessage, objArr);
                }
                Object[] objArr2 = {str, stockMarketFragment};
                int iIsEnabledMessage2 = AbstractC0374c.IsEnabledMessage();
                throw null;
            }
        });
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockMarketFragment stockMarketFragment = (StockMarketFragment) objArr[0];
        int i = 2 % 2;
        HomeFragment.Companion companion = HomeFragment.INSTANCE;
        StockMarketTabModel stockMarketTabModel = new StockMarketTabModel("Mercado", HomeFragment.Companion.IsEnabledMessageCompanion());
        FragmentManager childFragmentManager = stockMarketFragment.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "");
        StocksMarketAdapter stocksMarketAdapter = new StocksMarketAdapter(childFragmentManager, CollectionsKt.listOf(stockMarketTabModel));
        FragmentStockMarketTabBinding fragmentStockMarketTabBinding = stockMarketFragment.IsEnabledMessageCompanion;
        if (fragmentStockMarketTabBinding == null) {
            int i2 = IsEnabledMessageCompanion + 35;
            Messages_gKt = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = 93 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            fragmentStockMarketTabBinding = null;
        }
        XPViewPager xPViewPager = fragmentStockMarketTabBinding.IsEnabledMessage;
        xPViewPager.setTouchEnabled(true);
        xPViewPager.setAdapter(stocksMarketAdapter);
        xPViewPager.setOffscreenPageLimit(stocksMarketAdapter.ColorUtilsCompanion());
        FragmentStockMarketTabBinding fragmentStockMarketTabBinding2 = stockMarketFragment.IsEnabledMessageCompanion;
        if (fragmentStockMarketTabBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = IsEnabledMessageCompanion + 107;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            fragmentStockMarketTabBinding2 = null;
        }
        SomaTabLayout somaTabLayout = fragmentStockMarketTabBinding2.FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaTabLayout, "");
        ExtentionsKt.IsEnabledMessage(somaTabLayout);
        int i6 = Messages_gKt + 93;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 42 / 0;
        }
        return null;
    }

    private final void ColorUtils(List<StockMarketTabModel> p0, int p1) {
        int i = 2 % 2;
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "");
        final StocksMarketAdapter stocksMarketAdapter = new StocksMarketAdapter(childFragmentManager, p0);
        FragmentStockMarketTabBinding fragmentStockMarketTabBinding = this.IsEnabledMessageCompanion;
        FragmentStockMarketTabBinding fragmentStockMarketTabBinding2 = null;
        if (fragmentStockMarketTabBinding == null) {
            int i2 = Messages_gKt + 35;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentStockMarketTabBinding2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = IsEnabledMessageCompanion + 37;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            fragmentStockMarketTabBinding = null;
        }
        XPViewPager xPViewPager = fragmentStockMarketTabBinding.IsEnabledMessage;
        xPViewPager.setTouchEnabled(true);
        xPViewPager.setAdapter(stocksMarketAdapter);
        xPViewPager.setOffscreenPageLimit(stocksMarketAdapter.ColorUtilsCompanion());
        FragmentStockMarketTabBinding fragmentStockMarketTabBinding3 = this.IsEnabledMessageCompanion;
        if (fragmentStockMarketTabBinding3 == null) {
            int i5 = Messages_gKt + 31;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentStockMarketTabBinding3 = null;
        }
        SomaTabLayout somaTabLayout = fragmentStockMarketTabBinding3.FlutterError;
        somaTabLayout.setTabMode(p1);
        FragmentStockMarketTabBinding fragmentStockMarketTabBinding4 = this.IsEnabledMessageCompanion;
        if (fragmentStockMarketTabBinding4 == null) {
            int i7 = IsEnabledMessageCompanion + 97;
            Messages_gKt = i7 % 128;
            int i8 = i7 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentStockMarketTabBinding4 = null;
        }
        somaTabLayout.setupWithViewPager(fragmentStockMarketTabBinding4.IsEnabledMessage);
        somaTabLayout.setBackground(ContextCompat.getDrawable(requireContext(), R.drawable.ColorUtilsCompanion));
        FragmentStockMarketTabBinding fragmentStockMarketTabBinding5 = this.IsEnabledMessageCompanion;
        if (fragmentStockMarketTabBinding5 == null) {
            int i9 = IsEnabledMessageCompanion + 31;
            Messages_gKt = i9 % 128;
            int i10 = i9 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i10 == 0) {
                throw null;
            }
        } else {
            fragmentStockMarketTabBinding2 = fragmentStockMarketTabBinding5;
        }
        XPViewPager xPViewPager2 = fragmentStockMarketTabBinding2.IsEnabledMessage;
        ViewPager.OnPageChangeListener onPageChangeListener = new ViewPager.OnPageChangeListener() { // from class: br.com.xpinc.stock.presentation.StockMarketFragment$openScreen$3
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int p02) {
                int i11 = 2 % 2;
                int i12 = FlutterError + 5;
                IsEnabledMessage = i12 % 128;
                try {
                    if (i12 % 2 != 0) {
                        Callback.onPageSelected_enter(p02);
                        StockMarketFragment.IsEnabledMessage(this.ColorUtilsCompanion).FlutterError(stocksMarketAdapter.FlutterError(p02));
                    } else {
                        Callback.onPageSelected_enter(p02);
                        StockMarketFragment.IsEnabledMessage(this.ColorUtilsCompanion).FlutterError(stocksMarketAdapter.FlutterError(p02));
                        Callback.onPageSelected_exit();
                        throw null;
                    }
                } finally {
                    Callback.onPageSelected_exit();
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int p02, float p12, int p2) {
                int i11 = 2 % 2;
                int i12 = FlutterError + 21;
                IsEnabledMessage = i12 % 128;
                int i13 = i12 % 2;
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int p02) {
                int i11 = 2 % 2;
                int i12 = FlutterError + 107;
                IsEnabledMessage = i12 % 128;
                int i13 = i12 % 2;
            }
        };
        if (xPViewPager2.WakelockPlusApiCompanion == null) {
            xPViewPager2.WakelockPlusApiCompanion = new ArrayList();
        }
        xPViewPager2.WakelockPlusApiCompanion.add(onPageChangeListener);
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final StockMarketFragment stockMarketFragment = (StockMarketFragment) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        FragmentStockMarketTabBinding fragmentStockMarketTabBinding = stockMarketFragment.IsEnabledMessageCompanion;
        Object obj = null;
        if (fragmentStockMarketTabBinding == null) {
            int i2 = Messages_gKt + 11;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentStockMarketTabBinding = null;
        }
        fragmentStockMarketTabBinding.ColorUtils.setFeedbackMessageTitle(str);
        FragmentStockMarketTabBinding fragmentStockMarketTabBinding2 = stockMarketFragment.IsEnabledMessageCompanion;
        if (fragmentStockMarketTabBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentStockMarketTabBinding2 = null;
        }
        fragmentStockMarketTabBinding2.ColorUtils.setFeedbackMessageState(SomaXpFeedbackMessageView.State.WakelockPlusApiCompanion);
        FragmentStockMarketTabBinding fragmentStockMarketTabBinding3 = stockMarketFragment.IsEnabledMessageCompanion;
        if (fragmentStockMarketTabBinding3 == null) {
            int i3 = IsEnabledMessageCompanion + 69;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentStockMarketTabBinding3 = null;
        }
        fragmentStockMarketTabBinding3.IsEnabledMessage.setVisibility(8);
        FragmentStockMarketTabBinding fragmentStockMarketTabBinding4 = stockMarketFragment.IsEnabledMessageCompanion;
        if (fragmentStockMarketTabBinding4 == null) {
            int i5 = Messages_gKt + 43;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i6 != 0) {
                obj.hashCode();
                throw null;
            }
            fragmentStockMarketTabBinding4 = null;
        }
        fragmentStockMarketTabBinding4.ColorUtils.setFeedbackMessageIconAction(new Function0() { // from class: br.com.xpinc.stock.presentation.StockMarketFragment$$ExternalSyntheticLambda6
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unitFlutterError;
                int i7 = 2 % 2;
                int i8 = IsEnabledMessageCompanion + 21;
                IsEnabledMessage = i8 % 128;
                if (i8 % 2 != 0) {
                    unitFlutterError = StockMarketFragment.FlutterError(this.ColorUtils);
                    int i9 = 88 / 0;
                } else {
                    unitFlutterError = StockMarketFragment.FlutterError(this.ColorUtils);
                }
                int i10 = IsEnabledMessageCompanion + 79;
                IsEnabledMessage = i10 % 128;
                if (i10 % 2 == 0) {
                    return unitFlutterError;
                }
                throw null;
            }
        });
        return null;
    }

    private static final Unit IsEnabledMessageCompanion(StockMarketFragment stockMarketFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockMarketFragment, "");
        StockMarketViewModel.FlutterError(1683915122, new Object[]{stockMarketFragment.IsEnabledMessageCompanion()}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -1683915121);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 101;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onHiddenChanged(p0);
        StockMarketViewModel.FlutterError(-1345267910, new Object[]{IsEnabledMessageCompanion(), Boolean.valueOf(p0)}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 1345267910);
        int i4 = Messages_gKt + 77;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockMarketFragment stockMarketFragment = (StockMarketFragment) objArr[0];
        Integer num = (Integer) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stockMarketFragment, num);
        int i4 = Messages_gKt + 85;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 60 / 0;
        }
        return unitColorUtilsCompanion;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        String str = (String) objArr[0];
        StockMarketFragment stockMarketFragment = (StockMarketFragment) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(str, stockMarketFragment);
        int i4 = Messages_gKt + 119;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    private final void ColorUtilsCompanion(String p0) {
        int iIsEnabledMessage = AbstractC0374c.IsEnabledMessage();
        int iIsEnabledMessage2 = AbstractC0374c.IsEnabledMessage();
        FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1391096118, iIsEnabledMessage2, -1391096118, iIsEnabledMessage, new Object[]{this, p0});
    }

    private final void ColorUtilsCompanion() {
        int iIsEnabledMessage = AbstractC0374c.IsEnabledMessage();
        int iIsEnabledMessage2 = AbstractC0374c.IsEnabledMessage();
        FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1518588794, iIsEnabledMessage2, -1518588791, iIsEnabledMessage, new Object[]{this});
    }

    private final void FlutterError() {
        int iIsEnabledMessage = AbstractC0374c.IsEnabledMessage();
        int iIsEnabledMessage2 = AbstractC0374c.IsEnabledMessage();
        FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 2065139869, iIsEnabledMessage2, -2065139867, iIsEnabledMessage, new Object[]{this});
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockMarketFragment stockMarketFragment, StockMarketAction stockMarketAction) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(stockMarketFragment, stockMarketAction);
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stockMarketFragment, stockMarketAction);
        int i3 = Messages_gKt + 77;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 31 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit ColorUtils(StockMarketFragment stockMarketFragment, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stockMarketFragment, str);
        int i4 = Messages_gKt + 107;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockMarketFragment stockMarketFragment, StockMarketState stockMarketState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(stockMarketFragment, stockMarketState);
            throw null;
        }
        Unit unitColorUtils = ColorUtils(stockMarketFragment, stockMarketState);
        int i3 = IsEnabledMessageCompanion + 3;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 93 / 0;
        }
        return unitColorUtils;
    }

    public static /* synthetic */ int ColorUtilsCompanion(StockMarketFragment stockMarketFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(stockMarketFragment);
        }
        ColorUtils(stockMarketFragment);
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockMarketFragment stockMarketFragment, Integer num) {
        Object[] objArr = {stockMarketFragment, num};
        int iIsEnabledMessage = AbstractC0374c.IsEnabledMessage();
        return (Unit) FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 674100744, AbstractC0374c.IsEnabledMessage(), -674100740, iIsEnabledMessage, objArr);
    }

    public static /* synthetic */ Unit FlutterError(StockMarketFragment stockMarketFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockMarketFragment);
        int i4 = Messages_gKt + 111;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtils(String str, StockMarketFragment stockMarketFragment) {
        Object[] objArr = {str, stockMarketFragment};
        int iIsEnabledMessage = AbstractC0374c.IsEnabledMessage();
        return (Unit) FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 510334315, AbstractC0374c.IsEnabledMessage(), -510334314, iIsEnabledMessage, objArr);
    }
}
