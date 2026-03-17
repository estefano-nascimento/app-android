package br.com.xpinc.acquisition.components.inputvalue.watchers;

import br.com.xpinc.acquisition.components.inputvalue.AcquisitionQuantityValuesListener;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputValueRulesVO;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionQuantityRoundType;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.appsamurai.storyly.exoplayer2.core.drm.DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.textfield.SomaCurrencyEditText;
import com.xpinc.soma.textfield.watcher.WatcherHandler;
import com.xpinc.soma.utils.DoubleExtentionKt;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u0005\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0005\u0010\rJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\rJ\u0017\u0010\u0005\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0005\u0010\u0015J\u001f\u0010\u0010\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0010\u0010\u0017J\u0017\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0013\u0010\u0018J\u0017\u0010\u0010\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0010\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u00148\u0002@CX\u0082\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u001c\"\u0004\b\u001d\u0010\u0015R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u001e"}, d2 = {"Lbr/com/xpinc/acquisition/components/inputvalue/watchers/AcquisitionWithoutRoundsQuantityWatcherControl;", "Lbr/com/xpinc/acquisition/components/inputvalue/watchers/AcquisitionCustomWatcherControl;", "<init>", "()V", "", "IsEnabledMessageCompanion", "()J", "Lcom/xpinc/soma/textfield/watcher/WatcherHandler$Priority$NORMAL;", "ToggleMessageCompanion", "()Lcom/xpinc/soma/textfield/watcher/WatcherHandler$Priority$NORMAL;", "Lcom/xpinc/soma/textfield/SomaCurrencyEditText;", "p0", "", "(Lcom/xpinc/soma/textfield/SomaCurrencyEditText;)V", "", "p1", "ColorUtils", "(Ljava/lang/String;Lcom/xpinc/soma/textfield/SomaCurrencyEditText;)V", "ColorUtilsCompanion", "FlutterError", "", "(D)V", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionQuantityRoundType;", "(DLbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionQuantityRoundType;)D", "(D)D", "IsEnabledMessage", "WakelockPlusApi", "()D", "D", "WakelockPlusApiCompanion", "Ljava/lang/Long;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionWithoutRoundsQuantityWatcherControl extends AcquisitionCustomWatcherControl {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public Long ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private double FlutterError;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = (~(i7 | i5)) | (~(i7 | i));
        int i9 = (~i5) | i2;
        int i10 = ~(i9 | i);
        int i11 = (~(i5 | (~i))) | (~i9);
        int i12 = i2 + i + i4 + (243328196 * i3) + (549715570 * i6);
        int i13 = i12 * i12;
        int i14 = ((-90835549) * i2) + 1264254976 + ((-1099560353) * i) + (i8 * 1643121246) + (1643121246 * i10) + ((-1643121246) * i11) + (1552285696 * i4) + (781713408 * i3) + (665583616 * i6) + (1005256704 * i13);
        int i15 = (i2 * 1467389705) + 421362043 + (i * 1467387837) + (i8 * (-934)) + (i10 * (-934)) + (i11 * 934) + (i4 * 1467388771) + (i3 * (-1383267380)) + (i6 * 1030937622) + (i13 * 484507648);
        return i14 + ((i15 * i15) * 1164771328) != 1 ? ColorUtils(objArr) : IsEnabledMessage(objArr);
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final /* synthetic */ WatcherHandler.Priority IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        WatcherHandler.Priority.NORMAL normalToggleMessageCompanion = ToggleMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 93;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return normalToggleMessageCompanion;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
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
            if (r1 == 0) goto L22
            int r1 = br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionWithoutRoundsQuantityWatcherControl.FlutterError
            int r1 = r1 + 97
            int r2 = r1 % 128
            br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionWithoutRoundsQuantityWatcherControl.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1d
            double r1 = r3.ColorUtils()
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 == 0) goto L35
            goto L22
        L1d:
            r3.ColorUtils()
            r4 = 0
            throw r4
        L22:
            br.com.xpinc.acquisition.components.inputvalue.AcquisitionQuantityValuesListener r1 = r3.FlutterError()
            if (r1 == 0) goto L35
            r2 = 0
            r1.IsEnabledMessageCompanion(r4, r2)
            int r1 = br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionWithoutRoundsQuantityWatcherControl.FlutterError
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionWithoutRoundsQuantityWatcherControl.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
        L35:
            r3.FlutterError = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionWithoutRoundsQuantityWatcherControl.WakelockPlusApiCompanion(double):void");
    }

    @Override // br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionCustomWatcherControl, com.xpinc.soma.textfield.watcher.WatcherHandler
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final long getWakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 33;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Long l = this.ColorUtilsCompanion;
        if (l != null) {
            return l.longValue();
        }
        int i4 = i2 + 115;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
    }

    private static WatcherHandler.Priority.NORMAL ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WatcherHandler.Priority.NORMAL normal = WatcherHandler.Priority.NORMAL.INSTANCE;
        int i4 = FlutterError + 9;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return normal;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023 A[PHI: r11
      0x0023: PHI (r11v2 com.xpinc.soma.textfield.watcher.NumberFormatterWatcher) = 
      (r11v1 com.xpinc.soma.textfield.watcher.NumberFormatterWatcher)
      (r11v7 com.xpinc.soma.textfield.watcher.NumberFormatterWatcher)
     binds: [B:8:0x0021, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(com.xpinc.soma.textfield.SomaCurrencyEditText r11) {
        /*
            r10 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionWithoutRoundsQuantityWatcherControl.FlutterError
            int r1 = r1 + 41
            int r2 = r1 % 128
            br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionWithoutRoundsQuantityWatcherControl.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 == 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            com.xpinc.soma.textfield.watcher.NumberFormatterWatcher r11 = r11.ColorUtilsCompanion
            r1 = 77
            int r1 = r1 / r2
            if (r11 == 0) goto L3b
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            com.xpinc.soma.textfield.watcher.NumberFormatterWatcher r11 = r11.ColorUtilsCompanion
            if (r11 == 0) goto L3b
        L23:
            com.xpinc.soma.textfield.SomaCurrencyEditText r1 = r11.ColorUtilsCompanion
            android.text.Editable r1 = r1.getText()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            double r3 = r11.ColorUtils(r1)
            int r11 = br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionWithoutRoundsQuantityWatcherControl.FlutterError
            int r11 = r11 + 13
            int r1 = r11 % 128
            br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionWithoutRoundsQuantityWatcherControl.IsEnabledMessageCompanion = r1
            int r11 = r11 % r0
            goto L3d
        L3b:
            r3 = 0
        L3d:
            java.lang.Double r11 = java.lang.Double.valueOf(r3)
            java.lang.Object[] r5 = new java.lang.Object[r0]
            r5[r2] = r10
            r0 = 1
            r5[r0] = r11
            int r8 = com.appsamurai.storyly.exoplayer2.core.drm.DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage()
            int r7 = com.appsamurai.storyly.exoplayer2.core.drm.DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage()
            int r6 = com.appsamurai.storyly.exoplayer2.core.drm.DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage()
            int r9 = com.appsamurai.storyly.exoplayer2.core.drm.DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage()
            r4 = 1440972613(0x55e37f45, float:3.126697E13)
            r3 = -1440972612(0xffffffffaa1c80bc, float:-1.3900247E-13)
            IsEnabledMessageCompanion(r3, r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionWithoutRoundsQuantityWatcherControl.IsEnabledMessageCompanion(com.xpinc.soma.textfield.SomaCurrencyEditText):void");
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        AcquisitionWithoutRoundsQuantityWatcherControl acquisitionWithoutRoundsQuantityWatcherControl = (AcquisitionWithoutRoundsQuantityWatcherControl) objArr[0];
        double dDoubleValue = ((Number) objArr[1]).doubleValue();
        int i = 2 % 2;
        acquisitionWithoutRoundsQuantityWatcherControl.WakelockPlusApiCompanion(acquisitionWithoutRoundsQuantityWatcherControl.ColorUtils(dDoubleValue, acquisitionWithoutRoundsQuantityWatcherControl.Messages_gKt()));
        AcquisitionQuantityValuesListener acquisitionQuantityValuesListenerFlutterError = acquisitionWithoutRoundsQuantityWatcherControl.FlutterError();
        Object obj = null;
        if (acquisitionQuantityValuesListenerFlutterError != null) {
            int i2 = IsEnabledMessageCompanion + 15;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            acquisitionQuantityValuesListenerFlutterError.IsEnabledMessageCompanion(dDoubleValue);
            if (i3 == 0) {
                obj.hashCode();
                throw null;
            }
        }
        int i4 = FlutterError + 51;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private final double ColorUtils(double p0, AcquisitionQuantityRoundType p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = WhenMappings.$EnumSwitchMapping$0[p1.ordinal()];
        if (i4 != 1) {
            int i5 = FlutterError + 53;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0 ? i4 != 2 : i4 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            return ColorUtils(p0);
        }
        return ((Double) IsEnabledMessageCompanion(-719502845, 719502845, new Object[]{this, Double.valueOf(p0)}, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage())).doubleValue();
    }

    private final double FlutterError(double p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 21;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        double dWakelockPlusApi = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        while (p0 > dWakelockPlusApi) {
            dWakelockPlusApi += WakelockPlusApi();
        }
        return DoubleExtentionKt.IsEnabledMessage(dWakelockPlusApi, 2, RoundingMode.HALF_UP);
    }

    private final double ColorUtils(double p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            double dFlutterError = FlutterError(p0);
            if (dFlutterError == p0) {
                return p0;
            }
            double dWakelockPlusApi = dFlutterError - WakelockPlusApi();
            int i3 = FlutterError + 15;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return dWakelockPlusApi;
        }
        FlutterError(p0);
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        AcquisitionWithoutRoundsQuantityWatcherControl acquisitionWithoutRoundsQuantityWatcherControl = (AcquisitionWithoutRoundsQuantityWatcherControl) objArr[0];
        double dDoubleValue = ((Number) objArr[1]).doubleValue();
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            acquisitionWithoutRoundsQuantityWatcherControl.FlutterError(dDoubleValue);
            obj.hashCode();
            throw null;
        }
        double dFlutterError = acquisitionWithoutRoundsQuantityWatcherControl.FlutterError(dDoubleValue);
        int i3 = FlutterError + 101;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return Double.valueOf(dFlutterError);
        }
        obj.hashCode();
        throw null;
    }

    private final double WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            ToggleMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionInputValueRulesVO acquisitionInputValueRulesVOToggleMessage = ToggleMessage();
        if (acquisitionInputValueRulesVOToggleMessage == null) {
            return 1.0d;
        }
        double stepQuantity = acquisitionInputValueRulesVOToggleMessage.getStepQuantity();
        int i3 = IsEnabledMessageCompanion + 19;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return stepQuantity;
        }
        int i4 = 5 % 4;
        return stepQuantity;
    }

    @Override // br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionCustomWatcherControl, com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 67 / 0;
        }
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void ColorUtils(String p0, SomaCurrencyEditText p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        int i4 = IsEnabledMessageCompanion + 83;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void FlutterError(SomaCurrencyEditText p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (i3 == 0) {
            throw null;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        static {
            int[] iArr = new int[AcquisitionQuantityRoundType.values().length];
            try {
                iArr[AcquisitionQuantityRoundType.CEIL.ordinal()] = 1;
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AcquisitionQuantityRoundType.FLOOR.ordinal()] = 2;
                int i = ColorUtilsCompanion + 109;
                ColorUtils = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i3 = ColorUtilsCompanion + 25;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    private final double IsEnabledMessage(double p0) {
        return ((Double) IsEnabledMessageCompanion(-719502845, 719502845, new Object[]{this, Double.valueOf(p0)}, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage())).doubleValue();
    }

    private final void IsEnabledMessageCompanion(double p0) {
        IsEnabledMessageCompanion(-1440972612, 1440972613, new Object[]{this, Double.valueOf(p0)}, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage());
    }
}
