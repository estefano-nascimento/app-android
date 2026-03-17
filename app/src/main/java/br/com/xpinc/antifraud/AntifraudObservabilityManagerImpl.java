package br.com.xpinc.antifraud;

import android.os.Build;
import br.com.xpinc.antifraud.data.AntifraudRepository;
import br.com.xpinc.antifraud.data.models.AntifraudObservabilityData;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK;
import br.com.xpinc.mobile.soma.toggle.BuildConfig;
import io.reactivex.Completable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.rxkotlin.SubscribersKt;
import io.reactivex.schedulers.Schedulers;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0006\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u007f\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0014\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0003\u001a\u0004\u0018\u00010\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u000b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000b\u0010\u001eJ\u000f\u0010\u001c\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001eJ\u000f\u0010\u0019\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0019\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010!"}, d2 = {"Lbr/com/xpinc/antifraud/AntifraudObservabilityManagerImpl;", "Lbr/com/xpinc/antifraud/AntifraudObservabilityManager;", "Lbr/com/xpinc/antifraud/data/AntifraudRepository;", "p0", "Lio/reactivex/disposables/CompositeDisposable;", "p1", "<init>", "(Lbr/com/xpinc/antifraud/data/AntifraudRepository;Lio/reactivex/disposables/CompositeDisposable;)V", "Lbr/com/xpinc/antifraud/data/models/AntifraudObservabilityData;", "", "", "ColorUtils", "(Lbr/com/xpinc/antifraud/data/models/AntifraudObservabilityData;Z)V", "", "", "p2", "p3", "p4", "p5", "p6", "p7", "p8", "p9", "p10", "p11", "FlutterError", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lbr/com/xpinc/antifraud/data/models/AntifraudObservabilityData;", "", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Double;", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/antifraud/data/AntifraudRepository;", "Lio/reactivex/disposables/CompositeDisposable;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudObservabilityManagerImpl implements AntifraudObservabilityManager {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CompositeDisposable ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final AntifraudRepository ColorUtils;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i5;
        int i9 = ~(i7 | i8 | i6);
        int i10 = ~i6;
        int i11 = (~(i7 | i10)) | (~(i8 | i2 | i6));
        int i12 = (~(i6 | i7)) | (~(i8 | i10));
        int i13 = i2 + i5 + i3 + ((-1255669517) * i4) + (533247121 * i);
        int i14 = i13 * i13;
        int i15 = ((i2 * (-1895547823)) - 858849280) + ((-1895547823) * i5) + (i9 * (-204618832)) + (i11 * (-204618832)) + ((-204618832) * i12) + ((-2100166656) * i3) + (760610816 * i4) + ((-1057882112) * i) + (1344208896 * i14);
        int i16 = ((i2 * (-122328301)) - 2132886715) + (i5 * (-122328301)) + (i9 * 272) + (i11 * 272) + (i12 * 272) + (i3 * (-122328029)) + (i4 * (-1196579527)) + (i * 656595923) + (i14 * 138215424);
        return i15 + ((i16 * i16) * (-833028096)) != 1 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr);
    }

    public AntifraudObservabilityManagerImpl(AntifraudRepository antifraudRepository, CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(antifraudRepository, "");
        Intrinsics.checkNotNullParameter(compositeDisposable, "");
        this.ColorUtils = antifraudRepository;
        this.ColorUtilsCompanion = compositeDisposable;
    }

    private static final Unit ColorUtilsCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[AntifraudAnalysisUseCase][sendObservabilityData][error]");
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 1;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit FlutterError(Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(th, "");
            FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.ColorUtilsCompanion("[AntifraudAnalysisUseCase][sendObservabilityData][error]");
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(th, "");
        FacialBiometricsSDK facialBiometricsSDK2 = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[AntifraudAnalysisUseCase][sendObservabilityData][error]");
        Unit unit2 = Unit.INSTANCE;
        int i3 = FlutterError + 9;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return unit2;
        }
        throw null;
    }

    @Override // br.com.xpinc.antifraud.AntifraudObservabilityManager
    public final void ColorUtils(AntifraudObservabilityData p0, boolean p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.ColorUtilsCompanion("[AntifraudAnalysisUseCas][sendObservabilityData]");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        FacialBiometricsSDK facialBiometricsSDK2 = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[AntifraudAnalysisUseCas][sendObservabilityData]");
        if (!p1) {
            Completable completableObserveOn = this.ColorUtils.ColorUtilsCompanion(p0).subscribeOn(Schedulers.ColorUtilsCompanion()).observeOn(Schedulers.ColorUtilsCompanion());
            Intrinsics.checkNotNullExpressionValue(completableObserveOn, "");
            DisposableKt.addTo(SubscribersKt.subscribeBy$default(completableObserveOn, new Function1() { // from class: br.com.xpinc.antifraud.AntifraudObservabilityManagerImpl$$ExternalSyntheticLambda1
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    int i3 = 2 % 2;
                    int i4 = FlutterError + 115;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    Unit unitIsEnabledMessage = AntifraudObservabilityManagerImpl.IsEnabledMessage((Throwable) obj2);
                    if (i5 == 0) {
                        int i6 = 72 / 0;
                    }
                    return unitIsEnabledMessage;
                }
            }, (Function0) null, 2, (Object) null), new CompositeDisposable());
            return;
        }
        Completable completableObserveOn2 = this.ColorUtils.IsEnabledMessageCompanion(p0).subscribeOn(Schedulers.ColorUtilsCompanion()).observeOn(Schedulers.ColorUtilsCompanion());
        Intrinsics.checkNotNullExpressionValue(completableObserveOn2, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy$default(completableObserveOn2, new Function1() { // from class: br.com.xpinc.antifraud.AntifraudObservabilityManagerImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 33;
                ColorUtilsCompanion = i4 % 128;
                Throwable th = (Throwable) obj2;
                Object[] objArr = new Object[1];
                if (i4 % 2 == 0) {
                    objArr[0] = th;
                    int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
                    return (Unit) AntifraudObservabilityManagerImpl.ColorUtilsCompanion(BuildConfig.ColorUtilsCompanion(), 1853560049, objArr, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -1853560048, iColorUtilsCompanion);
                }
                objArr[0] = th;
                int iColorUtilsCompanion2 = BuildConfig.ColorUtilsCompanion();
                int i5 = 66 / 0;
                return (Unit) AntifraudObservabilityManagerImpl.ColorUtilsCompanion(BuildConfig.ColorUtilsCompanion(), 1853560049, objArr, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -1853560048, iColorUtilsCompanion2);
            }
        }, (Function0) null, 2, (Object) null), new CompositeDisposable());
        int i3 = FlutterError + 85;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.antifraud.AntifraudObservabilityManager
    public final AntifraudObservabilityData FlutterError(String p0, int p1, String p2, String p3, String p4, boolean p5, String p6, boolean p7, String p8, String p9, Integer p10, Integer p11) throws ParseException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String strIsEnabledMessage = IsEnabledMessage();
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = BuildConfig.ColorUtilsCompanion();
        int iColorUtilsCompanion3 = BuildConfig.ColorUtilsCompanion();
        String str = (String) ColorUtilsCompanion(BuildConfig.ColorUtilsCompanion(), 1255662262, new Object[0], iColorUtilsCompanion2, iColorUtilsCompanion3, -1255662262, iColorUtilsCompanion);
        AntifraudObservabilityData antifraudObservabilityData = new AntifraudObservabilityData(p0, p2, p3, p1, FlutterError(), 0, p5, null, p7, IsEnabledMessage(p8, p9), p11, strIsEnabledMessage, str, p10, p6, 32, null);
        int i2 = FlutterError + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return antifraudObservabilityData;
    }

    private static Double IsEnabledMessage(String p0, String p1) throws ParseException {
        int i = 2 % 2;
        String str = p0;
        Object obj = null;
        if (str != null) {
            int i2 = FlutterError + 97;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                StringsKt.isBlank(str);
                obj.hashCode();
                throw null;
            }
            if (!StringsKt.isBlank(str)) {
                int i3 = ColorUtils + 67;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
                String str2 = p1;
                if (str2 != null && !StringsKt.isBlank(str2)) {
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault());
                    Date date = simpleDateFormat.parse(p0);
                    Date date2 = simpleDateFormat.parse(p1);
                    if (date != null) {
                        int i4 = ColorUtils + 85;
                        FlutterError = i4 % 128;
                        if (i4 % 2 != 0) {
                            throw null;
                        }
                        if (date2 != null) {
                            return Double.valueOf(date2.getTime() - date.getTime());
                        }
                    }
                }
            }
        }
        return null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            String str = Build.DEVICE;
            Intrinsics.checkNotNullExpressionValue(str, "");
            return str;
        }
        String str2 = Build.DEVICE;
        Intrinsics.checkNotNullExpressionValue(str2, "");
        int i3 = 53 / 0;
        return str2;
    }

    private static String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String strValueOf = String.valueOf(Build.VERSION.SDK_INT);
        int i4 = FlutterError + 11;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 54 / 0;
        }
        return strValueOf;
    }

    @Override // br.com.xpinc.antifraud.AntifraudObservabilityManager
    public final String FlutterError() {
        int i = 2 % 2;
        String str = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault()).format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "");
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Throwable th = (Throwable) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(th);
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(th);
        int i3 = FlutterError + 107;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtilsCompanion;
    }

    private static String ColorUtils() {
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = BuildConfig.ColorUtilsCompanion();
        int iColorUtilsCompanion3 = BuildConfig.ColorUtilsCompanion();
        return (String) ColorUtilsCompanion(BuildConfig.ColorUtilsCompanion(), 1255662262, new Object[0], iColorUtilsCompanion2, iColorUtilsCompanion3, -1255662262, iColorUtilsCompanion);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(Throwable th) {
        return (Unit) ColorUtilsCompanion(BuildConfig.ColorUtilsCompanion(), 1853560049, new Object[]{th}, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), -1853560048, BuildConfig.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit IsEnabledMessage(Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(th);
        int i4 = FlutterError + 75;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }
}
