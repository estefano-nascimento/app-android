package br.com.xpinc.stock.trading.externalorder.presentation.view;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.rico.mobile.R;
import br.com.xp.carteira.di.FragmentBuilderModule_BindBottomSheetSelectionView;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import br.com.xpinc.stock.commons.extensions.ActivityExtensionsKt;
import br.com.xpinc.stock.trading.externalorder.databinding.ActivityStockTradingExternalOrderBinding;
import br.com.xpinc.stock.trading.externalorder.presentation.model.StockTradingExternalOrderStatus;
import br.com.xpinc.stock.trading.externalorder.presentation.model.StockTradingExternalOrderUIModel;
import br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.ChangeStatusState;
import br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.StockTradingExternalOrderViewModel;
import br.com.xpinc.stock.widget.xpviewcomponents.extensions.SomaToolbarExtensionsKt;
import com.appsamurai.storyly.j;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.xpinc.soma.alerts.SomaAlert;
import com.xpinc.soma.toolbar.SomaToolbar;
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
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 '2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u0010\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010\u0003R\u0016\u0010\t\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\n\u0010\"R\u001b\u0010%\u001a\u00020#8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010&"}, d2 = {"Lbr/com/xpinc/stock/trading/externalorder/presentation/view/StockTradingExternalOrderActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "IsEnabledMessageCompanion", "FlutterError", "WakelockPlusApiCompanion", "WakelockPlusApiCompanioncodec2", "ToggleMessage", "WakelockPlusApi", "Messages_gKt", "ColorUtilsCompanion", "onBackPressed", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "IsEnabledMessage", "ToggleMessageCompanion", "", "Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;", "p1", "(ILcom/xpinc/soma/alerts/SomaAlert$Mode$Type;)V", "Landroid/content/Intent;", "startActivity", "(Landroid/content/Intent;)V", "finish", "Lbr/com/xpinc/stock/trading/externalorder/databinding/ActivityStockTradingExternalOrderBinding;", "Lbr/com/xpinc/stock/trading/externalorder/databinding/ActivityStockTradingExternalOrderBinding;", "Lbr/com/xpinc/stock/trading/externalorder/presentation/viewmodel/StockTradingExternalOrderViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "ColorUtils", "()Lbr/com/xpinc/stock/trading/externalorder/presentation/viewmodel/StockTradingExternalOrderViewModel;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingExternalOrderActivity extends BaseMvvmActivity {
    private static int ColorUtils = 0;
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion = {Reflection.property1(new PropertyReference1Impl(StockTradingExternalOrderActivity.class, "viewModel", "getViewModel()Lbr/com/xpinc/stock/trading/externalorder/presentation/viewmodel/StockTradingExternalOrderViewModel;", 0))};

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ActivityStockTradingExternalOrderBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtils;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = i2 | i4;
        int i8 = ~i;
        int i9 = ~i4;
        int i10 = ~(i8 | i9);
        int i11 = (~(i4 | i8)) | (~(i9 | i2));
        int i12 = i2 + i + i6 + (1389894630 * i3) + ((-1243605516) * i5);
        int i13 = i12 * i12;
        int i14 = ((-345998475) * i2) + 1335230464 + (862422157 * i) + ((-1543273332) * i7) + (i10 * 1543273332) + (1543273332 * i11) + ((-1889271808) * i6) + (1607991296 * i3) + ((-548405248) * i5) + ((-1553596416) * i13);
        int i15 = ((i2 * (-88671125)) - 261777699) + (i * (-88671149)) + (i7 * (-12)) + (i10 * 12) + (i11 * 12) + (i6 * (-88671137)) + (i3 * (-349388198)) + (i5 * (-147040884)) + (i13 * 182059008);
        int i16 = i14 + (i15 * i15 * (-132513792));
        if (i16 == 1) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i16 == 2) {
            return ColorUtils(objArr);
        }
        if (i16 != 3) {
            return i16 != 4 ? FlutterError(objArr) : ColorUtilsCompanion(objArr);
        }
        StockTradingExternalOrderActivity stockTradingExternalOrderActivity = (StockTradingExternalOrderActivity) objArr[0];
        int i17 = 2 % 2;
        int i18 = ColorUtils;
        int i19 = i18 + 69;
        IsEnabledMessage = i19 % 128;
        int i20 = i19 % 2;
        ActivityStockTradingExternalOrderBinding activityStockTradingExternalOrderBinding = stockTradingExternalOrderActivity.IsEnabledMessageCompanion;
        int i21 = i18 + 89;
        IsEnabledMessage = i21 % 128;
        int i22 = i21 % 2;
        return activityStockTradingExternalOrderBinding;
    }

    public StockTradingExternalOrderActivity() {
        final StockTradingExternalOrderActivity stockTradingExternalOrderActivity = this;
        this.ColorUtils = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(StockTradingExternalOrderViewModel.class), stockTradingExternalOrderActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.trading.externalorder.presentation.view.StockTradingExternalOrderActivity$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = FlutterError + 51;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    return stockTradingExternalOrderActivity.getVmFactory();
                }
                stockTradingExternalOrderActivity.getVmFactory();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 7;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i4 = ColorUtilsCompanion + 123;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    return daggerViewModelFactoryIsEnabledMessageCompanion;
                }
                throw null;
            }
        });
    }

    public static final /* synthetic */ void ColorUtilsCompanion(StockTradingExternalOrderActivity stockTradingExternalOrderActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        stockTradingExternalOrderActivity.ToggleMessage();
        int i4 = IsEnabledMessage + 23;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(StockTradingExternalOrderActivity stockTradingExternalOrderActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(1998967318, -1998967314, FragmentBuilderModule_BindBottomSheetSelectionView.FlutterError(), new Object[]{stockTradingExternalOrderActivity}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_delete_shortcut_label).substring(0, 6).length() - 1405128812, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
        } else {
            ColorUtils(1998967318, -1998967314, FragmentBuilderModule_BindBottomSheetSelectionView.FlutterError(), new Object[]{stockTradingExternalOrderActivity}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_delete_shortcut_label).substring(0, 6).length() - 1405128812, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
            int i3 = 79 / 0;
        }
    }

    static {
        int i = WakelockPlusApiCompanion + 51;
        WakelockPlusApi = i % 128;
        if (i % 2 != 0) {
            int i2 = 64 / 0;
        }
    }

    public final StockTradingExternalOrderViewModel ColorUtils() {
        ViewModelDelegate viewModelDelegate;
        StockTradingExternalOrderActivity stockTradingExternalOrderActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            viewModelDelegate = this.ColorUtils;
            stockTradingExternalOrderActivity = this;
            kProperty = ColorUtilsCompanion[0];
        } else {
            viewModelDelegate = this.ColorUtils;
            stockTradingExternalOrderActivity = this;
            kProperty = ColorUtilsCompanion[0];
        }
        StockTradingExternalOrderViewModel stockTradingExternalOrderViewModel = (StockTradingExternalOrderViewModel) viewModelDelegate.FlutterError(stockTradingExternalOrderActivity, kProperty);
        int i3 = IsEnabledMessage + 61;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return stockTradingExternalOrderViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        super.onCreate(p0);
        getLifecycle().addObserver(ColorUtils());
        ActivityStockTradingExternalOrderBinding activityStockTradingExternalOrderBindingColorUtils = ActivityStockTradingExternalOrderBinding.ColorUtils(getLayoutInflater());
        this.IsEnabledMessageCompanion = activityStockTradingExternalOrderBindingColorUtils;
        Object obj = null;
        if (activityStockTradingExternalOrderBindingColorUtils == null) {
            int i2 = ColorUtils + 35;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTradingExternalOrderBindingColorUtils = null;
        }
        setContentView(activityStockTradingExternalOrderBindingColorUtils.getRoot());
        ColorUtilsCompanion();
        WakelockPlusApiCompanion();
        IsEnabledMessageCompanion();
        WakelockPlusApiCompanioncodec2();
        int i3 = ColorUtils + 61;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ColorUtils().ColorUtilsCompanion().observe(this, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.trading.externalorder.presentation.view.StockTradingExternalOrderActivity$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitColorUtilsCompanion;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 93;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    unitColorUtilsCompanion = StockTradingExternalOrderActivity.ColorUtilsCompanion(this.IsEnabledMessage, (ChangeStatusState) obj);
                    int i4 = 17 / 0;
                } else {
                    unitColorUtilsCompanion = StockTradingExternalOrderActivity.ColorUtilsCompanion(this.IsEnabledMessage, (ChangeStatusState) obj);
                }
                int i5 = IsEnabledMessageCompanion + 17;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 88 / 0;
                }
                return unitColorUtilsCompanion;
            }
        }));
        int i2 = ColorUtils + 69;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 94 / 0;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockTradingExternalOrderActivity stockTradingExternalOrderActivity = (StockTradingExternalOrderActivity) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingExternalOrderActivity, "");
            ColorUtils(799566724, -799566722, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{stockTradingExternalOrderActivity}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.biometric_or_screen_lock_prompt_message).substring(0, 4).codePointAt(0) - 1890835976, FragmentBuilderModule_BindBottomSheetSelectionView.FlutterError(), FragmentBuilderModule_BindBottomSheetSelectionView.FlutterError());
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockTradingExternalOrderActivity, "");
        ColorUtils(799566724, -799566722, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{stockTradingExternalOrderActivity}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.biometric_or_screen_lock_prompt_message).substring(0, 4).codePointAt(0) - 1890835976, FragmentBuilderModule_BindBottomSheetSelectionView.FlutterError(), FragmentBuilderModule_BindBottomSheetSelectionView.FlutterError());
        Unit unit = Unit.INSTANCE;
        obj.hashCode();
        throw null;
    }

    private static final Unit FlutterError(final StockTradingExternalOrderActivity stockTradingExternalOrderActivity, ChangeStatusState changeStatusState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTradingExternalOrderActivity, "");
            Intrinsics.areEqual(changeStatusState, ChangeStatusState.Loading.INSTANCE);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingExternalOrderActivity, "");
        if (!Intrinsics.areEqual(changeStatusState, ChangeStatusState.Loading.INSTANCE)) {
            if (changeStatusState instanceof ChangeStatusState.Success) {
                stockTradingExternalOrderActivity.ColorUtilsCompanion(((ChangeStatusState.Success) changeStatusState).IsEnabledMessage(), SomaAlert.Mode.Type.IsEnabledMessageCompanion);
                ActivityExtensionsKt.ColorUtilsCompanion(stockTradingExternalOrderActivity, 1000L, new Function0() { // from class: br.com.xpinc.stock.trading.externalorder.presentation.view.StockTradingExternalOrderActivity$$ExternalSyntheticLambda0
                    private static int ColorUtilsCompanion = 1;
                    private static int IsEnabledMessageCompanion;

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i3 = 2 % 2;
                        int i4 = ColorUtilsCompanion + 123;
                        IsEnabledMessageCompanion = i4 % 128;
                        int i5 = i4 % 2;
                        Unit unitColorUtils = StockTradingExternalOrderActivity.ColorUtils(this.IsEnabledMessage);
                        int i6 = IsEnabledMessageCompanion + 43;
                        ColorUtilsCompanion = i6 % 128;
                        if (i6 % 2 != 0) {
                            return unitColorUtils;
                        }
                        throw null;
                    }
                });
            } else {
                if (!(changeStatusState instanceof ChangeStatusState.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                int i3 = ColorUtils + 3;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                stockTradingExternalOrderActivity.ColorUtilsCompanion(((ChangeStatusState.Error) changeStatusState).ColorUtilsCompanion(), SomaAlert.Mode.Type.ColorUtilsCompanion);
                int i5 = ColorUtils + 103;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockTradingExternalOrderActivity stockTradingExternalOrderActivity = (StockTradingExternalOrderActivity) objArr[0];
        int i = 2 % 2;
        Intent intent = new Intent();
        intent.setData(Uri.parse(stockTradingExternalOrderActivity.ColorUtils().ColorUtils().getId()));
        stockTradingExternalOrderActivity.setResult(-1, intent);
        stockTradingExternalOrderActivity.finish();
        int i2 = IsEnabledMessage + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt();
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        ActivityStockTradingExternalOrderBinding activityStockTradingExternalOrderBinding = this.IsEnabledMessageCompanion;
        ActivityStockTradingExternalOrderBinding activityStockTradingExternalOrderBinding2 = null;
        if (activityStockTradingExternalOrderBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTradingExternalOrderBinding = null;
        }
        ConstraintLayout constraintLayoutColorUtilsCompanion = activityStockTradingExternalOrderBinding.ColorUtilsCompanion.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{constraintLayoutColorUtilsCompanion}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        ActivityStockTradingExternalOrderBinding activityStockTradingExternalOrderBinding3 = this.IsEnabledMessageCompanion;
        if (activityStockTradingExternalOrderBinding3 == null) {
            int i2 = IsEnabledMessage + 33;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockTradingExternalOrderBinding2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTradingExternalOrderBinding3 = null;
        }
        SomaXpFeedbackMessageView somaXpFeedbackMessageView = activityStockTradingExternalOrderBinding3.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(somaXpFeedbackMessageView, "");
        ExtentionsKt.FlutterError(somaXpFeedbackMessageView);
        ActivityStockTradingExternalOrderBinding activityStockTradingExternalOrderBinding4 = this.IsEnabledMessageCompanion;
        if (activityStockTradingExternalOrderBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = IsEnabledMessage + 9;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 5 / 5;
            }
        } else {
            activityStockTradingExternalOrderBinding2 = activityStockTradingExternalOrderBinding4;
        }
        WebView webView = activityStockTradingExternalOrderBinding2.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(webView, "");
        ExtentionsKt.FlutterError(webView);
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        ActivityStockTradingExternalOrderBinding activityStockTradingExternalOrderBinding = this.IsEnabledMessageCompanion;
        ActivityStockTradingExternalOrderBinding activityStockTradingExternalOrderBinding2 = null;
        if (activityStockTradingExternalOrderBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTradingExternalOrderBinding = null;
        }
        ConstraintLayout constraintLayoutColorUtilsCompanion = activityStockTradingExternalOrderBinding.ColorUtilsCompanion.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        ExtentionsKt.FlutterError(constraintLayoutColorUtilsCompanion);
        ActivityStockTradingExternalOrderBinding activityStockTradingExternalOrderBinding3 = this.IsEnabledMessageCompanion;
        if (activityStockTradingExternalOrderBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTradingExternalOrderBinding3 = null;
        }
        SomaXpFeedbackMessageView somaXpFeedbackMessageView = activityStockTradingExternalOrderBinding3.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(somaXpFeedbackMessageView, "");
        ExtentionsKt.FlutterError(somaXpFeedbackMessageView);
        ActivityStockTradingExternalOrderBinding activityStockTradingExternalOrderBinding4 = this.IsEnabledMessageCompanion;
        if (activityStockTradingExternalOrderBinding4 == null) {
            int i2 = ColorUtils + 77;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 == 0) {
                int i4 = 5 / 0;
            }
        } else {
            activityStockTradingExternalOrderBinding2 = activityStockTradingExternalOrderBinding4;
        }
        WebView webView = activityStockTradingExternalOrderBinding2.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(webView, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{webView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        int i5 = ColorUtils + 123;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 16 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final StockTradingExternalOrderActivity stockTradingExternalOrderActivity = (StockTradingExternalOrderActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ActivityStockTradingExternalOrderBinding activityStockTradingExternalOrderBinding = stockTradingExternalOrderActivity.IsEnabledMessageCompanion;
            throw null;
        }
        ActivityStockTradingExternalOrderBinding activityStockTradingExternalOrderBinding2 = stockTradingExternalOrderActivity.IsEnabledMessageCompanion;
        if (activityStockTradingExternalOrderBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTradingExternalOrderBinding2 = null;
        }
        ConstraintLayout constraintLayoutColorUtilsCompanion = activityStockTradingExternalOrderBinding2.ColorUtilsCompanion.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        ExtentionsKt.FlutterError(constraintLayoutColorUtilsCompanion);
        ActivityStockTradingExternalOrderBinding activityStockTradingExternalOrderBinding3 = stockTradingExternalOrderActivity.IsEnabledMessageCompanion;
        if (activityStockTradingExternalOrderBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTradingExternalOrderBinding3 = null;
        }
        SomaXpFeedbackMessageView somaXpFeedbackMessageView = activityStockTradingExternalOrderBinding3.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(somaXpFeedbackMessageView, "");
        ExtentionsKt.FlutterError(somaXpFeedbackMessageView);
        ActivityStockTradingExternalOrderBinding activityStockTradingExternalOrderBinding4 = stockTradingExternalOrderActivity.IsEnabledMessageCompanion;
        if (activityStockTradingExternalOrderBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTradingExternalOrderBinding4 = null;
        }
        WebView webView = activityStockTradingExternalOrderBinding4.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(webView, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{webView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        ActivityStockTradingExternalOrderBinding activityStockTradingExternalOrderBinding5 = stockTradingExternalOrderActivity.IsEnabledMessageCompanion;
        if (activityStockTradingExternalOrderBinding5 == null) {
            int i3 = ColorUtils + 33;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTradingExternalOrderBinding5 = null;
        }
        activityStockTradingExternalOrderBinding5.ColorUtils.setFeedbackMessageIconAction(new Function0() { // from class: br.com.xpinc.stock.trading.externalorder.presentation.view.StockTradingExternalOrderActivity$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 119;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                Unit unitFlutterError = StockTradingExternalOrderActivity.FlutterError(this.ColorUtils);
                int i8 = FlutterError + 43;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    int i9 = 63 / 0;
                }
                return unitFlutterError;
            }
        });
        return null;
    }

    private static final Unit WakelockPlusApi(StockTradingExternalOrderActivity stockTradingExternalOrderActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingExternalOrderActivity, "");
        stockTradingExternalOrderActivity.WakelockPlusApiCompanioncodec2();
        ActivityStockTradingExternalOrderBinding activityStockTradingExternalOrderBinding = stockTradingExternalOrderActivity.IsEnabledMessageCompanion;
        if (activityStockTradingExternalOrderBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ColorUtils + 71;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            activityStockTradingExternalOrderBinding = null;
        }
        activityStockTradingExternalOrderBinding.IsEnabledMessage.loadUrl(stockTradingExternalOrderActivity.ColorUtils().ColorUtils().getUrl());
        return Unit.INSTANCE;
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        ActivityStockTradingExternalOrderBinding activityStockTradingExternalOrderBinding = this.IsEnabledMessageCompanion;
        ActivityStockTradingExternalOrderBinding activityStockTradingExternalOrderBinding2 = null;
        if (activityStockTradingExternalOrderBinding == null) {
            int i2 = ColorUtils + 47;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = 84 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            activityStockTradingExternalOrderBinding = null;
        }
        activityStockTradingExternalOrderBinding.IsEnabledMessage.getSettings().setJavaScriptEnabled(true);
        ActivityStockTradingExternalOrderBinding activityStockTradingExternalOrderBinding3 = this.IsEnabledMessageCompanion;
        if (activityStockTradingExternalOrderBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTradingExternalOrderBinding3 = null;
        }
        activityStockTradingExternalOrderBinding3.IsEnabledMessage.setWebViewClient(new WebViewClient() { // from class: br.com.xpinc.stock.trading.externalorder.presentation.view.StockTradingExternalOrderActivity$setupWebView$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView view, String url) {
                int i4 = 2 % 2;
                Intrinsics.checkNotNullParameter(url, "");
                if (!StringsKt.startsWith$default(url, "app://", false, 2, (Object) null)) {
                    int i5 = ColorUtilsCompanion + 13;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    return false;
                }
                String queryParameter = Uri.parse(url).getQueryParameter("state");
                if (StringsKt.equals$default(queryParameter, "approved", false, 2, null)) {
                    int i7 = ColorUtilsCompanion + 99;
                    IsEnabledMessage = i7 % 128;
                    int i8 = i7 % 2;
                    Object[] objArr = {this.IsEnabledMessageCompanion.ColorUtils(), StockTradingExternalOrderStatus.APPROVED};
                    StockTradingExternalOrderViewModel.FlutterError(j.ColorUtils(), j.ColorUtils(), 999509785, j.ColorUtils(), j.ColorUtils(), objArr, -999509784);
                } else if (StringsKt.equals$default(queryParameter, "refused", false, 2, null)) {
                    Object[] objArr2 = {this.IsEnabledMessageCompanion.ColorUtils(), StockTradingExternalOrderStatus.REJECTED};
                    StockTradingExternalOrderViewModel.FlutterError(j.ColorUtils(), j.ColorUtils(), 999509785, j.ColorUtils(), j.ColorUtils(), objArr2, -999509784);
                }
                return true;
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView p0, String p1) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 17;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                StockTradingExternalOrderActivity.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
                ActivityStockTradingExternalOrderBinding activityStockTradingExternalOrderBinding4 = (ActivityStockTradingExternalOrderBinding) StockTradingExternalOrderActivity.ColorUtils(1326374727, -1326374724, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{this.IsEnabledMessageCompanion}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
                if (activityStockTradingExternalOrderBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    activityStockTradingExternalOrderBinding4 = null;
                }
                WebView webView = activityStockTradingExternalOrderBinding4.IsEnabledMessage;
                String javaScript = this.IsEnabledMessageCompanion.ColorUtils().ColorUtils().getJavaScript();
                StringBuilder sb = new StringBuilder("javascript:");
                sb.append(javaScript);
                webView.loadUrl(sb.toString());
                int i7 = IsEnabledMessage + 45;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    int i8 = 60 / 0;
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView p0, WebResourceRequest p1, WebResourceError p2) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 37;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    Intrinsics.checkNotNullParameter(p0, "");
                    Intrinsics.checkNotNullParameter(p1, "");
                    Intrinsics.checkNotNullParameter(p2, "");
                    StockTradingExternalOrderActivity.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
                    return;
                }
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                Intrinsics.checkNotNullParameter(p2, "");
                StockTradingExternalOrderActivity.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        ActivityStockTradingExternalOrderBinding activityStockTradingExternalOrderBinding4 = this.IsEnabledMessageCompanion;
        if (activityStockTradingExternalOrderBinding4 == null) {
            int i4 = ColorUtils + 19;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockTradingExternalOrderBinding2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityStockTradingExternalOrderBinding2 = activityStockTradingExternalOrderBinding4;
        }
        activityStockTradingExternalOrderBinding2.IsEnabledMessage.loadUrl(ColorUtils().ColorUtils().getUrl());
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtils = i2 % 128;
        ActivityStockTradingExternalOrderBinding activityStockTradingExternalOrderBinding = null;
        if (i2 % 2 != 0) {
            activityStockTradingExternalOrderBinding.hashCode();
            throw null;
        }
        ActivityStockTradingExternalOrderBinding activityStockTradingExternalOrderBinding2 = this.IsEnabledMessageCompanion;
        if (activityStockTradingExternalOrderBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockTradingExternalOrderBinding2 = null;
        }
        SomaToolbar somaToolbar = activityStockTradingExternalOrderBinding2.FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaToolbar, "");
        String string = getString(br.com.xpinc.stock.trading.externalorder.R.string.ToggleMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string, "");
        SomaToolbarExtensionsKt.FlutterError(somaToolbar, this, string, false, 4);
        ActivityStockTradingExternalOrderBinding activityStockTradingExternalOrderBinding3 = this.IsEnabledMessageCompanion;
        if (activityStockTradingExternalOrderBinding3 == null) {
            int i3 = IsEnabledMessage + 5;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityStockTradingExternalOrderBinding.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityStockTradingExternalOrderBinding = activityStockTradingExternalOrderBinding3;
        }
        activityStockTradingExternalOrderBinding.FlutterError.setNavigationIcon(br.com.xpinc.stock.trading.externalorder.R.drawable.ColorUtilsCompanion);
        ActivityExtensionsKt.IsEnabledMessageCompanion(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), -1271219204, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{this}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 1271219204);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        int i = 2 % 2;
        if (!Intrinsics.areEqual(ColorUtils().ColorUtilsCompanion().getValue(), ChangeStatusState.Loading.INSTANCE)) {
            int i2 = ColorUtils + 23;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            ColorUtils().IsEnabledMessage();
            super.onBackPressed();
            return;
        }
        ToggleMessageCompanion();
        int i4 = ColorUtils + 13;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        if (item.getItemId() != 16908332) {
            return true;
        }
        int i2 = ColorUtils + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage();
        int i4 = ColorUtils + 45;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        onBackPressed();
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void FlutterError(StockTradingExternalOrderActivity stockTradingExternalOrderActivity, DialogInterface dialogInterface) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingExternalOrderActivity, "");
            ColorUtils(799566724, -799566722, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{stockTradingExternalOrderActivity}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.biometric_or_screen_lock_prompt_message).substring(0, 4).codePointAt(0) - 1890835976, FragmentBuilderModule_BindBottomSheetSelectionView.FlutterError(), FragmentBuilderModule_BindBottomSheetSelectionView.FlutterError());
            dialogInterface.cancel();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingExternalOrderActivity, "");
        ColorUtils(799566724, -799566722, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{stockTradingExternalOrderActivity}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.biometric_or_screen_lock_prompt_message).substring(0, 4).codePointAt(0) - 1890835976, FragmentBuilderModule_BindBottomSheetSelectionView.FlutterError(), FragmentBuilderModule_BindBottomSheetSelectionView.FlutterError());
        dialogInterface.cancel();
        int i3 = IsEnabledMessage + 27;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 46 / 0;
        }
    }

    private static final void ColorUtilsCompanion(DialogInterface dialogInterface) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        dialogInterface.cancel();
        if (i3 != 0) {
            throw null;
        }
        int i4 = ColorUtils + 81;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(br.com.xpinc.stock.trading.externalorder.R.string.IsEnabledMessage));
        builder.setMessage(getString(br.com.xpinc.stock.trading.externalorder.R.string.ColorUtils));
        builder.setPositiveButton(getString(br.com.xpinc.stock.trading.externalorder.R.string.ToggleMessage), new DialogInterface.OnClickListener() { // from class: br.com.xpinc.stock.trading.externalorder.presentation.view.StockTradingExternalOrderActivity$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 105;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                StockTradingExternalOrderActivity.ColorUtils(this.ColorUtilsCompanion, dialogInterface);
                int i6 = IsEnabledMessage + 55;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
            }
        });
        builder.setNegativeButton(getString(br.com.xpinc.stock.trading.externalorder.R.string.IsEnabledMessageCompanion), new DialogInterface.OnClickListener() { // from class: br.com.xpinc.stock.trading.externalorder.presentation.view.StockTradingExternalOrderActivity$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 121;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                StockTradingExternalOrderActivity.ColorUtils(121798272, -121798271, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{dialogInterface}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
                int i6 = IsEnabledMessage + 31;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "");
        alertDialogCreate.show();
        int i2 = ColorUtils + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ColorUtilsCompanion(int p0, SomaAlert.Mode.Type p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SomaAlert.Companion companion = SomaAlert.INSTANCE;
        String string = getString(p0);
        Intrinsics.checkNotNullExpressionValue(string, "");
        SomaAlert.Companion.IsEnabledMessage(this, null, string, p1, SomaAlert.Gravity.Type.ColorUtils, 4000L, false, 66).show();
        int i4 = ColorUtils + 95;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 28 / 0;
        }
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            super.startActivity(p0);
            overridePendingTransition(br.com.xpinc.stock.shared.R.anim.ColorUtilsCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion);
        } else {
            super.startActivity(p0);
            overridePendingTransition(br.com.xpinc.stock.shared.R.anim.ColorUtilsCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion);
            throw null;
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.finish();
        overridePendingTransition(br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessage);
        int i4 = ColorUtils + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: br.com.xpinc.stock.trading.externalorder.presentation.view.StockTradingExternalOrderActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/trading/externalorder/presentation/view/StockTradingExternalOrderActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/stock/trading/externalorder/presentation/model/StockTradingExternalOrderUIModel;", "p1", "Landroid/content/Intent;", "ColorUtilsCompanion", "(Landroid/content/Context;Lbr/com/xpinc/stock/trading/externalorder/presentation/model/StockTradingExternalOrderUIModel;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        public static Intent ColorUtilsCompanion(Context p0, StockTradingExternalOrderUIModel p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intentPutExtra = new Intent(p0, (Class<?>) StockTradingExternalOrderActivity.class).putExtra("external_order", p1);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i2 = ColorUtils + 5;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return intentPutExtra;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        DialogInterface dialogInterface = (DialogInterface) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(dialogInterface);
        int i4 = IsEnabledMessage + 3;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
    }

    private final void WakelockPlusApi() {
        ColorUtils(1998967318, -1998967314, FragmentBuilderModule_BindBottomSheetSelectionView.FlutterError(), new Object[]{this}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_delete_shortcut_label).substring(0, 6).length() - 1405128812, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
    }

    private static final Unit WakelockPlusApiCompanion(StockTradingExternalOrderActivity stockTradingExternalOrderActivity) {
        return (Unit) ColorUtils(-254007868, 254007868, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{stockTradingExternalOrderActivity}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
    }

    private final void FlutterError() {
        ColorUtils(799566724, -799566722, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.biometric_or_screen_lock_prompt_message).substring(0, 4).codePointAt(0) - 1890835976, FragmentBuilderModule_BindBottomSheetSelectionView.FlutterError(), FragmentBuilderModule_BindBottomSheetSelectionView.FlutterError());
    }

    public static final /* synthetic */ ActivityStockTradingExternalOrderBinding IsEnabledMessage(StockTradingExternalOrderActivity stockTradingExternalOrderActivity) {
        return (ActivityStockTradingExternalOrderBinding) ColorUtils(1326374727, -1326374724, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{stockTradingExternalOrderActivity}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTradingExternalOrderActivity stockTradingExternalOrderActivity, ChangeStatusState changeStatusState) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stockTradingExternalOrderActivity, changeStatusState);
        int i4 = IsEnabledMessage + 13;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 35 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingExternalOrderActivity stockTradingExternalOrderActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[1];
        if (i2 % 2 == 0) {
            objArr[0] = stockTradingExternalOrderActivity;
            obj.hashCode();
            throw null;
        }
        objArr[0] = stockTradingExternalOrderActivity;
        Unit unit = (Unit) ColorUtils(-254007868, 254007868, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), objArr, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
        int i3 = IsEnabledMessage + 15;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(StockTradingExternalOrderActivity stockTradingExternalOrderActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi(stockTradingExternalOrderActivity);
        int i4 = ColorUtils + 35;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 18 / 0;
        }
        return unitWakelockPlusApi;
    }

    public static /* synthetic */ void ColorUtils(StockTradingExternalOrderActivity stockTradingExternalOrderActivity, DialogInterface dialogInterface) {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(stockTradingExternalOrderActivity, dialogInterface);
        int i4 = IsEnabledMessage + 123;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
