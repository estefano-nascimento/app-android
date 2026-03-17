package br.com.xpinc.antifraud.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import br.com.xpinc.antifraud.Otp;
import br.com.xpinc.mobile.transactionauth.otp.OtpDialog;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.subjects.PublishSubject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bR&\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\f8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f"}, d2 = {"Lbr/com/xpinc/antifraud/ui/OtpDialogPresenterImpl;", "Lbr/com/xpinc/antifraud/ui/OtpDialogPresenter;", "Landroidx/appcompat/app/AppCompatActivity;", "p0", "Lio/reactivex/disposables/CompositeDisposable;", "p1", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;Lio/reactivex/disposables/CompositeDisposable;)V", "Lbr/com/xpinc/antifraud/Otp;", "", "IsEnabledMessage", "(Lbr/com/xpinc/antifraud/Otp;Landroidx/appcompat/app/AppCompatActivity;)V", "Lkotlin/Function1;", "ColorUtils", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OtpDialogPresenterImpl implements OtpDialogPresenter {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Function1<Otp, Unit> FlutterError;

    public OtpDialogPresenterImpl(final AppCompatActivity appCompatActivity, CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "");
        final PublishSubject publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
        Observable<T> observableObserveOn = publishSubjectIsEnabledMessage.observeOn(AndroidSchedulers.ColorUtilsCompanion());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.antifraud.ui.OtpDialogPresenterImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = FlutterError + 119;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Unit unitIsEnabledMessageCompanion = OtpDialogPresenterImpl.IsEnabledMessageCompanion(appCompatActivity, this, (Otp) obj);
                int i4 = IsEnabledMessage + 107;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        Disposable disposableSubscribe = observableObserveOn.subscribe(new Consumer() { // from class: br.com.xpinc.antifraud.ui.OtpDialogPresenterImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i = 2 % 2;
                int i2 = FlutterError + 39;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    OtpDialogPresenterImpl.FlutterError(function1, obj);
                    throw null;
                }
                OtpDialogPresenterImpl.FlutterError(function1, obj);
                int i3 = IsEnabledMessageCompanion + 5;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 51 / 0;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, compositeDisposable);
        this.FlutterError = new Function1() { // from class: br.com.xpinc.antifraud.ui.OtpDialogPresenterImpl$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = FlutterError + 95;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                PublishSubject publishSubject = publishSubjectIsEnabledMessage;
                Otp otp = (Otp) obj;
                if (i3 == 0) {
                    return OtpDialogPresenterImpl.IsEnabledMessageCompanion(publishSubject, otp);
                }
                OtpDialogPresenterImpl.IsEnabledMessageCompanion(publishSubject, otp);
                throw null;
            }
        };
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit ColorUtilsCompanion(AppCompatActivity appCompatActivity, OtpDialogPresenterImpl otpDialogPresenterImpl, Otp otp) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(otpDialogPresenterImpl, "");
        if (appCompatActivity != null) {
            int i4 = IsEnabledMessageCompanion + 75;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.checkNotNull(otp);
            IsEnabledMessage(otp, appCompatActivity);
            if (i5 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        Unit unit = Unit.INSTANCE;
        int i6 = IsEnabledMessageCompanion + 83;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return unit;
    }

    private static final Unit ColorUtils(PublishSubject publishSubject, Otp otp) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(publishSubject, "");
            Intrinsics.checkNotNullParameter(otp, "");
            publishSubject.onNext(otp);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(publishSubject, "");
        Intrinsics.checkNotNullParameter(otp, "");
        publishSubject.onNext(otp);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static void IsEnabledMessage(Otp p0, AppCompatActivity p1) {
        int i = 2 % 2;
        try {
            OtpDialog otpDialog = new OtpDialog(p1, p0.ColorUtilsCompanion() * 1000);
            FragmentManager supportFragmentManager = p1.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
            OtpDialog.IsEnabledMessageCompanion(otpDialog, supportFragmentManager);
            int i2 = IsEnabledMessage + 63;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 42 / 0;
            }
        } catch (IllegalStateException unused) {
        }
    }

    @Override // br.com.xpinc.antifraud.ui.OtpDialogPresenter
    public final Function1<Otp, Unit> ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 121;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Function1<Otp, Unit> function1 = this.FlutterError;
        int i4 = i2 + 71;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return function1;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(PublishSubject publishSubject, Otp otp) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(publishSubject, otp);
        int i4 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(AppCompatActivity appCompatActivity, OtpDialogPresenterImpl otpDialogPresenterImpl, Otp otp) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(appCompatActivity, otpDialogPresenterImpl, otp);
        if (i3 != 0) {
            int i4 = 16 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
