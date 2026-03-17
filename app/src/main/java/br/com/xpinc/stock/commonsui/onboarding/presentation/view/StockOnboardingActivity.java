package br.com.xpinc.stock.commonsui.onboarding.presentation.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import br.com.xpinc.financecomponenents.comingsoon.analytics.ComingSoonAnalytics$$ExternalSyntheticLambda0;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.soma.sliders.PresentationVO;
import br.com.xpinc.mobile.soma.sliders.SomaXpPresentationSlider;
import br.com.xpinc.stock.commons.extensions.ActivityExtensionsKt;
import br.com.xpinc.stock.commonsui.onboarding.R;
import br.com.xpinc.stock.commonsui.onboarding.databinding.ActivityStockOnboardingBinding;
import br.com.xpinc.stock.commonsui.onboarding.presentation.model.StockOnboardingItems;
import br.com.xpinc.stock.commonsui.onboarding.presentation.viewmodel.StockOnboardingViewModel;
import io.ktor.client.statement.DefaultHttpResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003R\u001b\u0010\u000f\u001a\u00020\u000e8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\r\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/commonsui/onboarding/presentation/view/StockOnboardingActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "startActivity", "(Landroid/content/Intent;)V", "FlutterError", "IsEnabledMessage", "Lbr/com/xpinc/stock/commonsui/onboarding/presentation/viewmodel/StockOnboardingViewModel;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "ColorUtils", "()Lbr/com/xpinc/stock/commonsui/onboarding/presentation/viewmodel/StockOnboardingViewModel;", "Lbr/com/xpinc/stock/commonsui/onboarding/databinding/ActivityStockOnboardingBinding;", "Lbr/com/xpinc/stock/commonsui/onboarding/databinding/ActivityStockOnboardingBinding;", "ColorUtilsCompanion", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockOnboardingActivity extends BaseMvvmActivity {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private ActivityStockOnboardingBinding ColorUtilsCompanion;
    private final ViewModelDelegate IsEnabledMessageCompanion;
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.property1(new PropertyReference1Impl(StockOnboardingActivity.class, "vm", "getVm()Lbr/com/xpinc/stock/commonsui/onboarding/presentation/viewmodel/StockOnboardingViewModel;", 0))};

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static /* synthetic */ Object FlutterError(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i6;
        int i9 = (~i4) | i8;
        int i10 = ~(i4 | i8);
        int i11 = i6 + i5 + i3 + ((-714989572) * i) + (1142003473 * i2);
        int i12 = i11 * i11;
        int i13 = (((-190873766) * i6) - 1983905792) + (1136689320 * i5) + (i7 * (-1483702105)) + (1483702105 * i9) + ((-1483702105) * i10) + ((-1674575872) * i3) + ((-1891631104) * i) + ((-1355808768) * i2) + ((-1882259456) * i12);
        int i14 = (i6 * (-1158907614)) + 1427560840 + (i5 * (-1158905656)) + (i7 * 979) + (i9 * (-979)) + (i10 * 979) + (i3 * (-1158906635)) + (i * 1387703340) + (i2 * 1202573125) + (i12 * (-451215360));
        return i13 + ((i14 * i14) * (-310837248)) != 1 ? FlutterError(objArr) : ColorUtilsCompanion(objArr);
    }

    public StockOnboardingActivity() {
        final StockOnboardingActivity stockOnboardingActivity = this;
        this.IsEnabledMessageCompanion = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(StockOnboardingViewModel.class), stockOnboardingActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.commonsui.onboarding.presentation.view.StockOnboardingActivity$special$$inlined$appViewModel$1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            private DaggerViewModelFactory IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 101;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    return stockOnboardingActivity.getVmFactory();
                }
                stockOnboardingActivity.getVmFactory();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 73;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    IsEnabledMessage();
                    throw null;
                }
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessage = IsEnabledMessage();
                int i3 = IsEnabledMessageCompanion + 69;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 52 / 0;
                }
                return daggerViewModelFactoryIsEnabledMessage;
            }
        });
    }

    static {
        int i = ToggleMessageCompanion + 31;
        ToggleMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 66 / 0;
        }
    }

    private final StockOnboardingViewModel ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockOnboardingViewModel stockOnboardingViewModel = (StockOnboardingViewModel) this.IsEnabledMessageCompanion.FlutterError(this, ColorUtils[0]);
        int i4 = ColorUtilsCompanion + 3;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return stockOnboardingViewModel;
    }

    /* JADX INFO: renamed from: br.com.xpinc.stock.commonsui.onboarding.presentation.view.StockOnboardingActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/commonsui/onboarding/presentation/view/StockOnboardingActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/stock/commonsui/onboarding/presentation/model/StockOnboardingItems;", "p1", "Landroid/content/Intent;", "FlutterError", "(Landroid/content/Context;Lbr/com/xpinc/stock/commonsui/onboarding/presentation/model/StockOnboardingItems;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static Intent FlutterError(Context p0, StockOnboardingItems p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intent = new Intent(p0, (Class<?>) StockOnboardingActivity.class);
            intent.putExtra("onboarding_model", p1);
            int i2 = FlutterError + 33;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return intent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockOnboardingActivity stockOnboardingActivity = (StockOnboardingActivity) objArr[0];
        Bundle bundle = (Bundle) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(bundle);
        stockOnboardingActivity.ColorUtilsCompanion = ActivityStockOnboardingBinding.ColorUtils(stockOnboardingActivity.getLayoutInflater());
        ActivityExtensionsKt.FlutterError(stockOnboardingActivity);
        ActivityStockOnboardingBinding activityStockOnboardingBinding = stockOnboardingActivity.ColorUtilsCompanion;
        if (activityStockOnboardingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = FlutterError + 11;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 4 % 4;
            }
            activityStockOnboardingBinding = null;
        }
        stockOnboardingActivity.setContentView(activityStockOnboardingBinding.getRoot());
        stockOnboardingActivity.getLifecycle().addObserver(stockOnboardingActivity.ColorUtils());
        ActivityStockOnboardingBinding activityStockOnboardingBinding2 = stockOnboardingActivity.ColorUtilsCompanion;
        if (activityStockOnboardingBinding2 == null) {
            int i6 = FlutterError + 53;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityStockOnboardingBinding2 = null;
        }
        activityStockOnboardingBinding2.setLifecycleOwner(stockOnboardingActivity);
        stockOnboardingActivity.FlutterError();
        stockOnboardingActivity.IsEnabledMessage();
        return null;
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.startActivity(p0);
        if (i3 != 0) {
            throw null;
        }
        int i4 = FlutterError + 65;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(StockOnboardingActivity stockOnboardingActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockOnboardingActivity, "");
        stockOnboardingActivity.finish();
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 63;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit ColorUtils(StockOnboardingActivity stockOnboardingActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockOnboardingActivity, "");
        stockOnboardingActivity.finish();
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 5;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void FlutterError() {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.commonsui.onboarding.presentation.view.StockOnboardingActivity.FlutterError
            int r1 = r1 + 41
            int r2 = r1 % 128
            br.com.xpinc.stock.commonsui.onboarding.presentation.view.StockOnboardingActivity.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            br.com.xpinc.stock.commonsui.onboarding.databinding.ActivityStockOnboardingBinding r1 = r3.ColorUtilsCompanion
            r2 = 66
            int r2 = r2 / 0
            if (r1 != 0) goto L21
            goto L1b
        L17:
            br.com.xpinc.stock.commonsui.onboarding.databinding.ActivityStockOnboardingBinding r1 = r3.ColorUtilsCompanion
            if (r1 != 0) goto L21
        L1b:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        L21:
            br.com.xpinc.mobile.soma.sliders.SomaXpPresentationSlider r1 = r1.IsEnabledMessageCompanion
            r2 = 1
            r1.setShouldShowBottomButtonOnLastSlide(r2)
            int r2 = br.com.xpinc.stock.commonsui.onboarding.R.string.IsEnabledMessage
            java.lang.String r2 = r3.getString(r2)
            r1.setFloatingTextMessage(r2)
            br.com.xpinc.stock.commonsui.onboarding.presentation.view.StockOnboardingActivity$$ExternalSyntheticLambda1 r2 = new br.com.xpinc.stock.commonsui.onboarding.presentation.view.StockOnboardingActivity$$ExternalSyntheticLambda1
            r2.<init>()
            r1.setOnClickFloatingText(r2)
            br.com.xpinc.stock.commonsui.onboarding.presentation.view.StockOnboardingActivity$$ExternalSyntheticLambda2 r2 = new br.com.xpinc.stock.commonsui.onboarding.presentation.view.StockOnboardingActivity$$ExternalSyntheticLambda2
            r2.<init>()
            r1.setOnClickBottomButton(r2)
            br.com.xpinc.stock.commonsui.onboarding.presentation.view.StockOnboardingActivity$$ExternalSyntheticLambda3 r2 = new br.com.xpinc.stock.commonsui.onboarding.presentation.view.StockOnboardingActivity$$ExternalSyntheticLambda3
            r2.<init>()
            r1.setOnLinkPressed(r2)
            int r1 = br.com.xpinc.stock.commonsui.onboarding.presentation.view.StockOnboardingActivity.FlutterError
            int r1 = r1 + 59
            int r2 = r1 % 128
            br.com.xpinc.stock.commonsui.onboarding.presentation.view.StockOnboardingActivity.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L57
            r0 = 88
            int r0 = r0 / 0
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commonsui.onboarding.presentation.view.StockOnboardingActivity.FlutterError():void");
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Unit unit;
        StockOnboardingActivity stockOnboardingActivity = (StockOnboardingActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockOnboardingActivity, "");
            stockOnboardingActivity.finish();
            unit = Unit.INSTANCE;
            int i3 = 22 / 0;
        } else {
            Intrinsics.checkNotNullParameter(stockOnboardingActivity, "");
            stockOnboardingActivity.finish();
            unit = Unit.INSTANCE;
        }
        int i4 = FlutterError + 51;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 94 / 0;
        }
        return unit;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        ColorUtils().IsEnabledMessageCompanion().observe(this, new StockOnboardingActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.commonsui.onboarding.presentation.view.StockOnboardingActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 75;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StockOnboardingActivity.ColorUtils(this.FlutterError, (List) obj);
                int i5 = IsEnabledMessageCompanion + 43;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        }));
        int i2 = ColorUtilsCompanion + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessage(StockOnboardingActivity stockOnboardingActivity, List list) {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ColorUtilsCompanion = i2 % 128;
        ActivityStockOnboardingBinding activityStockOnboardingBinding = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockOnboardingActivity, "");
            ActivityStockOnboardingBinding activityStockOnboardingBinding2 = stockOnboardingActivity.ColorUtilsCompanion;
            activityStockOnboardingBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockOnboardingActivity, "");
        ActivityStockOnboardingBinding activityStockOnboardingBinding3 = stockOnboardingActivity.ColorUtilsCompanion;
        if (activityStockOnboardingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityStockOnboardingBinding = activityStockOnboardingBinding3;
        }
        SomaXpPresentationSlider somaXpPresentationSlider = activityStockOnboardingBinding.IsEnabledMessageCompanion;
        somaXpPresentationSlider.setPresentations(list);
        Intrinsics.checkNotNull(list);
        String buttonText = ((PresentationVO) CollectionsKt.last(list)).getButtonText();
        if (buttonText == null) {
            int i3 = FlutterError + 11;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            buttonText = somaXpPresentationSlider.getResources().getString(R.string.ColorUtils);
            Intrinsics.checkNotNullExpressionValue(buttonText, "");
        }
        somaXpPresentationSlider.setBottomButtonMessage(buttonText);
        return Unit.INSTANCE;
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

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        FlutterError(new Object[]{this, p0}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), DefaultHttpResponse.IsEnabledMessage(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 691700266, -691700265);
    }

    private static final Unit WakelockPlusApi(StockOnboardingActivity stockOnboardingActivity) {
        return (Unit) FlutterError(new Object[]{stockOnboardingActivity}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 363997329, -363997329);
    }

    public static /* synthetic */ Unit ColorUtils(StockOnboardingActivity stockOnboardingActivity, List list) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(stockOnboardingActivity, list);
        }
        IsEnabledMessage(stockOnboardingActivity, list);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockOnboardingActivity stockOnboardingActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(stockOnboardingActivity);
        int i4 = FlutterError + 99;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit FlutterError(StockOnboardingActivity stockOnboardingActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[1];
        if (i2 % 2 == 0) {
            objArr[0] = stockOnboardingActivity;
            int iFlutterError = ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError();
            throw null;
        }
        objArr[0] = stockOnboardingActivity;
        int iFlutterError2 = ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError();
        Unit unit = (Unit) FlutterError(objArr, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), iFlutterError2, 363997329, -363997329);
        int i3 = FlutterError + 117;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockOnboardingActivity stockOnboardingActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stockOnboardingActivity);
        if (i3 == 0) {
            int i4 = 38 / 0;
        }
        return unitColorUtilsCompanion;
    }
}
