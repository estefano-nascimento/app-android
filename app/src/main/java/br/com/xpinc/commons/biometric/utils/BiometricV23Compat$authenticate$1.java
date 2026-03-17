package br.com.xpinc.commons.biometric.utils;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.hardware.fingerprint.FingerprintManagerCompat;
import br.com.xpinc.commons.biometric.presentation.BiometricDialogView;
import br.com.xpinc.commons.biometric.utils.callback.BiometricCallback;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.BinarySearchSeeker;
import com.google.android.gms.internal.measurement.zzee;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\r"}, d2 = {"Lbr/com/xpinc/commons/biometric/utils/BiometricV23Compat$authenticate$1;", "Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$AuthenticationCallback;", "", "p0", "", "p1", "", "ColorUtilsCompanion", "(ILjava/lang/CharSequence;)V", "FlutterError", "Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$AuthenticationResult;", "IsEnabledMessageCompanion", "(Landroidx/core/hardware/fingerprint/FingerprintManagerCompat$AuthenticationResult;)V", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BiometricV23Compat$authenticate$1 extends FingerprintManagerCompat.AuthenticationCallback {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    final /* synthetic */ BiometricCallback IsEnabledMessage;
    final /* synthetic */ BiometricV23Compat IsEnabledMessageCompanion;

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    @Override // androidx.core.hardware.fingerprint.FingerprintManagerCompat.AuthenticationCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(int r9, java.lang.CharSequence r10) {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.biometric.utils.BiometricV23Compat$authenticate$1.ColorUtils
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xpinc.commons.biometric.utils.BiometricV23Compat$authenticate$1.FlutterError = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L16
            super.ColorUtilsCompanion(r9, r10)
            r1 = 72
            if (r9 != r1) goto L2b
            goto L1d
        L16:
            super.ColorUtilsCompanion(r9, r10)
            r1 = 10
            if (r9 != r1) goto L2b
        L1d:
            int r9 = br.com.xpinc.commons.biometric.utils.BiometricV23Compat$authenticate$1.ColorUtils
            int r9 = r9 + 27
            int r1 = r9 % 128
            br.com.xpinc.commons.biometric.utils.BiometricV23Compat$authenticate$1.FlutterError = r1
            int r9 = r9 % r0
            if (r9 == 0) goto L29
            goto L2b
        L29:
            r9 = 0
            throw r9
        L2b:
            br.com.xpinc.commons.biometric.utils.BiometricV23Compat r9 = r8.IsEnabledMessageCompanion
            java.lang.String r10 = java.lang.String.valueOf(r10)
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r0 = 0
            r1[r0] = r9
            r9 = 1
            r1[r9] = r10
            int r4 = com.appsamurai.storyly.exoplayer2.extractor.extractor.BinarySearchSeeker.ColorUtils()
            int r6 = com.appsamurai.storyly.exoplayer2.extractor.extractor.BinarySearchSeeker.ColorUtils()
            int r5 = com.appsamurai.storyly.exoplayer2.extractor.extractor.BinarySearchSeeker.ColorUtils()
            int r3 = com.appsamurai.storyly.exoplayer2.extractor.extractor.BinarySearchSeeker.ColorUtils()
            r7 = -71253643(0xfffffffffbc0c175, float:-2.0016895E36)
            r2 = 71253646(0x43f3e8e, float:2.2480666E-36)
            br.com.xpinc.commons.biometric.utils.BiometricV23Compat.IsEnabledMessageCompanion(r1, r2, r3, r4, r5, r6, r7)
            android.os.Handler r9 = new android.os.Handler
            r9.<init>()
            br.com.xpinc.commons.biometric.utils.BiometricV23Compat$authenticate$1$$ExternalSyntheticLambda0 r10 = new br.com.xpinc.commons.biometric.utils.BiometricV23Compat$authenticate$1$$ExternalSyntheticLambda0
            br.com.xpinc.commons.biometric.utils.BiometricV23Compat r0 = r8.IsEnabledMessageCompanion
            r10.<init>()
            r0 = 1200(0x4b0, double:5.93E-321)
            r9.postDelayed(r10, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.biometric.utils.BiometricV23Compat$authenticate$1.ColorUtilsCompanion(int, java.lang.CharSequence):void");
    }

    private static final void IsEnabledMessageCompanion(BiometricV23Compat biometricV23Compat) {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(biometricV23Compat, "");
            ((AppCompatActivity) BiometricV23Compat.IsEnabledMessageCompanion(new Object[]{biometricV23Compat}, 724579178, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), -724579176)).isDestroyed();
            throw null;
        }
        Intrinsics.checkNotNullParameter(biometricV23Compat, "");
        if (((AppCompatActivity) BiometricV23Compat.IsEnabledMessageCompanion(new Object[]{biometricV23Compat}, 724579178, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), -724579176)).isDestroyed()) {
            return;
        }
        if (((AppCompatActivity) BiometricV23Compat.IsEnabledMessageCompanion(new Object[]{biometricV23Compat}, 724579178, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), -724579176)).isFinishing()) {
            return;
        }
        int i3 = ColorUtils + 15;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        BiometricV23Compat.IsEnabledMessageCompanion(new Object[]{biometricV23Compat}, -151747937, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), 151747937);
        int i5 = FlutterError + 63;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.core.hardware.fingerprint.FingerprintManagerCompat.AuthenticationCallback
    public final void FlutterError(int p0, CharSequence p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.FlutterError(p0, p1);
        BiometricV23Compat.IsEnabledMessageCompanion(new Object[]{this.IsEnabledMessageCompanion, String.valueOf(p1)}, 71253646, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), -71253643);
        int i4 = ColorUtils + 5;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.core.hardware.fingerprint.FingerprintManagerCompat.AuthenticationCallback
    public final void IsEnabledMessageCompanion(FingerprintManagerCompat.AuthenticationResult p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            super.IsEnabledMessageCompanion(p0);
            if (!((AppCompatActivity) BiometricV23Compat.IsEnabledMessageCompanion(new Object[]{this.IsEnabledMessageCompanion}, 724579178, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), -724579176)).isDestroyed()) {
                if (!((AppCompatActivity) BiometricV23Compat.IsEnabledMessageCompanion(new Object[]{this.IsEnabledMessageCompanion}, 724579178, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), -724579176)).isFinishing()) {
                    int i3 = ColorUtils + 53;
                    FlutterError = i3 % 128;
                    if (i3 % 2 != 0) {
                        BiometricV23Compat.IsEnabledMessageCompanion(new Object[]{this.IsEnabledMessageCompanion}, -151747937, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), 151747937);
                    } else {
                        BiometricV23Compat.IsEnabledMessageCompanion(new Object[]{this.IsEnabledMessageCompanion}, -151747937, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), 151747937);
                        obj.hashCode();
                        throw null;
                    }
                }
            }
            int i4 = ColorUtils + 47;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            return;
        }
        super.IsEnabledMessageCompanion(p0);
        ((AppCompatActivity) BiometricV23Compat.IsEnabledMessageCompanion(new Object[]{this.IsEnabledMessageCompanion}, 724579178, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), -724579176)).isDestroyed();
        obj.hashCode();
        throw null;
    }

    @Override // androidx.core.hardware.fingerprint.FingerprintManagerCompat.AuthenticationCallback
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        super.IsEnabledMessageCompanion();
        BiometricV23Compat.IsEnabledMessageCompanion(new Object[]{this.IsEnabledMessageCompanion, "Digital não reconhecida. Tente novamente"}, 71253646, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), -71253643);
        BiometricDialogView biometricDialogView = (BiometricDialogView) BiometricV23Compat.IsEnabledMessageCompanion(new Object[]{this.IsEnabledMessageCompanion}, -888876759, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), 888876760);
        if (biometricDialogView != null) {
            int i2 = FlutterError + 79;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            BiometricDialogView.ColorUtilsCompanion(zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), new Object[]{biometricDialogView}, -1987378258, 1987378259, zzee.ColorUtils());
        }
        int i4 = ColorUtils + 83;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 0 / 0;
        }
    }

    public static /* synthetic */ void FlutterError(BiometricV23Compat biometricV23Compat) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(biometricV23Compat);
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtils + 31;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }
}
