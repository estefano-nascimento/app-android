package br.com.xpinc.mobile.commons.rasp.data;

import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.mobile.commons.cache.ICache;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R$\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\b\u0010\fR$\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\fR$\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\n\u0010\fR$\u0010\u0006\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u000e\u0010\fR$\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0012\u0010\fR$\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u000b\"\u0004\b\r\u0010\fR$\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\b\u0010\u000b\"\u0004\b\u0006\u0010\fR$\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000b\"\u0004\b\u0010\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/commons/rasp/data/RaspCacheImpl;", "Lbr/com/xpinc/mobile/commons/rasp/data/RaspCache;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/ICache;)V", "FlutterError", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "ColorUtils", "", "ColorUtilsCompanion", "()Z", "(Z)V", "IsEnabledMessageCompanion", "WakelockPlusApi", "Messages_gKt", "IsEnabledMessage", "ToggleMessage", "WakelockPlusApiCompanion", "ToggleMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RaspCacheImpl implements RaspCache {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ICache ColorUtils;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~(i3 | i2);
        int i8 = (~i6) | (~i2);
        int i9 = (~i8) | i3;
        int i10 = (~(i2 | i6)) | (~((~i3) | i6)) | (~(i8 | i3));
        int i11 = i6 + i3 + i + ((-101282902) * i5) + ((-829309908) * i4);
        int i12 = i11 * i11;
        int i13 = ((i6 * 42798203) - 224002048) + (42798203 * i3) + ((-1233194106) * i7) + (1828579084 * i9) + (1233194106 * i10) + ((-1190395904) * i) + (1710751744 * i5) + ((-1643118592) * i4) + ((-1134166016) * i12);
        int i14 = (i6 * 1745018779) + 1790267665 + (i3 * 1745018779) + (i7 * (-58)) + (i9 * PaymentManager.ERROR_SPAY_RESET) + (i10 * 58) + (i * 1745018721) + (i5 * (-1587019414)) + (i4 * (-1871011668)) + (i12 * 1017511936);
        int i15 = i13 + (i14 * i14 * (-1139146752));
        if (i15 == 1) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i15 == 2) {
            return FlutterError(objArr);
        }
        RaspCacheImpl raspCacheImpl = (RaspCacheImpl) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i16 = 2 % 2;
        int i17 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i17 % 128;
        int i18 = i17 % 2;
        raspCacheImpl.ColorUtils.ColorUtils("DEBUG", Boolean.valueOf(zBooleanValue));
        int i19 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i19 % 128;
        int i20 = i19 % 2;
        return null;
    }

    @Inject
    public RaspCacheImpl(ICache iCache) {
        Intrinsics.checkNotNullParameter(iCache, "");
        this.ColorUtils = iCache;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
    
        r1 = br.com.xpinc.mobile.commons.rasp.data.RaspCacheImpl.IsEnabledMessage + 47;
        br.com.xpinc.mobile.commons.rasp.data.RaspCacheImpl.ColorUtilsCompanion = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        if ((r1 % 2) != 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0039, code lost:
    
        r0 = 4 / 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:?, code lost:
    
        return r1.booleanValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001c, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r1 != null) goto L9;
     */
    @Override // br.com.xpinc.mobile.commons.rasp.data.RaspCache
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean ColorUtilsCompanion() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.rasp.data.RaspCacheImpl.ColorUtilsCompanion
            int r1 = r1 + 39
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.rasp.data.RaspCacheImpl.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = "EMULATED_DEVICE"
            if (r1 == 0) goto L1f
            br.com.xpinc.mobile.commons.cache.ICache r1 = r4.ColorUtils
            java.lang.Object r1 = r1.ColorUtils(r3)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r3 = 14
            int r3 = r3 / r2
            if (r1 == 0) goto L2e
            goto L29
        L1f:
            br.com.xpinc.mobile.commons.cache.ICache r1 = r4.ColorUtils
            java.lang.Object r1 = r1.ColorUtils(r3)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto L2e
        L29:
            boolean r2 = r1.booleanValue()
            goto L3c
        L2e:
            int r1 = br.com.xpinc.mobile.commons.rasp.data.RaspCacheImpl.IsEnabledMessage
            int r1 = r1 + 47
            int r3 = r1 % 128
            br.com.xpinc.mobile.commons.rasp.data.RaspCacheImpl.ColorUtilsCompanion = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L3c
            r0 = 4
            int r0 = r0 / 3
        L3c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.rasp.data.RaspCacheImpl.ColorUtilsCompanion():boolean");
    }

    @Override // br.com.xpinc.mobile.commons.rasp.data.RaspCache
    public final void ColorUtils(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.ColorUtils("EMULATED_DEVICE", Boolean.valueOf(z));
        } else {
            this.ColorUtils.ColorUtils("EMULATED_DEVICE", Boolean.valueOf(z));
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.rasp.data.RaspCache
    public final boolean WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Boolean bool = (Boolean) this.ColorUtils.ColorUtils("TAMPERED");
        if (bool != null) {
            int i3 = ColorUtilsCompanion + 93;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return bool.booleanValue();
        }
        int i5 = ColorUtilsCompanion + 19;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        RaspCacheImpl raspCacheImpl = (RaspCacheImpl) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        raspCacheImpl.ColorUtils.ColorUtils("TAMPERED", Boolean.valueOf(zBooleanValue));
        int i4 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d A[PHI: r4
      0x002d: PHI (r4v6 java.lang.Boolean) = (r4v5 java.lang.Boolean), (r4v14 java.lang.Boolean) binds: [B:8:0x002b, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessageCompanion(java.lang.Object[] r4) {
        /*
            r0 = 0
            r4 = r4[r0]
            br.com.xpinc.mobile.commons.rasp.data.RaspCacheImpl r4 = (br.com.xpinc.mobile.commons.rasp.data.RaspCacheImpl) r4
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.mobile.commons.rasp.data.RaspCacheImpl.IsEnabledMessage
            int r2 = r2 + 17
            int r3 = r2 % 128
            br.com.xpinc.mobile.commons.rasp.data.RaspCacheImpl.ColorUtilsCompanion = r3
            int r2 = r2 % r1
            java.lang.String r3 = "HOOKED"
            if (r2 != 0) goto L23
            br.com.xpinc.mobile.commons.cache.ICache r4 = r4.ColorUtils
            java.lang.Object r4 = r4.ColorUtils(r3)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r2 = 22
            int r2 = r2 / r0
            if (r4 == 0) goto L42
            goto L2d
        L23:
            br.com.xpinc.mobile.commons.cache.ICache r4 = r4.ColorUtils
            java.lang.Object r4 = r4.ColorUtils(r3)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            if (r4 == 0) goto L42
        L2d:
            int r0 = br.com.xpinc.mobile.commons.rasp.data.RaspCacheImpl.ColorUtilsCompanion
            int r0 = r0 + 103
            int r2 = r0 % 128
            br.com.xpinc.mobile.commons.rasp.data.RaspCacheImpl.IsEnabledMessage = r2
            int r0 = r0 % r1
            if (r0 != 0) goto L3d
            boolean r0 = r4.booleanValue()
            goto L4b
        L3d:
            r4.booleanValue()
            r4 = 0
            throw r4
        L42:
            int r4 = br.com.xpinc.mobile.commons.rasp.data.RaspCacheImpl.ColorUtilsCompanion
            int r4 = r4 + 31
            int r2 = r4 % 128
            br.com.xpinc.mobile.commons.rasp.data.RaspCacheImpl.IsEnabledMessage = r2
            int r4 = r4 % r1
        L4b:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.rasp.data.RaspCacheImpl.IsEnabledMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    @Override // br.com.xpinc.mobile.commons.rasp.data.RaspCache
    public final void ColorUtilsCompanion(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.ColorUtils("HOOKED", Boolean.valueOf(z));
        int i4 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.rasp.data.RaspCache
    public final boolean ToggleMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = (Boolean) this.ColorUtils.ColorUtils("VIRTUAL_ENVIRONMENT");
        if (bool == null) {
            return false;
        }
        int i4 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        boolean zBooleanValue = bool.booleanValue();
        int i6 = IsEnabledMessage + 43;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return zBooleanValue;
    }

    @Override // br.com.xpinc.mobile.commons.rasp.data.RaspCache
    public final void WakelockPlusApi(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.ColorUtils("VIRTUAL_ENVIRONMENT", Boolean.valueOf(z));
        int i4 = ColorUtilsCompanion + 3;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.rasp.data.RaspCache
    public final boolean Messages_gKt() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = (Boolean) this.ColorUtils.ColorUtils("ROOTED_DEVICE");
        if (bool == null) {
            return false;
        }
        int i4 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bool.booleanValue();
    }

    @Override // br.com.xpinc.mobile.commons.rasp.data.RaspCache
    public final void WakelockPlusApiCompanion(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.ColorUtils("ROOTED_DEVICE", Boolean.valueOf(z));
        int i4 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.rasp.data.RaspCache
    public final boolean FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Boolean bool = (Boolean) this.ColorUtils.ColorUtils("CERTIFICATE");
        if (bool == null) {
            return false;
        }
        int i3 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return bool.booleanValue();
        }
        boolean zBooleanValue = bool.booleanValue();
        int i4 = 84 / 0;
        return zBooleanValue;
    }

    @Override // br.com.xpinc.mobile.commons.rasp.data.RaspCache
    public final void IsEnabledMessageCompanion(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils.ColorUtils("CERTIFICATE", Boolean.valueOf(z));
        } else {
            this.ColorUtils.ColorUtils("CERTIFICATE", Boolean.valueOf(z));
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.rasp.data.RaspCache
    public final boolean ColorUtils() {
        boolean zBooleanValue;
        int i = 2 % 2;
        Boolean bool = (Boolean) this.ColorUtils.ColorUtils("DEBUG");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
            int i2 = ColorUtilsCompanion + 87;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
        } else {
            zBooleanValue = false;
        }
        int i4 = ColorUtilsCompanion + 85;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    @Override // br.com.xpinc.mobile.commons.rasp.data.RaspCache
    public final boolean IsEnabledMessageCompanion() {
        Boolean bool;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            bool = (Boolean) this.ColorUtils.ColorUtils("FILE");
            int i3 = 91 / 0;
            if (bool == null) {
                return false;
            }
        } else {
            bool = (Boolean) this.ColorUtils.ColorUtils("FILE");
            if (bool == null) {
                return false;
            }
        }
        boolean zBooleanValue = bool.booleanValue();
        int i4 = IsEnabledMessage + 81;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    @Override // br.com.xpinc.mobile.commons.rasp.data.RaspCache
    public final void IsEnabledMessage(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.ColorUtils("FILE", Boolean.valueOf(z));
            int i3 = 62 / 0;
        } else {
            this.ColorUtils.ColorUtils("FILE", Boolean.valueOf(z));
        }
        int i4 = ColorUtilsCompanion + 109;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.rasp.data.RaspCache
    public final void Messages_gKt(boolean z) {
        Object[] objArr = {this, Boolean.valueOf(z)};
        ColorUtilsCompanion(DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), objArr, 377580291, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), -377580289);
    }

    @Override // br.com.xpinc.mobile.commons.rasp.data.RaspCache
    public final void FlutterError(boolean z) {
        Object[] objArr = {this, Boolean.valueOf(z)};
        ColorUtilsCompanion(DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), objArr, -1044575242, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), 1044575242);
    }

    @Override // br.com.xpinc.mobile.commons.rasp.data.RaspCache
    public final boolean IsEnabledMessage() {
        Object[] objArr = {this};
        return ((Boolean) ColorUtilsCompanion(DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), objArr, -313320060, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), 313320061)).booleanValue();
    }
}
