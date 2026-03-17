package br.com.xpinc.stock.services.feedback.presentation.view;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import br.com.xpinc.stock.commons.extensions.ActivityExtensionsKt;
import br.com.xpinc.stock.services.R;
import br.com.xpinc.stock.services.databinding.ServicesFeedbackActivityBinding;
import br.com.xpinc.stock.services.feedback.domain.model.Feedback;
import br.com.xpinc.stock.services.feedback.domain.model.FeedbackType;
import br.com.xpinc.stock.services.feedback.domain.model.Link;
import br.com.xpinc.stock.services.feedback.presentation.viewmodel.FeedbackAction;
import br.com.xpinc.stock.services.feedback.presentation.viewmodel.FeedbackViewModel;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator;
import com.google.firebase.dynamiclinks.DynamicLink;
import com.xpinc.soma.buttons.SomaButton;
import io.flutter.plugins.webviewflutter.PigeonApiWebResourceError;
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

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0011H\u0002J\u0012\u0010\u0015\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\u0018\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0012\u0010\u001d\u001a\u00020\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002J\u0010\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u001fH\u0002J\u0014\u0010\"\u001a\u00020\u00112\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006%"}, d2 = {"Lbr/com/xpinc/stock/services/feedback/presentation/view/ServicesFeedbackActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "binding", "Lbr/com/xpinc/stock/services/databinding/ServicesFeedbackActivityBinding;", "viewModel", "Lbr/com/xpinc/stock/services/feedback/presentation/viewmodel/FeedbackViewModel;", "getViewModel", "()Lbr/com/xpinc/stock/services/feedback/presentation/viewmodel/FeedbackViewModel;", "viewModel$delegate", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "onOptionsItemSelected", "", "item", "Landroid/view/MenuItem;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "setupObservers", "bindLink", DynamicLink.Builder.KEY_LINK, "Lbr/com/xpinc/stock/services/feedback/domain/model/Link;", "bindFeedback", "feedback", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "state", "Lbr/com/xpinc/mobile/soma/feedbackmessage/SomaXpFeedbackMessageView$State;", "bindCloseButton", "titleButton", "", "navigateLink", "url", "showErrorAlert", "message", "Companion", "services_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ServicesFeedbackActivity extends BaseMvvmActivity {
    static final /* synthetic */ KProperty<Object>[] FlutterError = {Reflection.property1(new PropertyReference1Impl(ServicesFeedbackActivity.class, "viewModel", "getViewModel()Lbr/com/xpinc/stock/services/feedback/presentation/viewmodel/FeedbackViewModel;", 0))};
    public static final Companion IsEnabledMessage = new Companion(null);
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion = 1;
    private ServicesFeedbackActivityBinding ColorUtils;
    private final ViewModelDelegate ColorUtilsCompanion;

    public static /* synthetic */ Object IsEnabledMessage(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i4 | i3;
        int i8 = ~((~i3) | i4);
        int i9 = ~i4;
        int i10 = i8 | (~(i9 | i | i3));
        int i11 = (~(i3 | i9)) | i;
        int i12 = i4 + i + i6 + (2127773517 * i5) + (1026174006 * i2);
        int i13 = i12 * i12;
        int i14 = (i4 * (-484454144)) + 743702528 + ((-484454144) * i) + (i7 * (-1605095679)) + (1605095679 * i10) + ((-1605095679) * i11) + ((-2089549824) * i6) + (367263744 * i5) + ((-1434976256) * i2) + (1105526784 * i13);
        int i15 = (i4 * 21308160) + 1622758390 + (i * 21308160) + (i7 * 947) + (i10 * (-947)) + (i11 * 947) + (i6 * 21309107) + (i5 * 1708896471) + (i2 * 664464834) + (i13 * 287244288);
        int i16 = i14 + (i15 * i15 * 966983680);
        return i16 != 1 ? i16 != 2 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
    }

    public ServicesFeedbackActivity() {
        final ServicesFeedbackActivity servicesFeedbackActivity = this;
        this.ColorUtilsCompanion = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(FeedbackViewModel.class), servicesFeedbackActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity$special$$inlined$appViewModel$1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = FlutterError + 77;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = servicesFeedbackActivity.getVmFactory();
                int i4 = IsEnabledMessageCompanion + 113;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 88 / 0;
                }
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 53;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessage = IsEnabledMessage();
                int i4 = IsEnabledMessageCompanion + 45;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryIsEnabledMessage;
            }
        });
    }

    static {
        int i = ToggleMessageCompanion + 25;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    private FeedbackViewModel FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FeedbackViewModel feedbackViewModel = (FeedbackViewModel) this.ColorUtilsCompanion.FlutterError(this, FlutterError[0]);
        int i4 = WakelockPlusApi + 67;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return feedbackViewModel;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(item, "");
            item.getItemId();
            throw null;
        }
        Intrinsics.checkNotNullParameter(item, "");
        if (item.getItemId() == 16908332) {
            onBackPressed();
        }
        int i3 = IsEnabledMessageCompanion + 31;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 52 / 0;
        }
        return true;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle savedInstanceState) {
        int i = 2 % 2;
        super.onCreate(savedInstanceState);
        setResult(-1, new Intent());
        ServicesFeedbackActivityBinding servicesFeedbackActivityBindingColorUtilsCompanion = ServicesFeedbackActivityBinding.ColorUtilsCompanion(getLayoutInflater());
        this.ColorUtils = servicesFeedbackActivityBindingColorUtilsCompanion;
        if (servicesFeedbackActivityBindingColorUtilsCompanion == null) {
            int i2 = IsEnabledMessageCompanion + 15;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = 98 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            int i4 = WakelockPlusApi + 15;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            servicesFeedbackActivityBindingColorUtilsCompanion = null;
        }
        setContentView(servicesFeedbackActivityBindingColorUtilsCompanion.IsEnabledMessage());
        IsEnabledMessageCompanion();
        ActivityExtensionsKt.IsEnabledMessageCompanion(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), -1271219204, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{this}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 1271219204);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0050 A[PHI: r1
      0x0050: PHI (r1v9 int) = (r1v8 int), (r1v14 int) binds: [B:8:0x004e, B:5:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtils(br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity r4, br.com.xpinc.stock.services.feedback.domain.model.Feedback r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity.IsEnabledMessageCompanion
            int r1 = r1 + 37
            int r2 = r1 % 128
            br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity.WakelockPlusApi = r2
            int r1 = r1 % r0
            r2 = 1
            java.lang.String r3 = ""
            if (r1 != 0) goto L31
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            java.lang.String r1 = r5.getTitleButton()
            r4.ColorUtils(r1)
            br.com.xpinc.stock.services.feedback.domain.model.Link r1 = r5.getLink()
            r4.IsEnabledMessage(r1)
            br.com.xpinc.stock.services.feedback.domain.model.FeedbackType r1 = r5.getType()
            int[] r3 = br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r3[r1]
            if (r1 == r2) goto L7c
            goto L50
        L31:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            java.lang.String r1 = r5.getTitleButton()
            r4.ColorUtils(r1)
            br.com.xpinc.stock.services.feedback.domain.model.Link r1 = r5.getLink()
            r4.IsEnabledMessage(r1)
            br.com.xpinc.stock.services.feedback.domain.model.FeedbackType r1 = r5.getType()
            int[] r3 = br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r3[r1]
            if (r1 == r2) goto L7c
        L50:
            if (r1 == r0) goto L73
            int r2 = br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity.WakelockPlusApi
            int r2 = r2 + 111
            int r3 = r2 % 128
            br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L61
            r0 = 5
            if (r1 != r0) goto L6d
            goto L64
        L61:
            r0 = 3
            if (r1 != r0) goto L6d
        L64:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView$State r0 = br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView.State.ColorUtilsCompanion
            r4.IsEnabledMessageCompanion(r5, r0)
            goto L84
        L6d:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L73:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView$State r0 = br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView.State.WakelockPlusApiCodec
            r4.IsEnabledMessageCompanion(r5, r0)
            goto L84
        L7c:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView$State r0 = br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView.State.ToggleMessage
            r4.IsEnabledMessageCompanion(r5, r0)
        L84:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity.ColorUtils(br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity, br.com.xpinc.stock.services.feedback.domain.model.Feedback):kotlin.Unit");
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ServicesFeedbackActivity servicesFeedbackActivity = this;
        FlutterError().ColorUtilsCompanion().observe(servicesFeedbackActivity, new ServicesFeedbackActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 97;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    return (Unit) ServicesFeedbackActivity.IsEnabledMessage(new Object[]{this.IsEnabledMessageCompanion, (Feedback) obj}, 503367776, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), -503367775, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        FlutterError().IsEnabledMessage().observe(servicesFeedbackActivity, new ServicesFeedbackActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 117;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = ServicesFeedbackActivity.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (FeedbackAction) obj);
                int i5 = ColorUtilsCompanion + 69;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        }));
        int i2 = IsEnabledMessageCompanion + 5;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(ServicesFeedbackActivity servicesFeedbackActivity, FeedbackAction feedbackAction) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 85;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(servicesFeedbackActivity, "");
            boolean z = feedbackAction instanceof FeedbackAction.ShowErrorSnackAlert;
            throw null;
        }
        Intrinsics.checkNotNullParameter(servicesFeedbackActivity, "");
        if (feedbackAction instanceof FeedbackAction.ShowErrorSnackAlert) {
            servicesFeedbackActivity.IsEnabledMessageCompanion(servicesFeedbackActivity.getString(R.string.ColorUtils));
        } else if (!(!(feedbackAction instanceof FeedbackAction.Close))) {
            int i3 = WakelockPlusApi + 9;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                servicesFeedbackActivity.finish();
                obj.hashCode();
                throw null;
            }
            servicesFeedbackActivity.finish();
        } else {
            if (!(feedbackAction instanceof FeedbackAction.NavigateLink)) {
                throw new NoWhenBranchMatchedException();
            }
            int i4 = IsEnabledMessageCompanion + 53;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            servicesFeedbackActivity.ColorUtilsCompanion(((FeedbackAction.NavigateLink) feedbackAction).IsEnabledMessage());
        }
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessage(final Link link) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 85;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ServicesFeedbackActivityBinding servicesFeedbackActivityBinding = null;
        if (link == null) {
            ServicesFeedbackActivityBinding servicesFeedbackActivityBinding2 = this.ColorUtils;
            if (servicesFeedbackActivityBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                servicesFeedbackActivityBinding2 = null;
            }
            servicesFeedbackActivityBinding2.ColorUtilsCompanion.setVisibility(8);
            int i5 = IsEnabledMessageCompanion + 115;
            WakelockPlusApi = i5 % 128;
            if (i5 % 2 != 0) {
                return;
            }
            servicesFeedbackActivityBinding.hashCode();
            throw null;
        }
        ServicesFeedbackActivityBinding servicesFeedbackActivityBinding3 = this.ColorUtils;
        if (servicesFeedbackActivityBinding3 == null) {
            int i6 = i2 + 21;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                servicesFeedbackActivityBinding.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            servicesFeedbackActivityBinding3 = null;
        }
        servicesFeedbackActivityBinding3.ColorUtilsCompanion.setVisibility(0);
        ServicesFeedbackActivityBinding servicesFeedbackActivityBinding4 = this.ColorUtils;
        if (servicesFeedbackActivityBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            servicesFeedbackActivityBinding4 = null;
        }
        servicesFeedbackActivityBinding4.ColorUtilsCompanion.setText(link.getText());
        ServicesFeedbackActivityBinding servicesFeedbackActivityBinding5 = this.ColorUtils;
        if (servicesFeedbackActivityBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            servicesFeedbackActivityBinding = servicesFeedbackActivityBinding5;
        }
        servicesFeedbackActivityBinding.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessage + 21;
                ColorUtils = i8 % 128;
                if (i8 % 2 != 0) {
                    ServicesFeedbackActivity.IsEnabledMessage(new Object[]{this.ColorUtilsCompanion, link, view}, 479278957, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), -479278957, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                    return;
                }
                ServicesFeedbackActivity.IsEnabledMessage(new Object[]{this.ColorUtilsCompanion, link, view}, 479278957, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), -479278957, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                int i9 = 29 / 0;
            }
        });
    }

    private static final void IsEnabledMessageCompanion(ServicesFeedbackActivity servicesFeedbackActivity, Link link) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(servicesFeedbackActivity, "");
            servicesFeedbackActivity.FlutterError().ColorUtilsCompanion(link.getText());
            throw null;
        }
        Intrinsics.checkNotNullParameter(servicesFeedbackActivity, "");
        servicesFeedbackActivity.FlutterError().ColorUtilsCompanion(link.getText());
        int i3 = WakelockPlusApi + 75;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void IsEnabledMessageCompanion(Feedback feedback, SomaXpFeedbackMessageView.State state) {
        int i = 2 % 2;
        ServicesFeedbackActivityBinding servicesFeedbackActivityBinding = this.ColorUtils;
        ServicesFeedbackActivityBinding servicesFeedbackActivityBinding2 = null;
        if (servicesFeedbackActivityBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = WakelockPlusApi + 101;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            servicesFeedbackActivityBinding = null;
        }
        servicesFeedbackActivityBinding.IsEnabledMessageCompanion.setFeedbackMessageState(state);
        ServicesFeedbackActivityBinding servicesFeedbackActivityBinding3 = this.ColorUtils;
        if (servicesFeedbackActivityBinding3 == null) {
            int i4 = WakelockPlusApi + 47;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            servicesFeedbackActivityBinding3 = null;
        }
        servicesFeedbackActivityBinding3.IsEnabledMessageCompanion.setFeedbackMessageTitle(feedback.getTitle());
        ServicesFeedbackActivityBinding servicesFeedbackActivityBinding4 = this.ColorUtils;
        if (servicesFeedbackActivityBinding4 == null) {
            int i6 = IsEnabledMessageCompanion + 61;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            servicesFeedbackActivityBinding2 = servicesFeedbackActivityBinding4;
        }
        servicesFeedbackActivityBinding2.IsEnabledMessageCompanion.setFeedbackMessageSubtitle(feedback.getDescription());
    }

    private final void ColorUtils(String str) {
        int i = 2 % 2;
        ServicesFeedbackActivityBinding servicesFeedbackActivityBinding = this.ColorUtils;
        ServicesFeedbackActivityBinding servicesFeedbackActivityBinding2 = null;
        if (servicesFeedbackActivityBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = IsEnabledMessageCompanion + 27;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            servicesFeedbackActivityBinding = null;
        }
        SomaButton somaButton = servicesFeedbackActivityBinding.FlutterError;
        if (str == null) {
            str = getString(R.string.ColorUtilsCompanion);
            Intrinsics.checkNotNullExpressionValue(str, "");
            int i4 = WakelockPlusApi + 67;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        somaButton.setText(str);
        ServicesFeedbackActivityBinding servicesFeedbackActivityBinding3 = this.ColorUtils;
        if (servicesFeedbackActivityBinding3 == null) {
            int i6 = WakelockPlusApi + 77;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i7 != 0) {
                throw null;
            }
        } else {
            servicesFeedbackActivityBinding2 = servicesFeedbackActivityBinding3;
        }
        servicesFeedbackActivityBinding2.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = 2 % 2;
                int i9 = ColorUtils + 89;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
                ServicesFeedbackActivity.IsEnabledMessage(new Object[]{this.IsEnabledMessage, view}, 82734742, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), -82734740, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                int i11 = ColorUtilsCompanion + 47;
                ColorUtils = i11 % 128;
                int i12 = i11 % 2;
            }
        });
    }

    private static final void FlutterError(ServicesFeedbackActivity servicesFeedbackActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(servicesFeedbackActivity, "");
            servicesFeedbackActivity.FlutterError().FlutterError();
        } else {
            Intrinsics.checkNotNullParameter(servicesFeedbackActivity, "");
            servicesFeedbackActivity.FlutterError().FlutterError();
            int i3 = 37 / 0;
        }
    }

    private final void ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        try {
            if (i2 % 2 == 0) {
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "");
                DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(uri), this);
                finish();
                int i3 = WakelockPlusApi + 93;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
            Uri uri2 = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri2, "");
            DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(uri2), this);
            finish();
            obj.hashCode();
            throw null;
        } catch (Exception unused) {
            IsEnabledMessage(this);
        }
    }

    private static /* synthetic */ void IsEnabledMessage(ServicesFeedbackActivity servicesFeedbackActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        servicesFeedbackActivity.IsEnabledMessageCompanion((String) null);
        if (i3 != 0) {
            int i4 = 32 / 0;
        }
        int i5 = WakelockPlusApi + 57;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessageCompanion(java.lang.String r12) {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity.IsEnabledMessageCompanion
            int r1 = r1 + 1
            int r2 = r1 % 128
            br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            com.xpinc.soma.alerts.SomaAlert$Companion r1 = com.xpinc.soma.alerts.SomaAlert.INSTANCE
            r1 = 71
            int r1 = r1 / 0
            if (r12 != 0) goto L2f
            goto L1b
        L17:
            com.xpinc.soma.alerts.SomaAlert$Companion r1 = com.xpinc.soma.alerts.SomaAlert.INSTANCE
            if (r12 != 0) goto L2f
        L1b:
            int r12 = br.com.xpinc.stock.services.R.string.IsEnabledMessage
            java.lang.String r12 = r11.getString(r12)
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r1)
            int r1 = br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity.WakelockPlusApi
            int r1 = r1 + 81
            int r2 = r1 % 128
            br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
        L2f:
            r4 = r12
            com.xpinc.soma.alerts.SomaAlert$Gravity$Type r6 = com.xpinc.soma.alerts.SomaAlert.Gravity.Type.ColorUtils
            com.xpinc.soma.alerts.SomaAlert$Mode$Type r5 = com.xpinc.soma.alerts.SomaAlert.Mode.Type.ColorUtilsCompanion
            r2 = r11
            android.app.Activity r2 = (android.app.Activity) r2
            r3 = 0
            r7 = 4000(0xfa0, double:1.9763E-320)
            r9 = 0
            r10 = 66
            com.xpinc.soma.alerts.SomaAlert r12 = com.xpinc.soma.alerts.SomaAlert.Companion.IsEnabledMessage(r2, r3, r4, r5, r6, r7, r9, r10)
            r12.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.feedback.presentation.view.ServicesFeedbackActivity.IsEnabledMessageCompanion(java.lang.String):void");
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/services/feedback/presentation/view/ServicesFeedbackActivity$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "p1", "", "p2", "Landroid/content/Intent;", "ColorUtils", "(Landroid/content/Context;Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;Ljava/lang/String;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        public static Intent ColorUtils(Context p0, Feedback p1, String p2) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intentPutExtra = new Intent(p0, (Class<?>) ServicesFeedbackActivity.class).putExtra("service_feedback_key", p1).putExtra("service_analytics_service_name_key", p2);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i2 = ColorUtils + 37;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return intentPutExtra;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        ServicesFeedbackActivity servicesFeedbackActivity = (ServicesFeedbackActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(servicesFeedbackActivity, view);
        int i4 = WakelockPlusApi + 59;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        ServicesFeedbackActivity servicesFeedbackActivity = (ServicesFeedbackActivity) objArr[0];
        Feedback feedback = (Feedback) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(servicesFeedbackActivity, feedback);
        if (i3 != 0) {
            int i4 = 57 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 33;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return unitColorUtils;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        ServicesFeedbackActivity servicesFeedbackActivity = (ServicesFeedbackActivity) objArr[0];
        Link link = (Link) objArr[1];
        View view = (View) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(servicesFeedbackActivity, link, view);
        int i4 = WakelockPlusApi + 95;
        IsEnabledMessageCompanion = i4 % 128;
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

    private static /* synthetic */ void ColorUtils(ServicesFeedbackActivity servicesFeedbackActivity, Link link, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(servicesFeedbackActivity, link);
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 81;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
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

    private static /* synthetic */ void IsEnabledMessageCompanion(ServicesFeedbackActivity servicesFeedbackActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(servicesFeedbackActivity);
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 113;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(ServicesFeedbackActivity servicesFeedbackActivity, Feedback feedback) {
        return (Unit) IsEnabledMessage(new Object[]{servicesFeedbackActivity, feedback}, 503367776, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), -503367775, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        static {
            int[] iArr = new int[FeedbackType.values().length];
            try {
                iArr[FeedbackType.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FeedbackType.SUITABILITY_ERROR.ordinal()] = 2;
                int i = ColorUtilsCompanion + 37;
                FlutterError = i % 128;
                if (i % 2 == 0) {
                    int i2 = 4 % 4;
                } else {
                    int i3 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FeedbackType.ERROR.ordinal()] = 3;
                int i4 = ColorUtilsCompanion + 75;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 2 % 2;
                }
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(ServicesFeedbackActivity servicesFeedbackActivity, FeedbackAction feedbackAction) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(servicesFeedbackActivity, feedbackAction);
        int i4 = IsEnabledMessageCompanion + 69;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }
}
