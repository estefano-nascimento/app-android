package br.com.xpinc.login.tokenlegacy.di;

import br.com.xpinc.login.sharedpreferenceslegacy.data.ObscuredSharedPreferences;
import br.com.xpinc.login.tokenlegacy.core.library.reactivex.SchedulerProvider;
import br.com.xpinc.login.tokenlegacy.storage.data.XpDeviceRepositoryImpl;
import br.com.xpinc.login.tokenlegacy.storage.di.LocalStorageInjector;
import br.com.xpinc.login.tokenlegacy.storage.domain.XpDeviceRepository;
import br.com.xpinc.login.tokenlegacy.visualization.data.OtpRepositoryImpl;
import br.com.xpinc.login.tokenlegacy.visualization.data.datasource.XpOtpDataSourceImpl;
import br.com.xpinc.login.tokenlegacy.visualization.data.datasource.XpOtpGeneratorDataValidationImpl;
import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGeneratorImpl;
import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpRepository;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/di/OtpInjector;", "", "Lio/reactivex/disposables/CompositeDisposable;", "p0", "Lbr/com/xpinc/login/tokenlegacy/core/library/reactivex/SchedulerProvider;", "p1", "Lbr/com/xpinc/login/sharedpreferenceslegacy/data/ObscuredSharedPreferences;", "p2", "<init>", "(Lio/reactivex/disposables/CompositeDisposable;Lbr/com/xpinc/login/tokenlegacy/core/library/reactivex/SchedulerProvider;Lbr/com/xpinc/login/sharedpreferenceslegacy/data/ObscuredSharedPreferences;)V", "Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpDeviceRepository;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpDeviceRepository;", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpRepository;", "IsEnabledMessage", "()Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpRepository;", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;", "FlutterError", "()Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;", "ColorUtilsCompanion", "Lio/reactivex/disposables/CompositeDisposable;", "Lbr/com/xpinc/login/tokenlegacy/core/library/reactivex/SchedulerProvider;", "ColorUtils", "Lbr/com/xpinc/login/sharedpreferenceslegacy/data/ObscuredSharedPreferences;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OtpInjector {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CompositeDisposable FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SchedulerProvider ColorUtils;
    private final ObscuredSharedPreferences IsEnabledMessageCompanion;

    public OtpInjector(CompositeDisposable compositeDisposable, SchedulerProvider schedulerProvider, ObscuredSharedPreferences obscuredSharedPreferences) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "");
        Intrinsics.checkNotNullParameter(schedulerProvider, "");
        Intrinsics.checkNotNullParameter(obscuredSharedPreferences, "");
        this.FlutterError = compositeDisposable;
        this.ColorUtils = schedulerProvider;
        this.IsEnabledMessageCompanion = obscuredSharedPreferences;
    }

    private final XpDeviceRepository IsEnabledMessageCompanion() {
        int i = 2 % 2;
        XpDeviceRepositoryImpl xpDeviceRepositoryImpl = new XpDeviceRepositoryImpl(this.IsEnabledMessageCompanion);
        int i2 = ColorUtils + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return xpDeviceRepositoryImpl;
    }

    private final OtpRepository IsEnabledMessage() {
        int i = 2 % 2;
        OtpRepositoryImpl otpRepositoryImpl = new OtpRepositoryImpl(new XpOtpDataSourceImpl(new LocalStorageInjector(this.IsEnabledMessageCompanion).FlutterError(), IsEnabledMessageCompanion(), new XpOtpGeneratorDataValidationImpl(this.IsEnabledMessageCompanion)));
        int i2 = ColorUtils + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return otpRepositoryImpl;
    }

    public final OtpGenerator FlutterError() {
        int i = 2 % 2;
        OtpRepository otpRepositoryIsEnabledMessage = IsEnabledMessage();
        CompositeDisposable compositeDisposable = this.FlutterError;
        PublishSubject publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
        OtpGeneratorImpl otpGeneratorImpl = new OtpGeneratorImpl(otpRepositoryIsEnabledMessage, compositeDisposable, publishSubjectIsEnabledMessage, this.ColorUtils);
        int i2 = FlutterError + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return otpGeneratorImpl;
    }
}
