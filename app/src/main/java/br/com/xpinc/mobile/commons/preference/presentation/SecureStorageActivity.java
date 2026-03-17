package br.com.xpinc.mobile.commons.preference.presentation;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import br.com.xpinc.mobile.commons.preference.OptionsEnum;
import br.com.xpinc.mobile.commons.preference.SecureStorage;
import br.com.xpinc.mobile.commons.preference.SecureStorageImpl;
import br.com.xpinc.mobile.commons.preference.databinding.ActivitySampleSecureStorageBinding;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.google.firebase.database.collection.R;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.zxing.oned.rss.expanded.decoders.DecodedChar;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.typography.SomaTextView;
import dagger.android.support.DaggerAppCompatActivity;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Random;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsService;
import org.bouncycastle.math.Primes;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003R\"\u0010\t\u001a\u00020\n8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000b\u0010\u000fR\u0016\u0010\u000b\u001a\u00020\u00108\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u0014\u0010\r\u001a\u00020\u00168\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017"}, d2 = {"Lbr/com/xpinc/mobile/commons/preference/presentation/SecureStorageActivity;", "Ldagger/android/support/DaggerAppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "ColorUtils", "Lbr/com/xpinc/mobile/commons/preference/databinding/ActivitySampleSecureStorageBinding;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/preference/databinding/ActivitySampleSecureStorageBinding;", "ColorUtilsCompanion", "()Lbr/com/xpinc/mobile/commons/preference/databinding/ActivitySampleSecureStorageBinding;", "(Lbr/com/xpinc/mobile/commons/preference/databinding/ActivitySampleSecureStorageBinding;)V", "Lbr/com/xpinc/mobile/commons/preference/SecureStorage;", "FlutterError", "Lbr/com/xpinc/mobile/commons/preference/SecureStorage;", "Landroid/os/Handler;", "Landroid/os/Handler;", "IsEnabledMessage", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SecureStorageActivity extends DaggerAppCompatActivity {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private SecureStorage IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public ActivitySampleSecureStorageBinding ColorUtils;
    private static final byte[] $$c = {80, 67, 127, 62};
    private static final int $$d = 118;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {125, 60, 78, -16, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = Primes.SMALL_FACTOR_LIMIT;
    private static int WakelockPlusApiCompanion = 0;
    private static int ToggleMessage = 1;
    private static int ColorUtils = -1358414550;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Handler IsEnabledMessage = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Runnable ColorUtilsCompanion = new Runnable() { // from class: br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity$$ExternalSyntheticLambda4
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        @Override // java.lang.Runnable
        public final void run() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 57;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            SecureStorageActivity.ColorUtilsCompanion(this.ColorUtilsCompanion);
            if (i3 != 0) {
                throw null;
            }
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r6, short r7, int r8) {
        /*
            int r6 = r6 * 4
            int r6 = 70 - r6
            byte[] r0 = br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity.$$c
            int r7 = r7 * 4
            int r7 = 1 - r7
            int r8 = r8 * 3
            int r8 = r8 + 4
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L17
            r6 = r7
            r3 = r8
            r4 = r2
            goto L27
        L17:
            r3 = r2
        L18:
            int r4 = r3 + 1
            byte r5 = (byte) r6
            r1[r3] = r5
            if (r4 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r3 = r0[r8]
        L27:
            int r8 = r8 + 1
            int r6 = r6 + r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity.$$e(int, short, int):java.lang.String");
    }

    public static /* synthetic */ Object IsEnabledMessage(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i4 | i3;
        int i8 = ~i;
        int i9 = i7 | i8;
        int i10 = ~(i8 | i4);
        int i11 = (~i7) | i10;
        int i12 = i10 | (~((~i4) | (~i3)));
        int i13 = i4 + i3 + i2 + (1699743442 * i5) + (2071835342 * i6);
        int i14 = i13 * i13;
        int i15 = ((i4 * (-557635572)) - 1375207424) + ((-557635572) * i3) + (i9 * (-2106796043)) + (2106796043 * i11) + ((-2106796043) * i12) + (1630535680 * i2) + ((-648019968) * i5) + ((-1801453568) * i6) + (1296564224 * i14);
        int i16 = ((i4 * (-355764420)) - 259725689) + (i3 * (-355764420)) + (i9 * 521) + (i11 * AppToAppConstants.ERROR_CARD_IDV_NOT_SUPPORTED) + (i12 * 521) + (i2 * (-355763899)) + (i5 * 2119243930) + (i6 * (-943812730)) + (i14 * (-597164032));
        int i17 = i15 + (i16 * i16 * 58195968);
        return i17 != 1 ? i17 != 2 ? i17 != 3 ? ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r7, short r8, byte r9, java.lang.Object[] r10) {
        /*
            int r8 = r8 * 3
            int r8 = 36 - r8
            int r7 = r7 * 3
            int r7 = 73 - r7
            int r9 = 25 - r9
            byte[] r0 = br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity.$$a
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r8
            r4 = r2
            goto L2f
        L14:
            r3 = r2
        L15:
            r6 = r8
            r8 = r7
            r7 = r6
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r9) goto L27
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L27:
            int r7 = r7 + 1
            r3 = r0[r7]
            r6 = r8
            r8 = r7
            r7 = r3
            r3 = r6
        L2f:
            int r7 = r7 + r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity.a(byte, short, byte, java.lang.Object[]):void");
    }

    public static final /* synthetic */ Runnable ColorUtils(SecureStorageActivity secureStorageActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Runnable runnable = secureStorageActivity.ColorUtilsCompanion;
        if (i3 == 0) {
            return runnable;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SecureStorageActivity secureStorageActivity = (SecureStorageActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 3;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        Handler handler = secureStorageActivity.IsEnabledMessage;
        int i5 = i3 + 87;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return handler;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0020, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
        r4 = br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity.WakelockPlusApiCompanion + 25;
        br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity.ToggleMessage = r4 % 128;
        r4 = r4 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002f, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0018, code lost:
    
        if (r4 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
    
        if (r4 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtilsCompanion(java.lang.Object[] r4) {
        /*
            r0 = 0
            r4 = r4[r0]
            br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity r4 = (br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity) r4
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity.WakelockPlusApiCompanion
            int r2 = r2 + 83
            int r3 = r2 % 128
            br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity.ToggleMessage = r3
            int r2 = r2 % r1
            if (r2 != 0) goto L1b
            br.com.xpinc.mobile.commons.preference.databinding.ActivitySampleSecureStorageBinding r4 = r4.ColorUtils
            r2 = 30
            int r2 = r2 / r0
            if (r4 == 0) goto L20
            goto L1f
        L1b:
            br.com.xpinc.mobile.commons.preference.databinding.ActivitySampleSecureStorageBinding r4 = r4.ColorUtils
            if (r4 == 0) goto L20
        L1f:
            return r4
        L20:
            java.lang.String r4 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            int r4 = br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity.WakelockPlusApiCompanion
            int r4 = r4 + 25
            int r0 = r4 % 128
            br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity.ToggleMessage = r0
            int r4 = r4 % r1
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity.ColorUtilsCompanion(java.lang.Object[]):java.lang.Object");
    }

    private static final void IsEnabledMessageCompanion(SecureStorageActivity secureStorageActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(secureStorageActivity, "");
        secureStorageActivity.ColorUtils();
        int i4 = ToggleMessage + 85;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(int r23, boolean r24, int r25, int r26, char[] r27, java.lang.Object[] r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 464
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity.b(int, boolean, int, int, char[], java.lang.Object[]):void");
    }

    private static final void ColorUtilsCompanion(SecureStorageActivity secureStorageActivity, ActivitySampleSecureStorageBinding activitySampleSecureStorageBinding) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 13;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(secureStorageActivity, "");
            Intrinsics.checkNotNullParameter(activitySampleSecureStorageBinding, "");
            SecureStorage secureStorage = secureStorageActivity.IsEnabledMessageCompanion;
            throw null;
        }
        Intrinsics.checkNotNullParameter(secureStorageActivity, "");
        Intrinsics.checkNotNullParameter(activitySampleSecureStorageBinding, "");
        SecureStorage secureStorage2 = secureStorageActivity.IsEnabledMessageCompanion;
        if (secureStorage2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            secureStorage2 = null;
        }
        secureStorage2.FlutterError(String.valueOf(activitySampleSecureStorageBinding.IsEnabledMessage.getText()), String.valueOf(activitySampleSecureStorageBinding.ToggleMessageCompanion.getText()));
        SomaTextView somaTextView = activitySampleSecureStorageBinding.IsEnabledMessageCompanion;
        Editable text = activitySampleSecureStorageBinding.IsEnabledMessage.getText();
        Editable text2 = activitySampleSecureStorageBinding.ToggleMessageCompanion.getText();
        StringBuilder sb = new StringBuilder("[Write] Chave: ");
        sb.append((Object) text);
        sb.append(", Valor: ");
        sb.append((Object) text2);
        sb.append(". adicionado com sucesso!");
        somaTextView.setText(sb.toString());
        int i3 = WakelockPlusApiCompanion + 71;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void IsEnabledMessageCompanion(br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity r4, br.com.xpinc.mobile.commons.preference.databinding.ActivitySampleSecureStorageBinding r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity.WakelockPlusApiCompanion
            int r1 = r1 + 31
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity.ToggleMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            br.com.xpinc.mobile.commons.preference.SecureStorage r4 = r4.IsEnabledMessageCompanion
            r1 = 42
            int r1 = r1 / 0
            if (r4 != 0) goto L36
            goto L29
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            br.com.xpinc.mobile.commons.preference.SecureStorage r4 = r4.IsEnabledMessageCompanion
            if (r4 != 0) goto L36
        L29:
            int r4 = br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity.ToggleMessage
            int r4 = r4 + 27
            int r1 = r4 % 128
            br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity.WakelockPlusApiCompanion = r1
            int r4 = r4 % r0
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r4 = 0
        L36:
            com.xpinc.soma.textfield.SomaEditText r1 = r5.IsEnabledMessage
            android.text.Editable r1 = r1.getText()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r4 = r4.IsEnabledMessageCompanion(r1)
            if (r4 != 0) goto L67
            com.xpinc.soma.typography.SomaTextView r4 = r5.IsEnabledMessageCompanion
            com.xpinc.soma.textfield.SomaEditText r5 = r5.IsEnabledMessage
            android.text.Editable r5 = r5.getText()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[Read] Chave "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = ", não encontrada"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r4.setText(r5)
            return
        L67:
            com.xpinc.soma.typography.SomaTextView r1 = r5.IsEnabledMessageCompanion
            com.xpinc.soma.textfield.SomaEditText r5 = r5.IsEnabledMessage
            android.text.Editable r5 = r5.getText()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "[Read] Chave: "
            r2.<init>(r3)
            r2.append(r5)
            java.lang.String r5 = ", encontrada com valor: "
            r2.append(r5)
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r1.setText(r4)
            int r4 = br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity.WakelockPlusApiCompanion
            int r4 = r4 + 55
            int r5 = r4 % 128
            br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity.ToggleMessage = r5
            int r4 = r4 % r0
            if (r4 != 0) goto L99
            r4 = 67
            int r4 = r4 / 0
        L99:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity.IsEnabledMessageCompanion(br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity, br.com.xpinc.mobile.commons.preference.databinding.ActivitySampleSecureStorageBinding):void");
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.onCreate(p0);
        IsEnabledMessageCompanion(ActivitySampleSecureStorageBinding.IsEnabledMessageCompanion(LayoutInflater.from(this)));
        int i2 = 0;
        setContentView(((ActivitySampleSecureStorageBinding) IsEnabledMessage(R.dimen.ColorUtilsCompanion(), new Object[]{this}, DecodedChar.FlutterError(), -236349449, 236349449, DecodedChar.FlutterError(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 1659786838)).FlutterError());
        ColorUtils();
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c = (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)));
            int packedPositionType = 872 - ExpandableListView.getPackedPositionType(0L);
            int gidForName = Process.getGidForName("") + 36;
            byte[] bArr = $$a;
            byte b = bArr[15];
            Object[] objArr2 = new Object[1];
            a(b, (byte) (-bArr[34]), b, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c, packedPositionType, gidForName, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 4, false, TextUtils.indexOf("", "", 0) + 12, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 166, new char[]{65483, 65520, 22, 16, 17, 2, '\n', 65504, '\t', '\f', 0, '\b', 65534, 11, 1, 15, '\f', 6, 1, 65483, '\f', 16}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(15 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), true, '=' - AndroidCharacter.getMirror('0'), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 170, new char[]{2, '\r', 5, 65530, 65534, 65515, 65533, 65534, '\f', '\t', 65530, 5, 65534, 65534, 6}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
            int iCombineMeasuredStates = 872 - View.combineMeasuredStates(0, 0);
            int iIndexOf = TextUtils.indexOf((CharSequence) "", '0') + 36;
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a((byte) (-bArr2[18]), bArr2[22], (byte) (-bArr2[23]), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration, iCombineMeasuredStates, iIndexOf, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i3 = WakelockPlusApiCompanion + 63;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char c2 = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                int i5 = 873 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                int iLastIndexOf = 34 - TextUtils.lastIndexOf("", '0');
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr3[8], bArr3[15], bArr3[24], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c2, i5, iLastIndexOf, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr7[2])[0];
            int i7 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i8 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getDisplayMetrics().densityDpi;
            int i9 = (-138618928) + (((-8388709) | i8) * (-627)) + (((~((-1144970521) | i8)) | 10620012) * (-627)) + (((~(i8 | 10620012)) | (~((~i8) | 1144970520))) * 627) + 1471948093;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 2, true, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 15, 200 - View.resolveSize(0, 0), new char[]{20, 65535, '\b', 11, 3, 18, 17, 23, 65521, 65484, 5, '\f', 65535, '\n', 65484, 65535}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(16 - View.resolveSize(0, 0), false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_function_shortcut_label).substring(0, 9).codePointAt(5) - 92, 204 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), new char[]{'\b', 14, 3, 14, 19, 65506, 65531, '\r', 2, 65501, '\t', 65534, 65535, 3, 65534, 65535}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {721420627};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) KeyEvent.normalizeMetaState(0), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1187, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 1471948093, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char c3 = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                    int capsMode = 872 - TextUtils.getCapsMode("", 0, 0);
                    int iResolveOpacity = 35 - Drawable.resolveOpacity(0, 0);
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[8], bArr4[15], bArr4[24], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c3, capsMode, iResolveOpacity, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (TextUtils.lastIndexOf("", '0') + 1), 1089 - TextUtils.lastIndexOf("", '0', 0, 0), 52 - (KeyEvent.getMaxKeyCode() >> 16)), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c4 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 872;
                    int i12 = 35 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr5[8], bArr5[15], bArr5[24], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c4, tapTimeout, i12, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(22 - (ViewConfiguration.getWindowTouchSlop() >> 8), false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_notification_channel_name).substring(0, 9).codePointAt(5) - 99, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 166, new char[]{65483, 65520, 22, 16, 17, 2, '\n', 65504, '\t', '\f', 0, '\b', 65534, 11, 1, 15, '\f', 6, 1, 65483, '\f', 16}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(16 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), true, 13 - (ViewConfiguration.getDoubleTapTimeout() >> 16), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 170, new char[]{2, '\r', 5, 65530, 65534, 65515, 65533, 65534, '\f', '\t', 65530, 5, 65534, 65534, 6}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char c5 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                        int iBlue = Color.blue(0) + 872;
                        int iRgb = Color.rgb(0, 0, 0) + 16777251;
                        byte[] bArr6 = $$a;
                        Object[] objArr16 = new Object[1];
                        a((byte) (-bArr6[18]), bArr6[22], (byte) (-bArr6[23]), objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c5, iBlue, iRgb, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char doubleTapTimeout = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                        int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 872;
                        int iNormalizeMetaState = 35 - KeyEvent.normalizeMetaState(0);
                        byte[] bArr7 = $$a;
                        byte b2 = bArr7[15];
                        Object[] objArr17 = new Object[1];
                        a(b2, (byte) (-bArr7[34]), b2, objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(doubleTapTimeout, scrollBarSize, iNormalizeMetaState, 573025130, false, (String) objArr17[0], null);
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
        if (((int[]) objArr[2])[0] != ((int[]) objArr[3])[0]) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i13 = ToggleMessage + 47;
                int i14 = i13 % 128;
                WakelockPlusApiCompanion = i14;
                int i15 = 2;
                int i16 = i13 % 2;
                int i17 = i14 + 37;
                ToggleMessage = i17 % 128;
                int i18 = i17 % 2;
                while (i2 < strArr2.length) {
                    int i19 = ToggleMessage + 23;
                    WakelockPlusApiCompanion = i19 % 128;
                    int i20 = i19 % i15;
                    arrayList.add(strArr2[i2]);
                    i2++;
                    int i21 = ToggleMessage + 87;
                    WakelockPlusApiCompanion = i21 % 128;
                    int i22 = i21 % 2;
                    i15 = 2;
                }
            }
            throw null;
        }
        int i23 = ToggleMessage + 77;
        WakelockPlusApiCompanion = i23 % 128;
        int i24 = i23 % 2;
        Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i25 = ((int[]) objArr[0])[0];
        int i26 = ((int[]) objArr[2])[0];
        int i27 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iNextInt = new Random().nextInt(327486232);
        int i28 = i25 + 1233259492 + (((~((-904267239) | iNextInt)) | 81920390) * 104) + ((~((~iNextInt) | 1073670142)) * SpaySdk.ERROR_REGISTRATION_FAIL) + ((iNextInt | 251323294) * 104);
        int i29 = (i28 << 13) ^ i28;
        int i30 = i29 ^ (i29 >>> 17);
        ((int[]) objArr18[0])[0] = i30 ^ (i30 << 5);
        final ActivitySampleSecureStorageBinding activitySampleSecureStorageBinding = (ActivitySampleSecureStorageBinding) IsEnabledMessage(R.dimen.ColorUtilsCompanion(), new Object[]{this}, DecodedChar.FlutterError(), -236349449, 236349449, DecodedChar.FlutterError(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 1659786838);
        SomaEditText somaEditText = activitySampleSecureStorageBinding.ToggleMessage;
        int i31 = ((int[]) objArr18[0])[0];
        int i32 = i31 * i31;
        int i33 = -(1236224650 * i31);
        int i34 = ((((i32 | i33) << 1) - (i32 ^ i33)) - (~(-(i31 * (-668717136))))) - 1;
        int i35 = ((i34 | 1786631497) << 1) - (1786631497 ^ i34);
        int i36 = i35 >> 20;
        int i37 = (((i36 | (-8191)) << 1) - (i36 ^ (-8191))) / 4096;
        int i38 = ((i37 | 1) << 1) - (i37 ^ 1);
        int i39 = (i35 ^ i38) + ((i38 & i35) << 1);
        int i40 = i35 >> 23;
        int i41 = ((i40 ^ (-1023)) + ((i40 & (-1023)) << 1)) / 512;
        int i42 = -(((i41 ^ 1) + ((i41 & 1) << 1)) ^ i39);
        int i43 = ((i42 | 3) << 1) - (i42 ^ 3);
        int i44 = i43 >> 27;
        int i45 = ((i44 ^ (-63)) + ((i44 & (-63)) << 1)) / 32;
        int i46 = ((i45 | 1) << 1) - (i45 ^ 1);
        Intrinsics.checkNotNullExpressionValue(somaEditText, "2|3|9|21|11|storage".substring(44820 / (((-((i46 ^ 1) + ((i46 & 1) << 1))) & i43) * 1245)));
        somaEditText.addTextChangedListener(new TextWatcher() { // from class: br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity$onCreate$lambda$5$$inlined$addTextChangedListener$default$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable p02) {
                int i47 = 2 % 2;
                int i48 = ColorUtils + 85;
                IsEnabledMessageCompanion = i48 % 128;
                if (i48 % 2 != 0) {
                    ((Handler) SecureStorageActivity.IsEnabledMessage(DecodedChar.FlutterError(), new Object[]{this.ColorUtilsCompanion}, DecodedChar.FlutterError(), 2012006331, -2012006330, DecodedChar.FlutterError(), DecodedChar.FlutterError())).removeCallbacks(SecureStorageActivity.ColorUtils(this.ColorUtilsCompanion));
                    ((Handler) SecureStorageActivity.IsEnabledMessage(DecodedChar.FlutterError(), new Object[]{this.ColorUtilsCompanion}, DecodedChar.FlutterError(), 2012006331, -2012006330, DecodedChar.FlutterError(), DecodedChar.FlutterError())).postDelayed(SecureStorageActivity.ColorUtils(this.ColorUtilsCompanion), C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                } else {
                    ((Handler) SecureStorageActivity.IsEnabledMessage(DecodedChar.FlutterError(), new Object[]{this.ColorUtilsCompanion}, DecodedChar.FlutterError(), 2012006331, -2012006330, DecodedChar.FlutterError(), DecodedChar.FlutterError())).removeCallbacks(SecureStorageActivity.ColorUtils(this.ColorUtilsCompanion));
                    ((Handler) SecureStorageActivity.IsEnabledMessage(DecodedChar.FlutterError(), new Object[]{this.ColorUtilsCompanion}, DecodedChar.FlutterError(), 2012006331, -2012006330, DecodedChar.FlutterError(), DecodedChar.FlutterError())).postDelayed(SecureStorageActivity.ColorUtils(this.ColorUtilsCompanion), C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                    throw null;
                }
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence p02, int p1, int p2, int p3) {
                int i47 = 2 % 2;
                int i48 = IsEnabledMessageCompanion + 47;
                ColorUtils = i48 % 128;
                if (i48 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence p02, int p1, int p2, int p3) {
                int i47 = 2 % 2;
                int i48 = ColorUtils + 11;
                IsEnabledMessageCompanion = i48 % 128;
                if (i48 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        activitySampleSecureStorageBinding.WakelockPlusApiCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i47 = 2 % 2;
                int i48 = IsEnabledMessage + 47;
                FlutterError = i48 % 128;
                int i49 = i48 % 2;
                SecureStorageActivity.IsEnabledMessage(this.IsEnabledMessageCompanion, activitySampleSecureStorageBinding, view);
                int i50 = IsEnabledMessage + 39;
                FlutterError = i50 % 128;
                int i51 = i50 % 2;
            }
        });
        activitySampleSecureStorageBinding.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i47 = 2 % 2;
                int i48 = FlutterError + 95;
                ColorUtils = i48 % 128;
                int i49 = i48 % 2;
                SecureStorageActivity secureStorageActivity = this.IsEnabledMessage;
                if (i49 != 0) {
                    SecureStorageActivity.FlutterError(secureStorageActivity, activitySampleSecureStorageBinding, view);
                    return;
                }
                SecureStorageActivity.FlutterError(secureStorageActivity, activitySampleSecureStorageBinding, view);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        activitySampleSecureStorageBinding.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i47 = 2 % 2;
                int i48 = IsEnabledMessage + 83;
                IsEnabledMessageCompanion = i48 % 128;
                int i49 = i48 % 2;
                SecureStorageActivity secureStorageActivity = this.ColorUtilsCompanion;
                if (i49 != 0) {
                    SecureStorageActivity.IsEnabledMessageCompanion(secureStorageActivity, activitySampleSecureStorageBinding, view);
                } else {
                    SecureStorageActivity.IsEnabledMessageCompanion(secureStorageActivity, activitySampleSecureStorageBinding, view);
                    throw null;
                }
            }
        });
    }

    private static final void IsEnabledMessage(SecureStorageActivity secureStorageActivity, ActivitySampleSecureStorageBinding activitySampleSecureStorageBinding) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 37;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(secureStorageActivity, "");
        Intrinsics.checkNotNullParameter(activitySampleSecureStorageBinding, "");
        SecureStorage secureStorage = secureStorageActivity.IsEnabledMessageCompanion;
        SecureStorage secureStorage2 = null;
        if (secureStorage == null) {
            int i4 = WakelockPlusApiCompanion + 21;
            ToggleMessage = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i5 = 28 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            secureStorage = null;
        }
        if (!secureStorage.ColorUtilsCompanion(String.valueOf(activitySampleSecureStorageBinding.IsEnabledMessage.getText()))) {
            SomaTextView somaTextView = activitySampleSecureStorageBinding.IsEnabledMessageCompanion;
            Editable text = activitySampleSecureStorageBinding.IsEnabledMessage.getText();
            StringBuilder sb = new StringBuilder("[Delete] Chave: ");
            sb.append((Object) text);
            sb.append(". Não encontrada");
            somaTextView.setText(sb.toString());
            return;
        }
        int i6 = WakelockPlusApiCompanion + 53;
        ToggleMessage = i6 % 128;
        if (i6 % 2 == 0) {
            SecureStorage secureStorage3 = secureStorageActivity.IsEnabledMessageCompanion;
            throw null;
        }
        SecureStorage secureStorage4 = secureStorageActivity.IsEnabledMessageCompanion;
        if (secureStorage4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            secureStorage2 = secureStorage4;
        }
        secureStorage2.IsEnabledMessage(String.valueOf(activitySampleSecureStorageBinding.IsEnabledMessage.getText()));
        SomaTextView somaTextView2 = activitySampleSecureStorageBinding.IsEnabledMessageCompanion;
        Editable text2 = activitySampleSecureStorageBinding.IsEnabledMessage.getText();
        StringBuilder sb2 = new StringBuilder("[Delete] Chave: ");
        sb2.append((Object) text2);
        sb2.append(". Deletada com sucesso!");
        somaTextView2.setText(sb2.toString());
        int i7 = ToggleMessage + 97;
        WakelockPlusApiCompanion = i7 % 128;
        int i8 = i7 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        String str = (String) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessage + 41;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        OptionsEnum optionsEnum = OptionsEnum.FlutterError;
        String strValueOf = String.valueOf(((ActivitySampleSecureStorageBinding) IsEnabledMessage(R.dimen.ColorUtilsCompanion(), new Object[]{this}, DecodedChar.FlutterError(), -236349449, 236349449, DecodedChar.FlutterError(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 1659786838)).ToggleMessage.getText());
        if (strValueOf.length() == 0) {
            int i2 = WakelockPlusApiCompanion + 15;
            ToggleMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 3 / 4;
            }
            strValueOf = "SecureStorage";
        }
        this.IsEnabledMessageCompanion = new SecureStorageImpl(this, MapsKt.mapOf(TuplesKt.to(optionsEnum, strValueOf)), new Function1() { // from class: br.com.xpinc.mobile.commons.preference.presentation.SecureStorageActivity$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 53;
                IsEnabledMessageCompanion = i5 % 128;
                String str = (String) obj;
                if (i5 % 2 != 0) {
                    SecureStorageActivity.IsEnabledMessage(str);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessage = SecureStorageActivity.IsEnabledMessage(str);
                int i6 = IsEnabledMessageCompanion + 27;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return unitIsEnabledMessage;
            }
        });
        int i4 = ToggleMessage + 57;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) throws Throwable {
        int i;
        Object[] objArr2;
        SecureStorageActivity secureStorageActivity = (SecureStorageActivity) objArr[0];
        int i2 = 2 % 2;
        super.attachBaseContext((Context) objArr[1]);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char packedPositionType = (char) ExpandableListView.getPackedPositionType(0L);
            int iRed = 872 - Color.red(0);
            int pressedStateDuration = 35 - (ViewConfiguration.getPressedStateDuration() >> 16);
            byte[] bArr = $$a;
            byte b = bArr[15];
            Object[] objArr3 = new Object[1];
            a(b, (byte) (-bArr[34]), b, objArr3);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(packedPositionType, iRed, pressedStateDuration, 573025130, false, (String) objArr3[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr4 = new Object[1];
        b(22 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 6, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 183, new char[]{65483, 65520, 22, 16, 17, 2, '\n', 65504, '\t', '\f', 0, '\b', 65534, 11, 1, 15, '\f', 6, 1, 65483, '\f', 16}, objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        b(15 - TextUtils.getTrimmedLength(""), true, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_share_sheet_link_via).substring(7, 8).codePointAt(0) - 92, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(6) + 159, new char[]{2, '\r', 5, 65530, 65534, 65515, 65533, 65534, '\f', '\t', 65530, 5, 65534, 65534, 6}, objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char absoluteGravity = (char) Gravity.getAbsoluteGravity(0, 0);
            int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 872;
            int deadChar = KeyEvent.getDeadChar(0, 0) + 35;
            byte[] bArr2 = $$a;
            Object[] objArr6 = new Object[1];
            a((byte) (-bArr2[18]), bArr2[22], (byte) (-bArr2[23]), objArr6);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(absoluteGravity, threadPriority, deadChar, -1719256914, false, (String) objArr6[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i3 = WakelockPlusApiCompanion + 13;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char keyRepeatDelay = (char) (ViewConfiguration.getKeyRepeatDelay() >> 16);
                int i5 = 871 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                int mode = 35 - View.MeasureSpec.getMode(0);
                byte[] bArr3 = $$a;
                Object[] objArr7 = new Object[1];
                a(bArr3[8], bArr3[15], bArr3[24], objArr7);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatDelay, i5, mode, 1224434860, false, (String) objArr7[0], null);
            }
            Object[] objArr8 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr8[2])[0];
            int i7 = ((int[]) objArr8[3])[0];
            String[] strArr = (String[]) objArr8[1];
            int iMyPid = Process.myPid();
            int i8 = (-169587624) + ((iMyPid | 1036989887) * (-50));
            int i9 = ~((-83964294) | iMyPid);
            int i10 = ~iMyPid;
            int i11 = ((i8 + ((i9 | (~((-34636353) | i10))) * 50)) + (((~(i10 | 1036989887)) | ((~((-118600646) | i10)) | 34636352)) * 50)) - 933714310;
            int i12 = (i11 << 13) ^ i11;
            int i13 = i12 ^ (i12 >>> 17);
            ((int[]) objArr2[0])[0] = i13 ^ (i13 << 5);
            i = 2;
        } else {
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(5) - 93, true, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_suggestions_available).substring(0, 3).codePointAt(0) - 80, TextUtils.indexOf((CharSequence) "", '0') + 201, new char[]{20, 65535, '\b', 11, 3, 18, 17, 23, 65521, 65484, 5, '\f', 65535, '\n', 65484, 65535}, objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 19, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(11) - 33, KeyEvent.getDeadChar(0, 0) + 204, new char[]{'\b', 14, 3, 14, 19, 65506, 65531, '\r', 2, 65501, '\t', 65534, 65535, 3, 65534, 65535}, objArr10);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, secureStorageActivity)).intValue();
            try {
                Object[] objArr11 = {-576740054};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ExpandableListView.getPackedPositionType(0L), (ViewConfiguration.getWindowTouchSlop() >> 8) + 1188, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr12 = {Integer.valueOf(iIntValue), 0, -933714310, ((Constructor) objColorUtils4).newInstance(objArr11), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char size = (char) View.MeasureSpec.getSize(0);
                    int longPressTimeout = 872 - (ViewConfiguration.getLongPressTimeout() >> 16);
                    int gidForName = Process.getGidForName("") + 36;
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr4[8], bArr4[15], bArr4[24], objArr13);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(size, longPressTimeout, gidForName, -905420359, false, (String) objArr13[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) View.MeasureSpec.getSize(0), 1090 - TextUtils.getOffsetAfter("", 0), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 53), Boolean.TYPE});
                }
                Object[] objArr14 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr12);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char pressedStateDuration2 = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                    int threadPriority2 = ((Process.getThreadPriority(0) + 20) >> 6) + 872;
                    int iResolveSize = 35 - View.resolveSize(0, 0);
                    byte[] bArr5 = $$a;
                    Object[] objArr15 = new Object[1];
                    a(bArr5[8], bArr5[15], bArr5[24], objArr15);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration2, threadPriority2, iResolveSize, 1224434860, false, (String) objArr15[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr14);
                try {
                    Object[] objArr16 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fallback_menu_item_copy_link).substring(0, 3).length() + 19, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(2) - 34, 201 - View.MeasureSpec.makeMeasureSpec(0, 0), new char[]{65483, 65520, 22, 16, 17, 2, '\n', 65504, '\t', '\f', 0, '\b', 65534, 11, 1, 15, '\f', 6, 1, 65483, '\f', 16}, objArr16);
                    Class<?> cls3 = Class.forName((String) objArr16[0]);
                    Object[] objArr17 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.use_biometric_label).substring(0, 2).codePointAt(0) - 70, true, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(1) - 101, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 187, new char[]{2, '\r', 5, 65530, 65534, 65515, 65533, 65534, '\f', '\t', 65530, 5, 65534, 65534, 6}, objArr17);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr17[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        int offsetAfter = TextUtils.getOffsetAfter("", 0) + 872;
                        int iMyTid = 35 - (Process.myTid() >> 22);
                        byte[] bArr6 = $$a;
                        Object[] objArr18 = new Object[1];
                        a((byte) (-bArr6[18]), bArr6[22], (byte) (-bArr6[23]), objArr18);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), offsetAfter, iMyTid, -1719256914, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                        int defaultSize = View.getDefaultSize(0, 0) + 872;
                        int pressedStateDuration3 = (ViewConfiguration.getPressedStateDuration() >> 16) + 35;
                        byte[] bArr7 = $$a;
                        byte b2 = bArr7[15];
                        Object[] objArr19 = new Object[1];
                        a(b2, (byte) (-bArr7[34]), b2, objArr19);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(minimumFlingVelocity, defaultSize, pressedStateDuration3, 573025130, false, (String) objArr19[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i14 = WakelockPlusApiCompanion + 107;
                    ToggleMessage = i14 % 128;
                    i = 2;
                    int i15 = i14 % 2;
                    objArr2 = objArr14;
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
        if (((int[]) objArr2[i])[0] != ((int[]) objArr2[3])[0]) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr2[1];
            if (strArr2 != null) {
                for (String str : strArr2) {
                    int i16 = WakelockPlusApiCompanion + 125;
                    ToggleMessage = i16 % 128;
                    int i17 = i16 % 2;
                    arrayList.add(str);
                }
            }
            throw null;
        }
        int i18 = WakelockPlusApiCompanion + 21;
        ToggleMessage = i18 % 128;
        int i19 = i18 % i;
        Object[] objArr20 = new Object[4];
        objArr20[0] = new int[1];
        objArr20[i] = new int[]{i};
        objArr20[3] = new int[]{i};
        int i20 = ((int[]) objArr2[0])[0];
        int i21 = ((int[]) objArr2[i])[0];
        int i22 = ((int[]) objArr2[3])[0];
        objArr20[1] = (String[]) objArr2[1];
        int iMyPid2 = Process.myPid();
        int i23 = i20 + 1233259492 + (((~((-999620531) | iMyPid2)) | 151054738) * 104) + ((~((~iMyPid2) | 1004535794)) * SpaySdk.ERROR_REGISTRATION_FAIL) + ((iMyPid2 | 155970002) * 104);
        int i24 = (i23 << 13) ^ i23;
        int i25 = i24 ^ (i24 >>> 17);
        ((int[]) objArr20[0])[0] = i25 ^ (i25 << 5);
        return null;
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        IsEnabledMessage(R.dimen.ColorUtilsCompanion(), new Object[]{this, context}, DecodedChar.FlutterError(), 1135799417, -1135799414, DecodedChar.FlutterError(), R.dimen.ColorUtilsCompanion());
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 3;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = ToggleMessage + 87;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 5;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = ToggleMessage + 19;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 != 0) {
            int i4 = 9 / 0;
        }
    }

    private void IsEnabledMessageCompanion(ActivitySampleSecureStorageBinding activitySampleSecureStorageBinding) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(activitySampleSecureStorageBinding, "");
        this.ColorUtils = activitySampleSecureStorageBinding;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ActivitySampleSecureStorageBinding ColorUtilsCompanion() {
        return (ActivitySampleSecureStorageBinding) IsEnabledMessage(R.dimen.ColorUtilsCompanion(), new Object[]{this}, DecodedChar.FlutterError(), -236349449, 236349449, DecodedChar.FlutterError(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 1659786838);
    }

    private static /* synthetic */ void WakelockPlusApiCompanion(SecureStorageActivity secureStorageActivity, ActivitySampleSecureStorageBinding activitySampleSecureStorageBinding, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 115;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessage(secureStorageActivity, activitySampleSecureStorageBinding);
            } else {
                IsEnabledMessage(secureStorageActivity, activitySampleSecureStorageBinding);
                Callback.onClick_exit();
                throw null;
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void ColorUtilsCompanion(SecureStorageActivity secureStorageActivity, ActivitySampleSecureStorageBinding activitySampleSecureStorageBinding, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessageCompanion(secureStorageActivity, activitySampleSecureStorageBinding);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            IsEnabledMessageCompanion(secureStorageActivity, activitySampleSecureStorageBinding);
            Callback.onClick_exit();
            int i4 = ToggleMessage + 125;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtils(SecureStorageActivity secureStorageActivity, ActivitySampleSecureStorageBinding activitySampleSecureStorageBinding, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 101;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(secureStorageActivity, activitySampleSecureStorageBinding);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanion + 11;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static final Unit IsEnabledMessageCompanion(String str) {
        return (Unit) IsEnabledMessage(DecodedChar.FlutterError(), new Object[]{str}, DecodedChar.FlutterError(), 93639348, -93639346, DecodedChar.FlutterError(), DecodedChar.FlutterError());
    }

    public static final /* synthetic */ Handler IsEnabledMessage(SecureStorageActivity secureStorageActivity) {
        return (Handler) IsEnabledMessage(DecodedChar.FlutterError(), new Object[]{secureStorageActivity}, DecodedChar.FlutterError(), 2012006331, -2012006330, DecodedChar.FlutterError(), DecodedChar.FlutterError());
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SecureStorageActivity secureStorageActivity, ActivitySampleSecureStorageBinding activitySampleSecureStorageBinding, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 103;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(secureStorageActivity, activitySampleSecureStorageBinding, view);
        int i4 = WakelockPlusApiCompanion + 109;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 85;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessage(DecodedChar.FlutterError(), new Object[]{str}, DecodedChar.FlutterError(), 93639348, -93639346, DecodedChar.FlutterError(), DecodedChar.FlutterError());
        int i4 = WakelockPlusApiCompanion + 53;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ void IsEnabledMessage(SecureStorageActivity secureStorageActivity, ActivitySampleSecureStorageBinding activitySampleSecureStorageBinding, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 61;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(secureStorageActivity, activitySampleSecureStorageBinding, view);
        int i4 = WakelockPlusApiCompanion + 53;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void FlutterError(SecureStorageActivity secureStorageActivity, ActivitySampleSecureStorageBinding activitySampleSecureStorageBinding, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(secureStorageActivity, activitySampleSecureStorageBinding, view);
        int i4 = WakelockPlusApiCompanion + 67;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(SecureStorageActivity secureStorageActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 11;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(secureStorageActivity);
        int i4 = ToggleMessage + 49;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}
