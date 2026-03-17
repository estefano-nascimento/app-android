package br.com.xpinc.termspolicy.ui.detail;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.NestedScrollView;
import androidx.view.Observer;
import br.com.xpinc.termspolicy.ui.TermsPolicyUI;
import br.com.xpinc.termspolicy.ui.TermsPolicyUISettings;
import br.com.xpinc.termspolicy.ui.base.LoadingStateButton;
import br.com.xpinc.termspolicy.ui.databinding.ActivityTermsPolicyDetailBinding;
import br.com.xpinc.termspolicy.ui.di.CustomKoinComponent;
import br.com.xpinc.termspolicy.ui.extensions.ActivityExtensionsKt;
import br.com.xpinc.termspolicy.ui.extensions.StringExtentionsKt;
import br.com.xpinc.termspolicy.ui.extensions.ViewExtensionsKt;
import br.com.xpinc.termspolicy.ui.lgpd.dialog.TermAccordanceState;
import br.com.xpinc.termspolicy.ui.lgpd.dialog.TermDetailContentState;
import br.com.xpinc.widgets.tabbar.R;
import com.dynatrace.android.callback.Callback;
import io.ktor.utils.io.ByteChannelSequentialBase;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.viewmodel.ext.android.ViewModelStoreOwnerExtKt;
import org.koin.core.Koin;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 12\u00020\u00012\u00020\u0002:\u00011B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0004R\"\u0010\u0010\u001a\u00020\u00198\u0007@\u0007X\u0086.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u0010\u0010\u001eR\u001b\u0010$\u001a\u00020\u001f8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010\u0014\u001a\u00020%8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010&R\u0014\u0010\u001a\u001a\u00020'8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b$\u0010(R\u0014\u0010\u0017\u001a\u00020'8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010(R\u0014\u0010\u0012\u001a\u00020)8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010,R\u001b\u0010\"\u001a\u00020)8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b-\u0010!\u001a\u0004\b \u0010.R\u001b\u0010\u0011\u001a\u00020/8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010!\u001a\u0004\b\u0014\u00100"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/detail/TermsPolicyDetailActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lbr/com/xpinc/termspolicy/ui/di/CustomKoinComponent;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onBackPressed", "ColorUtilsCompanion", "Messages_gKt", "ToggleMessageCompanion", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermDetailContentState;", "ColorUtils", "(Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermDetailContentState;)V", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermAccordanceState;", "IsEnabledMessage", "(Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermAccordanceState;)V", "Lbr/com/xpinc/termspolicy/ui/databinding/ActivityTermsPolicyDetailBinding;", "FlutterError", "Lbr/com/xpinc/termspolicy/ui/databinding/ActivityTermsPolicyDetailBinding;", "WakelockPlusApiCompanioncodec2", "()Lbr/com/xpinc/termspolicy/ui/databinding/ActivityTermsPolicyDetailBinding;", "(Lbr/com/xpinc/termspolicy/ui/databinding/ActivityTermsPolicyDetailBinding;)V", "Lbr/com/xpinc/termspolicy/ui/detail/TermsPolicyDetailViewModel;", "ToggleMessage", "Lkotlin/Lazy;", "WakelockPlusApi", "()Lbr/com/xpinc/termspolicy/ui/detail/TermsPolicyDetailViewModel;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$TermDetail;", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$TermDetail;", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$ErrorAction;", "Lbr/com/xpinc/termspolicy/ui/TermsPolicyUISettings$ErrorAction;", "", "I", "Landroid/view/View;", "Landroid/view/View;", "WakelockPlusApiCompanion", "()I", "Landroid/content/Intent;", "()Landroid/content/Intent;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TermsPolicyDetailActivity extends AppCompatActivity implements CustomKoinComponent {

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public ActivityTermsPolicyDetailBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private View WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final TermsPolicyUISettings.ErrorAction FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final TermsPolicyUISettings.TermDetail ColorUtils;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final TermsPolicyUISettings.ErrorAction IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Lazy WakelockPlusApi;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = (~(i3 | i2)) | i;
        int i8 = (~((~i2) | i3)) | i;
        int i9 = (~i) | i3;
        int i10 = i + i3 + i4 + (440753341 * i6) + ((-634449194) * i5);
        int i11 = i10 * i10;
        int i12 = ((-907101825) * i) + 1075183616 + ((-1421434046) * i3) + (i7 * (-1603099839)) + ((-1603099839) * i8) + (1603099839 * i9) + (181665792 * i4) + (780402688 * i6) + ((-180879360) * i5) + (353763328 * i11);
        int i13 = (i * 892202253) + 1676176333 + (i3 * 892200102) + (i7 * (-717)) + (i8 * (-717)) + (i9 * 717) + (i4 * 892200819) + (i6 * (-770690073)) + (i5 * 448958498) + (i11 * 1390542848);
        switch (i12 + (i13 * i13 * (-1042677760))) {
            case 1:
                return FlutterError(objArr);
            case 2:
                return IsEnabledMessageCompanion(objArr);
            case 3:
                AlertDialog.Builder builder = (AlertDialog.Builder) objArr[0];
                String str = (String) objArr[1];
                int i14 = 2 % 2;
                Intrinsics.checkNotNullParameter(builder, "");
                Intrinsics.checkNotNullParameter(str, "");
                builder.setPositiveButton(str, new DialogInterface.OnClickListener() { // from class: br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailActivity$$ExternalSyntheticLambda8
                    private static int ColorUtils = 0;
                    private static int FlutterError = 1;

                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i15) {
                        int i16 = 2 % 2;
                        int i17 = ColorUtils + 53;
                        FlutterError = i17 % 128;
                        int i18 = i17 % 2;
                        TermsPolicyDetailActivity.FlutterError(dialogInterface);
                        if (i18 != 0) {
                            return;
                        }
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                });
                Unit unit = Unit.INSTANCE;
                int i15 = WakelockPlusApi + 41;
                WakelockPlusApiCodec = i15 % 128;
                int i16 = i15 % 2;
                return unit;
            case 4:
                TermsPolicyDetailActivity termsPolicyDetailActivity = (TermsPolicyDetailActivity) objArr[0];
                Bundle bundle = (Bundle) objArr[1];
                int i17 = 2 % 2;
                int i18 = WakelockPlusApi + 63;
                WakelockPlusApiCodec = i18 % 128;
                int i19 = i18 % 2;
                super.onCreate(bundle);
                termsPolicyDetailActivity.ColorUtilsCompanion(ActivityTermsPolicyDetailBinding.FlutterError(termsPolicyDetailActivity.getLayoutInflater()));
                termsPolicyDetailActivity.setContentView(termsPolicyDetailActivity.WakelockPlusApiCompanioncodec2().FlutterError());
                termsPolicyDetailActivity.Messages_gKt();
                IsEnabledMessageCompanion(80564008, ByteChannelSequentialBase.AnonymousClass6.ColorUtils(), -80564002, new Object[]{termsPolicyDetailActivity}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), ByteChannelSequentialBase.AnonymousClass6.ColorUtils());
                termsPolicyDetailActivity.WakelockPlusApi().IsEnabledMessageCompanion().setValue(Integer.valueOf(termsPolicyDetailActivity.ToggleMessage()));
                int i20 = WakelockPlusApi + 93;
                WakelockPlusApiCodec = i20 % 128;
                int i21 = i20 % 2;
                return null;
            case 5:
                return ColorUtils(objArr);
            case 6:
                return ColorUtilsCompanion(objArr);
            case 7:
                return ToggleMessageCompanion(objArr);
            case 8:
                return WakelockPlusApi(objArr);
            case 9:
                return WakelockPlusApiCompanion(objArr);
            default:
                return IsEnabledMessage(objArr);
        }
    }

    public TermsPolicyDetailActivity() {
        final TermsPolicyDetailActivity termsPolicyDetailActivity = this;
        this.IsEnabledMessageCompanion = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<TermsPolicyDetailViewModel>() { // from class: br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailActivity$special$$inlined$viewModel$default$1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;
            final /* synthetic */ Qualifier FlutterError = null;
            final /* synthetic */ Function0 IsEnabledMessage = null;

            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailViewModel] */
            private TermsPolicyDetailViewModel ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtils + 97;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return ViewModelStoreOwnerExtKt.IsEnabledMessage(termsPolicyDetailActivity, Reflection.getOrCreateKotlinClass(TermsPolicyDetailViewModel.class), this.FlutterError, this.IsEnabledMessage);
                }
                ViewModelStoreOwnerExtKt.IsEnabledMessage(termsPolicyDetailActivity, Reflection.getOrCreateKotlinClass(TermsPolicyDetailViewModel.class), this.FlutterError, this.IsEnabledMessage);
                throw null;
            }

            /* JADX WARN: Type inference failed for: r1v4, types: [androidx.lifecycle.ViewModel, br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ TermsPolicyDetailViewModel invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 95;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    ColorUtilsCompanion();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                ?? ColorUtilsCompanion2 = ColorUtilsCompanion();
                int i3 = ColorUtilsCompanion + 39;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 76 / 0;
                }
                return ColorUtilsCompanion2;
            }

            {
                super(0);
            }
        });
        TermsPolicyUI.Companion companion = TermsPolicyUI.INSTANCE;
        this.ColorUtils = TermsPolicyUI.Companion.ColorUtils().ColorUtils();
        TermsPolicyUI.Companion companion2 = TermsPolicyUI.INSTANCE;
        this.FlutterError = TermsPolicyUI.Companion.IsEnabledMessage().IsEnabledMessage();
        TermsPolicyUI.Companion companion3 = TermsPolicyUI.INSTANCE;
        this.IsEnabledMessage = TermsPolicyUI.Companion.IsEnabledMessage().IsEnabledMessageCompanion();
        TermsPolicyUI.Companion companion4 = TermsPolicyUI.INSTANCE;
        this.ToggleMessageCompanion = TermsPolicyUI.Companion.ColorUtils().IsEnabledMessageCompanion();
        this.WakelockPlusApi = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailActivity$$ExternalSyntheticLambda13
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 25;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                int iIntValue = ((Integer) TermsPolicyDetailActivity.IsEnabledMessageCompanion(41541696, R.string.IsEnabledMessage(), -41541695, new Object[]{this.FlutterError}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage())).intValue();
                if (i3 != 0) {
                    return Integer.valueOf(iIntValue);
                }
                int i4 = 63 / 0;
                return Integer.valueOf(iIntValue);
            }
        });
        this.Messages_gKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailActivity$$ExternalSyntheticLambda14
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 125;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Intent intentIsEnabledMessageCompanion = TermsPolicyDetailActivity.IsEnabledMessageCompanion();
                if (i3 != 0) {
                    int i4 = 23 / 0;
                }
                return intentIsEnabledMessageCompanion;
            }
        });
    }

    @Override // br.com.xpinc.termspolicy.ui.di.CustomKoinComponent, org.koin.core.KoinComponent
    public final Koin FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Koin koinColorUtilsCompanion = CustomKoinComponent.DefaultImpls.ColorUtilsCompanion();
        int i4 = WakelockPlusApi + 29;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 54 / 0;
        }
        return koinColorUtilsCompanion;
    }

    private ActivityTermsPolicyDetailBinding WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        ActivityTermsPolicyDetailBinding activityTermsPolicyDetailBinding = this.ColorUtilsCompanion;
        if (activityTermsPolicyDetailBinding != null) {
            int i2 = WakelockPlusApi + 103;
            WakelockPlusApiCodec = i2 % 128;
            int i3 = i2 % 2;
            return activityTermsPolicyDetailBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = WakelockPlusApi + 29;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 89 / 0;
        }
        return null;
    }

    private final TermsPolicyDetailViewModel WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 83;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        TermsPolicyDetailViewModel termsPolicyDetailViewModel = (TermsPolicyDetailViewModel) this.IsEnabledMessageCompanion.getValue();
        int i4 = WakelockPlusApiCodec + 119;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return termsPolicyDetailViewModel;
    }

    private final int ToggleMessage() {
        int iIntValue;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 83;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            iIntValue = ((Number) this.WakelockPlusApi.getValue()).intValue();
            int i3 = 73 / 0;
        } else {
            iIntValue = ((Number) this.WakelockPlusApi.getValue()).intValue();
        }
        int i4 = WakelockPlusApi + 15;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return iIntValue;
        }
        throw null;
    }

    private static final int ToggleMessageCompanion(TermsPolicyDetailActivity termsPolicyDetailActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 69;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(termsPolicyDetailActivity, "");
        int intExtra = termsPolicyDetailActivity.getIntent().getIntExtra("TERM_ID", -1);
        int i4 = WakelockPlusApi + 47;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return intExtra;
    }

    private final Intent ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 15;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intent intent = (Intent) this.Messages_gKt.getValue();
        int i4 = WakelockPlusApiCodec + 59;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return intent;
    }

    private static final Intent WakelockPlusApiCompanion() {
        int i = 2 % 2;
        Intent intent = new Intent();
        int i2 = WakelockPlusApiCodec + 75;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return intent;
        }
        throw null;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        boolean zOnOptionsItemSelected;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        if (item.getItemId() == 16908332) {
            int i2 = WakelockPlusApiCodec + 85;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            zOnOptionsItemSelected = true;
            IsEnabledMessageCompanion(-1502864777, R.string.IsEnabledMessage(), 1502864779, new Object[]{this}, ByteChannelSequentialBase.AnonymousClass6.ColorUtils(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage());
        } else {
            zOnOptionsItemSelected = super.onOptionsItemSelected(item);
        }
        int i4 = WakelockPlusApi + 109;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 53 / 0;
        }
        return zOnOptionsItemSelected;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 79;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(-1502864777, R.string.IsEnabledMessage(), 1502864779, new Object[]{this}, ByteChannelSequentialBase.AnonymousClass6.ColorUtils(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage());
            throw null;
        }
        IsEnabledMessageCompanion(-1502864777, R.string.IsEnabledMessage(), 1502864779, new Object[]{this}, ByteChannelSequentialBase.AnonymousClass6.ColorUtils(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage());
        int i3 = WakelockPlusApiCodec + 75;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        TermsPolicyDetailActivity termsPolicyDetailActivity = (TermsPolicyDetailActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 21;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intent intentColorUtils = termsPolicyDetailActivity.ColorUtils();
        intentColorUtils.putExtra("BACK_CLICK", true);
        Unit unit = Unit.INSTANCE;
        termsPolicyDetailActivity.setResult(-1, intentColorUtils);
        termsPolicyDetailActivity.finish();
        return null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        TermsPolicyDetailActivity termsPolicyDetailActivity = (TermsPolicyDetailActivity) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(termsPolicyDetailActivity, "");
        Intrinsics.checkNotNullParameter(str, "");
        ActionBar supportActionBar = termsPolicyDetailActivity.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.IsEnabledMessage(str);
            int i4 = WakelockPlusApiCodec + 17;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        }
        return Unit.INSTANCE;
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 7;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            setSupportActionBar(WakelockPlusApiCompanioncodec2().ToggleMessage);
            ActionBar supportActionBar = getSupportActionBar();
            if (supportActionBar != null) {
                int i3 = WakelockPlusApiCodec + 53;
                WakelockPlusApi = i3 % 128;
                int i4 = i3 % 2;
                supportActionBar.ColorUtilsCompanion(true);
            }
            StringExtentionsKt.IsEnabledMessageCompanion(this.ColorUtils.FlutterError(), "", new Function1() { // from class: br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailActivity$$ExternalSyntheticLambda17
                private static int ColorUtils = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessageCompanion + 1;
                    ColorUtils = i6 % 128;
                    int i7 = i6 % 2;
                    TermsPolicyDetailActivity termsPolicyDetailActivity = this.FlutterError;
                    String str = (String) obj;
                    if (i7 != 0) {
                        return TermsPolicyDetailActivity.FlutterError(termsPolicyDetailActivity, str);
                    }
                    TermsPolicyDetailActivity.FlutterError(termsPolicyDetailActivity, str);
                    throw null;
                }
            });
            LinearLayout linearLayout = WakelockPlusApiCompanioncodec2().ToggleMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "");
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this);
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "");
            this.WakelockPlusApiCompanion = findViewById(ViewExtensionsKt.IsEnabledMessageCompanion(linearLayout, layoutInflaterFrom, br.com.xpinc.termspolicy.ui.R.id.Messages_gKt, this.ToggleMessageCompanion, new Function1() { // from class: br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailActivity$$ExternalSyntheticLambda1
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessageCompanion + 55;
                    IsEnabledMessage = i6 % 128;
                    int i7 = i6 % 2;
                    Unit unitFlutterError = TermsPolicyDetailActivity.FlutterError(this.FlutterError, (View) obj);
                    if (i7 == 0) {
                        int i8 = 24 / 0;
                    }
                    return unitFlutterError;
                }
            }));
            return;
        }
        setSupportActionBar(WakelockPlusApiCompanioncodec2().ToggleMessage);
        getSupportActionBar();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(View view, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 119;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(str, "");
        LoadingStateButton loadingStateButtonIsEnabledMessageCompanion = ViewExtensionsKt.IsEnabledMessageCompanion(view);
        if (loadingStateButtonIsEnabledMessageCompanion != null) {
            loadingStateButtonIsEnabledMessageCompanion.setButtonLabel(str);
            int i4 = WakelockPlusApi + 85;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
        }
        return Unit.INSTANCE;
    }

    private static final void WakelockPlusApi(TermsPolicyDetailActivity termsPolicyDetailActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(termsPolicyDetailActivity, "");
        Intent intentColorUtils = termsPolicyDetailActivity.ColorUtils();
        intentColorUtils.putExtra("PRIMARY_CLICK", true);
        Unit unit = Unit.INSTANCE;
        termsPolicyDetailActivity.setResult(-1, intentColorUtils);
        termsPolicyDetailActivity.WakelockPlusApi().ColorUtilsCompanion();
        int i4 = WakelockPlusApiCodec + 23;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(final TermsPolicyDetailActivity termsPolicyDetailActivity, final View view) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(termsPolicyDetailActivity, "");
        Intrinsics.checkNotNullParameter(view, "");
        StringExtentionsKt.IsEnabledMessageCompanion(termsPolicyDetailActivity.ColorUtils.ColorUtilsCompanion(), termsPolicyDetailActivity.getString(br.com.xpinc.termspolicy.ui.R.string.ColorUtils), new Function1() { // from class: br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailActivity$$ExternalSyntheticLambda15
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 47;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    TermsPolicyDetailActivity.ColorUtils(view, (String) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtils = TermsPolicyDetailActivity.ColorUtils(view, (String) obj);
                int i4 = IsEnabledMessageCompanion + 59;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtils;
            }
        });
        view.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailActivity$$ExternalSyntheticLambda16
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 41;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                TermsPolicyDetailActivity.ColorUtils(this.IsEnabledMessageCompanion, view2);
                int i5 = IsEnabledMessage + 21;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCodec + 123;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final void FlutterError(TermsPolicyDetailActivity termsPolicyDetailActivity, TermDetailContentState termDetailContentState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 55;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(termsPolicyDetailActivity, "");
            Intrinsics.checkNotNull(termDetailContentState);
            termsPolicyDetailActivity.ColorUtils(termDetailContentState);
        } else {
            Intrinsics.checkNotNullParameter(termsPolicyDetailActivity, "");
            Intrinsics.checkNotNull(termDetailContentState);
            termsPolicyDetailActivity.ColorUtils(termDetailContentState);
            int i3 = 62 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final TermsPolicyDetailActivity termsPolicyDetailActivity = (TermsPolicyDetailActivity) objArr[0];
        int i = 2 % 2;
        TermsPolicyDetailActivity termsPolicyDetailActivity2 = termsPolicyDetailActivity;
        termsPolicyDetailActivity.WakelockPlusApi().FlutterError().observe(termsPolicyDetailActivity2, new Observer() { // from class: br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailActivity$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // androidx.view.Observer
            public final void onChanged(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 69;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                TermsPolicyDetailActivity.ColorUtilsCompanion(this.ColorUtilsCompanion, (TermDetailContentState) obj);
                int i5 = IsEnabledMessageCompanion + 93;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        termsPolicyDetailActivity.WakelockPlusApi().IsEnabledMessage().observe(termsPolicyDetailActivity2, new Observer() { // from class: br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailActivity$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // androidx.view.Observer
            public final void onChanged(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 39;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    TermsPolicyDetailActivity.IsEnabledMessageCompanion(this.ColorUtils, (TermAccordanceState) obj);
                    int i4 = 49 / 0;
                } else {
                    TermsPolicyDetailActivity.IsEnabledMessageCompanion(this.ColorUtils, (TermAccordanceState) obj);
                }
                int i5 = IsEnabledMessageCompanion + 33;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        });
        int i2 = WakelockPlusApi + 125;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 83 / 0;
        }
        return null;
    }

    private static final void FlutterError(TermsPolicyDetailActivity termsPolicyDetailActivity, TermAccordanceState termAccordanceState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 49;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(termsPolicyDetailActivity, "");
        Intrinsics.checkNotNull(termAccordanceState);
        termsPolicyDetailActivity.IsEnabledMessage(termAccordanceState);
        int i4 = WakelockPlusApiCodec + 19;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils(TermDetailContentState p0) {
        int i;
        int i2 = 2 % 2;
        FrameLayout frameLayout = WakelockPlusApiCompanioncodec2().WakelockPlusApiCompanion;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "");
        frameLayout.setVisibility(p0 instanceof TermDetailContentState.Loading ? 0 : 8);
        View view = this.WakelockPlusApiCompanion;
        if (view != null) {
            int i3 = WakelockPlusApi + 25;
            int i4 = i3 % 128;
            WakelockPlusApiCodec = i4;
            int i5 = i3 % 2;
            if (p0 instanceof TermDetailContentState.Success) {
                int i6 = i4 + 67;
                WakelockPlusApi = i6 % 128;
                i = i6 % 2 != 0 ? 1 : 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
        NestedScrollView nestedScrollView = WakelockPlusApiCompanioncodec2().ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "");
        boolean z = p0 instanceof TermDetailContentState.Success;
        nestedScrollView.setVisibility(z ? 0 : 8);
        FrameLayout frameLayout2 = WakelockPlusApiCompanioncodec2().IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(frameLayout2, "");
        boolean z2 = p0 instanceof TermDetailContentState.Error;
        frameLayout2.setVisibility(z2 ? 0 : 8);
        if (z) {
            TermDetailContentState.Success success = (TermDetailContentState.Success) p0;
            WakelockPlusApiCompanioncodec2().FlutterError.setText(success.IsEnabledMessageCompanion().getTitle());
            WakelockPlusApiCompanioncodec2().ColorUtils.setText(getString(br.com.xpinc.termspolicy.ui.R.string.ColorUtilsCompanion, String.valueOf(success.IsEnabledMessageCompanion().getVersion())));
            WakelockPlusApiCompanioncodec2().IsEnabledMessageCompanion.setText(ActivityExtensionsKt.ColorUtilsCompanion(this, success.IsEnabledMessageCompanion().getText()));
            return;
        }
        if (!z2) {
            int i7 = WakelockPlusApiCodec + 47;
            WakelockPlusApi = i7 % 128;
            if (i7 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        TermsPolicyUISettings.ErrorAction errorAction = this.FlutterError;
        if (!(errorAction instanceof TermsPolicyUISettings.ErrorAction.AlertDialog)) {
            if (!(errorAction instanceof TermsPolicyUISettings.ErrorAction.BlockAction)) {
                throw new NoWhenBranchMatchedException();
            }
            ((TermsPolicyUISettings.ErrorAction.BlockAction) errorAction).ColorUtils().invoke(((TermDetailContentState.Error) p0).IsEnabledMessageCompanion(), this, new Function0() { // from class: br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailActivity$$ExternalSyntheticLambda7
                private static int ColorUtils = 0;
                private static int ColorUtilsCompanion = 1;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i8 = 2 % 2;
                    int i9 = ColorUtilsCompanion + 11;
                    ColorUtils = i9 % 128;
                    if (i9 % 2 != 0) {
                        TermsPolicyDetailActivity.ColorUtils(this.FlutterError);
                        throw null;
                    }
                    Unit unitColorUtils = TermsPolicyDetailActivity.ColorUtils(this.FlutterError);
                    int i10 = ColorUtilsCompanion + 73;
                    ColorUtils = i10 % 128;
                    int i11 = i10 % 2;
                    return unitColorUtils;
                }
            });
            return;
        }
        final AlertDialog.Builder builder = new AlertDialog.Builder(this);
        TermsPolicyUISettings.ErrorAction.AlertDialog alertDialog = (TermsPolicyUISettings.ErrorAction.AlertDialog) errorAction;
        StringExtentionsKt.FlutterError(alertDialog.ColorUtils(), new Function1() { // from class: br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailActivity$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessageCompanion + 119;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                AlertDialog.Builder builder2 = builder;
                String str = (String) obj2;
                if (i10 != 0) {
                    return TermsPolicyDetailActivity.IsEnabledMessage(builder2, str);
                }
                TermsPolicyDetailActivity.IsEnabledMessage(builder2, str);
                throw null;
            }
        });
        StringExtentionsKt.IsEnabledMessageCompanion(alertDialog.FlutterError(), getString(br.com.xpinc.termspolicy.ui.R.string.Messages_gKt), new Function1() { // from class: br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailActivity$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i8 = 2 % 2;
                int i9 = ColorUtils + 47;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
                Unit unitColorUtilsCompanion = TermsPolicyDetailActivity.ColorUtilsCompanion(builder, (String) obj2);
                int i11 = ColorUtils + 83;
                ColorUtilsCompanion = i11 % 128;
                int i12 = i11 % 2;
                return unitColorUtilsCompanion;
            }
        });
        StringExtentionsKt.IsEnabledMessageCompanion(alertDialog.ColorUtilsCompanion(), getString(br.com.xpinc.termspolicy.ui.R.string.FlutterError), new Function1() { // from class: br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailActivity$$ExternalSyntheticLambda6
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i8 = 2 % 2;
                int i9 = FlutterError + 33;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    TermsPolicyDetailActivity.IsEnabledMessageCompanion(builder, this, (String) obj2);
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = TermsPolicyDetailActivity.IsEnabledMessageCompanion(builder, this, (String) obj2);
                int i10 = IsEnabledMessageCompanion + 91;
                FlutterError = i10 % 128;
                int i11 = i10 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
        builder.create().show();
        int i8 = WakelockPlusApiCodec + 67;
        WakelockPlusApi = i8 % 128;
        int i9 = i8 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        AlertDialog.Builder builder = (AlertDialog.Builder) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 17;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(builder, "");
        Intrinsics.checkNotNullParameter(str, "");
        builder.setTitle(str);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCodec + 67;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ToggleMessage(AlertDialog.Builder builder, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 17;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(builder, "");
            Intrinsics.checkNotNullParameter(str, "");
            builder.setMessage(str);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(builder, "");
        Intrinsics.checkNotNullParameter(str, "");
        builder.setMessage(str);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final void IsEnabledMessage(TermsPolicyDetailActivity termsPolicyDetailActivity, DialogInterface dialogInterface) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 13;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(termsPolicyDetailActivity, "");
        dialogInterface.dismiss();
        termsPolicyDetailActivity.finish();
        int i4 = WakelockPlusApiCodec + 29;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessage(AlertDialog.Builder builder, final TermsPolicyDetailActivity termsPolicyDetailActivity, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(builder, "");
        Intrinsics.checkNotNullParameter(termsPolicyDetailActivity, "");
        Intrinsics.checkNotNullParameter(str, "");
        builder.setPositiveButton(str, new DialogInterface.OnClickListener() { // from class: br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailActivity$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 125;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                TermsPolicyDetailActivity.FlutterError(this.ColorUtilsCompanion, dialogInterface);
                int i6 = IsEnabledMessageCompanion + 47;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 55 / 0;
                }
            }
        });
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCodec + 65;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessage(TermsPolicyDetailActivity termsPolicyDetailActivity) {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 111;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(termsPolicyDetailActivity, "");
            termsPolicyDetailActivity.finish();
            unit = Unit.INSTANCE;
            int i3 = 20 / 0;
        } else {
            Intrinsics.checkNotNullParameter(termsPolicyDetailActivity, "");
            termsPolicyDetailActivity.finish();
            unit = Unit.INSTANCE;
        }
        int i4 = WakelockPlusApiCodec + 111;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private final void IsEnabledMessage(TermAccordanceState p0) {
        LoadingStateButton.State state;
        int i;
        int i2 = 2 % 2;
        View view = this.WakelockPlusApiCompanion;
        Object obj = null;
        if (view != null) {
            int i3 = WakelockPlusApiCodec + 99;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            LoadingStateButton loadingStateButtonIsEnabledMessageCompanion = ViewExtensionsKt.IsEnabledMessageCompanion(view);
            if (loadingStateButtonIsEnabledMessageCompanion != null) {
                int i5 = WakelockPlusApiCodec + 69;
                int i6 = i5 % 128;
                WakelockPlusApi = i6;
                int i7 = i5 % 2;
                if (p0 instanceof TermAccordanceState.Loading) {
                    int i8 = i6 + 13;
                    WakelockPlusApiCodec = i8 % 128;
                    if (i8 % 2 == 0) {
                        LoadingStateButton.State state2 = LoadingStateButton.State.IsEnabledMessage;
                        obj.hashCode();
                        throw null;
                    }
                    state = LoadingStateButton.State.IsEnabledMessage;
                    i = WakelockPlusApiCodec + 1;
                } else {
                    state = LoadingStateButton.State.FlutterError;
                    i = WakelockPlusApiCodec + 19;
                }
                WakelockPlusApi = i % 128;
                int i9 = i % 2;
                loadingStateButtonIsEnabledMessageCompanion.setButtonState(state);
            }
        }
        if (p0 instanceof TermAccordanceState.Success) {
            IsEnabledMessage();
            return;
        }
        if (p0 instanceof TermAccordanceState.Error) {
            int i10 = WakelockPlusApi + 43;
            WakelockPlusApiCodec = i10 % 128;
            if (i10 % 2 == 0) {
                boolean z = this.IsEnabledMessage instanceof TermsPolicyUISettings.ErrorAction.AlertDialog;
                throw null;
            }
            TermsPolicyUISettings.ErrorAction errorAction = this.IsEnabledMessage;
            if (!(errorAction instanceof TermsPolicyUISettings.ErrorAction.AlertDialog)) {
                if (!(errorAction instanceof TermsPolicyUISettings.ErrorAction.BlockAction)) {
                    throw new NoWhenBranchMatchedException();
                }
                ((TermsPolicyUISettings.ErrorAction.BlockAction) errorAction).ColorUtils().invoke(((TermAccordanceState.Error) p0).ColorUtilsCompanion(), this, new Function0() { // from class: br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailActivity$$ExternalSyntheticLambda12
                    private static int ColorUtilsCompanion = 1;
                    private static int IsEnabledMessageCompanion;

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i11 = 2 % 2;
                        int i12 = ColorUtilsCompanion + 13;
                        IsEnabledMessageCompanion = i12 % 128;
                        int i13 = i12 % 2;
                        Unit unitFlutterError = TermsPolicyDetailActivity.FlutterError(this.ColorUtils);
                        int i14 = IsEnabledMessageCompanion + 39;
                        ColorUtilsCompanion = i14 % 128;
                        int i15 = i14 % 2;
                        return unitFlutterError;
                    }
                });
            } else {
                final AlertDialog.Builder builder = new AlertDialog.Builder(this);
                TermsPolicyUISettings.ErrorAction.AlertDialog alertDialog = (TermsPolicyUISettings.ErrorAction.AlertDialog) errorAction;
                StringExtentionsKt.FlutterError(alertDialog.ColorUtils(), new Function1() { // from class: br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailActivity$$ExternalSyntheticLambda9
                    private static int ColorUtils = 1;
                    private static int IsEnabledMessageCompanion;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        int i11 = 2 % 2;
                        int i12 = ColorUtils + 121;
                        IsEnabledMessageCompanion = i12 % 128;
                        int i13 = i12 % 2;
                        Unit unitFlutterError = TermsPolicyDetailActivity.FlutterError(builder, (String) obj2);
                        if (i13 != 0) {
                            int i14 = 99 / 0;
                        }
                        return unitFlutterError;
                    }
                });
                StringExtentionsKt.IsEnabledMessageCompanion(alertDialog.FlutterError(), getString(br.com.xpinc.termspolicy.ui.R.string.IsEnabledMessageCompanion), new Function1() { // from class: br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailActivity$$ExternalSyntheticLambda10
                    private static int ColorUtilsCompanion = 1;
                    private static int IsEnabledMessageCompanion;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        int i11 = 2 % 2;
                        int i12 = ColorUtilsCompanion + 119;
                        IsEnabledMessageCompanion = i12 % 128;
                        int i13 = i12 % 2;
                        Unit unitIsEnabledMessageCompanion = TermsPolicyDetailActivity.IsEnabledMessageCompanion(builder, (String) obj2);
                        int i14 = ColorUtilsCompanion + 55;
                        IsEnabledMessageCompanion = i14 % 128;
                        if (i14 % 2 != 0) {
                            int i15 = 63 / 0;
                        }
                        return unitIsEnabledMessageCompanion;
                    }
                });
                StringExtentionsKt.IsEnabledMessageCompanion(alertDialog.ColorUtilsCompanion(), getString(br.com.xpinc.termspolicy.ui.R.string.FlutterError), new Function1() { // from class: br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailActivity$$ExternalSyntheticLambda11
                    private static int ColorUtils = 0;
                    private static int IsEnabledMessage = 1;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        int i11 = 2 % 2;
                        int i12 = ColorUtils + 3;
                        IsEnabledMessage = i12 % 128;
                        int i13 = i12 % 2;
                        Unit unitColorUtils = TermsPolicyDetailActivity.ColorUtils(builder, (String) obj2);
                        if (i13 == 0) {
                            int i14 = 58 / 0;
                        }
                        return unitColorUtils;
                    }
                });
                builder.create().show();
            }
        }
    }

    private static final Unit ToggleMessageCompanion(AlertDialog.Builder builder, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 77;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(builder, "");
            Intrinsics.checkNotNullParameter(str, "");
            builder.setTitle(str);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(builder, "");
        Intrinsics.checkNotNullParameter(str, "");
        builder.setTitle(str);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final Unit WakelockPlusApiCompanion(AlertDialog.Builder builder, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(builder, "");
            Intrinsics.checkNotNullParameter(str, "");
            builder.setMessage(str);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(builder, "");
        Intrinsics.checkNotNullParameter(str, "");
        builder.setMessage(str);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final void IsEnabledMessage(DialogInterface dialogInterface) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 77;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        dialogInterface.dismiss();
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        TermsPolicyDetailActivity termsPolicyDetailActivity = (TermsPolicyDetailActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(termsPolicyDetailActivity, "");
            termsPolicyDetailActivity.finish();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(termsPolicyDetailActivity, "");
        termsPolicyDetailActivity.finish();
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intent intentColorUtils = ColorUtils();
        intentColorUtils.putExtra("TERMS_SIGNED", true);
        Unit unit = Unit.INSTANCE;
        setResult(-1, intentColorUtils);
        finish();
        int i4 = WakelockPlusApi + 21;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailActivity$Companion_, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/detail/TermsPolicyDetailActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "", "p1", "Landroid/content/Intent;", "ColorUtilsCompanion", "(Landroid/content/Context;I)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static Intent ColorUtilsCompanion(Context p0, int p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = new Intent(p0, (Class<?>) TermsPolicyDetailActivity.class);
            intent.putExtra("TERM_ID", p1);
            int i2 = IsEnabledMessageCompanion + 35;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return intent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        AlertDialog.Builder builder = (AlertDialog.Builder) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 65;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(builder, str);
        int i4 = WakelockPlusApi + 125;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return unitWakelockPlusApiCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        AlertDialog.Builder builder = (AlertDialog.Builder) objArr[0];
        TermsPolicyDetailActivity termsPolicyDetailActivity = (TermsPolicyDetailActivity) objArr[1];
        String str = (String) objArr[2];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 77;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(builder, termsPolicyDetailActivity, str);
        int i4 = WakelockPlusApi + 55;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 69 / 0;
        }
        return unitIsEnabledMessage;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        TermsPolicyDetailActivity termsPolicyDetailActivity = (TermsPolicyDetailActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 61;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        int iToggleMessageCompanion = ToggleMessageCompanion(termsPolicyDetailActivity);
        if (i3 == 0) {
            int i4 = 42 / 0;
        }
        return Integer.valueOf(iToggleMessageCompanion);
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
    public final void onResume() {
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
    }

    private void ColorUtilsCompanion(ActivityTermsPolicyDetailBinding activityTermsPolicyDetailBinding) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 47;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(activityTermsPolicyDetailBinding, "");
        this.ColorUtilsCompanion = activityTermsPolicyDetailBinding;
        if (i3 != 0) {
            int i4 = 86 / 0;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        IsEnabledMessageCompanion(-1121099683, ByteChannelSequentialBase.AnonymousClass6.ColorUtils(), 1121099687, new Object[]{this, p0}, ByteChannelSequentialBase.AnonymousClass6.ColorUtils(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage());
    }

    private final void ToggleMessageCompanion() {
        IsEnabledMessageCompanion(80564008, ByteChannelSequentialBase.AnonymousClass6.ColorUtils(), -80564002, new Object[]{this}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), ByteChannelSequentialBase.AnonymousClass6.ColorUtils());
    }

    private static final Unit IsEnabledMessage(TermsPolicyDetailActivity termsPolicyDetailActivity, String str) {
        return (Unit) IsEnabledMessageCompanion(564895645, R.string.IsEnabledMessage(), -564895640, new Object[]{termsPolicyDetailActivity, str}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage());
    }

    private static /* synthetic */ void ColorUtilsCompanion(TermsPolicyDetailActivity termsPolicyDetailActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 123;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            WakelockPlusApi(termsPolicyDetailActivity);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCodec + 75;
            WakelockPlusApi = i4 % 128;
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

    private final void ColorUtilsCompanion() {
        IsEnabledMessageCompanion(-1502864777, R.string.IsEnabledMessage(), 1502864779, new Object[]{this}, ByteChannelSequentialBase.AnonymousClass6.ColorUtils(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage());
    }

    private static final Unit WakelockPlusApi(AlertDialog.Builder builder, String str) {
        return (Unit) IsEnabledMessageCompanion(-1889272043, R.string.IsEnabledMessage(), 1889272043, new Object[]{builder, str}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage());
    }

    private static final Unit ColorUtilsCompanion(TermsPolicyDetailActivity termsPolicyDetailActivity) {
        return (Unit) IsEnabledMessageCompanion(-616471011, R.string.IsEnabledMessage(), 616471018, new Object[]{termsPolicyDetailActivity}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage());
    }

    private static final Unit Messages_gKt(AlertDialog.Builder builder, String str) {
        return (Unit) IsEnabledMessageCompanion(-620789687, R.string.IsEnabledMessage(), 620789690, new Object[]{builder, str}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage());
    }

    static {
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void FlutterError(DialogInterface dialogInterface) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 99;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(dialogInterface);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(TermsPolicyDetailActivity termsPolicyDetailActivity, TermDetailContentState termDetailContentState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 47;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(termsPolicyDetailActivity, termDetailContentState);
        if (i3 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ColorUtils(TermsPolicyDetailActivity termsPolicyDetailActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 43;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(termsPolicyDetailActivity, view);
        int i4 = WakelockPlusApi + 51;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(AlertDialog.Builder builder, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 25;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return (Unit) IsEnabledMessageCompanion(-1889272043, R.string.IsEnabledMessage(), 1889272043, new Object[]{builder, str}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage());
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Intent IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intent intentWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        int i4 = WakelockPlusApiCodec + 55;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return intentWakelockPlusApiCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(TermsPolicyDetailActivity termsPolicyDetailActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 43;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        Unit unit = (Unit) IsEnabledMessageCompanion(-616471011, R.string.IsEnabledMessage(), 616471018, new Object[]{termsPolicyDetailActivity}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage());
        int i3 = WakelockPlusApiCodec + 95;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ void FlutterError(TermsPolicyDetailActivity termsPolicyDetailActivity, DialogInterface dialogInterface) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(termsPolicyDetailActivity, dialogInterface);
        int i4 = WakelockPlusApiCodec + 119;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit FlutterError(TermsPolicyDetailActivity termsPolicyDetailActivity, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 77;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        Unit unit = (Unit) IsEnabledMessageCompanion(564895645, R.string.IsEnabledMessage(), -564895640, new Object[]{termsPolicyDetailActivity, str}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage());
        int i3 = WakelockPlusApi + 39;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(View view, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(view, str);
        }
        ColorUtilsCompanion(view, str);
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(TermsPolicyDetailActivity termsPolicyDetailActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 109;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(termsPolicyDetailActivity);
        }
        IsEnabledMessage(termsPolicyDetailActivity);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(AlertDialog.Builder builder, String str) {
        return (Unit) IsEnabledMessageCompanion(-2054392074, R.string.IsEnabledMessage(), 2054392083, new Object[]{builder, str}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage());
    }

    public static /* synthetic */ Unit FlutterError(TermsPolicyDetailActivity termsPolicyDetailActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 85;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(termsPolicyDetailActivity, view);
        int i4 = WakelockPlusApi + 63;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(TermsPolicyDetailActivity termsPolicyDetailActivity, TermAccordanceState termAccordanceState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(termsPolicyDetailActivity, termAccordanceState);
        if (i3 == 0) {
            int i4 = 19 / 0;
        }
    }

    public static /* synthetic */ Unit FlutterError(AlertDialog.Builder builder, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 47;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(builder, str);
        int i4 = WakelockPlusApi + 67;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return unitToggleMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(AlertDialog.Builder builder, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 11;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessageCompanion(-620789687, R.string.IsEnabledMessage(), 620789690, new Object[]{builder, str}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage());
        int i4 = WakelockPlusApiCodec + 107;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(AlertDialog.Builder builder, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 121;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(builder, str);
        if (i3 == 0) {
            int i4 = 14 / 0;
        }
        int i5 = WakelockPlusApiCodec + 5;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return unitToggleMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(AlertDialog.Builder builder, TermsPolicyDetailActivity termsPolicyDetailActivity, String str) {
        return (Unit) IsEnabledMessageCompanion(-1075369816, R.string.IsEnabledMessage(), 1075369824, new Object[]{builder, termsPolicyDetailActivity, str}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage());
    }
}
