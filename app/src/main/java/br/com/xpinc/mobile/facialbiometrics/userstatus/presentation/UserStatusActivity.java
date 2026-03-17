package br.com.xpinc.mobile.facialbiometrics.userstatus.presentation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.view.ViewModelLazy;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.viewmodel.CreationExtras;
import br.com.rico.mobile.R;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK;
import br.com.xpinc.mobile.facialbiometrics.configuration.mapper.FacialBiometricsResultMapperKt;
import br.com.xpinc.mobile.facialbiometrics.databinding.ActivityUserStatusBinding;
import br.com.xpinc.mobile.facialbiometrics.di.FacialServiceLocator;
import br.com.xpinc.mobile.facialbiometrics.di.FacialServiceLocatorIdentifier;
import br.com.xpinc.mobile.facialbiometrics.shared.enums.FacialBiometricsUserStatusEnum;
import br.com.xpinc.mobile.facialbiometrics.userstatus.viewmodel.UserStatusViewModel;
import br.com.xpinc.riskgenius.geniusenable.BuildConfig;
import br.com.xpinc.stock.exchange.data.ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda2;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.toolbar.SomaToolbar;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003R\u001b\u0010\u0012\u001a\u00020\r8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u00138CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0010\u001a\u00020\u00168CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u000e\u001a\u00020\u00198\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0014\u0010\u001a"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/userstatus/presentation/UserStatusActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "onResume", "IsEnabledMessageCompanion", "ToggleMessage", "Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;", "ColorUtilsCompanion", "Lkotlin/Lazy;", "FlutterError", "()Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/facialbiometrics/userstatus/presentation/UserStatusAnalytics;", "ColorUtils", "()Lbr/com/xpinc/mobile/facialbiometrics/userstatus/presentation/UserStatusAnalytics;", "Lbr/com/xpinc/mobile/facialbiometrics/userstatus/viewmodel/UserStatusViewModel;", "Messages_gKt", "()Lbr/com/xpinc/mobile/facialbiometrics/userstatus/viewmodel/UserStatusViewModel;", "Lbr/com/xpinc/mobile/facialbiometrics/databinding/ActivityUserStatusBinding;", "Lbr/com/xpinc/mobile/facialbiometrics/databinding/ActivityUserStatusBinding;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UserStatusActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private ActivityUserStatusBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.userstatus.presentation.UserStatusActivity$$ExternalSyntheticLambda2
        private static int ColorUtils = 1;
        private static int FlutterError;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 19;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnumColorUtilsCompanion = UserStatusActivity.ColorUtilsCompanion(this.ColorUtilsCompanion);
            int i4 = ColorUtils + 23;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return facialBiometricsUserStatusEnumColorUtilsCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    });

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.userstatus.presentation.UserStatusActivity$$ExternalSyntheticLambda3
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 51;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            UserStatusAnalytics userStatusAnalyticsColorUtilsCompanion = UserStatusActivity.ColorUtilsCompanion();
            int i4 = IsEnabledMessageCompanion + 53;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 18 / 0;
            }
            return userStatusAnalyticsColorUtilsCompanion;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy FlutterError;

    public static /* synthetic */ Object IsEnabledMessage(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~((~i2) | i5 | i6);
        int i8 = ~((~i5) | i2);
        int i9 = ~i6;
        int i10 = i8 | (~(i9 | i2));
        int i11 = ~(i9 | i5);
        int i12 = i2 + i5 + i4 + ((-1568348280) * i3) + (1617068012 * i);
        int i13 = i12 * i12;
        int i14 = (((-430874860) * i2) - 739508224) + (1544986862 * i5) + (i7 * 987930861) + ((-987930861) * i10) + (987930861 * i11) + (557056000 * i4) + ((-1885339648) * i3) + (1743781888 * i) + (858456064 * i13);
        int i15 = (i2 * (-973781596)) + 539565670 + (i5 * (-973779706)) + (i7 * 945) + (i10 * (-945)) + (i11 * 945) + (i4 * (-973780651)) + (i3 * 424585256) + (i * 537576796) + (i13 * 1078394880);
        int i16 = i14 + (i15 * i15 * 192741376);
        if (i16 == 1) {
            UserStatusActivity userStatusActivity = (UserStatusActivity) objArr[0];
            int i17 = 2 % 2;
            int i18 = WakelockPlusApi + 59;
            IsEnabledMessage = i18 % 128;
            int i19 = i18 % 2;
            super.onBackPressed();
            userStatusActivity.IsEnabledMessageCompanion();
            int i20 = WakelockPlusApi + 47;
            IsEnabledMessage = i20 % 128;
            int i21 = i20 % 2;
            return null;
        }
        if (i16 == 2) {
            return ColorUtils(objArr);
        }
        if (i16 != 3) {
            return FlutterError(objArr);
        }
        int i22 = 2 % 2;
        int i23 = WakelockPlusApi + 3;
        IsEnabledMessage = i23 % 128;
        int i24 = i23 % 2;
        UserStatusAnalytics userStatusAnalyticsIsEnabledMessage = IsEnabledMessage();
        int i25 = WakelockPlusApi + 13;
        IsEnabledMessage = i25 % 128;
        int i26 = i25 % 2;
        return userStatusAnalyticsIsEnabledMessage;
    }

    public UserStatusActivity() {
        final UserStatusActivity userStatusActivity = this;
        this.FlutterError = new ViewModelLazy(Reflection.getOrCreateKotlinClass(UserStatusViewModel.class), new Function0<ViewModelStore>() { // from class: br.com.xpinc.mobile.facialbiometrics.userstatus.presentation.UserStatusActivity$special$$inlined$viewModels$default$2
            private static int $ColorUtils = 1;
            private static int $IsEnabledMessage;

            public final ViewModelStore IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = $IsEnabledMessage + 87;
                $ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                ViewModelStore store = userStatusActivity.getStore();
                Intrinsics.checkNotNullExpressionValue(store, "");
                int i4 = $ColorUtils + 95;
                $IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 91 / 0;
                }
                return store;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelStore invoke() {
                int i = 2 % 2;
                int i2 = $IsEnabledMessage + 41;
                $ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    return IsEnabledMessage();
                }
                IsEnabledMessage();
                throw null;
            }

            {
                super(0);
            }
        }, new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.userstatus.presentation.UserStatusActivity$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 93;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryFlutterError = UserStatusActivity.FlutterError(this.IsEnabledMessage);
                if (i3 == 0) {
                    int i4 = 3 / 0;
                }
                return factoryFlutterError;
            }
        }, new Function0<CreationExtras>() { // from class: br.com.xpinc.mobile.facialbiometrics.userstatus.presentation.UserStatusActivity$special$$inlined$viewModels$default$3
            private static int $FlutterError = 1;
            private static int $IsEnabledMessageCompanion;
            final /* synthetic */ Function0 $ColorUtilsCompanion = null;

            public final CreationExtras IsEnabledMessageCompanion() {
                int i = 2 % 2;
                Function0 function0 = this.$ColorUtilsCompanion;
                if (function0 != null) {
                    int i2 = $FlutterError + 91;
                    $IsEnabledMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    CreationExtras creationExtras = (CreationExtras) function0.invoke();
                    if (creationExtras != null) {
                        return creationExtras;
                    }
                }
                CreationExtras defaultViewModelCreationExtras = userStatusActivity.getDefaultViewModelCreationExtras();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "");
                int i4 = $FlutterError + 45;
                $IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return defaultViewModelCreationExtras;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ CreationExtras invoke() {
                int i = 2 % 2;
                int i2 = $IsEnabledMessageCompanion + 105;
                $FlutterError = i2 % 128;
                int i3 = i2 % 2;
                CreationExtras creationExtrasIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i4 = $IsEnabledMessageCompanion + 71;
                $FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return creationExtrasIsEnabledMessageCompanion;
            }

            {
                super(0);
            }
        });
    }

    private final FacialBiometricsUserStatusEnum FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum = (FacialBiometricsUserStatusEnum) this.IsEnabledMessage.getValue();
        int i3 = WakelockPlusApi + 75;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return facialBiometricsUserStatusEnum;
    }

    private static final FacialBiometricsUserStatusEnum ColorUtils(UserStatusActivity userStatusActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(userStatusActivity, "");
            Serializable serializableExtra = userStatusActivity.getIntent().getSerializableExtra("BUNDLE_USER_STATUS");
            Intrinsics.checkNotNull(serializableExtra, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(userStatusActivity, "");
        Serializable serializableExtra2 = userStatusActivity.getIntent().getSerializableExtra("BUNDLE_USER_STATUS");
        Intrinsics.checkNotNull(serializableExtra2, "");
        FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum = (FacialBiometricsUserStatusEnum) serializableExtra2;
        int i3 = WakelockPlusApi + 49;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return facialBiometricsUserStatusEnum;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        UserStatusActivity userStatusActivity = (UserStatusActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        UserStatusAnalytics userStatusAnalytics = (UserStatusAnalytics) userStatusActivity.ColorUtils.getValue();
        int i4 = IsEnabledMessage + 97;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 75 / 0;
        }
        return userStatusAnalytics;
    }

    private final UserStatusViewModel Messages_gKt() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        UserStatusViewModel userStatusViewModel = (UserStatusViewModel) this.FlutterError.getValue();
        int i3 = IsEnabledMessage + 15;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return userStatusViewModel;
    }

    private static final ViewModelProvider.Factory WakelockPlusApi(UserStatusActivity userStatusActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(userStatusActivity, "");
        int iIsEnabledMessage = BuildConfig.IsEnabledMessage();
        UserStatusViewModel.Factory factory = new UserStatusViewModel.Factory(userStatusActivity.FlutterError(), (UserStatusAnalytics) IsEnabledMessage(BuildConfig.IsEnabledMessage(), new Object[]{userStatusActivity}, -808919778, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 78242445, (-1532046324) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.call_notification_answer_action).substring(0, 1).codePointAt(0), 808919780, iIsEnabledMessage));
        int i2 = IsEnabledMessage + 1;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return factory;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        ActivityUserStatusBinding activityUserStatusBinding = (ActivityUserStatusBinding) DataBindingUtil.setContentView(this, br.com.xpinc.mobile.facialbiometrics.R.layout.IsEnabledMessageCompanion);
        activityUserStatusBinding.FlutterError(Messages_gKt());
        activityUserStatusBinding.setLifecycleOwner(this);
        this.ColorUtilsCompanion = activityUserStatusBinding;
        ToggleMessage();
        int i4 = WakelockPlusApi + 59;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            super.onResume();
            Messages_gKt().IsEnabledMessageCompanion();
        } else {
            super.onResume();
            Messages_gKt().IsEnabledMessageCompanion();
            throw null;
        }
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        setResult(-1, getIntent().putExtra("BUNDLE_FACIAL_BIOMETRICS_RESULT", FacialBiometricsResultMapperKt.FlutterError(FlutterError())));
        finish();
        int i4 = WakelockPlusApi + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void IsEnabledMessageCompanion(UserStatusActivity userStatusActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(userStatusActivity, "");
            userStatusActivity.onBackPressed();
            throw null;
        }
        Intrinsics.checkNotNullParameter(userStatusActivity, "");
        userStatusActivity.onBackPressed();
        int i3 = IsEnabledMessage + 117;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ActivityUserStatusBinding activityUserStatusBinding = this.ColorUtilsCompanion;
        ActivityUserStatusBinding activityUserStatusBinding2 = null;
        if (activityUserStatusBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApi + 61;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            activityUserStatusBinding = null;
        }
        SomaToolbar somaToolbar = activityUserStatusBinding.CoroutineDebuggingKt;
        somaToolbar.setTitle(getString(br.com.xpinc.mobile.facialbiometrics.R.string.ColorUtils));
        somaToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.facialbiometrics.userstatus.presentation.UserStatusActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = FlutterError + 57;
                ColorUtils = i7 % 128;
                Object obj = null;
                if (i7 % 2 != 0) {
                    UserStatusActivity.ColorUtils(this.IsEnabledMessageCompanion, view);
                    throw null;
                }
                UserStatusActivity.ColorUtils(this.IsEnabledMessageCompanion, view);
                int i8 = FlutterError + 35;
                ColorUtils = i8 % 128;
                if (i8 % 2 == 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
        });
        ActivityUserStatusBinding activityUserStatusBinding3 = this.ColorUtilsCompanion;
        if (activityUserStatusBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = IsEnabledMessage + 51;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
        } else {
            activityUserStatusBinding2 = activityUserStatusBinding3;
        }
        activityUserStatusBinding2.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.facialbiometrics.userstatus.presentation.UserStatusActivity$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessageCompanion + 1;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                UserStatusActivity.IsEnabledMessageCompanion(this.ColorUtilsCompanion, view);
                int i11 = IsEnabledMessage + 7;
                IsEnabledMessageCompanion = i11 % 128;
                if (i11 % 2 == 0) {
                    int i12 = 6 / 0;
                }
            }
        });
    }

    private static final void IsEnabledMessage(UserStatusActivity userStatusActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(userStatusActivity, "");
        Intent intent = new Intent("android.intent.action.SENDTO");
        String string = userStatusActivity.getResources().getString(br.com.xpinc.mobile.facialbiometrics.R.string.IsEnabledMessage);
        StringBuilder sb = new StringBuilder("mailto:");
        sb.append(string);
        intent.setData(Uri.parse(sb.toString()));
        userStatusActivity.startActivity(intent);
        int i2 = WakelockPlusApi + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: br.com.xpinc.mobile.facialbiometrics.userstatus.presentation.UserStatusActivity$Companion_, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/userstatus/presentation/UserStatusActivity$Companion_;", "", "<init>", "()V", "Landroid/app/Activity;", "p0", "Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;", "p1", "Landroid/content/Intent;", "FlutterError", "(Landroid/app/Activity;Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        private Companion() {
        }

        public static Intent FlutterError(Activity p0, FacialBiometricsUserStatusEnum p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intent = new Intent(p0, (Class<?>) UserStatusActivity.class);
            intent.putExtra("BUNDLE_USER_STATUS", p1);
            int i2 = ColorUtils + 35;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 79 / 0;
            }
            return intent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final UserStatusAnalytics IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialServiceLocator facialServiceLocatorIsEnabledMessageCompanion = FacialBiometricsSDK.IsEnabledMessageCompanion();
        if (facialServiceLocatorIsEnabledMessageCompanion != null) {
            return (UserStatusAnalytics) facialServiceLocatorIsEnabledMessageCompanion.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(UserStatusAnalytics.class), "userStatusAnalytics"));
        }
        int i4 = IsEnabledMessage + 1;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        UserStatusActivity userStatusActivity = (UserStatusActivity) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ViewModelProvider.Factory factoryWakelockPlusApi = WakelockPlusApi(userStatusActivity);
        if (i3 == 0) {
            int i4 = 90 / 0;
        }
        int i5 = WakelockPlusApi + 83;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return factoryWakelockPlusApi;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        IsEnabledMessage(BuildConfig.IsEnabledMessage(), new Object[]{this}, 2102892858, ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda2.IsEnabledMessageCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.use_biometric_label).substring(0, 2).codePointAt(1) - 144781780, -2102892857, ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda2.IsEnabledMessageCompanion());
    }

    private static /* synthetic */ void ColorUtilsCompanion(UserStatusActivity userStatusActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(userStatusActivity);
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 85;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void FlutterError(UserStatusActivity userStatusActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessageCompanion(userStatusActivity);
                Callback.onClick_exit();
                int i4 = 43 / 0;
            } else {
                IsEnabledMessageCompanion(userStatusActivity);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final UserStatusAnalytics ColorUtils() {
        return (UserStatusAnalytics) IsEnabledMessage(BuildConfig.IsEnabledMessage(), new Object[]{this}, -808919778, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 78242445, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.call_notification_answer_action).substring(0, 1).codePointAt(0) - 1532046324, 808919780, BuildConfig.IsEnabledMessage());
    }

    static {
        int i = WakelockPlusApiCompanion + 61;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ FacialBiometricsUserStatusEnum ColorUtilsCompanion(UserStatusActivity userStatusActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnumColorUtils = ColorUtils(userStatusActivity);
        int i4 = WakelockPlusApi + 19;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return facialBiometricsUserStatusEnumColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ ViewModelProvider.Factory FlutterError(UserStatusActivity userStatusActivity) {
        Object[] objArr = {userStatusActivity};
        int iIsEnabledMessage = BuildConfig.IsEnabledMessage();
        return (ViewModelProvider.Factory) IsEnabledMessage(BuildConfig.IsEnabledMessage(), objArr, 1461286002, BuildConfig.IsEnabledMessage(), BuildConfig.IsEnabledMessage(), -1461286002, iIsEnabledMessage);
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(UserStatusActivity userStatusActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(userStatusActivity, view);
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 59;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtils(UserStatusActivity userStatusActivity, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(userStatusActivity, view);
        int i4 = WakelockPlusApi + 81;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ UserStatusAnalytics ColorUtilsCompanion() {
        int iIsEnabledMessage = BuildConfig.IsEnabledMessage();
        int iIsEnabledMessage2 = BuildConfig.IsEnabledMessage();
        int iIsEnabledMessage3 = BuildConfig.IsEnabledMessage();
        return (UserStatusAnalytics) IsEnabledMessage(BuildConfig.IsEnabledMessage(), new Object[0], 59146307, iIsEnabledMessage3, iIsEnabledMessage2, -59146304, iIsEnabledMessage);
    }
}
