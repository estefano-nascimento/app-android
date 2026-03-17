package br.com.xpinc.stock.services.survey.presentation.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.view.NavController;
import br.com.xpinc.commons.shared.navcontroller.NavControllerProvider;
import br.com.xpinc.commons.shared.navcontroller.NavControllerProviderKt;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.stock.commons.extensions.ActivityExtensionsKt;
import br.com.xpinc.stock.services.R;
import br.com.xpinc.stock.services.databinding.SurveyActivityBinding;
import br.com.xpinc.stock.services.survey.domain.model.Survey;
import br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator;
import com.google.android.gms.wallet.LineItem;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0003R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001b\u0010\u0018\u001a\u00020\u001b8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u001eR\u001b\u0010\r\u001a\u00020\u001f8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010 \u001a\u0004\b\u001a\u0010!"}, d2 = {"Lbr/com/xpinc/stock/services/survey/presentation/view/SurveyActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "", "onSupportNavigateUp", "()Z", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "ColorUtils", "ColorUtilsCompanion", "onBackPressed", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Landroid/content/Intent;", "startActivity", "(Landroid/content/Intent;)V", "finish", "Lbr/com/xpinc/stock/services/databinding/SurveyActivityBinding;", "FlutterError", "Lbr/com/xpinc/stock/services/databinding/SurveyActivityBinding;", "IsEnabledMessageCompanion", "Landroidx/navigation/NavController;", "IsEnabledMessage", "Lbr/com/xpinc/commons/shared/navcontroller/NavControllerProvider;", "()Landroidx/navigation/NavController;", "Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/SurveyViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/SurveyViewModel;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SurveyActivity extends BaseMvvmActivity {
    private static int ColorUtils = 0;
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion = {Reflection.property1(new PropertyReference1Impl(SurveyActivity.class, "navController", "getNavController()Landroidx/navigation/NavController;", 0)), Reflection.property1(new PropertyReference1Impl(SurveyActivity.class, "viewModel", "getViewModel()Lbr/com/xpinc/stock/services/survey/presentation/viewmodel/SurveyViewModel;", 0))};

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private SurveyActivityBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final NavControllerProvider FlutterError = NavControllerProviderKt.ColorUtilsCompanion(this, R.id.ITrustedWebActivityCallbackStub);

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtilsCompanion;

    public SurveyActivity() {
        final SurveyActivity surveyActivity = this;
        this.ColorUtilsCompanion = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(SurveyViewModel.class), surveyActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.services.survey.presentation.view.SurveyActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 1;
            private static int FlutterError;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = FlutterError + 45;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    return surveyActivity.getVmFactory();
                }
                surveyActivity.getVmFactory();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 105;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i4 = FlutterError + 35;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return daggerViewModelFactoryIsEnabledMessageCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = WakelockPlusApi + 57;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    private final NavController FlutterError() {
        NavControllerProvider navControllerProvider;
        SurveyActivity surveyActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 15;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            navControllerProvider = this.FlutterError;
            surveyActivity = this;
            kProperty = ColorUtilsCompanion[0];
        } else {
            navControllerProvider = this.FlutterError;
            surveyActivity = this;
            kProperty = ColorUtilsCompanion[0];
        }
        return navControllerProvider.ColorUtils(surveyActivity, kProperty);
    }

    private SurveyViewModel IsEnabledMessageCompanion() {
        ViewModelDelegate viewModelDelegate;
        SurveyActivity surveyActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 39;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            viewModelDelegate = this.ColorUtilsCompanion;
            surveyActivity = this;
            kProperty = ColorUtilsCompanion[0];
        } else {
            viewModelDelegate = this.ColorUtilsCompanion;
            surveyActivity = this;
            kProperty = ColorUtilsCompanion[1];
        }
        return (SurveyViewModel) viewModelDelegate.FlutterError(surveyActivity, kProperty);
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public final boolean onSupportNavigateUp() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 125;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zWakelockPlusApi = FlutterError().WakelockPlusApi();
        if (i3 == 0) {
            int i4 = 44 / 0;
        }
        return zWakelockPlusApi;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 33;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        SurveyActivityBinding surveyActivityBindingIsEnabledMessageCompanion = SurveyActivityBinding.IsEnabledMessageCompanion(getLayoutInflater());
        this.IsEnabledMessageCompanion = surveyActivityBindingIsEnabledMessageCompanion;
        if (surveyActivityBindingIsEnabledMessageCompanion == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            surveyActivityBindingIsEnabledMessageCompanion = null;
        }
        setContentView(surveyActivityBindingIsEnabledMessageCompanion.FlutterError());
        ColorUtils();
        ActivityExtensionsKt.IsEnabledMessageCompanion(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), -1271219204, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{this}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 1271219204);
        NavController navControllerFlutterError = FlutterError();
        navControllerFlutterError.IsEnabledMessage(navControllerFlutterError.WakelockPlusApiCompanion().IsEnabledMessage(R.navigation.FlutterError), null);
        int i4 = WakelockPlusApiCompanion + 83;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtils() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.survey.presentation.view.SurveyActivity.WakelockPlusApiCompanion
            int r1 = r1 + 51
            int r2 = r1 % 128
            br.com.xpinc.stock.services.survey.presentation.view.SurveyActivity.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 != 0) goto L19
            br.com.xpinc.stock.services.databinding.SurveyActivityBinding r1 = r6.IsEnabledMessageCompanion
            r4 = 6
            int r4 = r4 / 0
            if (r1 != 0) goto L21
            goto L1d
        L19:
            br.com.xpinc.stock.services.databinding.SurveyActivityBinding r1 = r6.IsEnabledMessageCompanion
            if (r1 != 0) goto L21
        L1d:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r1 = r2
        L21:
            com.xpinc.soma.toolbar.SomaToolbar r1 = r1.IsEnabledMessage
            androidx.appcompat.widget.Toolbar r1 = (androidx.appcompat.widget.Toolbar) r1
            r6.setSupportActionBar(r1)
            br.com.xpinc.stock.services.databinding.SurveyActivityBinding r1 = r6.IsEnabledMessageCompanion
            if (r1 != 0) goto L30
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            goto L31
        L30:
            r2 = r1
        L31:
            com.xpinc.soma.toolbar.SomaToolbar r1 = r2.IsEnabledMessage
            r2 = r6
            androidx.appcompat.app.AppCompatActivity r2 = (androidx.appcompat.app.AppCompatActivity) r2
            r4 = r6
            android.content.Context r4 = (android.content.Context) r4
            int r5 = br.com.xpinc.stock.services.R.drawable.IsEnabledMessage
            android.graphics.drawable.Drawable r4 = androidx.core.content.ContextCompat.getDrawable(r4, r5)
            r5 = 1
            r1.setBackEnabled(r2, r5, r4)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r6.setTitle(r3)
            int r1 = br.com.xpinc.stock.services.survey.presentation.view.SurveyActivity.WakelockPlusApiCompanion
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xpinc.stock.services.survey.presentation.view.SurveyActivity.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.survey.presentation.view.SurveyActivity.ColorUtils():void");
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        SurveyActivityBinding surveyActivityBinding = this.IsEnabledMessageCompanion;
        if (surveyActivityBinding == null) {
            int i2 = ToggleMessageCompanion + 111;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = 10 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            surveyActivityBinding = null;
        }
        surveyActivityBinding.ColorUtilsCompanion.setMax(((Integer) SurveyViewModel.ColorUtils(2041641457, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), new Object[]{IsEnabledMessageCompanion()}, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), -2041641456)).intValue());
        SurveyActivityBinding surveyActivityBinding2 = this.IsEnabledMessageCompanion;
        if (surveyActivityBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            surveyActivityBinding2 = null;
        }
        surveyActivityBinding2.ColorUtilsCompanion.setStep(IsEnabledMessageCompanion().ColorUtilsCompanion());
        int i4 = ToggleMessageCompanion + 37;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0031, code lost:
    
        if ((r1 % 2) == 0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0033, code lost:
    
        br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel.ColorUtils(1031861882, com.google.android.gms.wallet.LineItem.Builder.ColorUtils(), com.google.android.gms.wallet.LineItem.Builder.ColorUtils(), new java.lang.Object[]{IsEnabledMessageCompanion()}, com.google.android.gms.wallet.LineItem.Builder.ColorUtils(), com.google.android.gms.wallet.LineItem.Builder.ColorUtils(), -1031861877);
        ColorUtilsCompanion();
        r0 = 25 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x005a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x005b, code lost:
    
        br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel.ColorUtils(1031861882, com.google.android.gms.wallet.LineItem.Builder.ColorUtils(), com.google.android.gms.wallet.LineItem.Builder.ColorUtils(), new java.lang.Object[]{IsEnabledMessageCompanion()}, com.google.android.gms.wallet.LineItem.Builder.ColorUtils(), com.google.android.gms.wallet.LineItem.Builder.ColorUtils(), -1031861877);
        ColorUtilsCompanion();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x007f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0080, code lost:
    
        finish();
        r1 = br.com.xpinc.stock.services.survey.presentation.view.SurveyActivity.ToggleMessageCompanion + 119;
        br.com.xpinc.stock.services.survey.presentation.view.SurveyActivity.WakelockPlusApiCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x008c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001a, code lost:
    
        if (FlutterError().Messages_gKt() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0025, code lost:
    
        if (FlutterError().Messages_gKt() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        r1 = br.com.xpinc.stock.services.survey.presentation.view.SurveyActivity.ToggleMessageCompanion + 17;
        br.com.xpinc.stock.services.survey.presentation.view.SurveyActivity.WakelockPlusApiCompanion = r1 % 128;
     */
    @Override // androidx.view.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onBackPressed() {
        /*
            r10 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.survey.presentation.view.SurveyActivity.ToggleMessageCompanion
            int r1 = r1 + 69
            int r2 = r1 % 128
            br.com.xpinc.stock.services.survey.presentation.view.SurveyActivity.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L1d
            androidx.navigation.NavController r1 = r10.FlutterError()
            boolean r1 = r1.Messages_gKt()
            r3 = 19
            int r3 = r3 / r2
            if (r1 == 0) goto L80
            goto L27
        L1d:
            androidx.navigation.NavController r1 = r10.FlutterError()
            boolean r1 = r1.Messages_gKt()
            if (r1 == 0) goto L80
        L27:
            int r1 = br.com.xpinc.stock.services.survey.presentation.view.SurveyActivity.ToggleMessageCompanion
            int r1 = r1 + 17
            int r3 = r1 % 128
            br.com.xpinc.stock.services.survey.presentation.view.SurveyActivity.WakelockPlusApiCompanion = r3
            int r1 = r1 % r0
            r0 = 1
            if (r1 == 0) goto L5b
            br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel r1 = r10.IsEnabledMessageCompanion()
            java.lang.Object[] r6 = new java.lang.Object[r0]
            r6[r2] = r1
            int r7 = com.google.android.gms.wallet.LineItem.Builder.ColorUtils()
            int r4 = com.google.android.gms.wallet.LineItem.Builder.ColorUtils()
            int r8 = com.google.android.gms.wallet.LineItem.Builder.ColorUtils()
            int r5 = com.google.android.gms.wallet.LineItem.Builder.ColorUtils()
            r9 = -1031861877(0xffffffffc27f098b, float:-63.75932)
            r3 = 1031861882(0x3d80f67a, float:0.06297012)
            br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel.ColorUtils(r3, r4, r5, r6, r7, r8, r9)
            r10.ColorUtilsCompanion()
            r0 = 25
            int r0 = r0 / r2
            return
        L5b:
            br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel r1 = r10.IsEnabledMessageCompanion()
            java.lang.Object[] r6 = new java.lang.Object[r0]
            r6[r2] = r1
            int r7 = com.google.android.gms.wallet.LineItem.Builder.ColorUtils()
            int r4 = com.google.android.gms.wallet.LineItem.Builder.ColorUtils()
            int r8 = com.google.android.gms.wallet.LineItem.Builder.ColorUtils()
            int r5 = com.google.android.gms.wallet.LineItem.Builder.ColorUtils()
            r9 = -1031861877(0xffffffffc27f098b, float:-63.75932)
            r3 = 1031861882(0x3d80f67a, float:0.06297012)
            br.com.xpinc.stock.services.survey.presentation.viewmodel.SurveyViewModel.ColorUtils(r3, r4, r5, r6, r7, r8, r9)
            r10.ColorUtilsCompanion()
            return
        L80:
            r10.finish()
            int r1 = br.com.xpinc.stock.services.survey.presentation.view.SurveyActivity.ToggleMessageCompanion
            int r1 = r1 + 119
            int r2 = r1 % 128
            br.com.xpinc.stock.services.survey.presentation.view.SurveyActivity.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.survey.presentation.view.SurveyActivity.onBackPressed():void");
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        if (item.getItemId() == 16908332) {
            int i2 = WakelockPlusApiCompanion + 101;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            finish();
            if (i3 == 0) {
                int i4 = 13 / 0;
            }
        }
        int i5 = ToggleMessageCompanion + 7;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return true;
        }
        throw null;
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 81;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            super.startActivity(p0);
            overridePendingTransition(br.com.xpinc.stock.shared.R.anim.ColorUtilsCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion);
        } else {
            super.startActivity(p0);
            overridePendingTransition(br.com.xpinc.stock.shared.R.anim.ColorUtilsCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.finish();
        overridePendingTransition(br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessage);
        int i4 = WakelockPlusApiCompanion + 57;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: br.com.xpinc.stock.services.survey.presentation.view.SurveyActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/services/survey/presentation/view/SurveyActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "", "p1", "Lbr/com/xpinc/stock/services/survey/domain/model/Survey;", "p2", "Landroid/content/Intent;", "IsEnabledMessageCompanion", "(Landroid/content/Context;ILbr/com/xpinc/stock/services/survey/domain/model/Survey;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static Intent IsEnabledMessageCompanion(Context p0, int p1, Survey p2) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p2, "");
            Intent intentPutExtra = new Intent(p0, (Class<?>) SurveyActivity.class).putExtra("survey_activity_service_id", p1).putExtra("survey_activity_survey_object", p2);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i2 = IsEnabledMessage + 63;
            ColorUtils = i2 % 128;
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
}
