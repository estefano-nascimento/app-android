package br.com.xpinc.finance.activation.feedback.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import br.com.xpinc.finance.activation.databinding.ActivityDigitalAccountActivationFeedbackBinding;
import br.com.xpinc.finance.extensions.FinanceViewExtKt;
import br.com.xpinc.finance.navigations.model.activation.DigitalAccountActivationFeedbackVO;
import br.com.xpinc.finance.navigations.model.activation.ToDigitalAccountActivationFeedback;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.extensions.ToolbarExtKt;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import br.com.xpinc.stock.analysis.watchlist.list.data.StockMarketManagerImp$$ExternalSyntheticLambda5;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.jakewharton.rxbinding2.widget.RxToolbar$$ExternalSyntheticLambda1;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.LinkText;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Random;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o._CREATION;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\n\u001a\u00020\u000f8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001b\u0010\r\u001a\u00020\u00128CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u0013\u001a\u0004\b\u0010\u0010\u0014"}, d2 = {"Lbr/com/xpinc/finance/activation/feedback/presentation/DigitalAccountActivationFeedbackActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "", "FlutterError", "(Z)V", "Lbr/com/xpinc/finance/activation/databinding/ActivityDigitalAccountActivationFeedbackBinding;", "ColorUtils", "Lbr/com/xpinc/finance/activation/databinding/ActivityDigitalAccountActivationFeedbackBinding;", "Lbr/com/xpinc/finance/activation/feedback/presentation/DigitalAccountActivationFeedbackViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/finance/activation/feedback/presentation/DigitalAccountActivationFeedbackViewModel;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountActivationFeedbackActivity extends BaseMvvmActivity {
    private static char[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessageCompanion;
    private static int ToggleMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private ActivityDigitalAccountActivationFeedbackBinding ColorUtilsCompanion;
    private final ViewModelDelegate FlutterError;
    private static final byte[] $$c = {72, -116, 71, 34};
    private static final int $$d = 183;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {107, -28, -105, 108, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 151;
    private static int Messages_gKt = 1;
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApiCompanion = 1;

    private static String $$e(short s, byte b, short s2) {
        byte[] bArr = $$c;
        int i = 4 - (s * 3);
        int i2 = b * 4;
        int i3 = 106 - s2;
        byte[] bArr2 = new byte[1 - i2];
        int i4 = 0 - i2;
        int i5 = -1;
        if (bArr == null) {
            i5 = -1;
            i3 = (-i) + i3;
            i++;
        }
        while (true) {
            int i6 = i5 + 1;
            bArr2[i6] = (byte) i3;
            if (i6 == i4) {
                return new String(bArr2, 0);
            }
            int i7 = i3;
            i5 = i6;
            i3 = (-bArr[i]) + i7;
            i++;
        }
    }

    public static /* synthetic */ Object FlutterError(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~((~i5) | i7);
        int i9 = ~i4;
        int i10 = i8 | (~(i9 | i5)) | (~(i2 | i5));
        int i11 = i7 | i5;
        int i12 = i9 | i11;
        int i13 = i2 + i5 + i3 + ((-1542968645) * i) + (1789173782 * i6);
        int i14 = i13 * i13;
        int i15 = (1553370224 * i2) + 752877568 + ((-368479342) * i5) + (i10 * 1186558865) + (1921849566 * i11) + (1186558865 * i12) + ((-1555038208) * i3) + (1802502144 * i) + (148897792 * i6) + (289275904 * i14);
        int i16 = (i2 * (-930071408)) + 1959937684 + (i5 * (-930070194)) + (i10 * 607) + (i11 * (-1214)) + (i12 * 607) + (i3 * (-930070801)) + (i * 1059663509) + (i6 * (-1428764534)) + (i14 * 484573184);
        int i17 = i15 + (i16 * i16 * 411172864);
        return i17 != 1 ? i17 != 2 ? ColorUtils(objArr) : IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    private static void a(short s, short s2, byte b, Object[] objArr) {
        byte[] bArr = $$a;
        int i = 73 - (s2 * 3);
        int i2 = 36 - (b * 3);
        byte[] bArr2 = new byte[25 - s];
        int i3 = 24 - s;
        int i4 = -1;
        if (bArr == null) {
            i = i3 + i2;
            i2 = i2;
            i4 = -1;
        }
        while (true) {
            int i5 = i4 + 1;
            bArr2[i5] = (byte) i;
            if (i5 == i3) {
                objArr[0] = new String(bArr2, 0);
                return;
            }
            int i6 = i2 + 1;
            i += bArr[i6];
            i2 = i6;
            i4 = i5;
        }
    }

    public DigitalAccountActivationFeedbackActivity() {
        final DigitalAccountActivationFeedbackActivity digitalAccountActivationFeedbackActivity = this;
        this.FlutterError = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(DigitalAccountActivationFeedbackViewModel.class), digitalAccountActivationFeedbackActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.finance.activation.feedback.presentation.DigitalAccountActivationFeedbackActivity$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 93;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return digitalAccountActivationFeedbackActivity.getVmFactory();
                }
                digitalAccountActivationFeedbackActivity.getVmFactory();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 35;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                if (i3 != 0) {
                    int i4 = 47 / 0;
                }
                return daggerViewModelFactoryColorUtilsCompanion;
            }
        });
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        DigitalAccountActivationFeedbackActivity digitalAccountActivationFeedbackActivity = (DigitalAccountActivationFeedbackActivity) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        digitalAccountActivationFeedbackActivity.FlutterError(zBooleanValue);
        int i4 = WakelockPlusApiCompanion + 81;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 63 / 0;
        }
        return null;
    }

    static {
        ToggleMessage = 0;
        IsEnabledMessage();
        IsEnabledMessageCompanion = new KProperty[]{Reflection.property1(new PropertyReference1Impl(DigitalAccountActivationFeedbackActivity.class, "vm", "getVm()Lbr/com/xpinc/finance/activation/feedback/presentation/DigitalAccountActivationFeedbackViewModel;", 0))};
        Object obj = null;
        INSTANCE = new Companion(null);
        int i = Messages_gKt + 83;
        ToggleMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final DigitalAccountActivationFeedbackViewModel ColorUtils() {
        ViewModelDelegate viewModelDelegate;
        DigitalAccountActivationFeedbackActivity digitalAccountActivationFeedbackActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            viewModelDelegate = this.FlutterError;
            digitalAccountActivationFeedbackActivity = this;
            kProperty = IsEnabledMessageCompanion[1];
        } else {
            viewModelDelegate = this.FlutterError;
            digitalAccountActivationFeedbackActivity = this;
            kProperty = IsEnabledMessageCompanion[0];
        }
        return (DigitalAccountActivationFeedbackViewModel) viewModelDelegate.FlutterError(digitalAccountActivationFeedbackActivity, kProperty);
    }

    /* JADX INFO: renamed from: br.com.xpinc.finance.activation.feedback.presentation.DigitalAccountActivationFeedbackActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/activation/feedback/presentation/DigitalAccountActivationFeedbackActivity$Companion_;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;", "Lbr/com/xpinc/finance/navigations/model/activation/ToDigitalAccountActivationFeedback;", "<init>", "()V", "Landroid/content/Context;", "p0", "p1", "Landroid/content/Intent;", "ColorUtils", "(Landroid/content/Context;Lbr/com/xpinc/finance/navigations/model/activation/ToDigitalAccountActivationFeedback;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion implements IntentResolver<ToDigitalAccountActivationFeedback> {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Override // br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver
        public final /* synthetic */ Intent ColorUtilsCompanion(Context context, NavDirection navDirection) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 39;
            IsEnabledMessage = i2 % 128;
            Object obj = null;
            ToDigitalAccountActivationFeedback toDigitalAccountActivationFeedback = (ToDigitalAccountActivationFeedback) navDirection;
            if (i2 % 2 == 0) {
                ColorUtils(context, toDigitalAccountActivationFeedback);
                obj.hashCode();
                throw null;
            }
            Intent intentColorUtils = ColorUtils(context, toDigitalAccountActivationFeedback);
            int i3 = IsEnabledMessage + 65;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                return intentColorUtils;
            }
            throw null;
        }

        private static Intent ColorUtils(Context p0, ToDigitalAccountActivationFeedback p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intent = new Intent(p0, (Class<?>) DigitalAccountActivationFeedbackActivity.class);
            intent.putExtra("FEEDBACK_VO_EXTRA", p1.getVo());
            int i2 = IsEnabledMessage + 15;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return intent;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        DigitalAccountActivationFeedbackActivity digitalAccountActivationFeedbackActivity = (DigitalAccountActivationFeedbackActivity) objArr[0];
        Bundle bundle = (Bundle) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(bundle);
        ActivityDigitalAccountActivationFeedbackBinding activityDigitalAccountActivationFeedbackBindingIsEnabledMessageCompanion = ActivityDigitalAccountActivationFeedbackBinding.IsEnabledMessageCompanion(digitalAccountActivationFeedbackActivity.getLayoutInflater());
        digitalAccountActivationFeedbackActivity.ColorUtilsCompanion = activityDigitalAccountActivationFeedbackBindingIsEnabledMessageCompanion;
        if (activityDigitalAccountActivationFeedbackBindingIsEnabledMessageCompanion == null) {
            int i4 = IsEnabledMessage + 45;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityDigitalAccountActivationFeedbackBindingIsEnabledMessageCompanion = null;
        }
        digitalAccountActivationFeedbackActivity.setContentView(activityDigitalAccountActivationFeedbackBindingIsEnabledMessageCompanion.ColorUtils());
        digitalAccountActivationFeedbackActivity.ColorUtilsCompanion();
        digitalAccountActivationFeedbackActivity.IsEnabledMessageCompanion();
        return null;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 61;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils().IsEnabledMessage();
            obj.hashCode();
            throw null;
        }
        ColorUtils().IsEnabledMessage();
        int i3 = IsEnabledMessage + 29;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 11;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ActivityDigitalAccountActivationFeedbackBinding activityDigitalAccountActivationFeedbackBinding = this.ColorUtilsCompanion;
        if (activityDigitalAccountActivationFeedbackBinding == null) {
            int i5 = i2 + 23;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            activityDigitalAccountActivationFeedbackBinding = null;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i6 != 0) {
                activityDigitalAccountActivationFeedbackBinding.hashCode();
                throw null;
            }
        }
        SomaToolbar somaToolbar = activityDigitalAccountActivationFeedbackBinding.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(somaToolbar, "");
        ToolbarExtKt.FlutterError(somaToolbar, this, null, false, Integer.valueOf(R.drawable.WakelockPlusApiCompanionExternalSyntheticLambda0), new Function0() { // from class: br.com.xpinc.finance.activation.feedback.presentation.DigitalAccountActivationFeedbackActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = 2 % 2;
                int i8 = FlutterError + 81;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
                Unit unitColorUtils = DigitalAccountActivationFeedbackActivity.ColorUtils(this.IsEnabledMessageCompanion);
                int i10 = ColorUtils + 97;
                FlutterError = i10 % 128;
                if (i10 % 2 == 0) {
                    return unitColorUtils;
                }
                throw null;
            }
        }, 6);
        int i7 = IsEnabledMessage + 21;
        WakelockPlusApiCompanion = i7 % 128;
        int i8 = i7 % 2;
    }

    private static final Unit ColorUtilsCompanion(DigitalAccountActivationFeedbackActivity digitalAccountActivationFeedbackActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountActivationFeedbackActivity, "");
        digitalAccountActivationFeedbackActivity.ColorUtils().IsEnabledMessage();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 25;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void IsEnabledMessageCompanion(DigitalAccountActivationFeedbackActivity digitalAccountActivationFeedbackActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(digitalAccountActivationFeedbackActivity, "");
            digitalAccountActivationFeedbackActivity.ColorUtils().IsEnabledMessage();
            throw null;
        }
        Intrinsics.checkNotNullParameter(digitalAccountActivationFeedbackActivity, "");
        digitalAccountActivationFeedbackActivity.ColorUtils().IsEnabledMessage();
        int i3 = IsEnabledMessage + 13;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(final DigitalAccountActivationFeedbackActivity digitalAccountActivationFeedbackActivity, DigitalAccountActivationFeedbackVO digitalAccountActivationFeedbackVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountActivationFeedbackActivity, "");
        ActivityDigitalAccountActivationFeedbackBinding activityDigitalAccountActivationFeedbackBinding = digitalAccountActivationFeedbackActivity.ColorUtilsCompanion;
        if (activityDigitalAccountActivationFeedbackBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApiCompanion + 53;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            activityDigitalAccountActivationFeedbackBinding = null;
        }
        activityDigitalAccountActivationFeedbackBinding.IsEnabledMessageCompanion.setImageResource(digitalAccountActivationFeedbackVO.getIllustration());
        LinkText linkText = activityDigitalAccountActivationFeedbackBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(linkText, "");
        FinanceViewExtKt.ColorUtilsCompanion(linkText, digitalAccountActivationFeedbackVO.getShowLink());
        activityDigitalAccountActivationFeedbackBinding.WakelockPlusApi.setText(digitalAccountActivationFeedbackVO.getTitle());
        activityDigitalAccountActivationFeedbackBinding.ColorUtilsCompanion.setText(digitalAccountActivationFeedbackVO.getDescription());
        activityDigitalAccountActivationFeedbackBinding.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.finance.activation.feedback.presentation.DigitalAccountActivationFeedbackActivity$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 63;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                DigitalAccountActivationFeedbackActivity.IsEnabledMessageCompanion(this.ColorUtils, view);
                int i9 = IsEnabledMessage + 73;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
            }
        });
        activityDigitalAccountActivationFeedbackBinding.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.finance.activation.feedback.presentation.DigitalAccountActivationFeedbackActivity$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 13;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                DigitalAccountActivationFeedbackActivity.$r8$lambda$iT4_qGmf_v6wbJ0xk6r76Vnzrhc(view);
                if (i8 == 0) {
                    throw null;
                }
                int i9 = FlutterError + 73;
                ColorUtilsCompanion = i9 % 128;
                if (i9 % 2 != 0) {
                    int i10 = 9 / 0;
                }
            }
        });
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        DigitalAccountActivationFeedbackActivity digitalAccountActivationFeedbackActivity = this;
        ColorUtils().ColorUtilsCompanion().observe(digitalAccountActivationFeedbackActivity, new DigitalAccountActivationFeedbackActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.finance.activation.feedback.presentation.DigitalAccountActivationFeedbackActivity$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 109;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = DigitalAccountActivationFeedbackActivity.IsEnabledMessage(this.FlutterError, (DigitalAccountActivationFeedbackVO) obj);
                int i5 = ColorUtilsCompanion + 61;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        }));
        ColorUtils().ColorUtils().observe(digitalAccountActivationFeedbackActivity, new DigitalAccountActivationFeedbackActivity$sam$androidx_lifecycle_Observer$0(new DigitalAccountActivationFeedbackActivity$observeViewModel$2(this)));
        int i2 = WakelockPlusApiCompanion + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private final void FlutterError(boolean p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        if (p0) {
            int i5 = i3 + 61;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                setResult(-1);
            } else {
                setResult(-1);
                throw null;
            }
        }
        finish();
        int i6 = WakelockPlusApiCompanion + 109;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    private static void b(boolean z, int[] iArr, byte[] bArr, Object[] objArr) throws Throwable {
        int i;
        int i2;
        char[] cArr;
        char c;
        int i3 = 2 % 2;
        _CREATION _creation = new _CREATION();
        int i4 = 0;
        int i5 = iArr[0];
        int i6 = iArr[1];
        int i7 = iArr[2];
        int i8 = iArr[3];
        char[] cArr2 = ColorUtilsCompanion;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i9 = 0;
            while (i9 < length) {
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[i4] = Integer.valueOf(cArr2[i9]);
                    Object objColorUtils = ICustomTabsService.ColorUtils(515509154);
                    if (objColorUtils == null) {
                        byte b = (byte) i4;
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 65427), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 3079, 40 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), -452356506, false, $$e(b, b2, (byte) (b2 + 2)), new Class[]{Integer.TYPE});
                    }
                    cArr3[i9] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i9++;
                    i4 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr3;
        }
        char[] cArr4 = new char[i6];
        System.arraycopy(cArr2, i5, cArr4, 0, i6);
        if (bArr != null) {
            int i10 = $11 + 93;
            $10 = i10 % 128;
            if (i10 % 2 != 0) {
                cArr = new char[i6];
                _creation.FlutterError = 1;
                c = 1;
            } else {
                cArr = new char[i6];
                _creation.FlutterError = 0;
                c = 0;
            }
            while (_creation.FlutterError < i6) {
                if (bArr[_creation.FlutterError] == 1) {
                    int i11 = $10 + 49;
                    $11 = i11 % 128;
                    if (i11 % 2 == 0) {
                        int i12 = _creation.FlutterError;
                        Object[] objArr3 = {Integer.valueOf(cArr4[_creation.FlutterError]), Integer.valueOf(c)};
                        Object objColorUtils2 = ICustomTabsService.ColorUtils(-1316338894);
                        if (objColorUtils2 == null) {
                            byte b3 = (byte) 0;
                            byte b4 = b3;
                            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getJumpTapTimeout() >> 16), (ViewConfiguration.getPressedStateDuration() >> 16) + 981, 47 - ImageFormat.getBitsPerPixel(0), 1245306614, false, $$e(b3, b4, (byte) (b4 + 1)), new Class[]{Integer.TYPE, Integer.TYPE});
                        }
                        Object obj = null;
                        cArr[i12] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                        obj.hashCode();
                        throw null;
                    }
                    int i13 = _creation.FlutterError;
                    Object[] objArr4 = {Integer.valueOf(cArr4[_creation.FlutterError]), Integer.valueOf(c)};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(-1316338894);
                    if (objColorUtils3 == null) {
                        byte b5 = (byte) 0;
                        byte b6 = b5;
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getTapTimeout() >> 16), 981 - View.MeasureSpec.getSize(0), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 48, 1245306614, false, $$e(b5, b6, (byte) (b6 + 1)), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr[i13] = ((Character) ((Method) objColorUtils3).invoke(null, objArr4)).charValue();
                } else {
                    int i14 = _creation.FlutterError;
                    Object[] objArr5 = {Integer.valueOf(cArr4[_creation.FlutterError]), Integer.valueOf(c)};
                    Object objColorUtils4 = ICustomTabsService.ColorUtils(1757979146);
                    if (objColorUtils4 == null) {
                        objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), 219 - ImageFormat.getBitsPerPixel(0), (Process.myPid() >> 22) + 27, -1820639282, false, "f", new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr[i14] = ((Character) ((Method) objColorUtils4).invoke(null, objArr5)).charValue();
                }
                c = cArr[_creation.FlutterError];
                Object[] objArr6 = {_creation, _creation};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(-1513402235);
                if (objColorUtils5 == null) {
                    byte b7 = (byte) 0;
                    byte b8 = b7;
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) (65428 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), ((byte) KeyEvent.getModifierMetaStateMask()) + Ascii.HT, TextUtils.getTrimmedLength("") + 40, 1584975169, false, $$e(b7, b8, b8), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils5).invoke(null, objArr6);
            }
            cArr4 = cArr;
        }
        if (i8 > 0) {
            int i15 = $11 + 59;
            $10 = i15 % 128;
            int i16 = i15 % 2;
            char[] cArr5 = new char[i6];
            i = 0;
            System.arraycopy(cArr4, 0, cArr5, 0, i6);
            int i17 = i6 - i8;
            System.arraycopy(cArr5, 0, cArr4, i17, i8);
            System.arraycopy(cArr5, i8, cArr4, 0, i17);
        } else {
            i = 0;
        }
        if (z) {
            char[] cArr6 = new char[i6];
            while (true) {
                _creation.FlutterError = i;
                if (_creation.FlutterError >= i6) {
                    break;
                }
                cArr6[_creation.FlutterError] = cArr4[(i6 - _creation.FlutterError) - 1];
                i = _creation.FlutterError + 1;
            }
            cArr4 = cArr6;
        }
        if (i7 > 0) {
            int i18 = $10 + 11;
            $11 = i18 % 128;
            int i19 = i18 % 2;
            _creation.FlutterError = 0;
            int i20 = $11 + 91;
            $10 = i20 % 128;
            if (i20 % 2 != 0) {
                int i21 = 3 % 2;
            }
            while (_creation.FlutterError < i6) {
                int i22 = $10 + 95;
                $11 = i22 % 128;
                if (i22 % 2 == 0) {
                    cArr4[_creation.FlutterError] = (char) (cArr4[_creation.FlutterError] + iArr[4]);
                    int i23 = _creation.FlutterError;
                    i2 = 0;
                } else {
                    cArr4[_creation.FlutterError] = (char) (cArr4[_creation.FlutterError] - iArr[2]);
                    i2 = _creation.FlutterError + 1;
                }
                _creation.FlutterError = i2;
            }
        }
        String str = new String(cArr4);
        int i24 = $10 + 123;
        $11 = i24 % 128;
        if (i24 % 2 != 0) {
            objArr[0] = str;
        } else {
            int i25 = 59 / 0;
            objArr[0] = str;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char absoluteGravity = (char) Gravity.getAbsoluteGravity(0, 0);
            int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 873;
            int i2 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 35;
            byte[] bArr = $$a;
            byte b = bArr[15];
            Object[] objArr2 = new Object[1];
            a(b, b, (byte) (-bArr[34]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(absoluteGravity, packedPositionChild, i2, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(true, new int[]{0, 22, 141, 0}, new byte[]{0, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 1, 0, 1, 0, 1, 0, 0, 1}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(true, new int[]{22, 15, 191, 0}, new byte[]{0, 0, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 1, 1, 1}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
            int iMyPid = 872 - (Process.myPid() >> 22);
            int iMyTid = 35 - (Process.myTid() >> 22);
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a((byte) (-bArr2[23]), (byte) (-bArr2[18]), bArr2[22], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(minimumFlingVelocity, iMyPid, iMyTid, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i3 = IsEnabledMessage + 119;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0) + 1);
                int offsetBefore = TextUtils.getOffsetBefore("", 0) + 872;
                int fadingEdgeLength = 35 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr3[24], bArr3[8], bArr3[15], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, offsetBefore, fadingEdgeLength, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iNextInt = new Random().nextInt();
            int i7 = ~iNextInt;
            int i8 = (((1308399802 + ((iNextInt | 25388419) * (-859))) + (((~(iNextInt | (-16843778))) | (~(25388419 | i7))) * 859)) + (((~((-1130202114) | i7)) | 1113358336) * 859)) - 1570187397;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(true, new int[]{37, 16, 56, 10}, new byte[]{0, 1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 1, 0, 0}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(false, new int[]{53, 16, 0, 0}, new byte[]{1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 1, 0, 1, 1}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-1046426850};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) View.resolveSizeAndState(0, 0, 0), TextUtils.getTrimmedLength("") + 1188, 33 - (ViewConfiguration.getJumpTapTimeout() >> 16), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1570187397, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cArgb = (char) Color.argb(0, 0, 0, 0);
                    int deadChar = KeyEvent.getDeadChar(0, 0) + 872;
                    int i11 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 34;
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[24], bArr4[8], bArr4[15], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cArgb, deadChar, i11, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), 1090 - Color.blue(0), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char windowTouchSlop = (char) (ViewConfiguration.getWindowTouchSlop() >> 8);
                    int iIndexOf = 872 - TextUtils.indexOf("", "", 0, 0);
                    int iIndexOf2 = 34 - TextUtils.indexOf((CharSequence) "", '0');
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr5[24], bArr5[8], bArr5[15], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(windowTouchSlop, iIndexOf, iIndexOf2, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(true, new int[]{0, 22, 141, 0}, new byte[]{0, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 1, 0, 1, 0, 1, 0, 0, 1}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(true, new int[]{22, 15, 191, 0}, new byte[]{0, 0, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 1, 1, 1}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cMyTid = (char) (Process.myTid() >> 22);
                        int gidForName = Process.getGidForName("") + 873;
                        int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 35;
                        byte[] bArr6 = $$a;
                        Object[] objArr16 = new Object[1];
                        a((byte) (-bArr6[23]), (byte) (-bArr6[18]), bArr6[22], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cMyTid, gidForName, iNormalizeMetaState, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        int i12 = 873 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                        int iIndexOf3 = TextUtils.indexOf((CharSequence) "", '0') + 36;
                        byte[] bArr7 = $$a;
                        byte b2 = bArr7[15];
                        Object[] objArr17 = new Object[1];
                        a(b2, b2, (byte) (-bArr7[34]), objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), i12, iIndexOf3, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        int i13 = ((int[]) objArr[3])[0];
        int i14 = ((int[]) objArr[2])[0];
        if (i14 != i13) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i15 = WakelockPlusApiCompanion + 101;
                IsEnabledMessage = i15 % 128;
                int i16 = i15 % 2;
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            throw new RuntimeException(String.valueOf(i14));
        }
        Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i17 = ((int[]) objArr[0])[0];
        int i18 = ((int[]) objArr[2])[0];
        int i19 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int i20 = ~((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().touchscreen;
        int i21 = i17 + (((~((-634285323) | i20)) | 84044810) * (-241)) + 1929979262 + (((~(i20 | (-550240513))) | 437260400) * 241);
        int i22 = (i21 << 13) ^ i21;
        int i23 = i22 ^ (i22 >>> 17);
        ((int[]) objArr18[0])[0] = i23 ^ (i23 << 5);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        DigitalAccountActivationFeedbackActivity digitalAccountActivationFeedbackActivity = (DigitalAccountActivationFeedbackActivity) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 == 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 113;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 16 / 0;
        }
        return null;
    }

    static void IsEnabledMessage() {
        ColorUtilsCompanion = new char[]{7713, 7849, 7851, 7847, 7865, 7864, 7851, 7844, 8029, 8030, 7854, 7824, 7808, 7843, 7814, 7819, 7854, 7844, 7840, 7845, 7851, 7849, 7887, 8053, 8055, 8048, 8050, 8056, 8063, 8007, 8007, 8062, 8054, 8045, 8058, 8056, 8058, 7790, 7903, 7935, 7874, 7875, 7896, 7714, 7934, 7934, 7872, 7934, 7932, 7929, 7926, 7923, 7875, 7785, 7739, 7737, 7732, 7724, 7731, 7731, 7723, 7741, 7689, 7735, 7728, 7688, 7684, 7732, 7737};
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        FlutterError(StockMarketManagerImp$$ExternalSyntheticLambda5.IsEnabledMessage(), -468993503, new Object[]{this}, (-625129006) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_prepend_shortcut_label).substring(0, 5).length(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), 468993504, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_shift_shortcut_label).substring(0, 6).codePointAt(0) - 1862277950);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 != 0) {
            int i4 = 34 / 0;
        }
        int i5 = IsEnabledMessage + 119;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = IsEnabledMessage + 65;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 42 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        FlutterError(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1857688216, -1419223041, new Object[]{this, p0}, StockMarketManagerImp$$ExternalSyntheticLambda5.IsEnabledMessage(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), 1419223041, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_error_no_fingerprints).substring(0, 1).codePointAt(0) + 1292934534);
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                Callback.onClick_exit();
                int i4 = 41 / 0;
            } else {
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtilsCompanion(DigitalAccountActivationFeedbackActivity digitalAccountActivationFeedbackActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(digitalAccountActivationFeedbackActivity);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanion + 111;
            IsEnabledMessage = i4 % 128;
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

    public static /* synthetic */ void $r8$lambda$iT4_qGmf_v6wbJ0xk6r76Vnzrhc(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(view);
        int i4 = IsEnabledMessage + 43;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(DigitalAccountActivationFeedbackActivity digitalAccountActivationFeedbackActivity, DigitalAccountActivationFeedbackVO digitalAccountActivationFeedbackVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(digitalAccountActivationFeedbackActivity, digitalAccountActivationFeedbackVO);
        int i4 = IsEnabledMessage + 121;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit ColorUtils(DigitalAccountActivationFeedbackActivity digitalAccountActivationFeedbackActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(digitalAccountActivationFeedbackActivity);
        int i4 = WakelockPlusApiCompanion + 99;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(DigitalAccountActivationFeedbackActivity digitalAccountActivationFeedbackActivity, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(digitalAccountActivationFeedbackActivity, view);
        int i4 = IsEnabledMessage + 11;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
