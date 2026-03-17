package br.com.xpinc.antifraud.util;

import br.com.xpinc.antifraud.data.AntifraudRepository;
import br.com.xpinc.antifraud.data.models.DeviceInfoData;
import br.com.xpinc.antifraud.data.models.DeviceInfoNetwork;
import br.com.xpinc.commons.geolocation.GeolocationUtil;
import br.com.xpinc.commons.geolocation.model.GeolocationReport;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0012\u001a\u00020\u00112\b\u0010\u0003\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0012\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR\u0018\u0010\r\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001e"}, d2 = {"Lbr/com/xpinc/antifraud/util/DeviceInfoHelperImpl;", "Lbr/com/xpinc/antifraud/util/DeviceInfoHelper;", "Lbr/com/xpinc/commons/geolocation/GeolocationUtil;", "p0", "Lbr/com/xpinc/antifraud/util/AntifraudIPHelper;", "p1", "Lbr/com/xpinc/antifraud/data/AntifraudRepository;", "p2", "Lio/reactivex/disposables/CompositeDisposable;", "p3", "<init>", "(Lbr/com/xpinc/commons/geolocation/GeolocationUtil;Lbr/com/xpinc/antifraud/util/AntifraudIPHelper;Lbr/com/xpinc/antifraud/data/AntifraudRepository;Lio/reactivex/disposables/CompositeDisposable;)V", "Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "()Lio/reactivex/Completable;", "", "", "Lbr/com/xpinc/antifraud/data/models/DeviceInfoData;", "ColorUtils", "(Ljava/lang/String;ILjava/lang/String;)Lbr/com/xpinc/antifraud/data/models/DeviceInfoData;", "", "(Lbr/com/xpinc/antifraud/data/models/DeviceInfoData;Z)Lio/reactivex/Completable;", "FlutterError", "Lbr/com/xpinc/commons/geolocation/GeolocationUtil;", "Lbr/com/xpinc/antifraud/util/AntifraudIPHelper;", "ColorUtilsCompanion", "Lbr/com/xpinc/antifraud/data/AntifraudRepository;", "Lio/reactivex/disposables/CompositeDisposable;", "IsEnabledMessage", "Lbr/com/xpinc/commons/geolocation/model/GeolocationReport;", "Lbr/com/xpinc/commons/geolocation/model/GeolocationReport;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DeviceInfoHelperImpl implements DeviceInfoHelper {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final AntifraudIPHelper ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CompositeDisposable IsEnabledMessage;
    private final GeolocationUtil FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private GeolocationReport IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final AntifraudRepository ColorUtils;

    public DeviceInfoHelperImpl(GeolocationUtil geolocationUtil, AntifraudIPHelper antifraudIPHelper, AntifraudRepository antifraudRepository, CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(geolocationUtil, "");
        Intrinsics.checkNotNullParameter(antifraudIPHelper, "");
        Intrinsics.checkNotNullParameter(antifraudRepository, "");
        Intrinsics.checkNotNullParameter(compositeDisposable, "");
        this.FlutterError = geolocationUtil;
        this.ColorUtilsCompanion = antifraudIPHelper;
        this.ColorUtils = antifraudRepository;
        this.IsEnabledMessage = compositeDisposable;
    }

    @Override // br.com.xpinc.antifraud.util.DeviceInfoHelper
    public final Completable IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Completable completableCreate = Completable.create(new CompletableOnSubscribe() { // from class: br.com.xpinc.antifraud.util.DeviceInfoHelperImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.CompletableOnSubscribe
            public final void subscribe(CompletableEmitter completableEmitter) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 61;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                DeviceInfoHelperImpl.IsEnabledMessageCompanion(this.IsEnabledMessage, completableEmitter);
                int i5 = IsEnabledMessageCompanion + 113;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableCreate, "");
        int i2 = ToggleMessage + 49;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 82 / 0;
        }
        return completableCreate;
    }

    private static final void IsEnabledMessage(final DeviceInfoHelperImpl deviceInfoHelperImpl, final CompletableEmitter completableEmitter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(deviceInfoHelperImpl, "");
        Intrinsics.checkNotNullParameter(completableEmitter, "");
        deviceInfoHelperImpl.FlutterError.IsEnabledMessage(new Function1() { // from class: br.com.xpinc.antifraud.util.DeviceInfoHelperImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 103;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                DeviceInfoHelperImpl deviceInfoHelperImpl2 = this.IsEnabledMessageCompanion;
                if (i4 != 0) {
                    return DeviceInfoHelperImpl.IsEnabledMessageCompanion(deviceInfoHelperImpl2, completableEmitter, (GeolocationReport) obj);
                }
                Unit unitIsEnabledMessageCompanion = DeviceInfoHelperImpl.IsEnabledMessageCompanion(deviceInfoHelperImpl2, completableEmitter, (GeolocationReport) obj);
                int i5 = 34 / 0;
                return unitIsEnabledMessageCompanion;
            }
        });
        int i2 = WakelockPlusApiCompanion + 39;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessage(DeviceInfoHelperImpl deviceInfoHelperImpl, CompletableEmitter completableEmitter, GeolocationReport geolocationReport) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 107;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(deviceInfoHelperImpl, "");
        Intrinsics.checkNotNullParameter(completableEmitter, "");
        deviceInfoHelperImpl.IsEnabledMessageCompanion = geolocationReport;
        completableEmitter.onComplete();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 73;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xpinc.antifraud.util.DeviceInfoHelper
    public final DeviceInfoData ColorUtils(String p0, int p1, String p2) {
        int i = 2 % 2;
        DeviceInfoData deviceInfoData = new DeviceInfoData(p0, p1, p2, "MobileApp", this.IsEnabledMessageCompanion, new DeviceInfoNetwork(this.ColorUtilsCompanion.ColorUtils(), this.ColorUtilsCompanion.IsEnabledMessage()));
        int i2 = WakelockPlusApiCompanion + 81;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 7 / 0;
        }
        return deviceInfoData;
    }

    @Override // br.com.xpinc.antifraud.util.DeviceInfoHelper
    public final Completable ColorUtils(DeviceInfoData p0, boolean p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 71;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[AntifraudAnalysisUseCase][sendDeviceInfoData]");
        Completable completableFlutterError = p1 ^ true ? this.ColorUtils.FlutterError(p0) : this.ColorUtils.IsEnabledMessage(p0);
        int i4 = ToggleMessage + 77;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return completableFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(DeviceInfoHelperImpl deviceInfoHelperImpl, CompletableEmitter completableEmitter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 7;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(deviceInfoHelperImpl, completableEmitter);
        int i4 = ToggleMessage + 1;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(DeviceInfoHelperImpl deviceInfoHelperImpl, CompletableEmitter completableEmitter, GeolocationReport geolocationReport) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 3;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(deviceInfoHelperImpl, completableEmitter, geolocationReport);
        int i4 = ToggleMessage + 21;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
