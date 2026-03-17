package br.com.xpinc.stock.services.deeplinkhandler.presentation.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler;
import br.com.xpinc.stock.services.deeplinkhandler.presentation.viewmodel.DeeplinkHandlerNavigationAction;
import br.com.xpinc.stock.services.deeplinkhandler.presentation.viewmodel.DeeplinkHandlerViewModel;
import br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rR\u001b\u0010\u000f\u001a\u00020\u000e8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/services/deeplinkhandler/presentation/view/ServicesDeeplinkHandlerActivity;", "Lbr/com/xpinc/mobile/commons/linkhandler/base/BaseMvvmActivityWithLinkHandler;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/services/deeplinkhandler/presentation/viewmodel/DeeplinkHandlerNavigationAction;", "Landroid/content/Intent;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/services/deeplinkhandler/presentation/viewmodel/DeeplinkHandlerNavigationAction;)Landroid/content/Intent;", "Lbr/com/xpinc/stock/services/deeplinkhandler/presentation/viewmodel/DeeplinkHandlerViewModel;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "FlutterError", "()Lbr/com/xpinc/stock/services/deeplinkhandler/presentation/viewmodel/DeeplinkHandlerViewModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ServicesDeeplinkHandlerActivity extends BaseMvvmActivityWithLinkHandler {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    static final /* synthetic */ KProperty<Object>[] FlutterError = {Reflection.property1(new PropertyReference1Impl(ServicesDeeplinkHandlerActivity.class, "viewModel", "getViewModel()Lbr/com/xpinc/stock/services/deeplinkhandler/presentation/viewmodel/DeeplinkHandlerViewModel;", 0))};
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    private final ViewModelDelegate IsEnabledMessage;

    public ServicesDeeplinkHandlerActivity() {
        final ServicesDeeplinkHandlerActivity servicesDeeplinkHandlerActivity = this;
        this.IsEnabledMessage = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(DeeplinkHandlerViewModel.class), servicesDeeplinkHandlerActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.services.deeplinkhandler.presentation.view.ServicesDeeplinkHandlerActivity$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 103;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    return servicesDeeplinkHandlerActivity.getVmFactory();
                }
                servicesDeeplinkHandlerActivity.getVmFactory();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 113;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i4 = ColorUtilsCompanion + 63;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryIsEnabledMessageCompanion;
            }
        });
    }

    static {
        int i = IsEnabledMessageCompanion + 39;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            int i2 = 67 / 0;
        }
    }

    private final DeeplinkHandlerViewModel FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DeeplinkHandlerViewModel deeplinkHandlerViewModel = (DeeplinkHandlerViewModel) this.IsEnabledMessage.FlutterError(this, FlutterError[0]);
        int i4 = ColorUtilsCompanion + 11;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return deeplinkHandlerViewModel;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            super.onCreate(p0);
            getLifecycle().addObserver(FlutterError());
            IsEnabledMessageCompanion();
            FlutterError().IsEnabledMessageCompanion();
            int i3 = 5 / 0;
        } else {
            super.onCreate(p0);
            getLifecycle().addObserver(FlutterError());
            IsEnabledMessageCompanion();
            FlutterError().IsEnabledMessageCompanion();
        }
        int i4 = ColorUtils + 125;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 33 / 0;
        }
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        FlutterError().ColorUtilsCompanion().observe(this, new ServicesDeeplinkHandlerActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.services.deeplinkhandler.presentation.view.ServicesDeeplinkHandlerActivity$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 103;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = ServicesDeeplinkHandlerActivity.ColorUtils(this.IsEnabledMessage, (DeeplinkHandlerNavigationAction) obj);
                int i5 = ColorUtilsCompanion + 95;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        }));
        int i2 = ColorUtilsCompanion + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 81 / 0;
        }
    }

    private static final Unit ColorUtilsCompanion(ServicesDeeplinkHandlerActivity servicesDeeplinkHandlerActivity, DeeplinkHandlerNavigationAction deeplinkHandlerNavigationAction) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(servicesDeeplinkHandlerActivity, "");
            Intrinsics.checkNotNull(deeplinkHandlerNavigationAction);
            DeeplinkExtensionsKt.IsEnabledMessage(servicesDeeplinkHandlerActivity.ColorUtilsCompanion(deeplinkHandlerNavigationAction), servicesDeeplinkHandlerActivity);
            servicesDeeplinkHandlerActivity.finish();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(servicesDeeplinkHandlerActivity, "");
        Intrinsics.checkNotNull(deeplinkHandlerNavigationAction);
        DeeplinkExtensionsKt.IsEnabledMessage(servicesDeeplinkHandlerActivity.ColorUtilsCompanion(deeplinkHandlerNavigationAction), servicesDeeplinkHandlerActivity);
        servicesDeeplinkHandlerActivity.finish();
        int i3 = 75 / 0;
        return Unit.INSTANCE;
    }

    private final Intent ColorUtilsCompanion(DeeplinkHandlerNavigationAction p0) {
        Intent intentColorUtils;
        int i = 2 % 2;
        if (p0 instanceof DeeplinkHandlerNavigationAction.LandingPage) {
            NewServicesTabLandingPageActivity.Companion companion = NewServicesTabLandingPageActivity.INSTANCE;
            DeeplinkHandlerNavigationAction.LandingPage landingPage = (DeeplinkHandlerNavigationAction.LandingPage) p0;
            intentColorUtils = NewServicesTabLandingPageActivity.Companion.ColorUtilsCompanion(this, landingPage.FlutterError(), landingPage.IsEnabledMessageCompanion());
        } else if (p0 instanceof DeeplinkHandlerNavigationAction.Deeplink) {
            intentColorUtils = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(((DeeplinkHandlerNavigationAction.Deeplink) p0).IsEnabledMessageCompanion()));
        } else {
            if (!(p0 instanceof DeeplinkHandlerNavigationAction.ServicesTab)) {
                throw new NoWhenBranchMatchedException();
            }
            intentColorUtils = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion("appxpinvestimentos://stock-tabbar?index=3"));
            int i2 = ColorUtils + 63;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = ColorUtils + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return intentColorUtils;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        super.attachBaseContext(context);
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
    }

    public static /* synthetic */ Unit ColorUtils(ServicesDeeplinkHandlerActivity servicesDeeplinkHandlerActivity, DeeplinkHandlerNavigationAction deeplinkHandlerNavigationAction) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(servicesDeeplinkHandlerActivity, deeplinkHandlerNavigationAction);
        int i4 = ColorUtilsCompanion + 27;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }
}
