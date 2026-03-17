package br.com.xpinc.stock.services.list.presentation.view.landingPage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import androidx.view.LiveData;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4;
import br.com.xpinc.stock.services.R;
import br.com.xpinc.stock.services.cancellation.presentation.view.CancellationActivity;
import br.com.xpinc.stock.services.databinding.NewServicesLandingPageActivityBinding;
import br.com.xpinc.stock.services.feedback.domain.model.Feedback;
import br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity;
import br.com.xpinc.stock.services.list.data.model.Button;
import br.com.xpinc.stock.services.list.data.model.Footer;
import br.com.xpinc.stock.services.list.data.model.LinkType;
import br.com.xpinc.stock.services.list.data.model.NewServicesTabAnalyticsItem;
import br.com.xpinc.stock.services.list.data.model.NewServicesTabLandingPageResponse;
import br.com.xpinc.stock.services.list.presentation.view.TermActivity;
import br.com.xpinc.stock.services.list.presentation.viewmodel.AcceptanceState;
import br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel;
import br.com.xpinc.stock.services.list.presentation.viewmodel.ScreenState;
import br.com.xpinc.stock.services.survey.domain.model.Survey;
import br.com.xpinc.stock.services.survey.presentation.view.SurveyActivity;
import br.com.xpinc.stock.widget.xpviewcomponents.extensions.SomaToolbarExtensionsKt;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.measurement.internal.zzhm;
import com.xpinc.soma.alerts.SomaAlert;
import com.xpinc.soma.alerts.SomaOverlayLoadingAlert;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import io.flutter.plugins.webviewflutter.ResultCompat;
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
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 :2\u00020\u00012\u00020\u0002:\u0001:B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\r\u0010\u0004J)\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u0019\u0010\u0019\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0019\u0010\fJ\u0019\u0010\u000b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u000b\u0010\u001cJ\u001f\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001dJ'\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u0019\u0010\u001fJ\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010 J!\u0010\"\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J!\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020!2\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010$J\u001f\u0010&\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020%2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010&\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020(H\u0002¢\u0006\u0004\b&\u0010)J\u0019\u0010*\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b*\u0010\fJ\u001d\u0010\u000b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070+H\u0002¢\u0006\u0004\b\u000b\u0010,J\u0011\u0010\"\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\"\u0010-J\u0011\u0010*\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b*\u0010.R\u0016\u0010\u0019\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u00100R\u001b\u0010&\u001a\u0002018GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u00102\u001a\u0004\b3\u00104R\u001b\u0010\u000b\u001a\u0002058CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u00106\u001a\u0004\b&\u00107R\u0018\u0010*\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b&\u00109"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/view/landingPage/NewServicesTabLandingPageActivity;", "Lbr/com/xpinc/mobile/commons/linkhandler/base/BaseMvvmActivityWithLinkHandler;", "Lbr/com/xpinc/stock/services/list/presentation/view/landingPage/NewServicesTabLandingPageListener;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "", "FlutterError", "(Ljava/lang/String;)V", "onStart", "", "p1", "Landroid/content/Intent;", "p2", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "IsEnabledMessageCompanion", "ToggleMessageCompanion", "Lbr/com/xpinc/stock/services/list/data/model/Footer;", "(Lbr/com/xpinc/stock/services/list/data/model/Footer;)V", "(Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/mobile/soma/feedbackmessage/SomaXpFeedbackMessageView$State;", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/soma/feedbackmessage/SomaXpFeedbackMessageView$State;)V", "(I)V", "Lbr/com/xpinc/stock/services/list/data/model/LinkType;", "IsEnabledMessage", "(Ljava/lang/String;Lbr/com/xpinc/stock/services/list/data/model/LinkType;)V", "(Lbr/com/xpinc/stock/services/list/data/model/LinkType;Ljava/lang/String;)V", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;I)V", "Lbr/com/xpinc/stock/services/survey/domain/model/Survey;", "(Lbr/com/xpinc/stock/services/survey/domain/model/Survey;)V", "ColorUtils", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)V", "()Ljava/lang/Integer;", "()Ljava/lang/String;", "Lbr/com/xpinc/stock/services/databinding/NewServicesLandingPageActivityBinding;", "Lbr/com/xpinc/stock/services/databinding/NewServicesLandingPageActivityBinding;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/NewServicesTabLandingPageViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "ToggleMessage", "()Lbr/com/xpinc/stock/services/list/presentation/viewmodel/NewServicesTabLandingPageViewModel;", "Lbr/com/xpinc/stock/services/list/presentation/view/landingPage/NewServicesTabLandingPageAdapter;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/stock/services/list/presentation/view/landingPage/NewServicesTabLandingPageAdapter;", "Lcom/xpinc/soma/alerts/SomaOverlayLoadingAlert;", "Lcom/xpinc/soma/alerts/SomaOverlayLoadingAlert;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NewServicesTabLandingPageActivity extends BaseMvvmActivityWithLinkHandler implements NewServicesTabLandingPageListener {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private SomaOverlayLoadingAlert ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private NewServicesLandingPageActivityBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity$$ExternalSyntheticLambda5
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 105;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            NewServicesTabLandingPageActivity newServicesTabLandingPageActivity = this.ColorUtils;
            if (i3 == 0) {
                return NewServicesTabLandingPageActivity.IsEnabledMessageCompanion(newServicesTabLandingPageActivity);
            }
            NewServicesTabLandingPageActivity.IsEnabledMessageCompanion(newServicesTabLandingPageActivity);
            throw null;
        }
    });
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage = {Reflection.property1(new PropertyReference1Impl(NewServicesTabLandingPageActivity.class, "viewModel", "getViewModel()Lbr/com/xpinc/stock/services/list/presentation/viewmodel/NewServicesTabLandingPageViewModel;", 0))};

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = (~(i7 | i5)) | i6;
        int i9 = i5 | i6 | i7;
        int i10 = i6 + i4 + i3 + (1159740906 * i2) + ((-617157175) * i);
        int i11 = i10 * i10;
        int i12 = ((i6 * 934236018) - 2089811968) + (934236018 * i4) + (i8 * (-953110385)) + ((-953110385) * i9) + (953110385 * i7) + ((-18874368) * i3) + (1488977920 * i2) + (2111832064 * i) + (2070937600 * i11);
        int i13 = (i6 * (-824977050)) + 1921657099 + (i4 * (-824977050)) + (i8 * (-923)) + (i9 * (-923)) + (i7 * 923) + (i3 * (-824977973)) + (i2 * (-135083378)) + (i * 1125239651) + (i11 * 298844160);
        switch (i12 + (i13 * i13 * 2098200576)) {
            case 1:
                return ColorUtils(objArr);
            case 2:
                NewServicesTabLandingPageActivity newServicesTabLandingPageActivity = (NewServicesTabLandingPageActivity) objArr[0];
                int i14 = 2 % 2;
                int i15 = ToggleMessage + 99;
                ToggleMessageCompanion = i15 % 128;
                int i16 = i15 % 2;
                NewServicesTabLandingPageAdapter newServicesTabLandingPageAdapter = (NewServicesTabLandingPageAdapter) newServicesTabLandingPageActivity.FlutterError.getValue();
                int i17 = ToggleMessage + 71;
                ToggleMessageCompanion = i17 % 128;
                int i18 = i17 % 2;
                return newServicesTabLandingPageAdapter;
            case 3:
                return FlutterError(objArr);
            case 4:
                return IsEnabledMessageCompanion(objArr);
            case 5:
                return ColorUtilsCompanion(objArr);
            case 6:
                NewServicesTabLandingPageActivity newServicesTabLandingPageActivity2 = (NewServicesTabLandingPageActivity) objArr[0];
                Function0 function0 = (Function0) objArr[1];
                int i19 = 2 % 2;
                int i20 = ToggleMessageCompanion + 65;
                ToggleMessage = i20 % 128;
                int i21 = i20 % 2;
                SomaOverlayLoadingAlert.Companion companion = SomaOverlayLoadingAlert.INSTANCE;
                String string = newServicesTabLandingPageActivity2.getString(R.string.ToggleMessage);
                Intrinsics.checkNotNullExpressionValue(string, "");
                SomaOverlayLoadingAlert somaOverlayLoadingAlertColorUtils = SomaOverlayLoadingAlert.Companion.ColorUtils(newServicesTabLandingPageActivity2, string, R.drawable.IsEnabledMessageCompanion, SomaAlert.Gravity.Type.FlutterError, true);
                somaOverlayLoadingAlertColorUtils.show(newServicesTabLandingPageActivity2.getSupportFragmentManager(), "NewServicesTabLandingPageActivity");
                newServicesTabLandingPageActivity2.ColorUtils = somaOverlayLoadingAlertColorUtils;
                function0.invoke();
                int i22 = ToggleMessageCompanion + 91;
                ToggleMessage = i22 % 128;
                int i23 = i22 % 2;
                return null;
            case 7:
                return ToggleMessageCompanion(objArr);
            case 8:
                return ToggleMessage(objArr);
            case 9:
                return Messages_gKt(objArr);
            default:
                return IsEnabledMessage(objArr);
        }
    }

    public NewServicesTabLandingPageActivity() {
        final NewServicesTabLandingPageActivity newServicesTabLandingPageActivity = this;
        this.ColorUtilsCompanion = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(NewServicesTabLandingPageViewModel.class), newServicesTabLandingPageActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            private DaggerViewModelFactory IsEnabledMessage() {
                DaggerViewModelFactory vmFactory;
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 33;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    vmFactory = newServicesTabLandingPageActivity.getVmFactory();
                    int i3 = 71 / 0;
                } else {
                    vmFactory = newServicesTabLandingPageActivity.getVmFactory();
                }
                int i4 = ColorUtilsCompanion + 57;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return vmFactory;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessage;
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 83;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    daggerViewModelFactoryIsEnabledMessage = IsEnabledMessage();
                    int i3 = 50 / 0;
                } else {
                    daggerViewModelFactoryIsEnabledMessage = IsEnabledMessage();
                }
                int i4 = ColorUtilsCompanion + 83;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return daggerViewModelFactoryIsEnabledMessage;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    static {
        int i = WakelockPlusApi + 47;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 68 / 0;
        }
    }

    private NewServicesTabLandingPageViewModel ToggleMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        NewServicesTabLandingPageViewModel newServicesTabLandingPageViewModel = (NewServicesTabLandingPageViewModel) this.ColorUtilsCompanion.FlutterError(this, IsEnabledMessage[0]);
        int i4 = ToggleMessage + 107;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return newServicesTabLandingPageViewModel;
    }

    private static final NewServicesTabLandingPageAdapter ColorUtils(NewServicesTabLandingPageActivity newServicesTabLandingPageActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(newServicesTabLandingPageActivity, "");
        NewServicesTabLandingPageAdapter newServicesTabLandingPageAdapter = new NewServicesTabLandingPageAdapter(newServicesTabLandingPageActivity);
        int i2 = ToggleMessage + 105;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return newServicesTabLandingPageAdapter;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        String string;
        NewServicesTabLandingPageActivity newServicesTabLandingPageActivity = (NewServicesTabLandingPageActivity) objArr[0];
        Bundle bundle = (Bundle) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 89;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            super.onCreate(bundle);
            NewServicesLandingPageActivityBinding newServicesLandingPageActivityBindingColorUtilsCompanion = NewServicesLandingPageActivityBinding.ColorUtilsCompanion(newServicesTabLandingPageActivity.getLayoutInflater());
            newServicesTabLandingPageActivity.IsEnabledMessageCompanion = newServicesLandingPageActivityBindingColorUtilsCompanion;
            if (newServicesLandingPageActivityBindingColorUtilsCompanion == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                newServicesLandingPageActivityBindingColorUtilsCompanion = null;
            }
            newServicesTabLandingPageActivity.setContentView(newServicesLandingPageActivityBindingColorUtilsCompanion.IsEnabledMessageCompanion());
            newServicesTabLandingPageActivity.getLifecycle().addObserver(newServicesTabLandingPageActivity.ToggleMessage());
            NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding = newServicesTabLandingPageActivity.IsEnabledMessageCompanion;
            if (newServicesLandingPageActivityBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                newServicesLandingPageActivityBinding = null;
            }
            newServicesLandingPageActivityBinding.FlutterError.ColorUtilsCompanion.setAdapter((NewServicesTabLandingPageAdapter) ColorUtilsCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), zzhm.ColorUtilsCompanion(), new Object[]{newServicesTabLandingPageActivity}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -85387153, zzhm.ColorUtilsCompanion(), 85387155));
            newServicesTabLandingPageActivity.ToggleMessageCompanion();
            newServicesTabLandingPageActivity.IsEnabledMessageCompanion();
            Bundle extras = newServicesTabLandingPageActivity.getIntent().getExtras();
            if (extras != null && (string = extras.getString("service_title_tag")) != null) {
                newServicesTabLandingPageActivity.ToggleMessage().IsEnabledMessage(string);
            }
            Bundle extras2 = newServicesTabLandingPageActivity.getIntent().getExtras();
            if (extras2 != null) {
                newServicesTabLandingPageActivity.ToggleMessage().ColorUtilsCompanion(extras2.getInt("service_id_tag"));
            }
            Uri data = newServicesTabLandingPageActivity.getIntent().getData();
            if (data != null) {
                int i3 = ToggleMessage + 11;
                ToggleMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                newServicesTabLandingPageActivity.ToggleMessage().IsEnabledMessageCompanion(data);
            }
            newServicesTabLandingPageActivity.ToggleMessage().ColorUtilsCompanion();
            int i5 = ToggleMessage + 81;
            ToggleMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return null;
            }
            obj.hashCode();
            throw null;
        }
        super.onCreate(bundle);
        newServicesTabLandingPageActivity.IsEnabledMessageCompanion = NewServicesLandingPageActivityBinding.ColorUtilsCompanion(newServicesTabLandingPageActivity.getLayoutInflater());
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        NewServicesTabLandingPageActivity newServicesTabLandingPageActivity = (NewServicesTabLandingPageActivity) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding = newServicesTabLandingPageActivity.IsEnabledMessageCompanion;
        if (newServicesLandingPageActivityBinding == null) {
            int i2 = ToggleMessageCompanion + 57;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ToggleMessage + 77;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            newServicesLandingPageActivityBinding = null;
        }
        SomaToolbar somaToolbar = newServicesLandingPageActivityBinding.ToggleMessage;
        Intrinsics.checkNotNullExpressionValue(somaToolbar, "");
        SomaToolbarExtensionsKt.FlutterError(somaToolbar, newServicesTabLandingPageActivity, str, false, 4);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0036 A[PHI: r1
      0x0036: PHI (r1v7 br.com.xpinc.stock.services.list.presentation.viewmodel.ScreenState) = 
      (r1v6 br.com.xpinc.stock.services.list.presentation.viewmodel.ScreenState)
      (r1v18 br.com.xpinc.stock.services.list.presentation.viewmodel.ScreenState)
     binds: [B:8:0x0034, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onStart() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity.ToggleMessageCompanion
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity.ToggleMessage = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L25
            br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel r1 = r6.ToggleMessage()
            androidx.lifecycle.LiveData r1 = r1.Messages_gKt()
            java.lang.Object r1 = r1.getValue()
            boolean r4 = r1 instanceof br.com.xpinc.stock.services.list.presentation.viewmodel.ScreenState.Success
            r5 = 76
            int r5 = r5 / 0
            if (r4 == 0) goto L39
            goto L36
        L25:
            br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel r1 = r6.ToggleMessage()
            androidx.lifecycle.LiveData r1 = r1.Messages_gKt()
            java.lang.Object r1 = r1.getValue()
            boolean r4 = r1 instanceof br.com.xpinc.stock.services.list.presentation.viewmodel.ScreenState.Success
            r4 = r4 ^ r3
            if (r4 == r3) goto L39
        L36:
            br.com.xpinc.stock.services.list.presentation.viewmodel.ScreenState$Success r1 = (br.com.xpinc.stock.services.list.presentation.viewmodel.ScreenState.Success) r1
            goto L43
        L39:
            int r1 = br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity.ToggleMessage
            int r1 = r1 + 59
            int r4 = r1 % 128
            br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity.ToggleMessageCompanion = r4
            int r1 = r1 % r0
            r1 = r2
        L43:
            if (r1 == 0) goto L59
            br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel r0 = r6.ToggleMessage()
            br.com.xpinc.stock.services.list.data.model.NewServicesTabAnalyticsItem r4 = new br.com.xpinc.stock.services.list.data.model.NewServicesTabAnalyticsItem
            br.com.xpinc.stock.services.list.data.model.NewServicesTabLandingPageResponse r1 = r1.ColorUtils()
            java.util.List r1 = r1.getTagAnalytics()
            r4.<init>(r2, r1, r3, r2)
            r0.FlutterError(r4)
        L59:
            super.onStart()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity.onStart():void");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public final void onActivityResult(int p0, int p1, Intent p2) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            super.onActivityResult(p0, p1, p2);
            throw null;
        }
        super.onActivityResult(p0, p1, p2);
        if (p1 == -1 && p0 == 101) {
            int i3 = ToggleMessageCompanion + 81;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            onBackPressed();
            int i5 = ToggleMessage + 33;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        if (item.getItemId() != 16908332) {
            return true;
        }
        int i2 = ToggleMessageCompanion + 73;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        onBackPressed();
        int i4 = ToggleMessageCompanion + 21;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    private static final void ColorUtilsCompanion(NewServicesTabLandingPageActivity newServicesTabLandingPageActivity, boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 83;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(newServicesTabLandingPageActivity, "");
        newServicesTabLandingPageActivity.ToggleMessage().ColorUtilsCompanion(z);
        int i4 = ToggleMessage + 7;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void WakelockPlusApi(NewServicesTabLandingPageActivity newServicesTabLandingPageActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 107;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(newServicesTabLandingPageActivity, "");
        Integer numIsEnabledMessage = newServicesTabLandingPageActivity.IsEnabledMessage();
        if (numIsEnabledMessage != null) {
            int iIntValue = numIsEnabledMessage.intValue();
            TermActivity.Companion companion_ = TermActivity.INSTANCE;
            newServicesTabLandingPageActivity.startActivity(TermActivity.Companion.ColorUtilsCompanion(newServicesTabLandingPageActivity, iIntValue));
            int i4 = ToggleMessageCompanion + 15;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void WakelockPlusApiCompanion(br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabLandingPageViewModel r1 = r5.ToggleMessage()
            androidx.lifecycle.LiveData r1 = r1.Messages_gKt()
            java.lang.Object r1 = r1.getValue()
            boolean r2 = r1 instanceof br.com.xpinc.stock.services.list.presentation.viewmodel.ScreenState.Success
            r2 = r2 ^ 1
            r3 = 0
            if (r2 == 0) goto L1d
            r1 = r3
            goto L1f
        L1d:
            br.com.xpinc.stock.services.list.presentation.viewmodel.ScreenState$Success r1 = (br.com.xpinc.stock.services.list.presentation.viewmodel.ScreenState.Success) r1
        L1f:
            if (r1 == 0) goto L4a
            int r2 = br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity.ToggleMessage
            int r2 = r2 + 11
            int r4 = r2 % 128
            br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity.ToggleMessageCompanion = r4
            int r2 = r2 % r0
            br.com.xpinc.stock.services.list.data.model.NewServicesTabLandingPageResponse r1 = r1.ColorUtils()
            if (r1 == 0) goto L4a
            int r2 = br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity.ToggleMessageCompanion
            int r2 = r2 + 69
            int r4 = r2 % 128
            br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity.ToggleMessage = r4
            int r2 = r2 % r0
            if (r2 == 0) goto L46
            br.com.xpinc.stock.services.list.data.model.Footer r0 = r1.getFooter()
            if (r0 == 0) goto L4a
            br.com.xpinc.stock.services.list.data.model.Button r0 = r0.getButton()
            goto L4b
        L46:
            r1.getFooter()
            throw r3
        L4a:
            r0 = r3
        L4b:
            if (r0 == 0) goto L53
            br.com.xpinc.stock.services.list.data.model.LinkType r1 = r0.getType()
            if (r1 != 0) goto L55
        L53:
            br.com.xpinc.stock.services.list.data.model.LinkType r1 = br.com.xpinc.stock.services.list.data.model.LinkType.ACCEPTANCE
        L55:
            if (r0 == 0) goto L5b
            java.lang.String r3 = r0.getUrl()
        L5b:
            r5.FlutterError(r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity.WakelockPlusApiCompanion(br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity):void");
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding = this.IsEnabledMessageCompanion;
        Object obj = null;
        if (newServicesLandingPageActivityBinding == null) {
            int i2 = ToggleMessageCompanion + 59;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            newServicesLandingPageActivityBinding = null;
        }
        newServicesLandingPageActivityBinding.IsEnabledMessage.ColorUtilsCompanion.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity$$ExternalSyntheticLambda6
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 43;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                NewServicesTabLandingPageActivity.ColorUtils(this.ColorUtilsCompanion, z);
                if (i6 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding2 = this.IsEnabledMessageCompanion;
        if (newServicesLandingPageActivityBinding2 == null) {
            int i4 = ToggleMessageCompanion + 39;
            ToggleMessage = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            newServicesLandingPageActivityBinding2 = null;
        }
        newServicesLandingPageActivityBinding2.IsEnabledMessage.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity$$ExternalSyntheticLambda7
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 17;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                Object[] objArr = {this.ColorUtilsCompanion, view};
                int iIsEnabledMessageCompanion = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
                NewServicesTabLandingPageActivity.ColorUtilsCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), objArr, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -494630512, iIsEnabledMessageCompanion, 494630521);
                int i8 = IsEnabledMessage + 83;
                FlutterError = i8 % 128;
                if (i8 % 2 != 0) {
                    int i9 = 40 / 0;
                }
            }
        });
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding3 = this.IsEnabledMessageCompanion;
        if (newServicesLandingPageActivityBinding3 == null) {
            int i5 = ToggleMessageCompanion + 43;
            ToggleMessage = i5 % 128;
            if (i5 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            newServicesLandingPageActivityBinding3 = null;
        }
        newServicesLandingPageActivityBinding3.IsEnabledMessage.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity$$ExternalSyntheticLambda8
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 121;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                NewServicesTabLandingPageActivity.IsEnabledMessageCompanion(this.ColorUtilsCompanion, view);
                if (i8 == 0) {
                    int i9 = 26 / 0;
                }
            }
        });
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding4 = this.IsEnabledMessageCompanion;
        if (newServicesLandingPageActivityBinding4 == null) {
            int i6 = ToggleMessageCompanion + 25;
            ToggleMessage = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            newServicesLandingPageActivityBinding4 = null;
        }
        newServicesLandingPageActivityBinding4.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity$$ExternalSyntheticLambda9
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessage + 101;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    NewServicesTabLandingPageActivity.FlutterError(this.ColorUtils, view);
                    int i10 = 59 / 0;
                } else {
                    NewServicesTabLandingPageActivity.FlutterError(this.ColorUtils, view);
                }
                int i11 = IsEnabledMessageCompanion + 105;
                IsEnabledMessage = i11 % 128;
                int i12 = i11 % 2;
            }
        });
        int i8 = ToggleMessage + 75;
        ToggleMessageCompanion = i8 % 128;
        if (i8 % 2 != 0) {
            throw null;
        }
    }

    private static final void Messages_gKt(NewServicesTabLandingPageActivity newServicesTabLandingPageActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 103;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(newServicesTabLandingPageActivity, "");
            newServicesTabLandingPageActivity.ColorUtils(newServicesTabLandingPageActivity.ToggleMessage().FlutterError().getValue());
            NewServicesTabLandingPageViewModel.IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -1058351915, 1058351919, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{newServicesTabLandingPageActivity.ToggleMessage()});
            return;
        }
        Intrinsics.checkNotNullParameter(newServicesTabLandingPageActivity, "");
        newServicesTabLandingPageActivity.ColorUtils(newServicesTabLandingPageActivity.ToggleMessage().FlutterError().getValue());
        NewServicesTabLandingPageViewModel.IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -1058351915, 1058351919, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{newServicesTabLandingPageActivity.ToggleMessage()});
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        NewServicesTabLandingPageActivity newServicesTabLandingPageActivity = (NewServicesTabLandingPageActivity) objArr[0];
        ScreenState screenState = (ScreenState) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(newServicesTabLandingPageActivity, "");
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding = newServicesTabLandingPageActivity.IsEnabledMessageCompanion;
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding2 = null;
        if (newServicesLandingPageActivityBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            newServicesLandingPageActivityBinding = null;
        }
        newServicesLandingPageActivityBinding.WakelockPlusApi.setDisplayedChild(screenState.IsEnabledMessageCompanion());
        if (!(!(screenState instanceof ScreenState.Loading))) {
            NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding3 = newServicesTabLandingPageActivity.IsEnabledMessageCompanion;
            if (newServicesLandingPageActivityBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                newServicesLandingPageActivityBinding2 = newServicesLandingPageActivityBinding3;
            }
            newServicesLandingPageActivityBinding2.ColorUtilsCompanion.ColorUtils.IsEnabledMessage();
        } else if (screenState instanceof ScreenState.Success) {
            int i4 = ToggleMessageCompanion + 95;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding4 = newServicesTabLandingPageActivity.IsEnabledMessageCompanion;
            if (newServicesLandingPageActivityBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i6 = ToggleMessage + 37;
                ToggleMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                newServicesLandingPageActivityBinding4 = null;
            }
            newServicesLandingPageActivityBinding4.ColorUtilsCompanion.ColorUtils.IsEnabledMessageCompanion();
            NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding5 = newServicesTabLandingPageActivity.IsEnabledMessageCompanion;
            if (newServicesLandingPageActivityBinding5 == null) {
                int i8 = ToggleMessage + 19;
                ToggleMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                newServicesLandingPageActivityBinding5 = null;
            }
            ScreenState.Success success = (ScreenState.Success) screenState;
            newServicesLandingPageActivityBinding5.FlutterError.IsEnabledMessage.setText(success.ColorUtils().getServiceScreen());
            NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding6 = newServicesTabLandingPageActivity.IsEnabledMessageCompanion;
            if (newServicesLandingPageActivityBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                newServicesLandingPageActivityBinding6 = null;
            }
            newServicesLandingPageActivityBinding6.FlutterError.IsEnabledMessageCompanion.setText(success.ColorUtils().getTitle());
            ((NewServicesTabLandingPageAdapter) ColorUtilsCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), zzhm.ColorUtilsCompanion(), new Object[]{newServicesTabLandingPageActivity}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -85387153, zzhm.ColorUtilsCompanion(), 85387155)).ColorUtilsCompanion(success.ColorUtils().getItems());
            String faqLink = success.ColorUtils().getFaqLink();
            if (faqLink != null) {
                int i10 = ToggleMessageCompanion + 73;
                ToggleMessage = i10 % 128;
                if (i10 % 2 == 0) {
                    StringsKt.isBlank(faqLink);
                    newServicesLandingPageActivityBinding2.hashCode();
                    throw null;
                }
                if (!StringsKt.isBlank(faqLink)) {
                    NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding7 = newServicesTabLandingPageActivity.IsEnabledMessageCompanion;
                    if (newServicesLandingPageActivityBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                    } else {
                        newServicesLandingPageActivityBinding2 = newServicesLandingPageActivityBinding7;
                    }
                    newServicesLandingPageActivityBinding2.ColorUtils.setVisibility(0);
                }
            }
            newServicesTabLandingPageActivity.FlutterError(success.ColorUtils().getFooter());
        } else {
            if (!(screenState instanceof ScreenState.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            Bundle extras = newServicesTabLandingPageActivity.getIntent().getExtras();
            NewServicesTabAnalyticsItem newServicesTabAnalyticsItem = extras != null ? (NewServicesTabAnalyticsItem) extras.getParcelable("analytics_error_tag") : null;
            if (newServicesTabAnalyticsItem == null) {
                newServicesTabLandingPageActivity.ToggleMessage().WakelockPlusApiCompanionExternalSyntheticLambda1();
            } else {
                newServicesTabLandingPageActivity.ToggleMessage().FlutterError(newServicesTabAnalyticsItem);
                int i11 = ToggleMessageCompanion + 41;
                ToggleMessage = i11 % 128;
                int i12 = i11 % 2;
            }
            NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding8 = newServicesTabLandingPageActivity.IsEnabledMessageCompanion;
            if (newServicesLandingPageActivityBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                newServicesLandingPageActivityBinding2 = newServicesLandingPageActivityBinding8;
            }
            newServicesLandingPageActivityBinding2.ColorUtilsCompanion.ColorUtils.IsEnabledMessageCompanion();
            newServicesTabLandingPageActivity.IsEnabledMessageCompanion(8);
            ScreenState.Error error = (ScreenState.Error) screenState;
            newServicesTabLandingPageActivity.IsEnabledMessageCompanion(error.ColorUtils(), error.FlutterError());
        }
        return Unit.INSTANCE;
    }

    private static final Unit ColorUtilsCompanion(NewServicesTabLandingPageActivity newServicesTabLandingPageActivity, AcceptanceState acceptanceState) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(newServicesTabLandingPageActivity, "");
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding = newServicesTabLandingPageActivity.IsEnabledMessageCompanion;
        Object obj = null;
        if (newServicesLandingPageActivityBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            newServicesLandingPageActivityBinding = null;
        }
        SomaLoadingButton somaLoadingButton = newServicesLandingPageActivityBinding.IsEnabledMessage.IsEnabledMessageCompanion;
        boolean z = acceptanceState instanceof AcceptanceState.Loading;
        somaLoadingButton.setLoading(z);
        newServicesTabLandingPageActivity.ToggleMessage().FlutterError(!z);
        if (acceptanceState instanceof AcceptanceState.Success) {
            newServicesTabLandingPageActivity.ColorUtilsCompanion(((AcceptanceState.Success) acceptanceState).FlutterError(), 101);
            SomaOverlayLoadingAlert somaOverlayLoadingAlert = newServicesTabLandingPageActivity.ColorUtils;
            if (somaOverlayLoadingAlert != null) {
                int i4 = ToggleMessageCompanion + 37;
                ToggleMessage = i4 % 128;
                int i5 = i4 % 2;
                somaOverlayLoadingAlert.dismiss();
            }
        } else if (acceptanceState instanceof AcceptanceState.SuccessForm) {
            newServicesTabLandingPageActivity.ColorUtilsCompanion(((AcceptanceState.SuccessForm) acceptanceState).ColorUtilsCompanion());
            SomaOverlayLoadingAlert somaOverlayLoadingAlert2 = newServicesTabLandingPageActivity.ColorUtils;
            if (somaOverlayLoadingAlert2 != null) {
                int i6 = ToggleMessageCompanion + 13;
                ToggleMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    somaOverlayLoadingAlert2.dismiss();
                    obj.hashCode();
                    throw null;
                }
                somaOverlayLoadingAlert2.dismiss();
            }
        } else if (acceptanceState instanceof AcceptanceState.ErrorAlert) {
            newServicesTabLandingPageActivity.IsEnabledMessageCompanion(((AcceptanceState.ErrorAlert) acceptanceState).ColorUtilsCompanion());
            SomaOverlayLoadingAlert somaOverlayLoadingAlert3 = newServicesTabLandingPageActivity.ColorUtils;
            if (somaOverlayLoadingAlert3 != null) {
                somaOverlayLoadingAlert3.dismiss();
                int i7 = ToggleMessage + 23;
                ToggleMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
            }
        } else if (acceptanceState instanceof AcceptanceState.ErrorFeedback) {
            newServicesTabLandingPageActivity.ColorUtilsCompanion(((AcceptanceState.ErrorFeedback) acceptanceState).ColorUtilsCompanion(), 102);
            SomaOverlayLoadingAlert somaOverlayLoadingAlert4 = newServicesTabLandingPageActivity.ColorUtils;
            if (somaOverlayLoadingAlert4 != null) {
                somaOverlayLoadingAlert4.dismiss();
            }
        } else if (!z) {
            throw new NoWhenBranchMatchedException();
        }
        Unit unit = Unit.INSTANCE;
        int i9 = ToggleMessage + 13;
        ToggleMessageCompanion = i9 % 128;
        int i10 = i9 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessage(NewServicesTabLandingPageActivity newServicesTabLandingPageActivity, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 33;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(newServicesTabLandingPageActivity, "");
            Intrinsics.checkNotNull(str);
            int iColorUtilsCompanion = zzhm.ColorUtilsCompanion();
            int length = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.call_notification_ongoing_text).substring(7, 8).length() + 559672633;
            ColorUtilsCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), zzhm.ColorUtilsCompanion(), new Object[]{newServicesTabLandingPageActivity, str}, length, -1908904721, iColorUtilsCompanion, 1908904729);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(newServicesTabLandingPageActivity, "");
        Intrinsics.checkNotNull(str);
        int iColorUtilsCompanion2 = zzhm.ColorUtilsCompanion();
        int length2 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.call_notification_ongoing_text).substring(7, 8).length() + 559672633;
        ColorUtilsCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), zzhm.ColorUtilsCompanion(), new Object[]{newServicesTabLandingPageActivity, str}, length2, -1908904721, iColorUtilsCompanion2, 1908904729);
        int i3 = 98 / 0;
        return Unit.INSTANCE;
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        NewServicesTabLandingPageActivity newServicesTabLandingPageActivity = this;
        ToggleMessage().Messages_gKt().observe(newServicesTabLandingPageActivity, new NewServicesTabLandingPageActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity$$ExternalSyntheticLambda10
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 85;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                NewServicesTabLandingPageActivity newServicesTabLandingPageActivity2 = this.ColorUtils;
                ScreenState screenState = (ScreenState) obj;
                if (i4 == 0) {
                    return NewServicesTabLandingPageActivity.IsEnabledMessage(newServicesTabLandingPageActivity2, screenState);
                }
                NewServicesTabLandingPageActivity.IsEnabledMessage(newServicesTabLandingPageActivity2, screenState);
                throw null;
            }
        }));
        ToggleMessage().ToggleMessage().observe(newServicesTabLandingPageActivity, new NewServicesTabLandingPageActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity$$ExternalSyntheticLambda11
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 15;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                NewServicesTabLandingPageActivity newServicesTabLandingPageActivity2 = this.IsEnabledMessageCompanion;
                AcceptanceState acceptanceState = (AcceptanceState) obj;
                if (i4 != 0) {
                    return NewServicesTabLandingPageActivity.FlutterError(newServicesTabLandingPageActivity2, acceptanceState);
                }
                NewServicesTabLandingPageActivity.FlutterError(newServicesTabLandingPageActivity2, acceptanceState);
                throw null;
            }
        }));
        ((LiveData) NewServicesTabLandingPageViewModel.IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -1642858171, 1642858172, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{ToggleMessage()})).observe(newServicesTabLandingPageActivity, new NewServicesTabLandingPageActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 7;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                NewServicesTabLandingPageActivity newServicesTabLandingPageActivity2 = this.FlutterError;
                String str = (String) obj;
                if (i4 == 0) {
                    return NewServicesTabLandingPageActivity.IsEnabledMessageCompanion(newServicesTabLandingPageActivity2, str);
                }
                NewServicesTabLandingPageActivity.IsEnabledMessageCompanion(newServicesTabLandingPageActivity2, str);
                throw null;
            }
        }));
        ToggleMessage().ToggleMessageCompanion().observe(newServicesTabLandingPageActivity, new NewServicesTabLandingPageActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 49;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                NewServicesTabLandingPageActivity newServicesTabLandingPageActivity2 = this.FlutterError;
                Boolean bool = (Boolean) obj;
                if (i4 == 0) {
                    return NewServicesTabLandingPageActivity.IsEnabledMessage(newServicesTabLandingPageActivity2, bool);
                }
                NewServicesTabLandingPageActivity.IsEnabledMessage(newServicesTabLandingPageActivity2, bool);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = ToggleMessage + 39;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtilsCompanion(NewServicesTabLandingPageActivity newServicesTabLandingPageActivity, Boolean bool) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 59;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(newServicesTabLandingPageActivity, "");
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding = newServicesTabLandingPageActivity.IsEnabledMessageCompanion;
        if (newServicesLandingPageActivityBinding == null) {
            int i4 = ToggleMessage + 23;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            newServicesLandingPageActivityBinding = null;
        }
        newServicesLandingPageActivityBinding.IsEnabledMessage.IsEnabledMessageCompanion.setEnabled(bool.booleanValue());
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaAlert.Companion companion = SomaAlert.INSTANCE;
        if (p0 == null) {
            p0 = getString(R.string.IsEnabledMessage);
            Intrinsics.checkNotNullExpressionValue(p0, "");
            int i4 = ToggleMessage + 27;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        NewServicesTabLandingPageActivity newServicesTabLandingPageActivity = this;
        SomaAlert.Companion.IsEnabledMessage(newServicesTabLandingPageActivity, null, p0, SomaAlert.Mode.Type.ColorUtilsCompanion, SomaAlert.Gravity.Type.ColorUtils, 4000L, false, 66).show();
    }

    private final void FlutterError(Footer p0) {
        int i = 2 % 2;
        if (p0 == null) {
            IsEnabledMessageCompanion(8);
            return;
        }
        IsEnabledMessageCompanion(0);
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding = this.IsEnabledMessageCompanion;
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding2 = null;
        if (newServicesLandingPageActivityBinding == null) {
            int i2 = ToggleMessage + 39;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                newServicesLandingPageActivityBinding2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            newServicesLandingPageActivityBinding = null;
        }
        SomaLoadingButton somaLoadingButton = newServicesLandingPageActivityBinding.IsEnabledMessage.IsEnabledMessageCompanion;
        Button button = p0.getButton();
        somaLoadingButton.setText(button != null ? button.getTitle() : null);
        if (p0.getCheckBox() == null) {
            NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding3 = this.IsEnabledMessageCompanion;
            if (newServicesLandingPageActivityBinding3 == null) {
                int i3 = ToggleMessage + 55;
                ToggleMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                newServicesLandingPageActivityBinding3 = null;
            }
            newServicesLandingPageActivityBinding3.IsEnabledMessage.ColorUtils.setVisibility(8);
            NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding4 = this.IsEnabledMessageCompanion;
            if (newServicesLandingPageActivityBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                newServicesLandingPageActivityBinding2 = newServicesLandingPageActivityBinding4;
            }
            newServicesLandingPageActivityBinding2.WakelockPlusApiCompanion.setVisibility(8);
            ToggleMessage().FlutterError(true);
            return;
        }
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding5 = this.IsEnabledMessageCompanion;
        if (newServicesLandingPageActivityBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i5 = ToggleMessageCompanion + 23;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            newServicesLandingPageActivityBinding5 = null;
        }
        newServicesLandingPageActivityBinding5.IsEnabledMessage.ColorUtils.setVisibility(0);
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding6 = this.IsEnabledMessageCompanion;
        if (newServicesLandingPageActivityBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            newServicesLandingPageActivityBinding6 = null;
        }
        newServicesLandingPageActivityBinding6.WakelockPlusApiCompanion.setVisibility(0);
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding7 = this.IsEnabledMessageCompanion;
        if (newServicesLandingPageActivityBinding7 == null) {
            int i7 = ToggleMessage + 17;
            ToggleMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i8 = 95 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            newServicesLandingPageActivityBinding7 = null;
        }
        newServicesLandingPageActivityBinding7.IsEnabledMessage.Messages_gKt.setText(p0.getCheckBox().getText());
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding8 = this.IsEnabledMessageCompanion;
        if (newServicesLandingPageActivityBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            newServicesLandingPageActivityBinding2 = newServicesLandingPageActivityBinding8;
        }
        newServicesLandingPageActivityBinding2.IsEnabledMessage.FlutterError.setText(p0.getCheckBox().getTermsLinkTitle());
    }

    private static final Unit IsEnabledMessage(NewServicesTabLandingPageActivity newServicesTabLandingPageActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 55;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(newServicesTabLandingPageActivity, "");
            newServicesTabLandingPageActivity.ToggleMessage().ColorUtilsCompanion();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(newServicesTabLandingPageActivity, "");
        newServicesTabLandingPageActivity.ToggleMessage().ColorUtilsCompanion();
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion(String p0, String p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 1;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding = null;
        ColorUtilsCompanion(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_ctrl_shortcut_label).substring(0, 5).codePointAt(0) - 225461496, zzhm.ColorUtilsCompanion(), new Object[]{this, p0, p1, SomaXpFeedbackMessageView.State.WakelockPlusApiCompanion}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1744140092, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 439597146, -1744140085);
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding2 = this.IsEnabledMessageCompanion;
        if (newServicesLandingPageActivityBinding2 == null) {
            int i4 = ToggleMessage + 125;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            newServicesLandingPageActivityBinding2 = null;
        }
        newServicesLandingPageActivityBinding2.IsEnabledMessageCompanion.ColorUtils.setFeedbackMessageIconAction(new Function0() { // from class: br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unitFlutterError;
                int i6 = 2 % 2;
                int i7 = FlutterError + 91;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    unitFlutterError = NewServicesTabLandingPageActivity.FlutterError(this.ColorUtilsCompanion);
                    int i8 = 62 / 0;
                } else {
                    unitFlutterError = NewServicesTabLandingPageActivity.FlutterError(this.ColorUtilsCompanion);
                }
                int i9 = FlutterError + 63;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 != 0) {
                    return unitFlutterError;
                }
                throw null;
            }
        });
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding3 = this.IsEnabledMessageCompanion;
        if (newServicesLandingPageActivityBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            newServicesLandingPageActivityBinding3 = null;
        }
        newServicesLandingPageActivityBinding3.IsEnabledMessageCompanion.ColorUtilsCompanion.setVisibility(0);
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding4 = this.IsEnabledMessageCompanion;
        if (newServicesLandingPageActivityBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            newServicesLandingPageActivityBinding4 = null;
        }
        newServicesLandingPageActivityBinding4.IsEnabledMessageCompanion.ColorUtilsCompanion.setText(getString(R.string.FlutterError));
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding5 = this.IsEnabledMessageCompanion;
        if (newServicesLandingPageActivityBinding5 == null) {
            int i6 = ToggleMessage + 99;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            newServicesLandingPageActivityBinding = newServicesLandingPageActivityBinding5;
        }
        newServicesLandingPageActivityBinding.IsEnabledMessageCompanion.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessage + 111;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
                Object[] objArr = {this.FlutterError, view};
                int iIsEnabledMessageCompanion = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
                NewServicesTabLandingPageActivity.ColorUtilsCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), objArr, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 666699498, iIsEnabledMessageCompanion, -666699497);
                int i11 = ColorUtilsCompanion + 67;
                IsEnabledMessage = i11 % 128;
                int i12 = i11 % 2;
            }
        });
    }

    private static final void ToggleMessageCompanion(NewServicesTabLandingPageActivity newServicesTabLandingPageActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 41;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(newServicesTabLandingPageActivity, "");
            newServicesTabLandingPageActivity.ToggleMessage().ColorUtilsCompanion();
            int i3 = 36 / 0;
        } else {
            Intrinsics.checkNotNullParameter(newServicesTabLandingPageActivity, "");
            newServicesTabLandingPageActivity.ToggleMessage().ColorUtilsCompanion();
        }
        int i4 = ToggleMessageCompanion + 61;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 81 / 0;
        }
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        NewServicesTabLandingPageActivity newServicesTabLandingPageActivity = (NewServicesTabLandingPageActivity) objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        SomaXpFeedbackMessageView.State state = (SomaXpFeedbackMessageView.State) objArr[3];
        int i = 2 % 2;
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding = newServicesTabLandingPageActivity.IsEnabledMessageCompanion;
        Object obj = null;
        if (newServicesLandingPageActivityBinding == null) {
            int i2 = ToggleMessageCompanion + 111;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            newServicesLandingPageActivityBinding = null;
        }
        newServicesLandingPageActivityBinding.IsEnabledMessageCompanion.ColorUtils.setFeedbackMessageState(state);
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding2 = newServicesTabLandingPageActivity.IsEnabledMessageCompanion;
        if (newServicesLandingPageActivityBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            newServicesLandingPageActivityBinding2 = null;
        }
        newServicesLandingPageActivityBinding2.IsEnabledMessageCompanion.ColorUtils.setFeedbackMessageTitle(str2);
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding3 = newServicesTabLandingPageActivity.IsEnabledMessageCompanion;
        if (newServicesLandingPageActivityBinding3 == null) {
            int i4 = ToggleMessage + 109;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 != 0) {
                obj.hashCode();
                throw null;
            }
            newServicesLandingPageActivityBinding3 = null;
        }
        newServicesLandingPageActivityBinding3.IsEnabledMessageCompanion.ColorUtils.setFeedbackMessageSubtitle(str);
        return null;
    }

    private final void IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding = this.IsEnabledMessageCompanion;
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding2 = null;
        if (newServicesLandingPageActivityBinding == null) {
            int i2 = ToggleMessageCompanion + 75;
            ToggleMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                newServicesLandingPageActivityBinding2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            newServicesLandingPageActivityBinding = null;
        }
        newServicesLandingPageActivityBinding.IsEnabledMessage.Messages_gKt.setVisibility(p0);
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding3 = this.IsEnabledMessageCompanion;
        if (newServicesLandingPageActivityBinding3 == null) {
            int i3 = ToggleMessage + 89;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            newServicesLandingPageActivityBinding3 = null;
        }
        newServicesLandingPageActivityBinding3.IsEnabledMessage.FlutterError.setVisibility(p0);
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding4 = this.IsEnabledMessageCompanion;
        if (newServicesLandingPageActivityBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i5 = ToggleMessage + 83;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            newServicesLandingPageActivityBinding4 = null;
        }
        newServicesLandingPageActivityBinding4.IsEnabledMessage.ColorUtilsCompanion.setVisibility(p0);
        NewServicesLandingPageActivityBinding newServicesLandingPageActivityBinding5 = this.IsEnabledMessageCompanion;
        if (newServicesLandingPageActivityBinding5 == null) {
            int i7 = ToggleMessageCompanion + 97;
            ToggleMessage = i7 % 128;
            if (i7 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            newServicesLandingPageActivityBinding2 = newServicesLandingPageActivityBinding5;
        }
        newServicesLandingPageActivityBinding2.IsEnabledMessage.IsEnabledMessageCompanion.setVisibility(p0);
    }

    @Override // br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageListener
    public final void IsEnabledMessage(String p0, LinkType p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 93;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p1, "");
            FlutterError(p1, p0);
            int i3 = 40 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p1, "");
            FlutterError(p1, p0);
        }
        int i4 = ToggleMessage + 123;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ToggleMessage(NewServicesTabLandingPageActivity newServicesTabLandingPageActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 123;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(newServicesTabLandingPageActivity, "");
        newServicesTabLandingPageActivity.ToggleMessage().ColorUtils(true);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 51;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void FlutterError(LinkType p0, String p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 47;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        try {
            int i4 = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
            if (i4 == 1) {
                if (Intrinsics.areEqual(ToggleMessage().IsEnabledMessageCompanion().getValue(), Boolean.TRUE)) {
                    ColorUtilsCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_bottom_sheet_drag_handle_description).substring(4, 5).codePointAt(0) - 1929088790, new Object[]{this, new Function0() { // from class: br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity$$ExternalSyntheticLambda0
                        private static int FlutterError = 0;
                        private static int IsEnabledMessage = 1;

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i5 = 2 % 2;
                            int i6 = IsEnabledMessage + 113;
                            FlutterError = i6 % 128;
                            int i7 = i6 % 2;
                            Unit unitColorUtilsCompanion = NewServicesTabLandingPageActivity.ColorUtilsCompanion(this.ColorUtilsCompanion);
                            int i8 = FlutterError + 115;
                            IsEnabledMessage = i8 % 128;
                            if (i8 % 2 == 0) {
                                int i9 = 69 / 0;
                            }
                            return unitColorUtilsCompanion;
                        }
                    }}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1079088689, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_action_mode_done).substring(1, 3).length() - 548253239, -1079088683);
                    return;
                }
                ToggleMessage().ColorUtils(false);
                return;
            }
            if (i4 == 2) {
                FlutterError();
                return;
            }
            if (i4 == 3) {
                startActivity(new Intent("android.intent.action.VIEW", Uri.parse(p1)));
                return;
            }
            int i5 = ToggleMessageCompanion + 99;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            if (i4 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            ToggleMessage().ColorUtils();
        } catch (Exception unused) {
            IsEnabledMessageCompanion((String) null);
        }
    }

    private final void ColorUtilsCompanion(Feedback p0, int p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ServicesFeedbackActivity.Companion companion = ServicesFeedbackActivity.IsEnabledMessage;
        startActivityForResult(ServicesFeedbackActivity.Companion.ColorUtils(this, p0, ColorUtils()), p1);
        int i4 = ToggleMessage + 67;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 52 / 0;
        }
    }

    private final void FlutterError() {
        int iIntValue;
        NewServicesTabLandingPageActivity newServicesTabLandingPageActivity;
        String strColorUtils;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 3;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Integer numIsEnabledMessage = IsEnabledMessage();
            if (numIsEnabledMessage != null) {
                int i3 = ToggleMessageCompanion + 67;
                ToggleMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    iIntValue = numIsEnabledMessage.intValue();
                    CancellationActivity.Companion companion_ = CancellationActivity.INSTANCE;
                    newServicesTabLandingPageActivity = this;
                    strColorUtils = ColorUtils();
                } else {
                    iIntValue = numIsEnabledMessage.intValue();
                    CancellationActivity.Companion companion_2 = CancellationActivity.INSTANCE;
                    newServicesTabLandingPageActivity = this;
                    strColorUtils = ColorUtils();
                }
                startActivityForResult(CancellationActivity.Companion.FlutterError(newServicesTabLandingPageActivity, iIntValue, strColorUtils), 101);
                return;
            }
            return;
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion(Survey p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 87;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            obj.hashCode();
            throw null;
        }
        Integer numIsEnabledMessage = IsEnabledMessage();
        if (numIsEnabledMessage != null) {
            int iIntValue = numIsEnabledMessage.intValue();
            SurveyActivity.Companion companion_ = SurveyActivity.INSTANCE;
            startActivityForResult(SurveyActivity.Companion.IsEnabledMessageCompanion(this, iIntValue, p0), 101);
        }
        int i3 = ToggleMessage + 105;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private final void ColorUtils(String p0) {
        int i = 2 % 2;
        String str = p0;
        Object obj = null;
        if (str != null) {
            int i2 = ToggleMessageCompanion + 83;
            ToggleMessage = i2 % 128;
            if (i2 % 2 == 0) {
                StringsKt.isBlank(str);
                obj.hashCode();
                throw null;
            }
            if (!StringsKt.isBlank(str)) {
                int i3 = ToggleMessageCompanion + 11;
                ToggleMessage = i3 % 128;
                try {
                    if (i3 % 2 != 0) {
                        DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(p0)), this);
                        return;
                    } else {
                        DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(p0)), this);
                        obj.hashCode();
                        throw null;
                    }
                } catch (Exception unused) {
                    IsEnabledMessageCompanion((String) null);
                    return;
                }
            }
        }
        IsEnabledMessageCompanion((String) null);
    }

    private final Integer IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 19;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (Integer) ((LiveData) NewServicesTabLandingPageViewModel.IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -566893871, 566893874, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{ToggleMessage()})).getValue();
        }
        int i3 = 78 / 0;
        return (Integer) ((LiveData) NewServicesTabLandingPageViewModel.IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -566893871, 566893874, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{ToggleMessage()})).getValue();
    }

    private final String ColorUtils() {
        ScreenState.Success success;
        int i = 2 % 2;
        ScreenState value = ToggleMessage().Messages_gKt().getValue();
        if (value instanceof ScreenState.Success) {
            success = (ScreenState.Success) value;
        } else {
            int i2 = ToggleMessageCompanion + 53;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            success = null;
        }
        if (success == null) {
            return null;
        }
        int i4 = ToggleMessage + 37;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        NewServicesTabLandingPageResponse newServicesTabLandingPageResponseColorUtils = success.ColorUtils();
        if (newServicesTabLandingPageResponseColorUtils == null) {
            return null;
        }
        int i6 = ToggleMessageCompanion + 93;
        ToggleMessage = i6 % 128;
        int i7 = i6 % 2;
        return newServicesTabLandingPageResponseColorUtils.getAnalyticsServiceName();
    }

    /* JADX INFO: renamed from: br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/view/landingPage/NewServicesTabLandingPageActivity$Companion;", "", "<init>", "()V", "SERVICE_TITLE", "", "SERVICE_ID", "ANALYTICS_ERROR", "REQUEST_SUCCESS_FEEDBACK_CODE", "", "REQUEST_ERROR_FEEDBACK_CODE", "ACTIVITY_TAG", "newInstance", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "serviceTitle", "serviceId", "tagAnalyticsError", "Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabAnalyticsItem;", "services_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static /* synthetic */ Intent ColorUtilsCompanion(Context context, String str, int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 61;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            Intent intentColorUtils = ColorUtils(context, str, i, null);
            if (i4 == 0) {
                int i5 = 60 / 0;
            }
            return intentColorUtils;
        }

        public static Intent ColorUtils(Context context, String str, int i, NewServicesTabAnalyticsItem newServicesTabAnalyticsItem) {
            int i2 = 2 % 2;
            Intrinsics.checkNotNullParameter(context, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intent intentPutExtra = new Intent(context, (Class<?>) NewServicesTabLandingPageActivity.class).putExtra("service_title_tag", str).putExtra("service_id_tag", i).putExtra("analytics_error_tag", newServicesTabAnalyticsItem);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i3 = IsEnabledMessage + 25;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return intentPutExtra;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        NewServicesTabLandingPageActivity newServicesTabLandingPageActivity = (NewServicesTabLandingPageActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 71;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
        ColorUtilsCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{newServicesTabLandingPageActivity, view}, iIsEnabledMessageCompanion2, 938504169, iIsEnabledMessageCompanion, -938504165);
        int i4 = ToggleMessage + 17;
        ToggleMessageCompanion = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        NewServicesTabLandingPageActivity newServicesTabLandingPageActivity = (NewServicesTabLandingPageActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 15;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            WakelockPlusApi(newServicesTabLandingPageActivity);
            Callback.onClick_exit();
            int i4 = ToggleMessage + 99;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return null;
            }
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        NewServicesTabLandingPageActivity newServicesTabLandingPageActivity = (NewServicesTabLandingPageActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 101;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ToggleMessageCompanion(newServicesTabLandingPageActivity);
                throw null;
            }
            ToggleMessageCompanion(newServicesTabLandingPageActivity);
            Callback.onClick_exit();
            int i4 = ToggleMessage + 109;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return null;
        } finally {
            Callback.onClick_exit();
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        NewServicesTabLandingPageActivity newServicesTabLandingPageActivity = (NewServicesTabLandingPageActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 19;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
        ColorUtilsCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{newServicesTabLandingPageActivity, view}, iIsEnabledMessageCompanion2, 923706083, iIsEnabledMessageCompanion, -923706080);
        int i4 = ToggleMessage + 81;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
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
    public final void onCreate(Bundle p0) {
        int iColorUtilsCompanion = zzhm.ColorUtilsCompanion();
        int iIsEnabledMessageCompanion = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
        ColorUtilsCompanion(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(16) + 666539876, (-1106719503) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.use_screen_lock_label).substring(0, 2).length(), new Object[]{this, p0}, iIsEnabledMessageCompanion, -1263794571, iColorUtilsCompanion, 1263794571);
    }

    private final void FlutterError(Function0<Unit> p0) {
        int length = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_action_mode_done).substring(1, 3).length() - 548253239;
        ColorUtilsCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_bottom_sheet_drag_handle_description).substring(4, 5).codePointAt(0) - 1929088790, new Object[]{this, p0}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1079088689, length, -1079088683);
    }

    private static final Unit IsEnabledMessageCompanion(NewServicesTabLandingPageActivity newServicesTabLandingPageActivity, ScreenState screenState) {
        Object[] objArr = {newServicesTabLandingPageActivity, screenState};
        int iIsEnabledMessageCompanion = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
        return (Unit) ColorUtilsCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), objArr, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -468953431, iIsEnabledMessageCompanion, 468953436);
    }

    private final void FlutterError(String p0) {
        int iColorUtilsCompanion = zzhm.ColorUtilsCompanion();
        int length = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.call_notification_ongoing_text).substring(7, 8).length() + 559672633;
        ColorUtilsCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), zzhm.ColorUtilsCompanion(), new Object[]{this, p0}, length, -1908904721, iColorUtilsCompanion, 1908904729);
    }

    private static /* synthetic */ void WakelockPlusApi(NewServicesTabLandingPageActivity newServicesTabLandingPageActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 79;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            Messages_gKt(newServicesTabLandingPageActivity);
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 35;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ToggleMessage(NewServicesTabLandingPageActivity newServicesTabLandingPageActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 105;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            WakelockPlusApiCompanion(newServicesTabLandingPageActivity);
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 91;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void Messages_gKt(NewServicesTabLandingPageActivity newServicesTabLandingPageActivity, View view) {
        int iIsEnabledMessageCompanion = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
        ColorUtilsCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{newServicesTabLandingPageActivity, view}, iIsEnabledMessageCompanion2, 938504169, iIsEnabledMessageCompanion, -938504165);
    }

    private static /* synthetic */ void IsEnabledMessage(NewServicesTabLandingPageActivity newServicesTabLandingPageActivity, View view) {
        int iIsEnabledMessageCompanion = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
        ColorUtilsCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{newServicesTabLandingPageActivity, view}, iIsEnabledMessageCompanion2, 923706083, iIsEnabledMessageCompanion, -923706080);
    }

    private final NewServicesTabLandingPageAdapter ColorUtilsCompanion() {
        Object[] objArr = {this};
        int iColorUtilsCompanion = zzhm.ColorUtilsCompanion();
        return (NewServicesTabLandingPageAdapter) ColorUtilsCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), zzhm.ColorUtilsCompanion(), objArr, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -85387153, iColorUtilsCompanion, 85387155);
    }

    private final void IsEnabledMessageCompanion(String p0, String p1, SomaXpFeedbackMessageView.State p2) {
        int i = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 439597146;
        ColorUtilsCompanion(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_ctrl_shortcut_label).substring(0, 5).codePointAt(0) - 225461496, zzhm.ColorUtilsCompanion(), new Object[]{this, p0, p1, p2}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1744140092, i, -1744140085);
    }

    public static /* synthetic */ void ColorUtils(NewServicesTabLandingPageActivity newServicesTabLandingPageActivity, View view) {
        int iIsEnabledMessageCompanion = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
        ColorUtilsCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{newServicesTabLandingPageActivity, view}, iIsEnabledMessageCompanion2, -494630512, iIsEnabledMessageCompanion, 494630521);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(NewServicesTabLandingPageActivity newServicesTabLandingPageActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 67;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(newServicesTabLandingPageActivity);
        int i4 = ToggleMessage + 49;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitToggleMessage;
    }

    public static /* synthetic */ void ColorUtilsCompanion(NewServicesTabLandingPageActivity newServicesTabLandingPageActivity, View view) {
        int iIsEnabledMessageCompanion = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
        ColorUtilsCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{newServicesTabLandingPageActivity, view}, iIsEnabledMessageCompanion2, 666699498, iIsEnabledMessageCompanion, -666699497);
    }

    public static /* synthetic */ void ColorUtils(NewServicesTabLandingPageActivity newServicesTabLandingPageActivity, boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 115;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ColorUtilsCompanion(newServicesTabLandingPageActivity, z);
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessageCompanion + 83;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(NewServicesTabLandingPageActivity newServicesTabLandingPageActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ToggleMessage(newServicesTabLandingPageActivity, view);
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessageCompanion + 69;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ NewServicesTabLandingPageAdapter IsEnabledMessageCompanion(NewServicesTabLandingPageActivity newServicesTabLandingPageActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        NewServicesTabLandingPageAdapter newServicesTabLandingPageAdapterColorUtils = ColorUtils(newServicesTabLandingPageActivity);
        if (i3 != 0) {
            int i4 = 43 / 0;
        }
        return newServicesTabLandingPageAdapterColorUtils;
    }

    public static /* synthetic */ void FlutterError(NewServicesTabLandingPageActivity newServicesTabLandingPageActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 37;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(newServicesTabLandingPageActivity, view);
        if (i3 != 0) {
            int i4 = 53 / 0;
        }
        int i5 = ToggleMessage + 111;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ Unit FlutterError(NewServicesTabLandingPageActivity newServicesTabLandingPageActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(newServicesTabLandingPageActivity);
        if (i3 != 0) {
            int i4 = 76 / 0;
        }
        int i5 = ToggleMessage + 71;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(NewServicesTabLandingPageActivity newServicesTabLandingPageActivity, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(newServicesTabLandingPageActivity, str);
        int i4 = ToggleMessage + 71;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessage(NewServicesTabLandingPageActivity newServicesTabLandingPageActivity, ScreenState screenState) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
        Unit unit = (Unit) ColorUtilsCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{newServicesTabLandingPageActivity, screenState}, iIsEnabledMessageCompanion2, -468953431, iIsEnabledMessageCompanion, 468953436);
        int i4 = ToggleMessage + 117;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 77 / 0;
        }
        return unit;
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        static {
            int[] iArr = new int[LinkType.values().length];
            try {
                iArr[LinkType.ACCEPTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LinkType.CANCEL.ordinal()] = 2;
                int i = FlutterError + 41;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LinkType.LINK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LinkType.FORM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = FlutterError + 101;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 46 / 0;
            }
        }
    }

    public static /* synthetic */ Unit FlutterError(NewServicesTabLandingPageActivity newServicesTabLandingPageActivity, AcceptanceState acceptanceState) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 119;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(newServicesTabLandingPageActivity, acceptanceState);
        int i4 = ToggleMessage + 75;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 97 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessage(NewServicesTabLandingPageActivity newServicesTabLandingPageActivity, Boolean bool) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 59;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(newServicesTabLandingPageActivity, bool);
        int i4 = ToggleMessage + 105;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }
}
