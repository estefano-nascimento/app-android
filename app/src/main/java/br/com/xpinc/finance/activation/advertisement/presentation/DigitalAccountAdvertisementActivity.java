package br.com.xpinc.finance.activation.advertisement.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.fragment.app.Fragment;
import androidx.view.NavController;
import androidx.view.fragment.NavHostFragment;
import br.com.xpinc.finance.activation.advertisement.R;
import br.com.xpinc.finance.activation.advertisement.databinding.ActivityDigitalAccountAdvertisementBinding;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.navigation.digitalaccount.model.ToDigitalAccountAdvertisementNavDirection;
import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import br.com.xpinc.widgets.tabbar.R;
import com.google.common.base.Ascii;
import io.ktor.utils.io.ByteChannelSequentialBase;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import org.bouncycastle.math.Primes;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\u001b\u001a\u00020\u001a8BX\u0083\u0084\u0002¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001f\u001a\u00020\u001d8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0015\u0010\u001e"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/DigitalAccountAdvertisementActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "finish", "", "onSupportNavigateUp", "()Z", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "navigator", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "getNavigator", "()Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "setNavigator", "(Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;)V", "Lbr/com/xpinc/finance/activation/advertisement/databinding/ActivityDigitalAccountAdvertisementBinding;", "FlutterError", "Lkotlin/Lazy;", "ColorUtilsCompanion", "()Lbr/com/xpinc/finance/activation/advertisement/databinding/ActivityDigitalAccountAdvertisementBinding;", "ColorUtils", "Lbr/com/xpinc/finance/activation/advertisement/presentation/DigitalAccountAdvertisementParentViewModel;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "Landroidx/navigation/NavController;", "()Landroidx/navigation/NavController;", "IsEnabledMessageCompanion", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountAdvertisementActivity extends BaseMvvmActivity {
    private static char[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessageCompanion;
    private static int Messages_gKt;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.DigitalAccountAdvertisementActivity$$ExternalSyntheticLambda0
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 19;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                DigitalAccountAdvertisementActivity.ColorUtilsCompanion(this.ColorUtilsCompanion);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            NavController navControllerColorUtilsCompanion = DigitalAccountAdvertisementActivity.ColorUtilsCompanion(this.ColorUtilsCompanion);
            int i3 = ColorUtils + 107;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 16 / 0;
            }
            return navControllerColorUtilsCompanion;
        }
    });

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ColorUtils;
    private final ViewModelDelegate IsEnabledMessage;

    @Inject
    public Navigator navigator;
    private static final byte[] $$c = {107, 66, -42, 41};
    private static final int $$d = 114;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {81, -48, -90, 59, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = Primes.SMALL_FACTOR_LIMIT;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApi = 0;
    private static int ToggleMessage = 1;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0026 -> B:23:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r6, short r7, short r8) {
        /*
            int r7 = r7 * 4
            int r0 = 1 - r7
            int r6 = r6 * 2
            int r6 = r6 + 4
            byte[] r1 = br.com.xpinc.finance.activation.advertisement.presentation.DigitalAccountAdvertisementActivity.$$c
            int r8 = r8 + 104
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L17
            r8 = r6
            r4 = r7
            r3 = r2
            goto L2a
        L17:
            r3 = r2
            r5 = r8
            r8 = r6
            r6 = r5
        L1b:
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r7) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L26:
            int r3 = r3 + 1
            r4 = r1[r8]
        L2a:
            int r6 = r6 + r4
            int r8 = r8 + 1
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.activation.advertisement.presentation.DigitalAccountAdvertisementActivity.$$e(short, short, short):java.lang.String");
    }

    public static /* synthetic */ Object ColorUtils(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = ~(i3 | i5);
        int i11 = i9 | i10;
        int i12 = ~i3;
        int i13 = i9 | (~(i12 | i6)) | i10;
        int i14 = (~(i5 | i3 | i6)) | (~(i7 | i12 | i8));
        int i15 = i3 + i6 + i2 + (1322235619 * i4) + (440487356 * i);
        int i16 = i15 * i15;
        int i17 = (((-1102165783) * i3) - 2100690944) + ((-281430247) * i6) + ((-820735536) * i11) + (i13 * 410367768) + (410367768 * i14) + ((-691798016) * i2) + ((-942931968) * i4) + ((-1410334720) * i) + (1251606528 * i16);
        int i18 = (i3 * 157034417) + 1376579869 + (i6 * 157036385) + (i11 * (-1968)) + (i13 * 984) + (i14 * 984) + (i2 * 157035401) + (i4 * (-982187909)) + (i * (-1869533796)) + (i16 * (-899022848));
        return i17 + ((i18 * i18) * (-511311872)) != 1 ? ColorUtilsCompanion(objArr) : ColorUtils(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0024 -> B:23:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 * 3
            int r7 = 73 - r7
            int r8 = r8 + 4
            byte[] r0 = br.com.xpinc.finance.activation.advertisement.presentation.DigitalAccountAdvertisementActivity.$$a
            int r1 = r6 + 10
            byte[] r1 = new byte[r1]
            int r6 = r6 + 9
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r8
            r4 = r2
            goto L2d
        L14:
            r3 = r2
        L15:
            int r8 = r8 + 1
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r6) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L24:
            int r3 = r3 + 1
            r4 = r0[r8]
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2d:
            int r7 = r7 + r8
            r8 = r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.activation.advertisement.presentation.DigitalAccountAdvertisementActivity.a(byte, short, int, java.lang.Object[]):void");
    }

    public DigitalAccountAdvertisementActivity() {
        final DigitalAccountAdvertisementActivity digitalAccountAdvertisementActivity = this;
        this.ColorUtils = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ActivityDigitalAccountAdvertisementBinding>() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.DigitalAccountAdvertisementActivity$special$$inlined$viewBinding$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            /* JADX WARN: Type inference failed for: r1v4, types: [androidx.viewbinding.ViewBinding, br.com.xpinc.finance.activation.advertisement.databinding.ActivityDigitalAccountAdvertisementBinding] */
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ActivityDigitalAccountAdvertisementBinding invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 49;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    ColorUtils();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                ?? ColorUtils = ColorUtils();
                int i3 = IsEnabledMessage + 37;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                return ColorUtils;
            }

            private ActivityDigitalAccountAdvertisementBinding ColorUtils() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 111;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    LayoutInflater layoutInflater = digitalAccountAdvertisementActivity.getLayoutInflater();
                    Intrinsics.checkNotNullExpressionValue(layoutInflater, "");
                    return ActivityDigitalAccountAdvertisementBinding.ColorUtils(layoutInflater);
                }
                LayoutInflater layoutInflater2 = digitalAccountAdvertisementActivity.getLayoutInflater();
                Intrinsics.checkNotNullExpressionValue(layoutInflater2, "");
                ActivityDigitalAccountAdvertisementBinding.ColorUtils(layoutInflater2);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        final DigitalAccountAdvertisementActivity digitalAccountAdvertisementActivity2 = this;
        this.IsEnabledMessage = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(DigitalAccountAdvertisementParentViewModel.class), digitalAccountAdvertisementActivity2, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.DigitalAccountAdvertisementActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtils + 31;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = digitalAccountAdvertisementActivity2.getVmFactory();
                int i4 = ColorUtils + 101;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 75;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i4 = ColorUtils + 119;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryColorUtilsCompanion;
            }
        });
    }

    /* JADX INFO: renamed from: br.com.xpinc.finance.activation.advertisement.presentation.DigitalAccountAdvertisementActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/DigitalAccountAdvertisementActivity$Companion_;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;", "Lbr/com/xpinc/mobile/commons/navigation/digitalaccount/model/ToDigitalAccountAdvertisementNavDirection;", "<init>", "()V", "Landroid/content/Context;", "p0", "p1", "Landroid/content/Intent;", "ColorUtilsCompanion", "(Landroid/content/Context;Lbr/com/xpinc/mobile/commons/navigation/digitalaccount/model/ToDigitalAccountAdvertisementNavDirection;)Landroid/content/Intent;", "", "IsEnabledMessageCompanion", "(Landroid/content/Context;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion implements IntentResolver<ToDigitalAccountAdvertisementNavDirection> {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        @Override // br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver
        public final /* bridge */ /* synthetic */ Intent ColorUtilsCompanion(Context context, NavDirection navDirection) {
            int i = 2 % 2;
            int i2 = ColorUtils + 121;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intent intentColorUtilsCompanion = ColorUtilsCompanion(context, (ToDigitalAccountAdvertisementNavDirection) navDirection);
            if (i3 != 0) {
                int i4 = 70 / 0;
            }
            int i5 = ColorUtils + 37;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return intentColorUtilsCompanion;
        }

        private static Intent ColorUtilsCompanion(Context p0, ToDigitalAccountAdvertisementNavDirection p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intent = new Intent(p0, (Class<?>) DigitalAccountAdvertisementActivity.class);
            intent.putExtra("isSignUpWaitList", p1.isSignUpWaitList());
            intent.putExtra("isEligibleForDebitCard", false);
            intent.putExtra("isComingFrom", false);
            int i2 = FlutterError + 103;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return intent;
        }

        public static Intent IsEnabledMessageCompanion(Context context) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(context, "");
            Intent intent = new Intent(context, (Class<?>) DigitalAccountAdvertisementActivity.class);
            intent.putExtra("isComingFrom", true);
            intent.putExtra("isSignUpWaitList", false);
            int i2 = FlutterError + 95;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return intent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final Navigator getNavigator() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 47;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        Navigator navigator = this.navigator;
        Object obj = null;
        if (navigator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 79;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i2 + 115;
        ToggleMessage = i7 % 128;
        if (i7 % 2 != 0) {
            return navigator;
        }
        obj.hashCode();
        throw null;
    }

    private ActivityDigitalAccountAdvertisementBinding ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 97;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return (ActivityDigitalAccountAdvertisementBinding) this.ColorUtils.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        Messages_gKt = 1;
        ColorUtils();
        IsEnabledMessageCompanion = new KProperty[]{Reflection.property1(new PropertyReference1Impl(DigitalAccountAdvertisementActivity.class, "vm", "getVm()Lbr/com/xpinc/finance/activation/advertisement/presentation/DigitalAccountAdvertisementParentViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCompanion + 67;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            int i2 = 90 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        DigitalAccountAdvertisementActivity digitalAccountAdvertisementActivity = (DigitalAccountAdvertisementActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 121;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (NavController) digitalAccountAdvertisementActivity.IsEnabledMessageCompanion.getValue();
        }
        throw null;
    }

    private static final NavController IsEnabledMessageCompanion(DigitalAccountAdvertisementActivity digitalAccountAdvertisementActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 113;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(digitalAccountAdvertisementActivity, "");
            Fragment fragmentFindFragmentById = digitalAccountAdvertisementActivity.getSupportFragmentManager().findFragmentById(digitalAccountAdvertisementActivity.ColorUtilsCompanion().ColorUtils.getId());
            Intrinsics.checkNotNull(fragmentFindFragmentById, "");
            return ((NavHostFragment) fragmentFindFragmentById).FlutterError();
        }
        Intrinsics.checkNotNullParameter(digitalAccountAdvertisementActivity, "");
        Fragment fragmentFindFragmentById2 = digitalAccountAdvertisementActivity.getSupportFragmentManager().findFragmentById(digitalAccountAdvertisementActivity.ColorUtilsCompanion().ColorUtils.getId());
        Intrinsics.checkNotNull(fragmentFindFragmentById2, "");
        int i3 = 38 / 0;
        return ((NavHostFragment) fragmentFindFragmentById2).FlutterError();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 13;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            super.onCreate(p0);
            setContentView(ColorUtilsCompanion().FlutterError());
            int i3 = 47 / 0;
        } else {
            super.onCreate(p0);
            setContentView(ColorUtilsCompanion().FlutterError());
        }
        int i4 = ToggleMessage + 51;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.app.Activity
    public final void finish() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 105;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.finish();
        overridePendingTransition(R.anim.FlutterError, R.anim.ColorUtils);
        int i4 = ToggleMessage + 25;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public final boolean onSupportNavigateUp() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 57;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        if (((NavController) ColorUtils(new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.use_fingerprint_or_screen_lock_label).substring(0, 2).length() + 1118216082, R.string.IsEnabledMessage(), 2108074330, ByteChannelSequentialBase.AnonymousClass6.ColorUtils(), R.string.IsEnabledMessage(), -2108074330)).WakelockPlusApi() || super.onSupportNavigateUp()) {
            return true;
        }
        int i4 = WakelockPlusApi + 33;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x00dd A[Catch: all -> 0x0084, TryCatch #0 {all -> 0x0084, blocks: (B:94:0x0026, B:96:0x0037, B:97:0x0068, B:115:0x00c5, B:117:0x00dd, B:118:0x0119, B:127:0x0193, B:129:0x01a4, B:131:0x01e7, B:121:0x0130, B:123:0x0149, B:124:0x017f), top: B:161:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0149 A[Catch: all -> 0x0084, TryCatch #0 {all -> 0x0084, blocks: (B:94:0x0026, B:96:0x0037, B:97:0x0068, B:115:0x00c5, B:117:0x00dd, B:118:0x0119, B:127:0x0193, B:129:0x01a4, B:131:0x01e7, B:121:0x0130, B:123:0x0149, B:124:0x017f), top: B:161:0x0026 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(boolean r24, int[] r25, byte[] r26, java.lang.Object[] r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 636
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.activation.advertisement.presentation.DigitalAccountAdvertisementActivity.b(boolean, int[], byte[], java.lang.Object[]):void");
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 7;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            int threadPriority = 872 - ((Process.getThreadPriority(0) + 20) >> 6);
            int i4 = 35 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
            Object[] objArr2 = new Object[1];
            a((byte) (-$$a[23]), r1[15], r1[11], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), threadPriority, i4, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(false, new int[]{0, 22, 0, 12}, new byte[]{0, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 0, 1, 0, 0, 1, 0, 1, 0, 1, 0}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(false, new int[]{22, 15, 0, 9}, new byte[]{0, 0, 1, 0, 1, 0, 1, 0, 0, 0, 1, 1, 1, 1, 0}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char bitsPerPixel = (char) ((-1) - ImageFormat.getBitsPerPixel(0));
            int i5 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 872;
            int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 35;
            byte[] bArr = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr[15], (byte) (-bArr[18]), (byte) (-bArr[12]), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(bitsPerPixel, i5, pressedStateDuration, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                int capsMode = TextUtils.getCapsMode("", 0, 0) + 872;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 35;
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a((byte) (-bArr2[18]), bArr2[8], (byte) (bArr2[33] + 1), objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(touchSlop, capsMode, iMakeMeasureSpec, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr7[2])[0];
            int i7 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i8 = ~iIdentityHashCode;
            int i9 = (-309326716) + ((818340144 | i8) * (-192)) + (((~((-186189388) | i8)) | 151061001) * (-384)) + (((~(iIdentityHashCode | 1004529531)) | (~(i8 | (-35128387))) | (~((-151061002) | iIdentityHashCode))) * 192) + 248228801;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(false, new int[]{37, 16, 0, 16}, new byte[]{0, 1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 0, 0, 1, 1, 0}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(false, new int[]{53, 16, 51, 0}, new byte[]{0, 1, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 1, 0, 1, 1}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1312723354};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1188, 33 - View.MeasureSpec.makeMeasureSpec(0, 0), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 248228801, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cRgb = (char) (Color.rgb(0, 0, 0) + 16777216);
                    int scrollBarFadeDuration = 872 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                    int touchSlop2 = 35 - (ViewConfiguration.getTouchSlop() >> 8);
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a((byte) (-bArr3[18]), bArr3[8], (byte) (bArr3[33] + 1), objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cRgb, scrollBarFadeDuration, touchSlop2, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), ExpandableListView.getPackedPositionGroup(0L) + 1090, 53 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char bitsPerPixel2 = (char) ((-1) - ImageFormat.getBitsPerPixel(0));
                    int keyRepeatDelay = 872 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                    int mode = 35 - View.MeasureSpec.getMode(0);
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a((byte) (-bArr4[18]), bArr4[8], (byte) (bArr4[33] + 1), objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(bitsPerPixel2, keyRepeatDelay, mode, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(false, new int[]{0, 22, 0, 12}, new byte[]{0, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 0, 1, 0, 0, 1, 0, 1, 0, 1, 0}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(false, new int[]{22, 15, 0, 9}, new byte[]{0, 0, 1, 0, 1, 0, 1, 0, 0, 0, 1, 1, 1, 1, 0}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0));
                        int iMyPid = (Process.myPid() >> 22) + 872;
                        int i12 = 36 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                        byte[] bArr5 = $$a;
                        Object[] objArr16 = new Object[1];
                        a(bArr5[15], (byte) (-bArr5[18]), (byte) (-bArr5[12]), objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, iMyPid, i12, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char c = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                        int packedPositionGroup = 872 - ExpandableListView.getPackedPositionGroup(0L);
                        int windowTouchSlop = 35 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                        Object[] objArr17 = new Object[1];
                        a((byte) (-$$a[23]), r7[15], r7[11], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(c, packedPositionGroup, windowTouchSlop, 573025130, false, (String) objArr17[0], null);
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
        if (((int[]) objArr[2])[0] == ((int[]) objArr[3])[0]) {
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i13 = ((int[]) objArr[0])[0];
            int i14 = ((int[]) objArr[2])[0];
            int i15 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i16 = i13 + (((1255374980 + (((~((-263354239) | iIdentityHashCode2)) | 86143494) * 576)) + (((~((~iIdentityHashCode2) | (-177210745))) | 806092800) * 576)) - 1920955008);
            int i17 = (i16 << 13) ^ i16;
            int i18 = i17 ^ (i17 >>> 17);
            ((int[]) objArr18[0])[0] = i18 ^ (i18 << 5);
            int i19 = WakelockPlusApi + 61;
            ToggleMessage = i19 % 128;
            int i20 = i19 % 2;
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i21 = WakelockPlusApi + 15;
            ToggleMessage = i21 % 128;
            int i22 = i21 % 2 != 0 ? 0 : 1;
            while (i22 < strArr3.length) {
                int i23 = WakelockPlusApi + 25;
                ToggleMessage = i23 % 128;
                if (i23 % 2 == 0) {
                    arrayList.add(strArr3[i22]);
                    i22 += 45;
                } else {
                    arrayList.add(strArr3[i22]);
                    i22++;
                }
            }
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        DigitalAccountAdvertisementActivity digitalAccountAdvertisementActivity = (DigitalAccountAdvertisementActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 == 0) {
            return null;
        }
        int i4 = 59 / 0;
        return null;
    }

    static void ColorUtils() {
        ColorUtilsCompanion = new char[]{7754, 7709, 7739, 7723, 7726, 7729, 7732, 7685, 7690, 7728, 7732, 7738, 7739, 7738, 7732, 7734, 7725, 7729, 7739, 7700, 7699, 7724, 7791, 7686, 7686, 7742, 7739, 7725, 7731, 7734, 7732, 7736, 7733, 7739, 7733, 7724, 7729, 7784, 7736, 7734, 7734, 7706, 7696, 7739, 7738, 7735, 7703, 7709, 7739, 7723, 7726, 7729, 7732, 7699, 7876, 7882, 7873, 7929, 7932, 7932, 7924, 7886, 7898, 7872, 7933, 7893, 7889, 7873, 7882};
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = WakelockPlusApi + 27;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        ColorUtils(new Object[]{this}, R.string.IsEnabledMessage(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1420029580, 2075050254, ByteChannelSequentialBase.AnonymousClass6.ColorUtils(), ByteChannelSequentialBase.AnonymousClass6.ColorUtils(), -2075050253);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessage + 1;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setNavigator(Navigator navigator) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 83;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(navigator, "");
        this.navigator = navigator;
        if (i3 == 0) {
            int i4 = 22 / 0;
        }
    }

    private final NavController FlutterError() {
        return (NavController) ColorUtils(new Object[]{this}, 1118216082 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.use_fingerprint_or_screen_lock_label).substring(0, 2).length(), R.string.IsEnabledMessage(), 2108074330, ByteChannelSequentialBase.AnonymousClass6.ColorUtils(), R.string.IsEnabledMessage(), -2108074330);
    }

    public static /* synthetic */ NavController ColorUtilsCompanion(DigitalAccountAdvertisementActivity digitalAccountAdvertisementActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 93;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        NavController navControllerIsEnabledMessageCompanion = IsEnabledMessageCompanion(digitalAccountAdvertisementActivity);
        int i4 = ToggleMessage + 85;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 54 / 0;
        }
        return navControllerIsEnabledMessageCompanion;
    }
}
