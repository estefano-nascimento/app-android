package br.com.xpinc.pix.withdraw.places.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import br.com.xpinc.finance.navigations.model.pix.ToPixWithdrawPlaces;
import br.com.xpinc.finance.navigations.model.pix.ToPixWithdrawSearch;
import br.com.xpinc.financecomponenents.extensions.ToolbarExtKt;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import br.com.xpinc.pix.withdraw.R;
import br.com.xpinc.pix.withdraw.databinding.ActivityPixWithdrawPlacesBinding;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.samsung.android.sdk.samsungpay.v2.payment.MstManager;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import com.xpinc.soma.progress.R;
import com.xpinc.soma.toolbar.SomaToolbar;
import io.ktor.http.ParametersKt;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsCallbackDefault;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003R\"\u0010\f\u001a\u00020\u000b8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0013\u001a\u00020\u00188CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001a\u001a\u00020\u001c8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001d"}, d2 = {"Lbr/com/xpinc/pix/withdraw/places/presentation/PixWithdrawPlacesActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "ToggleMessage", "Messages_gKt", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "navigator", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "getNavigator", "()Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "setNavigator", "(Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;)V", "Lbr/com/xpinc/pix/withdraw/places/presentation/PixWithdrawPlacesViewModel;", "FlutterError", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "ColorUtilsCompanion", "()Lbr/com/xpinc/pix/withdraw/places/presentation/PixWithdrawPlacesViewModel;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/pix/withdraw/places/presentation/PixWithdrawPlacesAdapter;", "Lkotlin/Lazy;", "ColorUtils", "()Lbr/com/xpinc/pix/withdraw/places/presentation/PixWithdrawPlacesAdapter;", "Lbr/com/xpinc/pix/withdraw/databinding/ActivityPixWithdrawPlacesBinding;", "Lbr/com/xpinc/pix/withdraw/databinding/ActivityPixWithdrawPlacesBinding;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixWithdrawPlacesActivity extends BaseMvvmActivity {
    private static int ArtificialStackFrames;
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static long IsEnabledMessage;
    private static char ToggleMessageCompanion;
    private static int WakelockPlusApiCompanion;
    private ActivityPixWithdrawPlacesBinding ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ViewModelDelegate IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesActivity$$ExternalSyntheticLambda0
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            PixWithdrawPlacesAdapter pixWithdrawPlacesAdapterIsEnabledMessageCompanion;
            int i = 2 % 2;
            int i2 = FlutterError + 7;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                pixWithdrawPlacesAdapterIsEnabledMessageCompanion = PixWithdrawPlacesActivity.IsEnabledMessageCompanion();
                int i3 = 92 / 0;
            } else {
                pixWithdrawPlacesAdapterIsEnabledMessageCompanion = PixWithdrawPlacesActivity.IsEnabledMessageCompanion();
            }
            int i4 = FlutterError + 75;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 50 / 0;
            }
            return pixWithdrawPlacesAdapterIsEnabledMessageCompanion;
        }
    });

    @Inject
    public Navigator navigator;
    private static final byte[] $$c = {107, 66, -42, 41};
    private static final int $$d = 99;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {123, -7, -104, -62, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 115;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 0;
    private static int Messages_gKt = 1;

    /* JADX WARN: Removed duplicated region for block: B:20:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0023 -> B:23:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r6, int r7, short r8) {
        /*
            byte[] r0 = br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesActivity.$$c
            int r6 = r6 + 65
            int r8 = r8 * 3
            int r8 = r8 + 1
            int r7 = r7 + 4
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r7
            r6 = r8
            r4 = r2
            goto L29
        L13:
            r3 = r2
        L14:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r8) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            r4 = r0[r7]
            r5 = r3
            r3 = r7
            r7 = r4
            r4 = r5
        L29:
            int r7 = -r7
            int r6 = r6 + r7
            r7 = r3
            r3 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesActivity.$$e(byte, int, short):java.lang.String");
    }

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~((~i) | i7);
        int i9 = ~i6;
        int i10 = i8 | (~(i9 | i)) | (~(i5 | i));
        int i11 = i7 | i;
        int i12 = i9 | i11;
        int i13 = i5 + i + i2 + ((-1542968645) * i4) + (1789173782 * i3);
        int i14 = i13 * i13;
        int i15 = (1553370224 * i5) + 752877568 + ((-368479342) * i) + (i10 * 1186558865) + (1921849566 * i11) + (1186558865 * i12) + ((-1555038208) * i2) + (1802502144 * i4) + (148897792 * i3) + (289275904 * i14);
        int i16 = (i5 * (-930071408)) + 1959937684 + (i * (-930070194)) + (i10 * 607) + (i11 * (-1214)) + (i12 * 607) + (i2 * (-930070801)) + (i4 * 1059663509) + (i3 * (-1428764534)) + (i14 * 484573184);
        int i17 = i15 + (i16 * i16 * 411172864);
        return i17 != 1 ? i17 != 2 ? ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0027 -> B:23:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, byte r7, byte r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 3
            int r6 = 36 - r6
            byte[] r0 = br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesActivity.$$a
            int r1 = r8 + 10
            int r7 = r7 * 3
            int r7 = r7 + 67
            byte[] r1 = new byte[r1]
            int r8 = r8 + 9
            r2 = 0
            if (r0 != 0) goto L17
            r7 = r6
            r3 = r8
            r4 = r2
            goto L2f
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r8) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L27:
            int r6 = r6 + 1
            r3 = r0[r6]
            r5 = r7
            r7 = r6
            r6 = r3
            r3 = r5
        L2f:
            int r6 = -r6
            int r6 = r6 + r3
            r3 = r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesActivity.a(byte, byte, byte, java.lang.Object[]):void");
    }

    public PixWithdrawPlacesActivity() {
        final PixWithdrawPlacesActivity pixWithdrawPlacesActivity = this;
        this.IsEnabledMessageCompanion = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(PixWithdrawPlacesViewModel.class), pixWithdrawPlacesActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesActivity$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            private DaggerViewModelFactory FlutterError() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 69;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = pixWithdrawPlacesActivity.getVmFactory();
                int i4 = ColorUtilsCompanion + 69;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 57;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return FlutterError();
                }
                FlutterError();
                throw null;
            }
        });
    }

    public final Navigator getNavigator() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        Navigator navigator = this.navigator;
        Object obj = null;
        if (navigator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 25;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return navigator;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/pix/withdraw/places/presentation/PixWithdrawPlacesActivity$Companion_;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;", "Lbr/com/xpinc/finance/navigations/model/pix/ToPixWithdrawPlaces;", "<init>", "()V", "Landroid/content/Context;", "p0", "p1", "Landroid/content/Intent;", "ColorUtils", "(Landroid/content/Context;Lbr/com/xpinc/finance/navigations/model/pix/ToPixWithdrawPlaces;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion implements IntentResolver<ToPixWithdrawPlaces> {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Override // br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver
        public final /* synthetic */ Intent ColorUtilsCompanion(Context context, NavDirection navDirection) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 71;
            ColorUtils = i2 % 128;
            ToPixWithdrawPlaces toPixWithdrawPlaces = (ToPixWithdrawPlaces) navDirection;
            if (i2 % 2 != 0) {
                ColorUtils(context, toPixWithdrawPlaces);
                throw null;
            }
            Intent intentColorUtils = ColorUtils(context, toPixWithdrawPlaces);
            int i3 = IsEnabledMessage + 113;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return intentColorUtils;
        }

        private static Intent ColorUtils(Context p0, ToPixWithdrawPlaces p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intent = new Intent(p0, (Class<?>) PixWithdrawPlacesActivity.class);
            intent.putExtra("PIX_BUNDLE_SEARCH", p1.getData());
            int i2 = IsEnabledMessage + 41;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 80 / 0;
            }
            return intent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        ArtificialStackFrames = 1;
        IsEnabledMessage();
        ColorUtilsCompanion = new KProperty[]{Reflection.property1(new PropertyReference1Impl(PixWithdrawPlacesActivity.class, "vm", "getVm()Lbr/com/xpinc/pix/withdraw/places/presentation/PixWithdrawPlacesViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = ToggleMessage + 97;
        ArtificialStackFrames = i % 128;
        if (i % 2 == 0) {
            int i2 = 25 / 0;
        }
    }

    private final PixWithdrawPlacesViewModel ColorUtilsCompanion() {
        ViewModelDelegate viewModelDelegate;
        PixWithdrawPlacesActivity pixWithdrawPlacesActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = Messages_gKt + 89;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            viewModelDelegate = this.IsEnabledMessageCompanion;
            pixWithdrawPlacesActivity = this;
            kProperty = ColorUtilsCompanion[0];
        } else {
            viewModelDelegate = this.IsEnabledMessageCompanion;
            pixWithdrawPlacesActivity = this;
            kProperty = ColorUtilsCompanion[0];
        }
        PixWithdrawPlacesViewModel pixWithdrawPlacesViewModel = (PixWithdrawPlacesViewModel) viewModelDelegate.FlutterError(pixWithdrawPlacesActivity, kProperty);
        int i3 = WakelockPlusApi + 93;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return pixWithdrawPlacesViewModel;
    }

    private final PixWithdrawPlacesAdapter ColorUtils() {
        PixWithdrawPlacesAdapter pixWithdrawPlacesAdapter;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            pixWithdrawPlacesAdapter = (PixWithdrawPlacesAdapter) this.FlutterError.getValue();
            int i3 = 37 / 0;
        } else {
            pixWithdrawPlacesAdapter = (PixWithdrawPlacesAdapter) this.FlutterError.getValue();
        }
        int i4 = WakelockPlusApi + 27;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return pixWithdrawPlacesAdapter;
        }
        throw null;
    }

    private static final PixWithdrawPlacesAdapter FlutterError() {
        int i = 2 % 2;
        PixWithdrawPlacesAdapter pixWithdrawPlacesAdapter = new PixWithdrawPlacesAdapter();
        int i2 = Messages_gKt + 91;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return pixWithdrawPlacesAdapter;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 111;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            super.onCreate(p0);
            ActivityPixWithdrawPlacesBinding activityPixWithdrawPlacesBinding = (ActivityPixWithdrawPlacesBinding) DataBindingUtil.setContentView(this, R.layout.ColorUtilsCompanion);
            this.ColorUtils = activityPixWithdrawPlacesBinding;
            if (activityPixWithdrawPlacesBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityPixWithdrawPlacesBinding = null;
            }
            activityPixWithdrawPlacesBinding.FlutterError(ColorUtilsCompanion());
            ActivityPixWithdrawPlacesBinding activityPixWithdrawPlacesBinding2 = this.ColorUtils;
            if (activityPixWithdrawPlacesBinding2 == null) {
                int i3 = Messages_gKt + 109;
                WakelockPlusApi = i3 % 128;
                if (i3 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityPixWithdrawPlacesBinding2 = null;
            }
            activityPixWithdrawPlacesBinding2.setLifecycleOwner(this);
            ColorUtils(-1657174523, R.color.ColorUtilsCompanion(), R.color.ColorUtilsCompanion(), R.color.ColorUtilsCompanion(), new Object[]{this}, 1657174524, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 172373010);
            Messages_gKt();
            return;
        }
        super.onCreate(p0);
        this.ColorUtils = (ActivityPixWithdrawPlacesBinding) DataBindingUtil.setContentView(this, br.com.xpinc.pix.withdraw.R.layout.ColorUtilsCompanion);
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(PixWithdrawPlacesActivity pixWithdrawPlacesActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(pixWithdrawPlacesActivity, "");
            pixWithdrawPlacesActivity.startActivity(pixWithdrawPlacesActivity.getNavigator().IsEnabledMessageCompanion(pixWithdrawPlacesActivity, ToPixWithdrawSearch.INSTANCE));
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(pixWithdrawPlacesActivity, "");
        pixWithdrawPlacesActivity.startActivity(pixWithdrawPlacesActivity.getNavigator().IsEnabledMessageCompanion(pixWithdrawPlacesActivity, ToPixWithdrawSearch.INSTANCE));
        int i3 = 19 / 0;
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final PixWithdrawPlacesActivity pixWithdrawPlacesActivity = (PixWithdrawPlacesActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 103;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ActivityPixWithdrawPlacesBinding activityPixWithdrawPlacesBinding = pixWithdrawPlacesActivity.ColorUtils;
        if (activityPixWithdrawPlacesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityPixWithdrawPlacesBinding = null;
        }
        SomaToolbar somaToolbar = activityPixWithdrawPlacesBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(somaToolbar, "");
        ToolbarExtKt.FlutterError(somaToolbar, pixWithdrawPlacesActivity, pixWithdrawPlacesActivity.getString(br.com.xpinc.pix.withdraw.R.string.ColorUtilsCompanion), false, Integer.valueOf(br.com.xpinc.pix.withdraw.R.drawable.ColorUtils), null, 20);
        activityPixWithdrawPlacesBinding.IsEnabledMessage.setRightActionIcon(ContextCompat.getDrawable(pixWithdrawPlacesActivity, br.com.xpinc.pix.withdraw.R.drawable.FlutterError), new Function0() { // from class: br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesActivity$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 23;
                ColorUtils = i5 % 128;
                Object obj = null;
                if (i5 % 2 == 0) {
                    PixWithdrawPlacesActivity.ColorUtils(this.IsEnabledMessageCompanion);
                    obj.hashCode();
                    throw null;
                }
                Unit unitColorUtils = PixWithdrawPlacesActivity.ColorUtils(this.IsEnabledMessageCompanion);
                int i6 = ColorUtils + 101;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    return unitColorUtils;
                }
                throw null;
            }
        });
        activityPixWithdrawPlacesBinding.IsEnabledMessageCompanion.setAdapter(pixWithdrawPlacesActivity.ColorUtils());
        int i4 = Messages_gKt + 51;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final Unit IsEnabledMessageCompanion(PixWithdrawPlacesActivity pixWithdrawPlacesActivity, List list) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 11;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(pixWithdrawPlacesActivity, "");
            PixWithdrawPlacesAdapter pixWithdrawPlacesAdapterColorUtils = pixWithdrawPlacesActivity.ColorUtils();
            Intrinsics.checkNotNull(list);
            pixWithdrawPlacesAdapterColorUtils.IsEnabledMessage(list);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(pixWithdrawPlacesActivity, "");
        PixWithdrawPlacesAdapter pixWithdrawPlacesAdapterColorUtils2 = pixWithdrawPlacesActivity.ColorUtils();
        Intrinsics.checkNotNull(list);
        pixWithdrawPlacesAdapterColorUtils2.IsEnabledMessage(list);
        Unit unit2 = Unit.INSTANCE;
        int i3 = Messages_gKt + 45;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        ColorUtilsCompanion().ColorUtilsCompanion().observe(this, new PixWithdrawPlacesActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesActivity$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 1;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) PixWithdrawPlacesActivity.ColorUtils(-26827242, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), new Object[]{this.FlutterError, (List) obj}, 26827242, ParametersKt.IsEnabledMessage());
                int i5 = IsEnabledMessageCompanion + 89;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        }));
        int i2 = WakelockPlusApi + 19;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static void b(char c, char[] cArr, int i, char[] cArr2, char[] cArr3, Object[] objArr) throws Throwable {
        int i2 = 2;
        int i3 = 2 % 2;
        ICustomTabsCallbackDefault iCustomTabsCallbackDefault = new ICustomTabsCallbackDefault();
        int length = cArr2.length;
        char[] cArr4 = new char[length];
        int length2 = cArr.length;
        char[] cArr5 = new char[length2];
        int i4 = 0;
        System.arraycopy(cArr2, 0, cArr4, 0, length);
        System.arraycopy(cArr, 0, cArr5, 0, length2);
        cArr4[0] = (char) (cArr4[0] ^ c);
        cArr5[2] = (char) (cArr5[2] + ((char) i));
        int length3 = cArr3.length;
        char[] cArr6 = new char[length3];
        iCustomTabsCallbackDefault.FlutterError = 0;
        while (iCustomTabsCallbackDefault.FlutterError < length3) {
            int i5 = $11 + 25;
            $10 = i5 % 128;
            int i6 = i5 % i2;
            try {
                Object[] objArr2 = new Object[1];
                objArr2[i4] = iCustomTabsCallbackDefault;
                Object objColorUtils = ICustomTabsService.ColorUtils(977067508);
                if (objColorUtils == null) {
                    char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', i4, i4));
                    int i7 = 806 - (ExpandableListView.getPackedPositionForChild(i4, i4) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i4, i4) == 0L ? 0 : -1));
                    int iLastIndexOf = TextUtils.lastIndexOf("", '0', i4, i4) + 36;
                    byte b = (byte) ($$d & 14);
                    byte b2 = (byte) (b - 3);
                    String str$$e = $$e(b, b2, (byte) (b2 + 1));
                    Class[] clsArr = new Class[1];
                    clsArr[i4] = Object.class;
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, i7, iLastIndexOf, -1047576528, false, str$$e, clsArr);
                }
                int iIntValue = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                Object[] objArr3 = new Object[1];
                objArr3[i4] = iCustomTabsCallbackDefault;
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1440359986);
                if (objColorUtils2 == null) {
                    char defaultSize = (char) (46053 - View.getDefaultSize(i4, i4));
                    int iIndexOf = TextUtils.indexOf((CharSequence) "", '0') + 3121;
                    int iRed = 63 - Color.red(i4);
                    byte b3 = (byte) i4;
                    byte b4 = (byte) (b3 - 1);
                    String str$$e2 = $$e(b3, b4, (byte) (b4 + 1));
                    Class[] clsArr2 = new Class[1];
                    clsArr2[i4] = Object.class;
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(defaultSize, iIndexOf, iRed, -1368802314, false, str$$e2, clsArr2);
                }
                int iIntValue2 = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                int i8 = cArr4[iCustomTabsCallbackDefault.FlutterError % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[2] = Integer.valueOf(cArr5[iIntValue]);
                objArr4[1] = Integer.valueOf(i8);
                objArr4[i4] = iCustomTabsCallbackDefault;
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-2132468917);
                if (objColorUtils3 == null) {
                    char cRgb = (char) (Color.rgb(i4, i4, i4) + 16804615);
                    int i9 = 1247 - (CdmaCellLocation.convertQuartSecToDecDegrees(i4) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i4) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                    int i10 = 7 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                    byte b5 = (byte) ($$d & 15);
                    byte b6 = (byte) (b5 - 4);
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cRgb, i9, i10, 2069268111, false, $$e(b5, b6, (byte) (b6 + 1)), new Class[]{Object.class, Integer.TYPE, Integer.TYPE});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
                Object[] objArr5 = {Integer.valueOf(cArr4[iIntValue2] * 32718), Integer.valueOf(cArr5[iIntValue])};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(1246256507);
                if (objColorUtils4 == null) {
                    char cRed = (char) (64823 - Color.red(0));
                    int iAxisFromString = 1220 - MotionEvent.axisFromString("");
                    int mode = View.MeasureSpec.getMode(0) + 26;
                    byte b7 = (byte) ($$d & 5);
                    byte b8 = (byte) (-b7);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(cRed, iAxisFromString, mode, -1308901185, false, $$e(b7, b8, (byte) (b8 + 1)), new Class[]{Integer.TYPE, Integer.TYPE});
                }
                cArr5[iIntValue2] = ((Character) ((Method) objColorUtils4).invoke(null, objArr5)).charValue();
                cArr4[iIntValue2] = iCustomTabsCallbackDefault.ColorUtils;
                cArr6[iCustomTabsCallbackDefault.FlutterError] = (char) (((((long) (cArr4[iIntValue2] ^ cArr3[iCustomTabsCallbackDefault.FlutterError])) ^ (IsEnabledMessage ^ 4626249980785337113L)) ^ ((long) ((int) (((long) WakelockPlusApiCompanion) ^ 4626249980785337113L)))) ^ ((long) ((char) (((long) ToggleMessageCompanion) ^ 4626249980785337113L))));
                iCustomTabsCallbackDefault.FlutterError++;
                i2 = 2;
                i4 = 0;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        String str = new String(cArr6);
        int i11 = $10 + 13;
        $11 = i11 % 128;
        if (i11 % 2 != 0) {
            objArr[0] = str;
        } else {
            int i12 = 73 / 0;
            objArr[0] = str;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) throws Throwable {
        Object[] objArr2;
        PixWithdrawPlacesActivity pixWithdrawPlacesActivity = (PixWithdrawPlacesActivity) objArr[0];
        Context context = (Context) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 39;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cKeyCodeFromString = (char) KeyEvent.keyCodeFromString("");
            int iIndexOf = 872 - TextUtils.indexOf("", "", 0, 0);
            int iNormalizeMetaState = 35 - KeyEvent.normalizeMetaState(0);
            byte[] bArr = $$a;
            Object[] objArr3 = new Object[1];
            a(bArr[34], bArr[18], bArr[23], objArr3);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cKeyCodeFromString, iIndexOf, iNormalizeMetaState, 573025130, false, (String) objArr3[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr4 = new Object[1];
        b((char) (TextUtils.lastIndexOf("", '0', 0) + 1), new char[]{50785, 32392, 36501, 15418}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35, new char[]{15078, 47458, 39054, 61058}, new char[]{60689, 22643, 23504, 20136, 24862, 54970, 39129, 51035, 53211, 15832, 5304, 3739, 38609, 32750, 63221, 35938, 43996, 29401, 15391, 6806, 24698, 6700}, objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 49467), new char[]{50785, 32392, 36501, 15418}, 52867122 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), new char[]{12585, 9904, 24067, 50625}, new char[]{63889, 8615, 3174, 33253, 42353, 15065, 20457, 27495, 30971, 16481, 15440, 4210, 7332, 45090, 34822}, objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cIndexOf = (char) TextUtils.indexOf("", "", 0, 0);
            int i4 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 871;
            int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 35;
            byte[] bArr2 = $$a;
            byte b = bArr2[29];
            byte b2 = bArr2[15];
            Object[] objArr6 = new Object[1];
            a(b, b2, b2, objArr6);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, i4, longPressTimeout, -1719256914, false, (String) objArr6[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cMakeMeasureSpec = (char) View.MeasureSpec.makeMeasureSpec(0, 0);
                int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 872;
                int i5 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 34;
                byte[] bArr3 = $$a;
                Object[] objArr7 = new Object[1];
                a(bArr3[15], bArr3[11], bArr3[18], objArr7);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cMakeMeasureSpec, tapTimeout, i5, 1224434860, false, (String) objArr7[0], null);
            }
            Object[] objArr8 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr8[2])[0];
            int i7 = ((int[]) objArr8[3])[0];
            String[] strArr = (String[]) objArr8[1];
            int i8 = (int) Runtime.getRuntime().totalMemory();
            int i9 = (((128793388 + (((~(i8 | 241327444)) | (-914263089)) * (-465))) + ((241327444 | (~((-914263089) | i8))) * 930)) + ((i8 | (-807174177)) * 465)) - 705512806;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr2[0])[0] = i11 ^ (i11 << 5);
        } else {
            Object[] objArr9 = new Object[1];
            b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 36611), new char[]{50785, 32392, 36501, 15418}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(16) + PaymentManager.ERROR_NOT_READY_PAYMENT, new char[]{59313, 49835, 9926, 2703}, new char[]{4933, 9999, 29425, 58482, 51334, 43500, 330, 14432, 10524, 47140, 17152, 57809, 19247, 28687, 52156, 46356}, objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(2) + 61842), new char[]{50785, 32392, 36501, 15418}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_search_hint).substring(1, 2).codePointAt(0) - 101, new char[]{30910, 49303, 49305, 10993}, new char[]{16021, 40477, 16621, 2965, 37223, 9214, 44185, 40102, 10574, 22401, 8429, 44177, 19613, 35588, 27182, 55630}, objArr10);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, pixWithdrawPlacesActivity)).intValue();
            try {
                Object[] objArr11 = {-1907427723};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1), Color.red(0) + 1188, 33 - View.resolveSize(0, 0), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr12 = {Integer.valueOf(iIntValue), 0, -705512806, ((Constructor) objColorUtils4).newInstance(objArr11), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cBlue = (char) Color.blue(0);
                    int iBlue = Color.blue(0) + 872;
                    int iIndexOf2 = 34 - TextUtils.indexOf((CharSequence) "", '0', 0, 0);
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr4[15], bArr4[11], bArr4[18], objArr13);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cBlue, iBlue, iIndexOf2, -905420359, false, (String) objArr13[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getKeyRepeatDelay() >> 16), KeyEvent.keyCodeFromString("") + 1090, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 52), Boolean.TYPE});
                }
                objArr2 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr12);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char longPressTimeout2 = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
                    int iIndexOf3 = 871 - TextUtils.indexOf((CharSequence) "", '0', 0);
                    int i12 = 36 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                    byte[] bArr5 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr5[15], bArr5[11], bArr5[18], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(longPressTimeout2, iIndexOf3, i12, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr2);
                try {
                    Object[] objArr15 = new Object[1];
                    b((char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), new char[]{50785, 32392, 36501, 15418}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(15) + SpaySdk.ERROR_DUPLICATED_SDK_API_CALLED, new char[]{15078, 47458, 39054, 61058}, new char[]{60689, 22643, 23504, 20136, 24862, 54970, 39129, 51035, 53211, 15832, 5304, 3739, 38609, 32750, 63221, 35938, 43996, 29401, 15391, 6806, 24698, 6700}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b((char) (49502 - Color.red(0)), new char[]{50785, 32392, 36501, 15418}, 52867121 - KeyEvent.normalizeMetaState(0), new char[]{12585, 9904, 24067, 50625}, new char[]{63889, 8615, 3174, 33253, 42353, 15065, 20457, 27495, 30971, 16481, 15440, 4210, 7332, 45090, 34822}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cIndexOf2 = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0));
                        int iGreen = 872 - Color.green(0);
                        int iIndexOf4 = 35 - TextUtils.indexOf("", "", 0, 0);
                        byte[] bArr6 = $$a;
                        byte b3 = bArr6[29];
                        byte b4 = bArr6[15];
                        Object[] objArr17 = new Object[1];
                        a(b3, b4, b4, objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf2, iGreen, iIndexOf4, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char keyRepeatDelay = (char) (ViewConfiguration.getKeyRepeatDelay() >> 16);
                        int i13 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 871;
                        int iRgb = (-16777181) - Color.rgb(0, 0, 0);
                        byte[] bArr7 = $$a;
                        Object[] objArr18 = new Object[1];
                        a(bArr7[34], bArr7[18], bArr7[23], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatDelay, i13, iRgb, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        if (((int[]) objArr2[2])[0] == ((int[]) objArr2[3])[0]) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i14 = ((int[]) objArr2[0])[0];
            int i15 = ((int[]) objArr2[2])[0];
            int i16 = ((int[]) objArr2[3])[0];
            String[] strArr2 = (String[]) objArr2[1];
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int i17 = ~elapsedCpuTime;
            int i18 = i14 + (-995865669) + (((~((-548973462) | i17)) | 606617071) * MstManager.ERROR_SPAY_MST_NOT_PREPARED) + (((~(elapsedCpuTime | (-548973462))) | 539502981 | (~(616087551 | i17))) * (-301)) + ((~(i17 | 606617071)) * 301);
            int i19 = (i18 << 13) ^ i18;
            int i20 = i19 ^ (i19 >>> 17);
            ((int[]) objArr19[0])[0] = i20 ^ (i20 << 5);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr2[1];
        if (strArr3 != null) {
            for (String str : strArr3) {
                int i21 = Messages_gKt + 125;
                WakelockPlusApi = i21 % 128;
                int i22 = i21 % 2;
                arrayList.add(str);
            }
            throw null;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        PixWithdrawPlacesActivity pixWithdrawPlacesActivity = (PixWithdrawPlacesActivity) objArr[0];
        List list = (List) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 123;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(pixWithdrawPlacesActivity, list);
        if (i3 != 0) {
            int i4 = 22 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    static void IsEnabledMessage() {
        IsEnabledMessage = 8937731344592987512L;
        WakelockPlusApiCompanion = -1159847143;
        ToggleMessageCompanion = (char) 8985;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        int iColorUtilsCompanion = R.color.ColorUtilsCompanion();
        ColorUtils(-1215528692, R.color.ColorUtilsCompanion(), R.color.ColorUtilsCompanion(), ParametersKt.IsEnabledMessage(), new Object[]{this, context}, 1215528694, iColorUtilsCompanion);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = Messages_gKt + 123;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 61;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = WakelockPlusApi + 53;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApi + 95;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setNavigator(Navigator navigator) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(navigator, "");
        this.navigator = navigator;
        if (i3 == 0) {
            throw null;
        }
    }

    private final void ToggleMessage() {
        ColorUtils(-1657174523, R.color.ColorUtilsCompanion(), R.color.ColorUtilsCompanion(), R.color.ColorUtilsCompanion(), new Object[]{this}, 1657174524, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 172373010);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(PixWithdrawPlacesActivity pixWithdrawPlacesActivity, List list) {
        return (Unit) ColorUtils(-26827242, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), new Object[]{pixWithdrawPlacesActivity, list}, 26827242, ParametersKt.IsEnabledMessage());
    }

    public static /* synthetic */ Unit ColorUtils(PixWithdrawPlacesActivity pixWithdrawPlacesActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(pixWithdrawPlacesActivity);
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(pixWithdrawPlacesActivity);
        int i3 = Messages_gKt + 105;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 46 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ PixWithdrawPlacesAdapter IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            throw null;
        }
        PixWithdrawPlacesAdapter pixWithdrawPlacesAdapterFlutterError = FlutterError();
        int i3 = WakelockPlusApi + 57;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 51 / 0;
        }
        return pixWithdrawPlacesAdapterFlutterError;
    }
}
