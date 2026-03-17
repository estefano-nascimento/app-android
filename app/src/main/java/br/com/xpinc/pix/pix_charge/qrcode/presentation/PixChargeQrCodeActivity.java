package br.com.xpinc.pix.pix_charge.qrcode.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import androidx.databinding.DataBindingUtil;
import br.com.xpinc.financecomponenents.success.model.ListViewHelper;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.pix.pix_charge.R;
import br.com.xpinc.pix.pix_charge.databinding.ActivityPixChargeQrCodeBinding;
import br.com.xpinc.pix.pix_charge.flow.domain.model.QrCodeData;
import br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeViewModelState;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.qualtrics.digital.SamplingUtil;
import com.xpinc.soma.alerts.SomaAlert;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.inputs.R;
import com.xpinc.soma.utils.StringExtentionKt;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanionExternalSyntheticLambda1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0005\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0013R\u001d\u0010\u000e\u001a\u00020\u00148C@BX\u0082\u008c\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b\f\u0010\u0016R\u0016\u0010\t\u001a\u00020\u00178\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/PixChargeQrCodeActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "FlutterError", "", "p1", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;)V", "ColorUtils", "Landroid/graphics/Bitmap;", "IsEnabledMessageCompanion", "()Landroid/graphics/Bitmap;", "Landroid/net/Uri;", "(Landroid/graphics/Bitmap;)Landroid/net/Uri;", "Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/PixChargeQrCodeViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/PixChargeQrCodeViewModel;", "Lbr/com/xpinc/pix/pix_charge/databinding/ActivityPixChargeQrCodeBinding;", "Lbr/com/xpinc/pix/pix_charge/databinding/ActivityPixChargeQrCodeBinding;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixChargeQrCodeActivity extends BaseMvvmActivity {
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static char FlutterError;
    private static char IsEnabledMessage;
    private static char Messages_gKt;
    private static int ToggleMessageCompanion;
    private static char WakelockPlusApi;
    private final ViewModelDelegate ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ActivityPixChargeQrCodeBinding FlutterError;
    private static final byte[] $$c = {Ascii.SUB, 62, -27, 48};
    private static final int $$d = 70;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {52, 62, 91, -7, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 163;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0026 -> B:23:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r7, byte r8, short r9) {
        /*
            int r9 = r9 * 2
            int r9 = 3 - r9
            int r7 = r7 * 3
            int r7 = r7 + 107
            int r8 = r8 * 2
            int r8 = 1 - r8
            byte[] r0 = br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeActivity.$$c
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r9
            r5 = r2
            goto L2c
        L16:
            r3 = r2
        L17:
            int r9 = r9 + 1
            byte r4 = (byte) r7
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r8) goto L26
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L26:
            r3 = r0[r9]
            r6 = r9
            r9 = r7
            r7 = r3
            r3 = r6
        L2c:
            int r7 = r7 + r9
            r9 = r3
            r3 = r5
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeActivity.$$e(int, byte, short):java.lang.String");
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i;
        int i8 = ~i4;
        int i9 = ~(i7 | i8);
        int i10 = ~(i7 | i4);
        int i11 = ~i3;
        int i12 = (~(i8 | i11 | i)) | i10;
        int i13 = (~(i4 | i11)) | (~(i7 | i11));
        int i14 = i + i3 + i2 + (1941422536 * i5) + ((-555707305) * i6);
        int i15 = i14 * i14;
        int i16 = (i * (-2131549542)) + 177471488 + ((-2131549542) * i3) + (i9 * (-207299225)) + (i12 * (-207299225)) + ((-207299225) * i13) + (1956118528 * i2) + ((-1363148800) * i5) + (2141716480 * i6) + ((-573308928) * i15);
        int i17 = ((i * 487360618) - 1291405921) + (i3 * 487360618) + (i9 * 543) + (i12 * 543) + (i13 * 543) + (i2 * 487361161) + (i5 * (-1188264952)) + (i6 * 624576655) + (i15 * (-25952256));
        int i18 = i16 + (i17 * i17 * 74186752);
        return i18 != 1 ? i18 != 2 ? IsEnabledMessage(objArr) : FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0024 -> B:23:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r5, byte r6, int r7, java.lang.Object[] r8) {
        /*
            int r7 = r7 * 3
            int r7 = 37 - r7
            byte[] r0 = br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeActivity.$$a
            int r6 = r6 * 3
            int r6 = r6 + 67
            int r1 = r5 + 10
            byte[] r1 = new byte[r1]
            int r5 = r5 + 9
            r2 = 0
            if (r0 != 0) goto L16
            r4 = r7
            r3 = r2
            goto L28
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r5) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L24:
            int r3 = r3 + 1
            r4 = r0[r7]
        L28:
            int r7 = r7 + 1
            int r6 = r6 + r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeActivity.a(short, byte, int, java.lang.Object[]):void");
    }

    public PixChargeQrCodeActivity() {
        final PixChargeQrCodeActivity pixChargeQrCodeActivity = this;
        this.ColorUtils = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(PixChargeQrCodeViewModel.class), pixChargeQrCodeActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            private DaggerViewModelFactory IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = ColorUtils + 105;
                ColorUtilsCompanion = i2 % 128;
                Object obj = null;
                if (i2 % 2 == 0) {
                    pixChargeQrCodeActivity.getVmFactory();
                    obj.hashCode();
                    throw null;
                }
                DaggerViewModelFactory vmFactory = pixChargeQrCodeActivity.getVmFactory();
                int i3 = ColorUtilsCompanion + 37;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    return vmFactory;
                }
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 65;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessage = IsEnabledMessage();
                int i4 = ColorUtils + 123;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 68 / 0;
                }
                return daggerViewModelFactoryIsEnabledMessage;
            }
        });
    }

    /* JADX INFO: renamed from: br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/PixChargeQrCodeActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/pix/pix_charge/flow/domain/model/QrCodeData;", "p1", "Landroid/content/Intent;", "ColorUtilsCompanion", "(Landroid/content/Context;Lbr/com/xpinc/pix/pix_charge/flow/domain/model/QrCodeData;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static Intent ColorUtilsCompanion(Context p0, QrCodeData p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intentPutExtra = new Intent(p0, (Class<?>) PixChargeQrCodeActivity.class).putExtra("qr_code_data", p1);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i2 = IsEnabledMessage + 87;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return intentPutExtra;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        ToggleMessageCompanion = 0;
        ColorUtilsCompanion();
        ColorUtilsCompanion = new KProperty[]{Reflection.mutableProperty1(new MutablePropertyReference1Impl(PixChargeQrCodeActivity.class, "vm", "getVm()Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/PixChargeQrCodeViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 85;
        ToggleMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private final PixChargeQrCodeViewModel IsEnabledMessage() {
        ViewModelDelegate viewModelDelegate;
        PixChargeQrCodeActivity pixChargeQrCodeActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            viewModelDelegate = this.ColorUtils;
            pixChargeQrCodeActivity = this;
            kProperty = ColorUtilsCompanion[1];
        } else {
            viewModelDelegate = this.ColorUtils;
            pixChargeQrCodeActivity = this;
            kProperty = ColorUtilsCompanion[0];
        }
        PixChargeQrCodeViewModel pixChargeQrCodeViewModel = (PixChargeQrCodeViewModel) viewModelDelegate.FlutterError(pixChargeQrCodeActivity, kProperty);
        int i3 = ToggleMessage + 81;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return pixChargeQrCodeViewModel;
    }

    private static final void IsEnabledMessage(PixChargeQrCodeActivity pixChargeQrCodeActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pixChargeQrCodeActivity, "");
        pixChargeQrCodeActivity.finish();
        int i4 = WakelockPlusApiCompanion + 3;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 25 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        super.onCreate(p0);
        this.FlutterError = (ActivityPixChargeQrCodeBinding) DataBindingUtil.setContentView(this, R.layout.ColorUtilsCompanion);
        getLifecycle().addObserver(IsEnabledMessage());
        ActivityPixChargeQrCodeBinding activityPixChargeQrCodeBinding = this.FlutterError;
        ActivityPixChargeQrCodeBinding activityPixChargeQrCodeBinding2 = null;
        if (activityPixChargeQrCodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityPixChargeQrCodeBinding = null;
        }
        activityPixChargeQrCodeBinding.setLifecycleOwner(this);
        ActivityPixChargeQrCodeBinding activityPixChargeQrCodeBinding3 = this.FlutterError;
        if (activityPixChargeQrCodeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityPixChargeQrCodeBinding3 = null;
        }
        activityPixChargeQrCodeBinding3.ColorUtilsCompanion(IsEnabledMessage());
        ActivityPixChargeQrCodeBinding activityPixChargeQrCodeBinding4 = this.FlutterError;
        if (activityPixChargeQrCodeBinding4 == null) {
            int i2 = WakelockPlusApiCompanion + 1;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ToggleMessage + 119;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            activityPixChargeQrCodeBinding2 = activityPixChargeQrCodeBinding4;
        }
        activityPixChargeQrCodeBinding2.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeActivity$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = FlutterError + 29;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                PixChargeQrCodeActivity.ColorUtils(this.ColorUtils, view);
                int i9 = IsEnabledMessage + 73;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
            }
        });
        FlutterError();
    }

    private final void FlutterError() {
        int i = 2 % 2;
        IsEnabledMessage().ToggleMessage().observe(this, new PixChargeQrCodeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeActivity$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 121;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                PixChargeQrCodeActivity pixChargeQrCodeActivity = this.ColorUtilsCompanion;
                PixChargeQrCodeViewModelState pixChargeQrCodeViewModelState = (PixChargeQrCodeViewModelState) obj;
                if (i4 == 0) {
                    return PixChargeQrCodeActivity.FlutterError(pixChargeQrCodeActivity, pixChargeQrCodeViewModelState);
                }
                PixChargeQrCodeActivity.FlutterError(pixChargeQrCodeActivity, pixChargeQrCodeViewModelState);
                throw null;
            }
        }));
        int i2 = ToggleMessage + 109;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessage(PixChargeQrCodeActivity pixChargeQrCodeActivity, PixChargeQrCodeViewModelState pixChargeQrCodeViewModelState) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 61;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pixChargeQrCodeActivity, "");
            boolean z = pixChargeQrCodeViewModelState instanceof PixChargeQrCodeViewModelState.OnShareQrCode;
            throw null;
        }
        Intrinsics.checkNotNullParameter(pixChargeQrCodeActivity, "");
        if (pixChargeQrCodeViewModelState instanceof PixChargeQrCodeViewModelState.OnShareQrCode) {
            pixChargeQrCodeActivity.ColorUtils();
        } else {
            if (!(pixChargeQrCodeViewModelState instanceof PixChargeQrCodeViewModelState.OnShareCode)) {
                throw new NoWhenBranchMatchedException();
            }
            PixChargeQrCodeViewModelState.OnShareCode onShareCode = (PixChargeQrCodeViewModelState.OnShareCode) pixChargeQrCodeViewModelState;
            pixChargeQrCodeActivity.IsEnabledMessage(onShareCode.ColorUtils(), onShareCode.IsEnabledMessage());
            int i3 = ToggleMessage + 85;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        Unit unit = Unit.INSTANCE;
        int i5 = WakelockPlusApiCompanion + 71;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 24 / 0;
        }
        return unit;
    }

    private final void IsEnabledMessage(String p0, String p1) {
        int i = 2 % 2;
        ActivityPixChargeQrCodeBinding activityPixChargeQrCodeBinding = this.FlutterError;
        if (activityPixChargeQrCodeBinding == null) {
            int i2 = ToggleMessage + 21;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ToggleMessage + 65;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            activityPixChargeQrCodeBinding = null;
        }
        SomaButton somaButton = activityPixChargeQrCodeBinding.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(somaButton, "");
        StringExtentionKt.FlutterError(p0, somaButton, p0);
        SomaAlert.Companion companion = SomaAlert.INSTANCE;
        PixChargeQrCodeActivity pixChargeQrCodeActivity = this;
        SomaAlert.Companion.IsEnabledMessage(pixChargeQrCodeActivity, null, p1, SomaAlert.Mode.Type.IsEnabledMessageCompanion, SomaAlert.Gravity.Type.ColorUtils, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, false, 66).show();
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        Uri uriIsEnabledMessageCompanion = IsEnabledMessageCompanion(IsEnabledMessageCompanion());
        Intent type = new Intent("android.intent.action.SEND").setType("image/*");
        Intrinsics.checkNotNullExpressionValue(type, "");
        type.putExtra("android.intent.extra.STREAM", uriIsEnabledMessageCompanion);
        startActivity(Intent.createChooser(type, null));
        int i2 = WakelockPlusApiCompanion + 77;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private final Bitmap IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ActivityPixChargeQrCodeBinding activityPixChargeQrCodeBinding = this.FlutterError;
        if (activityPixChargeQrCodeBinding == null) {
            int i2 = WakelockPlusApiCompanion + 13;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityPixChargeQrCodeBinding = null;
        }
        View root = activityPixChargeQrCodeBinding.ColorUtils.getRoot();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(root.getMeasuredWidth(), root.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.translate(-root.getScrollX(), -root.getScrollY());
        root.draw(canvas);
        int i4 = ToggleMessage + 101;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bitmapCreateBitmap;
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2;
        int i3;
        int i4 = 2;
        int i5 = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1 wakelockPlusApiCompanionExternalSyntheticLambda1 = new WakelockPlusApiCompanionExternalSyntheticLambda1();
        char[] cArr2 = new char[cArr.length];
        int i6 = 0;
        wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion = 0;
        char[] cArr3 = new char[2];
        int i7 = $11 + 45;
        $10 = i7 % 128;
        int i8 = i7 % 2;
        while (wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion < cArr.length) {
            int i9 = $10 + 89;
            $11 = i9 % 128;
            int i10 = 58224;
            if (i9 % i4 == 0) {
                cArr3[i6] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
                cArr3[1] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion % 1];
                i2 = 1;
            } else {
                cArr3[i6] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
                cArr3[1] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1];
                i2 = i6;
            }
            while (i2 < 16) {
                char c = cArr3[1];
                char c2 = cArr3[i6];
                int i11 = (c2 + i10) ^ ((c2 << 4) + ((char) (((long) WakelockPlusApi) ^ 4302155562274205189L)));
                int i12 = c2 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(Messages_gKt);
                    objArr2[i4] = Integer.valueOf(i12);
                    objArr2[1] = Integer.valueOf(i11);
                    objArr2[i6] = Integer.valueOf(c);
                    Object objColorUtils = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils == null) {
                        char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                        int deadChar = 907 - KeyEvent.getDeadChar(i6, i6);
                        int iMyTid = 37 - (Process.myTid() >> 22);
                        byte b = (byte) i6;
                        byte b2 = b;
                        String str$$e = $$e(b, b2, b2);
                        Class[] clsArr = new Class[4];
                        clsArr[i6] = Integer.TYPE;
                        clsArr[1] = Integer.TYPE;
                        clsArr[2] = Integer.TYPE;
                        clsArr[3] = Integer.TYPE;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration, deadChar, iMyTid, 418503545, false, str$$e, clsArr);
                    }
                    char cCharValue = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    cArr3[1] = cCharValue;
                    char[] cArr4 = cArr3;
                    Object[] objArr3 = {Integer.valueOf(cArr3[i6]), Integer.valueOf((cCharValue + i10) ^ ((cCharValue << 4) + ((char) (((long) FlutterError) ^ 4302155562274205189L)))), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(IsEnabledMessage)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), (ViewConfiguration.getEdgeSlop() >> 16) + 907, Color.rgb(0, 0, 0) + 16777253, 418503545, false, $$e(b3, b4, b4), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[0] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                    i10 -= 40503;
                    i2++;
                    cArr3 = cArr4;
                    i4 = 2;
                    i6 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            char[] cArr5 = cArr3;
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion] = cArr5[0];
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1] = cArr5[1];
            Object[] objArr4 = {wakelockPlusApiCompanionExternalSyntheticLambda1, wakelockPlusApiCompanionExternalSyntheticLambda1};
            Object objColorUtils3 = ICustomTabsService.ColorUtils(2009783849);
            if (objColorUtils3 == null) {
                i3 = 2;
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 46, 27 - ExpandableListView.getPackedPositionType(0L), -1938209811, false, "l", new Class[]{Object.class, Object.class});
            } else {
                i3 = 2;
            }
            ((Method) objColorUtils3).invoke(null, objArr4);
            i4 = i3;
            cArr3 = cArr5;
            i6 = 0;
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    private final Uri IsEnabledMessageCompanion(Bitmap p0) {
        Uri uriForFile;
        int i = 2 % 2;
        File externalCacheDir = getExternalCacheDir();
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        StringBuilder sb = new StringBuilder();
        sb.append(externalCacheDir);
        sb.append("/");
        sb.append(timeInMillis);
        sb.append(ListViewHelper.IMAGE_TYPE);
        File file = new File(sb.toString());
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            p0.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            p0.setHasAlpha(false);
            String packageName = getApplicationContext().getPackageName();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(packageName);
            sb2.append(".provider");
            uriForFile = FileProvider.getUriForFile(this, sb2.toString(), file);
        } catch (Exception e) {
            String message = e.getMessage();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(message);
            Toast.makeText(this, sb3.toString(), 1).show();
            uriForFile = null;
        }
        int i2 = WakelockPlusApiCompanion + 121;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return uriForFile;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char tapTimeout = (char) (ViewConfiguration.getTapTimeout() >> 16);
            int iArgb = Color.argb(0, 0, 0, 0) + 872;
            int iIndexOf = 34 - TextUtils.indexOf((CharSequence) "", '0');
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a((byte) (-bArr[23]), (byte) (-bArr[18]), (byte) (-bArr[34]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(tapTimeout, iArgb, iIndexOf, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 22, new char[]{55025, 1844, 43832, 10274, 19234, 675, 40286, 33755, 64097, 48504, 54871, 45659, 39690, 25424, 34605, 58729, 14068, 52406, 9526, 30920, 12807, 58237}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_hour_selection).substring(0, 5).codePointAt(3) - 86, new char[]{49238, 26148, 9374, 12821, 54452, 62773, 39488, 38624, 55199, 45710, 60936, 32855, 46331, 31821, 8200, 51903}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char size = (char) View.MeasureSpec.getSize(0);
            int offsetAfter = TextUtils.getOffsetAfter("", 0) + 872;
            int iGreen = 35 - Color.green(0);
            byte b = $$a[15];
            Object[] objArr5 = new Object[1];
            a(b, b, r19[22], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(size, offsetAfter, iGreen, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char packedPositionGroup = (char) ExpandableListView.getPackedPositionGroup(0L);
                int capsMode = 872 - TextUtils.getCapsMode("", 0, 0);
                int iIndexOf2 = TextUtils.indexOf("", "", 0, 0) + 35;
                Object[] objArr6 = new Object[1];
                a((byte) (-$$a[18]), r0[8], r0[15], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionGroup, capsMode, iIndexOf2, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i2 = ((int[]) objArr7[2])[0];
            int i3 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i4 = ~((-1048889) | iIdentityHashCode);
            int i5 = 848043108 + ((604946496 | i4) * (-476)) + (i4 * 952) + ((~((~iIdentityHashCode) | (-1048889))) * 476) + 2049695500;
            int i6 = (i5 << 13) ^ i5;
            int i7 = i6 ^ (i6 >>> 17);
            ((int[]) objArr[0])[0] = i7 ^ (i7 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(KeyEvent.normalizeMetaState(0) + 16, new char[]{34267, 62297, 1189, 11107, 52762, 10011, 55025, 1844, 37796, 44034, 25040, 30219, 30606, 26892, 40366, 13150}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_minute_selection).substring(0, 5).codePointAt(1) - 85, new char[]{44522, 21643, 52905, 13853, 40479, 57664, 65328, 26932, 42111, 57224, 40689, 25188, 11321, 25649, 28785, 19425}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1583249183};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) View.resolveSize(0, 0), (ViewConfiguration.getTouchSlop() >> 8) + 1188, View.resolveSizeAndState(0, 0, 0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 2049695500, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char c = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                    int windowTouchSlop = 872 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                    int i8 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 35;
                    Object[] objArr12 = new Object[1];
                    a((byte) (-$$a[18]), r11[8], r11[15], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c, windowTouchSlop, i8, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1), 1090 - (ViewConfiguration.getScrollDefaultDelay() >> 16), ImageFormat.getBitsPerPixel(0) + 53), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                    int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 872;
                    int mirror = 'S' - AndroidCharacter.getMirror('0');
                    Object[] objArr14 = new Object[1];
                    a((byte) (-$$a[18]), r10[8], r10[15], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatTimeout, pressedStateDuration, mirror, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_range_picker_title).substring(0, 5).codePointAt(3) - 79, new char[]{55025, 1844, 43832, 10274, 19234, 675, 40286, 33755, 64097, 48504, 54871, 45659, 39690, 25424, 34605, 58729, 14068, 52406, 9526, 30920, 12807, 58237}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(MotionEvent.axisFromString("") + 16, new char[]{49238, 26148, 9374, 12821, 54452, 62773, 39488, 38624, 55199, 45710, 60936, 32855, 46331, 31821, 8200, 51903}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char packedPositionType = (char) ExpandableListView.getPackedPositionType(0L);
                        int i9 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 871;
                        int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 35;
                        byte b2 = $$a[15];
                        Object[] objArr17 = new Object[1];
                        a(b2, b2, r9[22], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionType, i9, maximumDrawingCacheSize, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char c2 = (char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)));
                        int defaultSize = View.getDefaultSize(0, 0) + 872;
                        int size2 = 35 - View.MeasureSpec.getSize(0);
                        byte[] bArr2 = $$a;
                        Object[] objArr18 = new Object[1];
                        a((byte) (-bArr2[23]), (byte) (-bArr2[18]), (byte) (-bArr2[34]), objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(c2, defaultSize, size2, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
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
        int i10 = ((int[]) objArr[3])[0];
        int i11 = ((int[]) objArr[2])[0];
        if (i11 == i10) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i12 = ((int[]) objArr[0])[0];
            int i13 = ((int[]) objArr[2])[0];
            int i14 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i15 = i12 + (-831686263) + (((~(iIdentityHashCode2 | 887407327)) | 268183205) * 191) + (((~((~iIdentityHashCode2) | 887407327)) | 186131488) * 191);
            int i16 = (i15 << 13) ^ i15;
            int i17 = i16 ^ (i16 >>> 17);
            ((int[]) objArr19[0])[0] = i17 ^ (i17 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i18 = WakelockPlusApiCompanion + 63;
            ToggleMessage = i18 % 128;
            int i19 = 2;
            int i20 = i18 % 2;
            int i21 = 0;
            while (i21 < strArr3.length) {
                int i22 = WakelockPlusApiCompanion + 31;
                ToggleMessage = i22 % 128;
                if (i22 % i19 != 0) {
                    arrayList.add(strArr3[i21]);
                    i21 += 30;
                } else {
                    arrayList.add(strArr3[i21]);
                    i21++;
                }
                i19 = 2;
            }
        }
        Toast.makeText((Context) null, i11 / (((i11 - 1) * i11) % 2), 0).show();
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i23 = ((int[]) objArr[0])[0];
        int i24 = ((int[]) objArr[2])[0];
        int i25 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int i26 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().navigation;
        int i27 = ~i26;
        int i28 = i23 + (-1438754388) + (((~((-782236669) | i27)) | (~((-373353865) | i26))) * 1900) + (((~(i27 | 373353864)) | (~(i26 | 782236668))) * (-950)) + (((~(i26 | 373353864)) | (~(i27 | 782236668))) * 950);
        int i29 = (i28 << 13) ^ i28;
        int i30 = i29 ^ (i29 >>> 17);
        ((int[]) objArr20[0])[0] = i30 ^ (i30 << 5);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        PixChargeQrCodeActivity pixChargeQrCodeActivity = (PixChargeQrCodeActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 103;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(pixChargeQrCodeActivity);
            Callback.onClick_exit();
            int i4 = ToggleMessage + 29;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        PixChargeQrCodeActivity pixChargeQrCodeActivity = (PixChargeQrCodeActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 97;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = ToggleMessage + 37;
        WakelockPlusApiCompanion = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        PixChargeQrCodeActivity pixChargeQrCodeActivity = (PixChargeQrCodeActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 25;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = ToggleMessage + 115;
        WakelockPlusApiCompanion = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    static void ColorUtilsCompanion() {
        FlutterError = (char) 20100;
        IsEnabledMessage = (char) 8008;
        WakelockPlusApi = (char) 50757;
        Messages_gKt = (char) 18879;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 53;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = ToggleMessage + 125;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int iIsEnabledMessage = SamplingUtil.IsEnabledMessage();
        IsEnabledMessageCompanion(-854978016, R.id.IsEnabledMessageCompanion(), 854978016, iIsEnabledMessage, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_range_picker_title).substring(0, 5).length() + 1590121145, new Object[]{this}, R.id.IsEnabledMessageCompanion());
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        IsEnabledMessageCompanion(1187944524, R.id.IsEnabledMessageCompanion(), -1187944523, SamplingUtil.IsEnabledMessage(), R.id.IsEnabledMessageCompanion(), new Object[]{this}, SamplingUtil.IsEnabledMessage());
    }

    public static /* synthetic */ void ColorUtils(PixChargeQrCodeActivity pixChargeQrCodeActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 111;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(-1749496691, SamplingUtil.IsEnabledMessage(), 1749496693, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), new Object[]{pixChargeQrCodeActivity, view}, SamplingUtil.IsEnabledMessage());
            int i3 = 78 / 0;
        } else {
            IsEnabledMessageCompanion(-1749496691, SamplingUtil.IsEnabledMessage(), 1749496693, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), new Object[]{pixChargeQrCodeActivity, view}, SamplingUtil.IsEnabledMessage());
        }
        int i4 = WakelockPlusApiCompanion + 17;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit FlutterError(PixChargeQrCodeActivity pixChargeQrCodeActivity, PixChargeQrCodeViewModelState pixChargeQrCodeViewModelState) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessage(pixChargeQrCodeActivity, pixChargeQrCodeViewModelState);
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(pixChargeQrCodeActivity, pixChargeQrCodeViewModelState);
        int i3 = WakelockPlusApiCompanion + 59;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }
}
