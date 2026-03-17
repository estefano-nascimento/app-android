package br.com.xpinc.pix.pix_receipts.pending.presentation;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.core.content.ContextCompat;
import br.com.rico.mobile.R;
import br.com.xpinc.finance.extensions.FinanceCurrencyExtKt;
import br.com.xpinc.financecomponenents.handler.IPixIntentHandler;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.soma.cells.SomaXpStatusCell;
import br.com.xpinc.pix.pix_receipts.databinding.ActivityPixPendingReceiptBinding;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import io.ktor.client.engine.android.AndroidClientEngineKt;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanionExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003R\"\u0010\u0016\u001a\u00020\u00158\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001c8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010#\u001a\u00020\"8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b#\u0010$R\u001b\u0010\u001f\u001a\u00020\"8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u001e\u001a\u0004\b!\u0010$R\u001b\u0010\u001d\u001a\u00020&8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b\u001d\u0010'R\u001b\u0010%\u001a\u00020(8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010)\u001a\u0004\b*\u0010+"}, d2 = {"Lbr/com/xpinc/pix/pix_receipts/pending/presentation/PixPendingReceiptActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onBackPressed", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "ToggleMessage", "WakelockPlusApi", "ArtificialStackFrames", "Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;", "intentHandler", "Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;", "getIntentHandler", "()Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;", "setIntentHandler", "(Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;)V", "", "FlutterError", "Lkotlin/Lazy;", "ColorUtils", "()D", "ColorUtilsCompanion", "", "IsEnabledMessage", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/pix/pix_receipts/databinding/ActivityPixPendingReceiptBinding;", "()Lbr/com/xpinc/pix/pix_receipts/databinding/ActivityPixPendingReceiptBinding;", "Lbr/com/xpinc/pix/pix_receipts/pending/presentation/PixPendingReceiptViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "Messages_gKt", "()Lbr/com/xpinc/pix/pix_receipts/pending/presentation/PixPendingReceiptViewModel;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixPendingReceiptActivity extends BaseMvvmActivity {

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage;
    private static char[] Messages_gKt;
    private static char ToggleMessage;
    private static int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final ViewModelDelegate IsEnabledMessageCompanion;

    @Inject
    public IPixIntentHandler intentHandler;
    private static final byte[] $$c = {96, 93, 69, 125};
    private static final int $$d = 254;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {93, -70, -47, -67, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 238;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.pix.pix_receipts.pending.presentation.PixPendingReceiptActivity$$ExternalSyntheticLambda0
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 33;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            PixPendingReceiptActivity pixPendingReceiptActivity = this.ColorUtils;
            if (i3 == 0) {
                return Double.valueOf(PixPendingReceiptActivity.IsEnabledMessageCompanion(pixPendingReceiptActivity));
            }
            Double.valueOf(PixPendingReceiptActivity.IsEnabledMessageCompanion(pixPendingReceiptActivity));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    });

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.pix.pix_receipts.pending.presentation.PixPendingReceiptActivity$$ExternalSyntheticLambda1
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 55;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            String strIsEnabledMessage = PixPendingReceiptActivity.IsEnabledMessage(this.ColorUtilsCompanion);
            int i4 = IsEnabledMessageCompanion + 113;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return strIsEnabledMessage;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.pix.pix_receipts.pending.presentation.PixPendingReceiptActivity$$ExternalSyntheticLambda2
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 13;
            ColorUtils = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                PixPendingReceiptActivity.ColorUtils(this.IsEnabledMessage);
                throw null;
            }
            String strColorUtils = PixPendingReceiptActivity.ColorUtils(this.IsEnabledMessage);
            int i3 = ColorUtils + 113;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                return strColorUtils;
            }
            obj.hashCode();
            throw null;
        }
    });

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.pix.pix_receipts.pending.presentation.PixPendingReceiptActivity$$ExternalSyntheticLambda3
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 43;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            ActivityPixPendingReceiptBinding activityPixPendingReceiptBindingColorUtilsCompanion = PixPendingReceiptActivity.ColorUtilsCompanion(this.ColorUtils);
            int i4 = IsEnabledMessage + 105;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 17 / 0;
            }
            return activityPixPendingReceiptBindingColorUtilsCompanion;
        }
    });

    private static String $$e(int i, int i2, short s) {
        int i3 = i + 119;
        int i4 = (s * 4) + 4;
        byte[] bArr = $$c;
        int i5 = i2 * 4;
        byte[] bArr2 = new byte[i5 + 1];
        int i6 = -1;
        if (bArr == null) {
            i3 = (-i3) + i5;
            i4++;
            i6 = -1;
        }
        while (true) {
            int i7 = i6 + 1;
            bArr2[i7] = (byte) i3;
            if (i7 == i5) {
                return new String(bArr2, 0);
            }
            i3 = (-bArr[i4]) + i3;
            i4++;
            i6 = i7;
        }
    }

    public static /* synthetic */ Object IsEnabledMessage(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i;
        int i9 = (~(i7 | i8)) | i6;
        int i10 = ~(i4 | i);
        int i11 = i9 | i10;
        int i12 = ~i6;
        int i13 = (~(i12 | i)) | (~(i12 | i4)) | i10;
        int i14 = (~(i7 | i)) | (~(i8 | i4));
        int i15 = i4 + i + i3 + (1040777104 * i2) + ((-1861505373) * i5);
        int i16 = i15 * i15;
        int i17 = (i4 * (-1036928585)) + 527892480 + ((-1036928585) * i) + ((-562525036) * i11) + (562525036 * i13) + ((-281262518) * i14) + ((-1318191104) * i3) + (1608515584 * i2) + ((-1123418112) * i5) + ((-2114519040) * i16);
        int i18 = (i4 * 1703033811) + 1712528133 + (i * 1703033811) + (i11 * 1508) + (i13 * (-1508)) + (i14 * 754) + (i3 * 1703034565) + (i2 * (-2114876976)) + (i5 * 1880022383) + (i16 * (-720175104));
        int i19 = i17 + (i18 * i18 * (-739180544));
        if (i19 == 1) {
            return IsEnabledMessage(objArr);
        }
        if (i19 == 2) {
            return ColorUtilsCompanion(objArr);
        }
        if (i19 == 3) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i19 != 4) {
            return ColorUtils(objArr);
        }
        PixPendingReceiptActivity pixPendingReceiptActivity = (PixPendingReceiptActivity) objArr[0];
        int i20 = 2 % 2;
        int i21 = WakelockPlusApiCompanion + 27;
        WakelockPlusApi = i21 % 128;
        int i22 = i21 % 2;
        ActivityPixPendingReceiptBinding activityPixPendingReceiptBinding = (ActivityPixPendingReceiptBinding) pixPendingReceiptActivity.FlutterError.getValue();
        int i23 = WakelockPlusApiCompanion + 79;
        WakelockPlusApi = i23 % 128;
        int i24 = i23 % 2;
        return activityPixPendingReceiptBinding;
    }

    private static void a(short s, byte b, byte b2, Object[] objArr) {
        int i = (b2 * 3) + 67;
        int i2 = 37 - (s * 3);
        byte[] bArr = $$a;
        byte[] bArr2 = new byte[b + 10];
        int i3 = b + 9;
        int i4 = -1;
        if (bArr == null) {
            i4 = -1;
            i = (-i2) + i3;
            i2++;
        }
        while (true) {
            int i5 = i4 + 1;
            bArr2[i5] = (byte) i;
            if (i5 == i3) {
                objArr[0] = new String(bArr2, 0);
                return;
            }
            int i6 = i;
            i4 = i5;
            i = (-bArr[i2]) + i6;
            i2++;
        }
    }

    public PixPendingReceiptActivity() {
        final PixPendingReceiptActivity pixPendingReceiptActivity = this;
        this.IsEnabledMessageCompanion = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(PixPendingReceiptViewModel.class), pixPendingReceiptActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.pix.pix_receipts.pending.presentation.PixPendingReceiptActivity$special$$inlined$appViewModel$1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 87;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = pixPendingReceiptActivity.getVmFactory();
                int i4 = IsEnabledMessage + 39;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return vmFactory;
                }
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 61;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    return ColorUtilsCompanion();
                }
                ColorUtilsCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    /* JADX INFO: renamed from: br.com.xpinc.pix.pix_receipts.pending.presentation.PixPendingReceiptActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/pix/pix_receipts/pending/presentation/PixPendingReceiptActivity$Companion_;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final IPixIntentHandler getIntentHandler() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 59;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        IPixIntentHandler iPixIntentHandler = this.intentHandler;
        if (iPixIntentHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 79;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return iPixIntentHandler;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        PixPendingReceiptActivity pixPendingReceiptActivity = (PixPendingReceiptActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 77;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ((Number) pixPendingReceiptActivity.ColorUtilsCompanion.getValue()).doubleValue();
            throw null;
        }
        double dDoubleValue = ((Number) pixPendingReceiptActivity.ColorUtilsCompanion.getValue()).doubleValue();
        int i3 = WakelockPlusApiCompanion + 37;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return Double.valueOf(dDoubleValue);
        }
        throw null;
    }

    private static final double FlutterError(PixPendingReceiptActivity pixPendingReceiptActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 81;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pixPendingReceiptActivity, "");
        double doubleExtra = pixPendingReceiptActivity.getIntent().getDoubleExtra("TRANSACTION_AMOUNT_EXTRA", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        int i4 = WakelockPlusApiCompanion + 65;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return doubleExtra;
    }

    private final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 111;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = (String) this.IsEnabledMessage.getValue();
        int i3 = WakelockPlusApiCompanion + 73;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return str;
        }
        throw null;
    }

    private static final String WakelockPlusApiCompanion(PixPendingReceiptActivity pixPendingReceiptActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 65;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pixPendingReceiptActivity, "");
            pixPendingReceiptActivity.getIntent().getStringExtra("TRANSACTION_FULLNAME_EXTRA");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(pixPendingReceiptActivity, "");
        String stringExtra = pixPendingReceiptActivity.getIntent().getStringExtra("TRANSACTION_FULLNAME_EXTRA");
        if (stringExtra != null) {
            return stringExtra;
        }
        int i3 = WakelockPlusApi + 17;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return "";
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        PixPendingReceiptActivity pixPendingReceiptActivity = (PixPendingReceiptActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 33;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = (String) pixPendingReceiptActivity.ColorUtils.getValue();
        int i3 = WakelockPlusApi + 5;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return str;
    }

    private static final String Messages_gKt(PixPendingReceiptActivity pixPendingReceiptActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 107;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pixPendingReceiptActivity, "");
        String stringExtra = pixPendingReceiptActivity.getIntent().getStringExtra("TRANSACTION_SCHEDULE_DATE_EXTRA");
        if (stringExtra != null) {
            return stringExtra;
        }
        int i4 = WakelockPlusApi + 63;
        int i5 = i4 % 128;
        WakelockPlusApiCompanion = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 7;
        WakelockPlusApi = i7 % 128;
        int i8 = i7 % 2;
        return "";
    }

    private static final ActivityPixPendingReceiptBinding ToggleMessageCompanion(PixPendingReceiptActivity pixPendingReceiptActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 49;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pixPendingReceiptActivity, "");
            return ActivityPixPendingReceiptBinding.IsEnabledMessage(pixPendingReceiptActivity.getLayoutInflater());
        }
        Intrinsics.checkNotNullParameter(pixPendingReceiptActivity, "");
        int i3 = 61 / 0;
        return ActivityPixPendingReceiptBinding.IsEnabledMessage(pixPendingReceiptActivity.getLayoutInflater());
    }

    static {
        WakelockPlusApiCompanioncodec2 = 1;
        IsEnabledMessageCompanion();
        IsEnabledMessage = new KProperty[]{Reflection.property1(new PropertyReference1Impl(PixPendingReceiptActivity.class, "viewModel", "getViewModel()Lbr/com/xpinc/pix/pix_receipts/pending/presentation/PixPendingReceiptViewModel;", 0))};
        Object obj = null;
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCodec + 35;
        WakelockPlusApiCompanioncodec2 = i % 128;
        if (i % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final PixPendingReceiptViewModel Messages_gKt() {
        ViewModelDelegate viewModelDelegate;
        PixPendingReceiptActivity pixPendingReceiptActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 97;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            viewModelDelegate = this.IsEnabledMessageCompanion;
            pixPendingReceiptActivity = this;
            kProperty = IsEnabledMessage[1];
        } else {
            viewModelDelegate = this.IsEnabledMessageCompanion;
            pixPendingReceiptActivity = this;
            kProperty = IsEnabledMessage[0];
        }
        PixPendingReceiptViewModel pixPendingReceiptViewModel = (PixPendingReceiptViewModel) viewModelDelegate.FlutterError(pixPendingReceiptActivity, kProperty);
        int i3 = WakelockPlusApi + 3;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return pixPendingReceiptViewModel;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 61;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            super.onCreate(p0);
            setContentView(((ActivityPixPendingReceiptBinding) IsEnabledMessage(1342056601, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_range_picker_title).substring(0, 5).codePointAt(3) + 853207959, AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), -1342056597, AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion())).getRoot());
            ((ActivityPixPendingReceiptBinding) IsEnabledMessage(1342056601, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_range_picker_title).substring(0, 5).codePointAt(3) + 853207959, AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), -1342056597, AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion())).setLifecycleOwner(this);
            ToggleMessageCompanion();
            ArtificialStackFrames();
            int i3 = WakelockPlusApi + 97;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 62 / 0;
                return;
            }
            return;
        }
        super.onCreate(p0);
        setContentView(((ActivityPixPendingReceiptBinding) IsEnabledMessage(1342056601, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_range_picker_title).substring(0, 5).codePointAt(3) + 853207959, AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), -1342056597, AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion())).getRoot());
        ((ActivityPixPendingReceiptBinding) IsEnabledMessage(1342056601, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_range_picker_title).substring(0, 5).codePointAt(3) + 853207959, AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), -1342056597, AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion())).setLifecycleOwner(this);
        ToggleMessageCompanion();
        ArtificialStackFrames();
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 73;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        Messages_gKt().IsEnabledMessage();
        int i4 = WakelockPlusApiCompanion + 27;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 97;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        if (item.getItemId() == 16908332) {
            int i4 = WakelockPlusApiCompanion + 119;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            onBackPressed();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onBackPressed();
        finish();
        int i4 = WakelockPlusApiCompanion + 45;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 57;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        setSupportActionBar(((ActivityPixPendingReceiptBinding) IsEnabledMessage(1342056601, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_range_picker_title).substring(0, 5).codePointAt(3) + 853207959, AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), -1342056597, AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion())).WakelockPlusApiCompanion);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.FlutterError(false);
        }
        ((ActivityPixPendingReceiptBinding) IsEnabledMessage(1342056601, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_range_picker_title).substring(0, 5).codePointAt(3) + 853207959, AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), -1342056597, AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion())).WakelockPlusApiCompanion.setBackEnabled(this, true, ContextCompat.getDrawable(this, br.com.xpinc.pix.pix_receipts.R.drawable.FlutterError));
        int i4 = WakelockPlusApiCompanion + 71;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final void ToggleMessage(PixPendingReceiptActivity pixPendingReceiptActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 33;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pixPendingReceiptActivity, "");
        pixPendingReceiptActivity.finish();
        int i4 = WakelockPlusApi + 7;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        ((ActivityPixPendingReceiptBinding) IsEnabledMessage(1342056601, new Object[]{this}, 853207959 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_range_picker_title).substring(0, 5).codePointAt(3), AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), -1342056597, AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion())).IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.pix.pix_receipts.pending.presentation.PixPendingReceiptActivity$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 33;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                PixPendingReceiptActivity.IsEnabledMessageCompanion(this.ColorUtils, view);
                int i5 = IsEnabledMessageCompanion + 91;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 91 / 0;
                }
            }
        });
        int i2 = WakelockPlusApiCompanion + 1;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 41;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ActivityPixPendingReceiptBinding activityPixPendingReceiptBinding = (ActivityPixPendingReceiptBinding) IsEnabledMessage(1342056601, new Object[]{this}, 853207959 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_range_picker_title).substring(0, 5).codePointAt(3), AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), -1342056597, AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion());
        activityPixPendingReceiptBinding.ToggleMessageCompanion.setLabel(getString(br.com.xpinc.pix.pix_receipts.R.string.IsEnabledMessageCompanion));
        activityPixPendingReceiptBinding.ToggleMessageCompanion.setValue(FinanceCurrencyExtKt.ColorUtils(((Double) IsEnabledMessage(-85746227, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_searchview_description_voice).substring(6, 7).codePointAt(0) + 786863501, AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), 85746229, AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion())).doubleValue()));
        activityPixPendingReceiptBinding.Messages_gKt.setLabel(getString(br.com.xpinc.pix.pix_receipts.R.string.ColorUtilsCompanion));
        activityPixPendingReceiptBinding.Messages_gKt.setValue(IsEnabledMessage());
        activityPixPendingReceiptBinding.ColorUtils.setLabel(getString(br.com.xpinc.pix.pix_receipts.R.string.FlutterError));
        activityPixPendingReceiptBinding.ColorUtils.setValue((String) IsEnabledMessage(825140224, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_input_invalid_for_pattern).substring(26, 27).codePointAt(0) - 467963789, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -825140223, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion()));
        int i4 = WakelockPlusApiCompanion + 95;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 54 / 0;
        }
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        LinearLayout linearLayout = ((ActivityPixPendingReceiptBinding) IsEnabledMessage(1342056601, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_range_picker_title).substring(0, 5).codePointAt(3) + 853207959, AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), -1342056597, AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion())).ColorUtilsCompanion;
        SomaXpStatusCell somaXpStatusCell = new SomaXpStatusCell(new ContextThemeWrapper(this, br.com.xpinc.pix.pix_receipts.R.style.ColorUtilsCompanion), null, 0, 0, 14, null);
        somaXpStatusCell.setIcon(br.com.xpinc.pix.pix_receipts.R.drawable.ColorUtils);
        somaXpStatusCell.setDescription(somaXpStatusCell.getContext().getString(br.com.xpinc.pix.pix_receipts.R.string.IsEnabledMessage));
        somaXpStatusCell.setTitle(somaXpStatusCell.getContext().getString(br.com.xpinc.pix.pix_receipts.R.string.ColorUtils));
        linearLayout.addView(somaXpStatusCell);
        int i2 = WakelockPlusApi + 47;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 87;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApiCompanion();
            ToggleMessage();
            WakelockPlusApi();
        } else {
            WakelockPlusApiCompanion();
            ToggleMessage();
            WakelockPlusApi();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static void b(byte b, char[] cArr, int i, Object[] objArr) throws Throwable {
        int i2;
        int length;
        char[] cArr2;
        int i3 = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda0 wakelockPlusApiCompanionExternalSyntheticLambda0 = new WakelockPlusApiCompanionExternalSyntheticLambda0();
        char[] cArr3 = Messages_gKt;
        int i4 = 64823;
        int i5 = 115803413;
        long j = 0;
        Object obj = null;
        if (cArr3 != null) {
            int i6 = $10 + 103;
            $11 = i6 % 128;
            if (i6 % 2 == 0) {
                length = cArr3.length;
                cArr2 = new char[length];
            } else {
                length = cArr3.length;
                cArr2 = new char[length];
            }
            int i7 = 0;
            while (i7 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr3[i7])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(i5);
                    if (objColorUtils == null) {
                        byte b2 = (byte) 0;
                        byte b3 = b2;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (i4 - ExpandableListView.getPackedPositionType(j)), TextUtils.indexOf("", "", 0, 0) + 1221, View.MeasureSpec.getMode(0) + 26, -44787503, false, $$e(b2, b3, b3), new Class[]{Integer.TYPE});
                    }
                    cArr2[i7] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i7++;
                    i4 = 64823;
                    i5 = 115803413;
                    j = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr3 = cArr2;
        }
        Object[] objArr3 = {Integer.valueOf(ToggleMessage)};
        Object objColorUtils2 = ICustomTabsService.ColorUtils(115803413);
        char c = '0';
        if (objColorUtils2 == null) {
            byte b4 = (byte) 0;
            byte b5 = b4;
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (Gravity.getAbsoluteGravity(0, 0) + 64823), TextUtils.indexOf((CharSequence) "", '0', 0) + 1222, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 25, -44787503, false, $$e(b4, b5, b5), new Class[]{Integer.TYPE});
        }
        char cCharValue = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
        char[] cArr4 = new char[i];
        if (i % 2 != 0) {
            i2 = i - 1;
            cArr4[i2] = (char) (cArr[i2] - b);
        } else {
            i2 = i;
        }
        if (i2 > 1) {
            wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion < i2) {
                wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError = cArr[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion];
                wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage = cArr[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1];
                if (wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError == wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage) {
                    cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = (char) (wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError - b);
                    cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = (char) (wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage - b);
                    int i8 = $11 + 25;
                    $10 = i8 % 128;
                    int i9 = i8 % 2;
                } else {
                    Object[] objArr4 = {wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(870301042);
                    if (objColorUtils3 == null) {
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.lastIndexOf("", c, 0, 0) + 1), 132 - (ViewConfiguration.getPressedStateDuration() >> 16), 25 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), -932437834, false, "v", new Class[]{Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class});
                    }
                    if (((Integer) ((Method) objColorUtils3).invoke(obj, objArr4)).intValue() == wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion) {
                        Object[] objArr5 = {wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0};
                        Object objColorUtils4 = ICustomTabsService.ColorUtils(-884257853);
                        if (objColorUtils4 == null) {
                            byte b6 = (byte) 1;
                            byte b7 = (byte) (b6 - 1);
                            objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (19932 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), 401 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 31 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 821614087, false, $$e(b6, b7, b7), new Class[]{Object.class, Object.class, Integer.TYPE, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Integer.TYPE, Object.class, Integer.TYPE, Object.class});
                        }
                        obj = null;
                        int iIntValue = ((Integer) ((Method) objColorUtils4).invoke(null, objArr5)).intValue();
                        int i10 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                        cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr3[iIntValue];
                        cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr3[i10];
                        int i11 = $11 + 61;
                        $10 = i11 % 128;
                        int i12 = i11 % 2;
                    } else if (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion == wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                        wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion = ((wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion + cCharValue) - 1) % cCharValue;
                        wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion = ((wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion + cCharValue) - 1) % cCharValue;
                        int i13 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion;
                        int i14 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                        cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr3[i13];
                        cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr3[i14];
                    } else {
                        int i15 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                        int i16 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion;
                        cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr3[i15];
                        cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr3[i16];
                    }
                }
                wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion += 2;
                c = '0';
            }
        }
        for (int i17 = 0; i17 < i; i17++) {
            cArr4[i17] = (char) (cArr4[i17] ^ 13722);
        }
        objArr[0] = new String(cArr4);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 1);
            int bitsPerPixel2 = 871 - ImageFormat.getBitsPerPixel(0);
            int mode = 35 - View.MeasureSpec.getMode(0);
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[34], bArr[23], bArr[18], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(bitsPerPixel, bitsPerPixel2, mode, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((byte) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 72), new char[]{'\r', 23, 7, 16, 5, '\f', 11, 21, '\b', 5, 21, 16, 24, 7, 15, 16, 22, 1, 2, '\b', 20, '\t'}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 4, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 25), new char[]{18, 0, '\r', 3, 5, 19, 7, 11, 18, 5, 4, 18, 11, 20, 13833}, 15 - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char c2 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
            int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 872;
            int deadChar = 35 - KeyEvent.getDeadChar(0, 0);
            byte[] bArr2 = $$a;
            byte b = bArr2[29];
            byte b2 = bArr2[15];
            Object[] objArr5 = new Object[1];
            a(b, b2, b2, objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c2, touchSlop, deadChar, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char packedPositionGroup = (char) ExpandableListView.getPackedPositionGroup(0L);
                int i2 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 872;
                int packedPositionGroup2 = ExpandableListView.getPackedPositionGroup(0L) + 35;
                byte[] bArr3 = $$a;
                byte b3 = bArr3[15];
                byte b4 = bArr3[18];
                byte b5 = bArr3[11];
                Object[] objArr6 = new Object[1];
                a(b3, b4, b5, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionGroup, i2, packedPositionGroup2, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i3 = ((int[]) objArr7[2])[0];
            int i4 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            int i5 = ~((-360451148) | iFreeMemory);
            int i6 = ~iFreeMemory;
            int i7 = i5 | (~(795139385 | i6));
            int i8 = ~(360451147 | i6);
            int i9 = (((194759116 + ((i7 | i8) * AppToAppConstants.ERROR_WALLET_ID_MISMATCH)) + (((~(iFreeMemory | (-90442762))) | (~((-704696625) | i6))) * 516)) + ((704696624 | i8) * 516)) - 1477204082;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
            int i12 = WakelockPlusApiCompanion + 65;
            WakelockPlusApi = i12 % 128;
            int i13 = i12 % 2;
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            b((byte) (ExpandableListView.getPackedPositionGroup(0L) + 8), new char[]{18, '\r', 3, 6, 18, 1, '\r', 23, 11, 19, '\f', 21, 14, 24, 16, 20}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.face_prompt_message).substring(0, 4).length() + 12, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.search_menu_title).substring(1, 2).codePointAt(0) - 40), new char[]{11, 5, 16, 19, 15, 14, 17, 24, 3, '\t', 5, 24, 7, '\f', 5, 16}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.call_notification_answer_video_action).substring(2, 5).codePointAt(0) - 84, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-860306298};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) View.getDefaultSize(0, 0), 1189 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), Color.green(0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1477204082, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char size = (char) View.MeasureSpec.getSize(0);
                    int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 872;
                    int maximumFlingVelocity = 35 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[15], bArr4[18], bArr4[11], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(size, tapTimeout, maximumFlingVelocity, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (Process.myPid() >> 22), 1090 - (ViewConfiguration.getTapTimeout() >> 16), 52 - (ViewConfiguration.getFadingEdgeLength() >> 16)), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0'));
                    int tapTimeout2 = 872 - (ViewConfiguration.getTapTimeout() >> 16);
                    int capsMode = TextUtils.getCapsMode("", 0, 0) + 35;
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr5[15], bArr5[18], bArr5[11], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, tapTimeout2, capsMode, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_input_invalid_year_range).substring(11, 12).length() + 71), new char[]{'\r', 23, 7, 16, 5, '\f', 11, 21, '\b', 5, 21, 16, 24, 7, 15, 16, 22, 1, 2, '\b', 20, '\t'}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_input_invalid_for_pattern).substring(26, 27).codePointAt(0) - 79, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b((byte) (View.MeasureSpec.getSize(0) + 10), new char[]{18, 0, '\r', 3, 5, 19, 7, 11, 18, 5, 4, 18, 11, 20, 13833}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.selected).substring(0, 5).codePointAt(2) - 93, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                        int i14 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 872;
                        int i15 = 36 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                        byte[] bArr6 = $$a;
                        byte b6 = bArr6[29];
                        byte b7 = bArr6[15];
                        Object[] objArr16 = new Object[1];
                        a(b6, b7, b7, objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatTimeout, i14, i15, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cLastIndexOf2 = (char) (TextUtils.lastIndexOf("", '0') + 1);
                        int scrollBarSize = 872 - (ViewConfiguration.getScrollBarSize() >> 8);
                        int deadChar2 = 35 - KeyEvent.getDeadChar(0, 0);
                        byte[] bArr7 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr7[34], bArr7[23], bArr7[18], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf2, scrollBarSize, deadChar2, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    c = 3;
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
        int i16 = ((int[]) objArr[c])[0];
        int i17 = ((int[]) objArr[2])[0];
        if (i17 == i16) {
            int i18 = WakelockPlusApi + 91;
            WakelockPlusApiCompanion = i18 % 128;
            int i19 = i18 % 2;
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i20 = ((int[]) objArr[0])[0];
            int i21 = ((int[]) objArr[2])[0];
            int i22 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i23 = i20 + (((~(r1 | 645398807)) * 420) - 551375696) + (((~((~System.identityHashCode(this)) | 645398807)) | 107479045) * 420);
            int i24 = (i23 << 13) ^ i23;
            int i25 = i24 ^ (i24 >>> 17);
            ((int[]) objArr18[0])[0] = i25 ^ (i25 << 5);
            int i26 = WakelockPlusApi + 9;
            WakelockPlusApiCompanion = i26 % 128;
            int i27 = i26 % 2;
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            for (String str : strArr3) {
                arrayList.add(str);
            }
        }
        int[] iArr = new int[i17];
        int i28 = i17 - 1;
        iArr[i28] = 1;
        Toast.makeText((Context) null, iArr[((i17 * i28) % 2) - 1], 1).show();
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i29 = ((int[]) objArr[0])[0];
        int i30 = ((int[]) objArr[2])[0];
        int i31 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int iIdentityHashCode = System.identityHashCode(this);
        int i32 = ~iIdentityHashCode;
        int i33 = ~((-643569689) | i32);
        int i34 = ~((-512020845) | iIdentityHashCode);
        int i35 = i29 + (-1884001784) + ((i33 | i34) * 1150) + (((~(512020844 | i32)) | i34) * (-575)) + (((~(iIdentityHashCode | (-643569689))) | (~(i32 | 643569688))) * 575);
        int i36 = (i35 << 13) ^ i35;
        int i37 = i36 ^ (i36 >>> 17);
        ((int[]) objArr19[0])[0] = i37 ^ (i37 << 5);
        int i38 = WakelockPlusApiCompanion + 89;
        WakelockPlusApi = i38 % 128;
        if (i38 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        PixPendingReceiptActivity pixPendingReceiptActivity = (PixPendingReceiptActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 23;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        PixPendingReceiptActivity pixPendingReceiptActivity = (PixPendingReceiptActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 103;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ToggleMessage(pixPendingReceiptActivity);
                return null;
            }
            ToggleMessage(pixPendingReceiptActivity);
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }

    static void IsEnabledMessageCompanion() {
        Messages_gKt = new char[]{25787, 20822, 20835, 20812, 20840, 20811, 20804, 20815, 20801, 20819, 20809, 20851, 20850, 20810, 20807, 20805, 20750, 20818, 20814, 20820, 20808, 20813, 20825, 20816, 20803};
        ToggleMessage = (char) 25791;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        IsEnabledMessage(-1023744371, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.use_fingerprint_label).substring(0, 2).length() - 2050917146, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 1023744374, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage());
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = WakelockPlusApiCompanion + 43;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 91 / 0;
        }
    }

    public final void setIntentHandler(IPixIntentHandler iPixIntentHandler) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iPixIntentHandler, "");
        this.intentHandler = iPixIntentHandler;
        int i4 = WakelockPlusApi + 79;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final String ColorUtilsCompanion() {
        return (String) IsEnabledMessage(825140224, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_input_invalid_for_pattern).substring(26, 27).codePointAt(0) - 467963789, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -825140223, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion());
    }

    private final ActivityPixPendingReceiptBinding FlutterError() {
        return (ActivityPixPendingReceiptBinding) IsEnabledMessage(1342056601, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_range_picker_title).substring(0, 5).codePointAt(3) + 853207959, AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), -1342056597, AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion());
    }

    private final double ColorUtils() {
        return ((Double) IsEnabledMessage(-85746227, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_searchview_description_voice).substring(6, 7).codePointAt(0) + 786863501, AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), 85746229, AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion(), AndroidClientEngineKt.AnonymousClass1.ColorUtilsCompanion())).doubleValue();
    }

    public static /* synthetic */ String ColorUtils(PixPendingReceiptActivity pixPendingReceiptActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Messages_gKt(pixPendingReceiptActivity);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String strMessages_gKt = Messages_gKt(pixPendingReceiptActivity);
        int i3 = WakelockPlusApi + 87;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return strMessages_gKt;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(PixPendingReceiptActivity pixPendingReceiptActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 89;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(-232906584, new Object[]{pixPendingReceiptActivity, view}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 232906584, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage());
        int i4 = WakelockPlusApi + 1;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ ActivityPixPendingReceiptBinding ColorUtilsCompanion(PixPendingReceiptActivity pixPendingReceiptActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityPixPendingReceiptBinding activityPixPendingReceiptBindingToggleMessageCompanion = ToggleMessageCompanion(pixPendingReceiptActivity);
        int i4 = WakelockPlusApiCompanion + 59;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return activityPixPendingReceiptBindingToggleMessageCompanion;
    }

    public static /* synthetic */ String IsEnabledMessage(PixPendingReceiptActivity pixPendingReceiptActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        String strWakelockPlusApiCompanion = WakelockPlusApiCompanion(pixPendingReceiptActivity);
        int i4 = WakelockPlusApi + 47;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return strWakelockPlusApiCompanion;
        }
        throw null;
    }

    public static /* synthetic */ double IsEnabledMessageCompanion(PixPendingReceiptActivity pixPendingReceiptActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 121;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        double dFlutterError = FlutterError(pixPendingReceiptActivity);
        int i4 = WakelockPlusApiCompanion + 71;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return dFlutterError;
        }
        throw null;
    }
}
