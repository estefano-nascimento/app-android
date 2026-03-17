package br.com.xpinc.mobile.commons.rasp.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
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
import android.widget.Toast;
import br.com.rico.mobile.R;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.rasp.databinding.ActivityRaspBlockBinding;
import br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$special$$inlined$appViewModel$2;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.ktor.http.cio.MultipartEvent;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanioncodec2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rR\u001b\u0010\f\u001a\u00020\u000e8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/mobile/commons/rasp/presentation/RaspBlockActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "IsEnabledMessage", "", "FlutterError", "(Ljava/lang/String;)V", "Lbr/com/xpinc/mobile/commons/rasp/presentation/RaspBlockViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/mobile/commons/rasp/presentation/RaspBlockViewModel;", "Lbr/com/xpinc/mobile/commons/rasp/databinding/ActivityRaspBlockBinding;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/rasp/databinding/ActivityRaspBlockBinding;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RaspBlockActivity extends BaseMvvmActivity {
    private static char[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    private static int Messages_gKt;
    private static boolean ToggleMessageCompanion;
    private static boolean WakelockPlusApi;
    private ActivityRaspBlockBinding ColorUtils;
    private final ViewModelDelegate FlutterError;
    private static final byte[] $$c = {101, 111, 86, -102};
    private static final int $$d = 224;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {54, Ascii.SYN, 97, -108, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 218;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanion = 0;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0026 -> B:23:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r5, short r6, int r7) {
        /*
            byte[] r0 = br.com.xpinc.mobile.commons.rasp.presentation.RaspBlockActivity.$$c
            int r5 = r5 * 3
            int r1 = r5 + 1
            int r6 = r6 * 4
            int r6 = 3 - r6
            int r7 = r7 * 2
            int r7 = r7 + 117
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r5
            r4 = r2
            goto L28
        L16:
            r3 = r2
        L17:
            int r6 = r6 + 1
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r5) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L26:
            r3 = r0[r6]
        L28:
            int r7 = r7 + r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.rasp.presentation.RaspBlockActivity.$$e(int, short, int):java.lang.String");
    }

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = i5 | i7;
        int i9 = (~(i2 | i3)) | i5;
        int i10 = ~i2;
        int i11 = (~(i3 | i2 | i5)) | (~(i7 | i10)) | (~((~i5) | i10));
        int i12 = i2 + i5 + i6 + (1609234610 * i4) + (1307081305 * i);
        int i13 = i12 * i12;
        int i14 = (((-490261092) * i2) - 1772093440) + (1576585830 * i5) + (i8 * 1033423461) + ((-2066846922) * i9) + (1033423461 * i11) + (543162368 * i6) + ((-2101346304) * i4) + (23068672 * i) + ((-2103967744) * i13);
        int i15 = (i2 * 273352028) + 245730370 + (i5 * 273352646) + (i8 * 309) + (i9 * (-618)) + (i11 * 309) + (i6 * 273352337) + (i4 * (-770635566)) + (i * (-73506199)) + (i13 * (-2011693056));
        return i14 + ((i15 * i15) * 1080557568) != 1 ? ColorUtils(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0027 -> B:23:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r6, byte r7, byte r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = br.com.xpinc.mobile.commons.rasp.presentation.RaspBlockActivity.$$a
            int r8 = r8 + 4
            int r1 = 25 - r7
            int r6 = r6 * 3
            int r6 = r6 + 67
            byte[] r1 = new byte[r1]
            int r7 = 24 - r7
            r2 = 0
            if (r0 != 0) goto L15
            r6 = r7
            r3 = r8
            r4 = r2
            goto L2c
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r8 = r8 + 1
            int r4 = r3 + 1
            if (r3 != r7) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L27:
            r3 = r0[r8]
            r5 = r3
            r3 = r8
            r8 = r5
        L2c:
            int r6 = r6 + r8
            r8 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.rasp.presentation.RaspBlockActivity.a(int, byte, byte, java.lang.Object[]):void");
    }

    public RaspBlockActivity() {
        final RaspBlockActivity raspBlockActivity = this;
        this.FlutterError = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(RaspBlockViewModel.class), raspBlockActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.mobile.commons.rasp.presentation.RaspBlockActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 59;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = raspBlockActivity.getVmFactory();
                int i4 = ColorUtils + 69;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 9;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i4 = IsEnabledMessageCompanion + 77;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryIsEnabledMessageCompanion;
            }
        });
    }

    public static final /* synthetic */ void ColorUtils(RaspBlockActivity raspBlockActivity, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        raspBlockActivity.FlutterError(str);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 75;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    static {
        Messages_gKt = 1;
        IsEnabledMessageCompanion();
        IsEnabledMessage = new KProperty[]{Reflection.property1(new PropertyReference1Impl(RaspBlockActivity.class, "viewModel", "getViewModel()Lbr/com/xpinc/mobile/commons/rasp/presentation/RaspBlockViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCompanion + 33;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private final RaspBlockViewModel FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        RaspBlockViewModel raspBlockViewModel = (RaspBlockViewModel) this.FlutterError.FlutterError(this, IsEnabledMessage[0]);
        int i4 = ToggleMessage + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return raspBlockViewModel;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        super.onCreate(p0);
        ActivityRaspBlockBinding activityRaspBlockBindingFlutterError = ActivityRaspBlockBinding.FlutterError(getLayoutInflater());
        this.ColorUtils = activityRaspBlockBindingFlutterError;
        ActivityRaspBlockBinding activityRaspBlockBinding = null;
        if (activityRaspBlockBindingFlutterError == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRaspBlockBindingFlutterError = null;
        }
        activityRaspBlockBindingFlutterError.FlutterError(FlutterError());
        ActivityRaspBlockBinding activityRaspBlockBinding2 = this.ColorUtils;
        if (activityRaspBlockBinding2 == null) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 115;
            ToggleMessage = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = 82 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
        } else {
            activityRaspBlockBinding = activityRaspBlockBinding2;
        }
        setContentView(activityRaspBlockBinding.getRoot());
        ColorUtils(InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), new Object[]{this}, -95394166, MultipartEvent.Epilogue.FlutterError(), MultipartEvent.Epilogue.FlutterError(), 95394167, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion());
        int i4 = ToggleMessage + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        int i = 2 % 2;
        System.exit(0);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        RaspBlockActivity raspBlockActivity = (RaspBlockActivity) objArr[0];
        int i = 2 % 2;
        raspBlockActivity.FlutterError().FlutterError().observe(raspBlockActivity, new RaspBlockActivity$sam$androidx_lifecycle_Observer$0(new RaspBlockActivity$setupObservers$1(raspBlockActivity)));
        int i2 = ToggleMessage + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private final void FlutterError(String p0) {
        int i = 2 % 2;
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(p0));
        startActivity(intent);
        System.exit(0);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    /* JADX INFO: renamed from: br.com.xpinc.mobile.commons.rasp.presentation.RaspBlockActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/commons/rasp/presentation/RaspBlockActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Landroid/content/Intent;", "ColorUtilsCompanion", "(Landroid/content/Context;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        private Companion() {
        }

        public static Intent ColorUtilsCompanion(Context p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = new Intent(p0, (Class<?>) RaspBlockActivity.class);
            intent.setFlags(268468224);
            int i2 = ColorUtilsCompanion + 89;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return intent;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static void b(int[] iArr, int i, byte[] bArr, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2;
        int i3 = 2 % 2;
        WakelockPlusApiCompanioncodec2 wakelockPlusApiCompanioncodec2 = new WakelockPlusApiCompanioncodec2();
        char[] cArr2 = ColorUtilsCompanion;
        long j = 0;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i4 = 0;
            while (i4 < length) {
                int i5 = $10 + 71;
                $11 = i5 % 128;
                int i6 = i5 % i2;
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i4])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(1327456273);
                    if (objColorUtils == null) {
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (Drawable.resolveOpacity(0, 0) + 37382), 2474 - TextUtils.indexOf("", "", 0, 0), 41 - ExpandableListView.getPackedPositionChild(j), -1263731243, false, TtmlNode.TAG_P, new Class[]{Integer.TYPE});
                    }
                    cArr3[i4] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i4++;
                    i2 = 2;
                    j = 0;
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
        Object[] objArr3 = {Integer.valueOf(IsEnabledMessageCompanion)};
        Object objColorUtils2 = ICustomTabsService.ColorUtils(-753343651);
        if (objColorUtils2 == null) {
            byte b = (byte) 0;
            byte b2 = b;
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (1430 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 573, 28 - Process.getGidForName(""), 682327705, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
        }
        int iIntValue = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
        if (WakelockPlusApi) {
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = bArr.length;
            char[] cArr4 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            int i7 = $11 + 91;
            $10 = i7 % 128;
            int i8 = i7 % 2;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                cArr4[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[bArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] + i] - iIntValue);
                Object[] objArr4 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(278207165);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (46848 - KeyEvent.normalizeMetaState(0)), 74 - View.resolveSize(0, 0), 30 - (ViewConfiguration.getTapTimeout() >> 16), -349796487, false, "y", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
            }
            objArr[0] = new String(cArr4);
            return;
        }
        if (!ToggleMessageCompanion) {
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = iArr.length;
            char[] cArr5 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                cArr5[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[iArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
                wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion++;
            }
            objArr[0] = new String(cArr5);
            return;
        }
        wakelockPlusApiCompanioncodec2.IsEnabledMessage = cArr.length;
        char[] cArr6 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
        wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
        while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
            cArr6[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[cArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
            Object[] objArr5 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
            Object objColorUtils4 = ICustomTabsService.ColorUtils(278207165);
            if (objColorUtils4 == null) {
                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (46848 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 74, TextUtils.lastIndexOf("", '0') + 31, -349796487, false, "y", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils4).invoke(null, objArr5);
        }
        objArr[0] = new String(cArr6);
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) throws Throwable {
        Object[] objArr2;
        char c;
        char c2;
        RaspBlockActivity raspBlockActivity = (RaspBlockActivity) objArr[0];
        int i = 2 % 2;
        super.attachBaseContext((Context) objArr[1]);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c3 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
            int i2 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 873;
            int iLastIndexOf = 34 - TextUtils.lastIndexOf("", '0', 0);
            Object[] objArr3 = new Object[1];
            a((byte) (-$$a[18]), r3[15], r3[11], objArr3);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c3, i2, iLastIndexOf, 573025130, false, (String) objArr3[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr4 = new Object[1];
        b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 109, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        b(null, 127 - View.MeasureSpec.makeMeasureSpec(0, 0), new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cRgb = (char) (Color.rgb(0, 0, 0) + 16777216);
            int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 872;
            int i3 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 34;
            byte[] bArr = $$a;
            Object[] objArr6 = new Object[1];
            a(bArr[15], (byte) (-bArr[23]), (byte) (-bArr[12]), objArr6);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cRgb, pressedStateDuration, i3, -1719256914, false, (String) objArr6[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                int offsetBefore = 872 - TextUtils.getOffsetBefore("", 0);
                int trimmedLength = 35 - TextUtils.getTrimmedLength("");
                Object[] objArr7 = new Object[1];
                a(r1[8], r1[24], (byte) ($$a[33] + 1), objArr7);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(scrollDefaultDelay, offsetBefore, trimmedLength, 1224434860, false, (String) objArr7[0], null);
            }
            Object[] objArr8 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr8[2])[0];
            int i5 = ((int[]) objArr8[3])[0];
            String[] strArr = (String[]) objArr8[1];
            int i6 = (((~((-180355137) | r1)) * 521) - 1273479374) + (((~((~Process.myTid()) | (-180355137))) | 805307394) * 521) + 1040845833;
            int i7 = (i6 << 13) ^ i6;
            int i8 = i7 ^ (i7 >>> 17);
            ((int[]) objArr2[0])[0] = i8 ^ (i8 << 5);
            int i9 = ToggleMessage + 83;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i9 % 128;
            int i10 = i9 % 2;
            c2 = 3;
            c = 2;
        } else {
            Object[] objArr9 = new Object[1];
            b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 109, new byte[]{-115, -116, -117, -120, -118, -119, -121, -106, -126, -127, -113, -121, -127, -107, -127, -108}, null, objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            b(null, (ViewConfiguration.getScrollBarSize() >> 8) + 127, new byte[]{-116, -125, -123, -114, -104, -120, -127, -105, -118, -117, -122, -117, -126, -116, -125, -122}, null, objArr10);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, raspBlockActivity)).intValue();
            try {
                Object[] objArr11 = {1935029770};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) View.MeasureSpec.getSize(0), 1187 - ImageFormat.getBitsPerPixel(0), ExpandableListView.getPackedPositionType(0L) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr12 = {Integer.valueOf(iIntValue), 0, 1040845833, ((Constructor) objColorUtils4).newInstance(objArr11), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char packedPositionType = (char) ExpandableListView.getPackedPositionType(0L);
                    int i11 = 873 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                    int iIndexOf = 35 - TextUtils.indexOf("", "", 0);
                    Object[] objArr13 = new Object[1];
                    a(r1[8], r1[24], (byte) ($$a[33] + 1), objArr13);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionType, i11, iIndexOf, -905420359, false, (String) objArr13[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0)), Gravity.getAbsoluteGravity(0, 0) + 1090, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 51), Boolean.TYPE});
                }
                objArr2 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr12);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c4 = (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)));
                    int keyRepeatTimeout = 872 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                    int i12 = 35 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                    Object[] objArr14 = new Object[1];
                    a(r1[8], r1[24], (byte) ($$a[33] + 1), objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c4, keyRepeatTimeout, i12, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr2);
                try {
                    Object[] objArr15 = new Object[1];
                    b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.face_or_screen_lock_prompt_message).substring(0, 4).codePointAt(2) + 26, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_snackbar_dismiss).substring(0, 3).length() + 124, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cBlue = (char) Color.blue(0);
                        int iIndexOf2 = 871 - TextUtils.indexOf((CharSequence) "", '0', 0);
                        int packedPositionType2 = ExpandableListView.getPackedPositionType(0L) + 35;
                        byte[] bArr2 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr2[15], (byte) (-bArr2[23]), (byte) (-bArr2[12]), objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cBlue, iIndexOf2, packedPositionType2, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cAlpha = (char) Color.alpha(0);
                        int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 872;
                        int iIndexOf3 = 35 - TextUtils.indexOf("", "");
                        Object[] objArr18 = new Object[1];
                        a((byte) (-$$a[18]), r5[15], r5[11], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cAlpha, edgeSlop, iIndexOf3, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i13 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 25;
                    ToggleMessage = i13 % 128;
                    c = 2;
                    if (i13 % 2 != 0) {
                        int i14 = 5 / 5;
                    }
                    c2 = 3;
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
        int i15 = ((int[]) objArr2[c2])[0];
        int i16 = ((int[]) objArr2[c])[0];
        if (i16 == i15) {
            Object[] objArr19 = new Object[4];
            objArr19[0] = new int[1];
            objArr19[c] = new int[]{i};
            objArr19[3] = new int[]{i};
            int i17 = ((int[]) objArr2[0])[0];
            int i18 = ((int[]) objArr2[c])[0];
            int i19 = ((int[]) objArr2[3])[0];
            objArr19[1] = (String[]) objArr2[1];
            int i20 = (int) Runtime.getRuntime().totalMemory();
            int i21 = i17 + 1949189162 + (((~(i20 | 690000566)) | (-465589967)) * (-465)) + ((690000566 | (~((-465589967) | i20))) * 930) + ((i20 | (-314590281)) * 465);
            int i22 = (i21 << 13) ^ i21;
            int i23 = i22 ^ (i22 >>> 17);
            ((int[]) objArr19[0])[0] = i23 ^ (i23 << 5);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr2 = (String[]) objArr2[1];
        if (strArr2 != null) {
            int i24 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 35;
            ToggleMessage = i24 % 128;
            int i25 = 2;
            int i26 = i24 % 2;
            int i27 = 0;
            while (i27 < strArr2.length) {
                int i28 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 67;
                ToggleMessage = i28 % 128;
                if (i28 % i25 != 0) {
                    arrayList.add(strArr2[i27]);
                    i27 += 123;
                } else {
                    arrayList.add(strArr2[i27]);
                    i27++;
                }
                i25 = 2;
            }
        }
        int[] iArr = new int[i16];
        int i29 = i16 - 1;
        iArr[i29] = 1;
        Toast.makeText((Context) null, iArr[((i16 * i29) % 2) - 1], 1).show();
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i30 = ((int[]) objArr2[0])[0];
        int i31 = ((int[]) objArr2[2])[0];
        int i32 = ((int[]) objArr2[3])[0];
        String[] strArr3 = (String[]) objArr2[1];
        int iMyPid = Process.myPid();
        int i33 = ~iMyPid;
        int i34 = i30 + (-1012233516) + ((iMyPid | 873218400) * 988) + (((~(1007568232 | i33)) | 13672468) * (-1976)) + (((~(iMyPid | (-148022301))) | 873218400 | (~(148022300 | i33))) * 988);
        int i35 = (i34 << 13) ^ i34;
        int i36 = i35 ^ (i35 >>> 17);
        ((int[]) objArr20[0])[0] = i36 ^ (i36 << 5);
        return null;
    }

    static void IsEnabledMessageCompanion() {
        ColorUtilsCompanion = new char[]{36954, 36969, 36959, 36973, 36968, 36946, 37033, 36972, 36940, 36962, 36975, 36958, 36950, 37052, 36951, 36956, 36948, 36971, 36941, 36949, 36961, 36944, 37043, 36947};
        IsEnabledMessageCompanion = -1799253765;
        ToggleMessageCompanion = true;
        WakelockPlusApi = true;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        ColorUtils(InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), new Object[]{this, context}, 129879366, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(8) + 963401432, -129879366, MultipartEvent.Epilogue.FlutterError());
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 115;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = ToggleMessage + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage() {
        ColorUtils(InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), new Object[]{this}, -95394166, MultipartEvent.Epilogue.FlutterError(), MultipartEvent.Epilogue.FlutterError(), 95394167, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion());
    }
}
