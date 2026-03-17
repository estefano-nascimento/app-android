package br.com.xpinc.acquisition.components.inputvalue.watchers;

import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputValueRulesVO;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionQuantityRoundType;
import br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.textfield.SomaCurrencyEditText;
import com.xpinc.soma.textfield.watcher.WatcherHandler;
import com.xpinc.soma.utils.DoubleExtentionKt;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 #2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u0005\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0005\u0010\rJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\rJ\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0005\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0005\u0010\u0018J\u0017\u0010\u0010\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0010\u0010\u0019J\u0017\u0010\u0005\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0005\u0010\u0019J\u0017\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0013\u0010\u0019J\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0012\u0010\u0016J\u000f\u0010\u001a\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0019J\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR$\u0010\u0012\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u00148\u0002@CX\u0082\u000e¢\u0006\f\n\u0004\b\u0010\u0010 \"\u0004\b\u001a\u0010!R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010 R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u0013\u0010\""}, d2 = {"Lbr/com/xpinc/acquisition/components/inputvalue/watchers/AcquisitionQuantityWatcherControl;", "Lbr/com/xpinc/acquisition/components/inputvalue/watchers/AcquisitionCustomWatcherControl;", "<init>", "()V", "", "IsEnabledMessageCompanion", "()J", "Lcom/xpinc/soma/textfield/watcher/WatcherHandler$Priority$NORMAL;", "WakelockPlusApiCompanioncodec2", "()Lcom/xpinc/soma/textfield/watcher/WatcherHandler$Priority$NORMAL;", "Lcom/xpinc/soma/textfield/SomaCurrencyEditText;", "p0", "", "(Lcom/xpinc/soma/textfield/SomaCurrencyEditText;)V", "", "p1", "ColorUtils", "(Ljava/lang/String;Lcom/xpinc/soma/textfield/SomaCurrencyEditText;)V", "ColorUtilsCompanion", "FlutterError", "", "IsEnabledMessage", "(DD)V", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionQuantityRoundType;", "(DLbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionQuantityRoundType;)D", "(D)D", "WakelockPlusApiCompanion", "()D", "ToggleMessageCompanion", "", "WakelockPlusApi", "()I", "D", "(D)V", "Ljava/lang/Long;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionQuantityWatcherControl extends AcquisitionCustomWatcherControl {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private double ColorUtilsCompanion;
    public Long FlutterError;
    private double IsEnabledMessage;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i;
        int i8 = ~i6;
        int i9 = ~i2;
        int i10 = (~(i7 | i8 | i9)) | (~(i6 | i2));
        int i11 = ~(i7 | i9);
        int i12 = i6 | i11;
        int i13 = (~(i2 | i)) | i11 | (~(i8 | i));
        int i14 = i + i6 + i3 + (296844165 * i5) + (1729652556 * i4);
        int i15 = i14 * i14;
        int i16 = ((i * 599922083) - 580124672) + (599922083 * i6) + (2088888926 * i10) + ((-117189444) * i12) + ((-2088888926) * i13) + ((-1606156288) * i3) + ((-279707648) * i5) + ((-265289728) * i4) + (2117271552 * i15);
        int i17 = (i * (-1181628991)) + 1322814002 + (i6 * (-1181628991)) + (i10 * (-118)) + (i12 * (-236)) + (i13 * 118) + (i3 * (-1181629109)) + (i5 * (-698251017)) + (i4 * 1773125444) + (i15 * 938541056);
        int i18 = i16 + (i17 * i17 * (-109772800));
        return i18 != 1 ? i18 != 2 ? ColorUtilsCompanion(objArr) : FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final /* synthetic */ WatcherHandler.Priority IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 45;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        WatcherHandler.Priority.NORMAL normalWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2();
        if (i3 == 0) {
            int i4 = 51 / 0;
        }
        return normalWakelockPlusApiCompanioncodec2;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void WakelockPlusApiCompanion(double r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            r1 = 0
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 == 0) goto L1a
            int r1 = br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApi
            int r1 = r1 + 83
            int r2 = r1 % 128
            br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            double r1 = r3.ColorUtils()
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 == 0) goto L24
        L1a:
            br.com.xpinc.acquisition.components.inputvalue.AcquisitionQuantityValuesListener r1 = r3.FlutterError()
            if (r1 == 0) goto L24
            r2 = 0
            r1.IsEnabledMessageCompanion(r4, r2)
        L24:
            r3.ColorUtilsCompanion = r4
            int r4 = br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApiCompanion
            int r4 = r4 + 103
            int r5 = r4 % 128
            br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApi = r5
            int r4 = r4 % r0
            if (r4 == 0) goto L32
            return
        L32:
            r4 = 0
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApiCompanion(double):void");
    }

    @Override // br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionCustomWatcherControl, com.xpinc.soma.textfield.watcher.WatcherHandler
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final long getWakelockPlusApiCodec() {
        int i = 2 % 2;
        Long l = this.FlutterError;
        if (l == null) {
            return ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
        }
        int i2 = WakelockPlusApiCompanion + 89;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            l.longValue();
            throw null;
        }
        long jLongValue = l.longValue();
        int i3 = WakelockPlusApiCompanion + 99;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return jLongValue;
    }

    private static WatcherHandler.Priority.NORMAL WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 109;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        WatcherHandler.Priority.NORMAL normal = WatcherHandler.Priority.NORMAL.INSTANCE;
        if (i3 == 0) {
            return normal;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023 A[PHI: r12
      0x0023: PHI (r12v2 com.xpinc.soma.textfield.watcher.NumberFormatterWatcher) = 
      (r12v1 com.xpinc.soma.textfield.watcher.NumberFormatterWatcher)
      (r12v11 com.xpinc.soma.textfield.watcher.NumberFormatterWatcher)
     binds: [B:8:0x0021, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(com.xpinc.soma.textfield.SomaCurrencyEditText r12) {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApiCompanion
            int r1 = r1 + 23
            int r2 = r1 % 128
            br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApi = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 != 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r3)
            com.xpinc.soma.textfield.watcher.NumberFormatterWatcher r12 = r12.ColorUtilsCompanion
            r1 = 95
            int r1 = r1 / r2
            if (r12 == 0) goto L32
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r3)
            com.xpinc.soma.textfield.watcher.NumberFormatterWatcher r12 = r12.ColorUtilsCompanion
            if (r12 == 0) goto L32
        L23:
            com.xpinc.soma.textfield.SomaCurrencyEditText r1 = r12.ColorUtilsCompanion
            android.text.Editable r1 = r1.getText()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            double r3 = r12.ColorUtils(r1)
            goto L3d
        L32:
            int r12 = br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApiCompanion
            int r12 = r12 + 77
            int r1 = r12 % 128
            br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApi = r1
            int r12 = r12 % r0
            r3 = 0
        L3d:
            br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputValueRulesVO r12 = r11.ToggleMessage()
            if (r12 == 0) goto L5a
            int r1 = br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApi
            int r1 = r1 + 79
            int r5 = r1 % 128
            br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApiCompanion = r5
            int r1 = r1 % r0
            double r5 = r12.getUnitValue()
            int r12 = br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApi
            int r12 = r12 + 23
            int r1 = r12 % 128
            br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApiCompanion = r1
            int r12 = r12 % r0
            goto L5c
        L5a:
            r5 = 4607182418800017408(0x3ff0000000000000, double:1.0)
        L5c:
            java.lang.Double r12 = java.lang.Double.valueOf(r3)
            java.lang.Double r1 = java.lang.Double.valueOf(r5)
            r3 = 3
            java.lang.Object[] r9 = new java.lang.Object[r3]
            r9[r2] = r11
            r2 = 1
            r9[r2] = r12
            r9[r0] = r1
            int r5 = br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl.FlutterError()
            int r6 = br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl.FlutterError()
            int r8 = br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl.FlutterError()
            int r7 = br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl.FlutterError()
            r4 = 1774848309(0x69ca0935, float:3.0530812E25)
            r10 = -1774848308(0xffffffff9635f6cc, float:-1.4698939E-25)
            ColorUtilsCompanion(r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.IsEnabledMessageCompanion(com.xpinc.soma.textfield.SomaCurrencyEditText):void");
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        AcquisitionQuantityWatcherControl acquisitionQuantityWatcherControl = (AcquisitionQuantityWatcherControl) objArr[0];
        double dDoubleValue = ((Number) objArr[1]).doubleValue();
        double dDoubleValue2 = ((Number) objArr[2]).doubleValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            acquisitionQuantityWatcherControl.WakelockPlusApiCompanion(acquisitionQuantityWatcherControl.IsEnabledMessageCompanion(acquisitionQuantityWatcherControl.IsEnabledMessage(dDoubleValue), acquisitionQuantityWatcherControl.Messages_gKt()));
            acquisitionQuantityWatcherControl.ColorUtilsCompanion(dDoubleValue2, dDoubleValue);
            int i3 = 54 / 0;
        } else {
            acquisitionQuantityWatcherControl.WakelockPlusApiCompanion(acquisitionQuantityWatcherControl.IsEnabledMessageCompanion(acquisitionQuantityWatcherControl.IsEnabledMessage(dDoubleValue), acquisitionQuantityWatcherControl.Messages_gKt()));
            acquisitionQuantityWatcherControl.ColorUtilsCompanion(dDoubleValue2, dDoubleValue);
        }
        int i4 = WakelockPlusApiCompanion + 67;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 64 / 0;
        }
        return null;
    }

    private final double IsEnabledMessageCompanion(double p0, AcquisitionQuantityRoundType p1) {
        double dFlutterError;
        int i = 2 % 2;
        int i2 = WhenMappings.$EnumSwitchMapping$0[p1.ordinal()];
        if (i2 != 1) {
            int i3 = WakelockPlusApi + 13;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 == 0 ? i2 != 2 : i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            dFlutterError = ((Double) ColorUtilsCompanion(656745006, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), new Object[]{this, Double.valueOf(p0)}, -656745006)).doubleValue();
        } else {
            dFlutterError = FlutterError(p0);
        }
        int i4 = WakelockPlusApiCompanion + 95;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return dFlutterError;
    }

    private final double ColorUtils(double p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 105;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        double dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        while (p0 > dDoubleValue) {
            dDoubleValue += ((Double) ColorUtilsCompanion(-2133204929, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), new Object[]{this}, 2133204931)).doubleValue();
            int i4 = WakelockPlusApiCompanion + 63;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        }
        return DoubleExtentionKt.IsEnabledMessage(dDoubleValue, 2, RoundingMode.HALF_UP);
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        AcquisitionQuantityWatcherControl acquisitionQuantityWatcherControl = (AcquisitionQuantityWatcherControl) objArr[0];
        double dDoubleValue = ((Number) objArr[1]).doubleValue();
        int i = 2 % 2;
        double dColorUtils = acquisitionQuantityWatcherControl.ColorUtils(dDoubleValue);
        if (dColorUtils != dDoubleValue) {
            int i2 = WakelockPlusApiCompanion + 97;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            dDoubleValue = dColorUtils - ((Double) ColorUtilsCompanion(-2133204929, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), new Object[]{acquisitionQuantityWatcherControl}, 2133204931)).doubleValue();
        }
        int i4 = WakelockPlusApi + 15;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return Double.valueOf(dDoubleValue);
    }

    private final double FlutterError(double p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 85;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        double dColorUtils = ColorUtils(p0);
        int i4 = WakelockPlusApiCompanion + 123;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 91 / 0;
        }
        return dColorUtils;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004e A[PHI: r7
      0x004e: PHI (r7v6 br.com.xpinc.acquisition.components.inputvalue.AcquisitionQuantityValuesListener) = 
      (r7v5 br.com.xpinc.acquisition.components.inputvalue.AcquisitionQuantityValuesListener)
      (r7v7 br.com.xpinc.acquisition.components.inputvalue.AcquisitionQuantityValuesListener)
     binds: [B:13:0x004c, B:10:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion(double r5, double r7) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApi
            int r1 = r1 + 109
            int r2 = r1 % 128
            br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            double r1 = r4.ColorUtilsCompanion
            double r1 = r1 * r5
            double r5 = com.xpinc.soma.utils.DoubleExtentionKt.IsEnabledMessage(r1, r0)
            br.com.xpinc.acquisition.components.inputvalue.AcquisitionQuantityValuesListener r1 = r4.FlutterError()
            if (r1 == 0) goto L2e
            int r2 = br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApiCompanion
            int r2 = r2 + 15
            int r3 = r2 % 128
            br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApi = r3
            int r2 = r2 % r0
            r1.IsEnabledMessageCompanion(r5)
            int r1 = br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApiCompanion
            int r1 = r1 + 55
            int r2 = r1 % 128
            br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApi = r2
            int r1 = r1 % r0
        L2e:
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 == 0) goto L51
            int r7 = br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApiCompanion
            int r7 = r7 + 125
            int r8 = r7 % 128
            br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApi = r8
            int r7 = r7 % r0
            if (r7 != 0) goto L48
            br.com.xpinc.acquisition.components.inputvalue.AcquisitionQuantityValuesListener r7 = r4.FlutterError()
            r8 = 70
            int r8 = r8 / 0
            if (r7 == 0) goto L51
            goto L4e
        L48:
            br.com.xpinc.acquisition.components.inputvalue.AcquisitionQuantityValuesListener r7 = r4.FlutterError()
            if (r7 == 0) goto L51
        L4e:
            r7.ColorUtilsCompanion(r5)
        L51:
            r4.IsEnabledMessage = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.ColorUtilsCompanion(double, double):void");
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        double stepQuantity;
        AcquisitionQuantityWatcherControl acquisitionQuantityWatcherControl = (AcquisitionQuantityWatcherControl) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 17;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionInputValueRulesVO acquisitionInputValueRulesVOToggleMessage = acquisitionQuantityWatcherControl.ToggleMessage();
        if (acquisitionInputValueRulesVOToggleMessage != null) {
            stepQuantity = acquisitionInputValueRulesVOToggleMessage.getStepQuantity();
            int i4 = WakelockPlusApi + 93;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            int i6 = WakelockPlusApiCompanion + 41;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
            stepQuantity = 1.0d;
        }
        return Double.valueOf(stepQuantity);
    }

    private final double ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 113;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ToggleMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionInputValueRulesVO acquisitionInputValueRulesVOToggleMessage = ToggleMessage();
        double unitValue = (acquisitionInputValueRulesVOToggleMessage != null ? acquisitionInputValueRulesVOToggleMessage.getUnitValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) * ((Double) ColorUtilsCompanion(-2133204929, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), new Object[]{this}, 2133204931)).doubleValue();
        int i3 = WakelockPlusApi + 59;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitValue;
    }

    private final double IsEnabledMessage(double p0) {
        int i = 2 % 2;
        BigDecimal scale = new BigDecimal(((Double) ColorUtilsCompanion(-2133204929, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), new Object[]{this}, 2133204931)).doubleValue()).setScale(WakelockPlusApi(), RoundingMode.UP);
        Intrinsics.checkNotNullExpressionValue(scale, "");
        BigDecimal scale2 = new BigDecimal(p0).setScale(WakelockPlusApi(), RoundingMode.UP);
        Intrinsics.checkNotNullExpressionValue(scale2, "");
        BigDecimal bigDecimalMultiply = scale.multiply(scale2);
        Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "");
        BigDecimal scale3 = new BigDecimal(ToggleMessageCompanion()).setScale(WakelockPlusApi(), RoundingMode.UP);
        Intrinsics.checkNotNullExpressionValue(scale3, "");
        BigDecimal bigDecimalDivide = bigDecimalMultiply.divide(scale3, RoundingMode.HALF_EVEN);
        Intrinsics.checkNotNullExpressionValue(bigDecimalDivide, "");
        double dDoubleValue = bigDecimalDivide.doubleValue();
        int i2 = WakelockPlusApiCompanion + 63;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return dDoubleValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0090, code lost:
    
        return r1.length() - (r2 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:?, code lost:
    
        return 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0046, code lost:
    
        if (r2 < 0) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x007e, code lost:
    
        if (r2 < 0) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0080, code lost:
    
        r1 = br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApiCompanion + 41;
        br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApi = r1 % 128;
        r1 = r1 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int WakelockPlusApi() {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApiCompanion
            int r1 = r1 + 13
            int r2 = r1 % 128
            br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApi = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L49
            java.lang.Object[] r9 = new java.lang.Object[r3]
            r9[r2] = r11
            int r5 = br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl.FlutterError()
            int r6 = br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl.FlutterError()
            int r8 = br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl.FlutterError()
            int r7 = br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl.FlutterError()
            r4 = -2133204929(0xffffffff80d9e03f, float:-2.0008747E-38)
            r10 = 2133204931(0x7f261fc3, float:2.2081676E38)
            java.lang.Object r1 = ColorUtilsCompanion(r4, r5, r6, r7, r8, r9, r10)
            java.lang.Double r1 = (java.lang.Double) r1
            double r1 = r1.doubleValue()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r4 = r1
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            java.lang.String r5 = "."
            r6 = 1
            r7 = 0
            r8 = 17
            r9 = 0
            int r2 = kotlin.text.StringsKt.indexOf$default(r4, r5, r6, r7, r8, r9)
            if (r2 >= 0) goto L8a
            goto L80
        L49:
            java.lang.Object[] r9 = new java.lang.Object[r3]
            r9[r2] = r11
            int r5 = br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl.FlutterError()
            int r6 = br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl.FlutterError()
            int r8 = br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl.FlutterError()
            int r7 = br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl.FlutterError()
            r4 = -2133204929(0xffffffff80d9e03f, float:-2.0008747E-38)
            r10 = 2133204931(0x7f261fc3, float:2.2081676E38)
            java.lang.Object r1 = ColorUtilsCompanion(r4, r5, r6, r7, r8, r9, r10)
            java.lang.Double r1 = (java.lang.Double) r1
            double r1 = r1.doubleValue()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r4 = r1
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            java.lang.String r5 = "."
            r6 = 0
            r7 = 0
            r8 = 6
            r9 = 0
            int r2 = kotlin.text.StringsKt.indexOf$default(r4, r5, r6, r7, r8, r9)
            if (r2 >= 0) goto L8a
        L80:
            int r1 = br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApiCompanion
            int r1 = r1 + 41
            int r2 = r1 % 128
            br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApi = r2
            int r1 = r1 % r0
            goto L90
        L8a:
            int r0 = r1.length()
            int r2 = r2 - r3
            int r0 = r0 - r2
        L90:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionQuantityWatcherControl.WakelockPlusApi():int");
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/components/inputvalue/watchers/AcquisitionQuantityWatcherControl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionCustomWatcherControl, com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void ColorUtils(String p0, SomaCurrencyEditText p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (i3 != 0) {
            throw null;
        }
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void FlutterError(SomaCurrencyEditText p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i4 = WakelockPlusApiCompanion + 59;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private final double IsEnabledMessageCompanion(double p0) {
        return ((Double) ColorUtilsCompanion(656745006, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), new Object[]{this, Double.valueOf(p0)}, -656745006)).doubleValue();
    }

    private final void IsEnabledMessage(double p0, double p1) {
        ColorUtilsCompanion(1774848309, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), new Object[]{this, Double.valueOf(p0), Double.valueOf(p1)}, -1774848308);
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        static {
            int[] iArr = new int[AcquisitionQuantityRoundType.values().length];
            try {
                iArr[AcquisitionQuantityRoundType.CEIL.ordinal()] = 1;
                int i = IsEnabledMessage + 71;
                ColorUtilsCompanion = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AcquisitionQuantityRoundType.FLOOR.ordinal()] = 2;
                int i3 = ColorUtilsCompanion + 45;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                int i5 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i6 = ColorUtilsCompanion + 115;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                throw null;
            }
        }
    }

    private final double WakelockPlusApiCompanion() {
        return ((Double) ColorUtilsCompanion(-2133204929, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), new Object[]{this}, 2133204931)).doubleValue();
    }

    static {
        int i = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
