package br.com.xpinc.mobile.commons.flutter.facade.antifraud;

import android.app.Activity;
import androidx.view.Lifecycle;
import androidx.view.OnLifecycleEvent;
import br.com.xpinc.antifraud.AntifraudProductActionResult;
import br.com.xpinc.antifraud.AntifraudResult;
import br.com.xpinc.antifraud.AntifraudSDK;
import br.com.xpinc.antifraud.AntifraudStatusResult;
import br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudValidationChannelFacade;
import br.com.xpinc.mobile.commons.flutter.facade.antifraud.di.AntiFraudValidationChannelSubjectKey;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.rxkotlin.SubscribersKt;
import io.reactivex.subjects.PublishSubject;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u000e\b\u0001\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u0019J#\u0010\u001e\u001a\u00020\u00122\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00120\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010#R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010$R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010$R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010%R(\u0010'\u001a\u00020&8\u0007@\u0007X\u0086\u000e¢\u0006\u0018\n\u0004\b'\u0010(\u0012\u0004\b-\u0010\u0014\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/facade/antifraud/AntiFraudValidationChannelImpl;", "Lbr/com/xpinc/mobile/commons/flutter/facade/antifraud/AntiFraudValidationChannelFacade;", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "userSessionManager", "Landroid/app/Activity;", "activity", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "reporter", "Lbr/com/xpinc/antifraud/AntifraudSDK;", "sdk", "Lio/reactivex/Scheduler;", "ioScheduler", "mainScheduler", "Lio/reactivex/subjects/PublishSubject;", "", "subject", "<init>", "(Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;Landroid/app/Activity;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/antifraud/AntifraudSDK;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lio/reactivex/subjects/PublishSubject;)V", "", "onDestroy", "()V", "", "productType", "transactionId", "antifraudValidation", "(ILjava/lang/String;)V", "antifraudValidationNotLoggedIn", "Lkotlin/Function1;", "", "callback", "eventListener", "(Lkotlin/jvm/functions/Function1;)V", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "Landroid/app/Activity;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lbr/com/xpinc/antifraud/AntifraudSDK;", "Lio/reactivex/Scheduler;", "Lio/reactivex/subjects/PublishSubject;", "Lio/reactivex/disposables/CompositeDisposable;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getCompositeDisposable", "()Lio/reactivex/disposables/CompositeDisposable;", "setCompositeDisposable", "(Lio/reactivex/disposables/CompositeDisposable;)V", "getCompositeDisposable$annotations"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntiFraudValidationChannelImpl implements AntiFraudValidationChannelFacade {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Activity activity;
    private CompositeDisposable compositeDisposable;
    private final Scheduler ioScheduler;
    private final Scheduler mainScheduler;
    private final IReporter reporter;
    private final AntifraudSDK sdk;
    private final PublishSubject<String> subject;
    private final UserSessionManager userSessionManager;

    @Inject
    public AntiFraudValidationChannelImpl(UserSessionManager userSessionManager, Activity activity, IReporter iReporter, AntifraudSDK antifraudSDK, Scheduler scheduler, Scheduler scheduler2, @AntiFraudValidationChannelSubjectKey PublishSubject<String> publishSubject) {
        Intrinsics.checkNotNullParameter(userSessionManager, "");
        Intrinsics.checkNotNullParameter(activity, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(antifraudSDK, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(publishSubject, "");
        this.userSessionManager = userSessionManager;
        this.activity = activity;
        this.reporter = iReporter;
        this.sdk = antifraudSDK;
        this.ioScheduler = scheduler;
        this.mainScheduler = scheduler2;
        this.subject = publishSubject;
        this.compositeDisposable = new CompositeDisposable();
    }

    @Override // br.com.xpinc.mobile.facade.AntifraudValidationChannel, br.com.xpinc.mobile.facade.BaseChannel
    public final String getChannelName() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String channelName = AntiFraudValidationChannelFacade.DefaultImpls.getChannelName(this);
        int i4 = IsEnabledMessageCompanion + 117;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 55 / 0;
        }
        return channelName;
    }

    @Override // br.com.xpinc.mobile.facade.AntifraudValidationChannel, br.com.xpinc.mobile.facade.BaseEventChannel
    public final String getEventChannelName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String eventChannelName = AntiFraudValidationChannelFacade.DefaultImpls.getEventChannelName(this);
        int i4 = IsEnabledMessageCompanion + 51;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return eventChannelName;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.compositeDisposable.ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 7;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit antifraudValidation$lambda$1(AntiFraudValidationChannelImpl antiFraudValidationChannelImpl, AntifraudResult antifraudResult) {
        String str;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antiFraudValidationChannelImpl, "");
        if (antifraudResult.getStatus() == AntifraudStatusResult.IsEnabledMessage) {
            PublishSubject<String> publishSubject = antiFraudValidationChannelImpl.subject;
            String antifraudId = antifraudResult.getAntifraudId();
            StringBuilder sb = new StringBuilder("success ");
            sb.append(antifraudId);
            publishSubject.onNext(sb.toString());
            int i2 = ColorUtils + 59;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
        } else {
            if (antifraudResult.getStatus() == AntifraudStatusResult.IsEnabledMessageCompanion) {
                str = "denied";
            } else if (antifraudResult.getStatus() == AntifraudStatusResult.FlutterError) {
                str = "pending";
            } else {
                Object obj = null;
                if (antifraudResult.getProductAction() == AntifraudProductActionResult.FlutterError) {
                    int i4 = IsEnabledMessageCompanion + 9;
                    ColorUtils = i4 % 128;
                    if (i4 % 2 != 0) {
                        obj.hashCode();
                        throw null;
                    }
                    str = "createFraudReport";
                } else if (antifraudResult.getProductAction() == AntifraudProductActionResult.ColorUtilsCompanion) {
                    str = "manualAnalysis";
                } else if (antifraudResult.getProductAction() == AntifraudProductActionResult.ColorUtils) {
                    int i5 = ColorUtils + 45;
                    IsEnabledMessageCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        throw null;
                    }
                    str = "encourageFacialRegister";
                } else if (antifraudResult.getProductAction() == AntifraudProductActionResult.IsEnabledMessage) {
                    int i6 = ColorUtils + 53;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    str = "requestIdentificationDocuments";
                } else {
                    str = "generic";
                }
            }
            antiFraudValidationChannelImpl.subject.onNext("failure ".concat(str));
        }
        return Unit.INSTANCE;
    }

    private static final Unit antifraudValidation$lambda$0(AntiFraudValidationChannelImpl antiFraudValidationChannelImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(antiFraudValidationChannelImpl, "");
        Intrinsics.checkNotNullParameter(th, "");
        antiFraudValidationChannelImpl.subject.onNext("failure generic");
        antiFraudValidationChannelImpl.reporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 67;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.facade.AntifraudValidationChannel
    public final void antifraudValidation(int productType, String transactionId) {
        int i = 2 % 2;
        AntifraudSDK antifraudSDK = this.sdk;
        Activity activity = this.activity;
        if (transactionId == null) {
            int i2 = ColorUtils + 15;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 41;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            transactionId = "";
        }
        Single<AntifraudResult> singleObserveOn = antifraudSDK.ColorUtilsCompanion(activity, productType, transactionId, this.userSessionManager.ColorUtilsCompanion()).subscribeOn(this.ioScheduler).observeOn(this.mainScheduler);
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleObserveOn, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudValidationChannelImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessageCompanion + 39;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
                Unit unit$r8$lambda$SswulBLCnAAGW2uhqjH80rzRe9k = AntiFraudValidationChannelImpl.$r8$lambda$SswulBLCnAAGW2uhqjH80rzRe9k(this.f$0, (Throwable) obj);
                int i10 = IsEnabledMessageCompanion + 1;
                ColorUtils = i10 % 128;
                int i11 = i10 % 2;
                return unit$r8$lambda$SswulBLCnAAGW2uhqjH80rzRe9k;
            }
        }, new Function1() { // from class: br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudValidationChannelImpl$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessage + 51;
                ColorUtilsCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    AntiFraudValidationChannelImpl.m464$r8$lambda$gtzGxurv2b7LJrHwi_bdLHygY(this.f$0, (AntifraudResult) obj);
                    throw null;
                }
                Unit unitM464$r8$lambda$gtzGxurv2b7LJrHwi_bdLHygY = AntiFraudValidationChannelImpl.m464$r8$lambda$gtzGxurv2b7LJrHwi_bdLHygY(this.f$0, (AntifraudResult) obj);
                int i9 = IsEnabledMessage + 49;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
                return unitM464$r8$lambda$gtzGxurv2b7LJrHwi_bdLHygY;
            }
        }), this.compositeDisposable);
    }

    private static final Unit antifraudValidationNotLoggedIn$lambda$3(AntiFraudValidationChannelImpl antiFraudValidationChannelImpl, AntifraudResult antifraudResult) {
        String str;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antiFraudValidationChannelImpl, "");
        if (antifraudResult.getStatus() == AntifraudStatusResult.IsEnabledMessage) {
            PublishSubject<String> publishSubject = antiFraudValidationChannelImpl.subject;
            String antifraudId = antifraudResult.getAntifraudId();
            StringBuilder sb = new StringBuilder("success ");
            sb.append(antifraudId);
            publishSubject.onNext(sb.toString());
        } else {
            int i2 = WhenMappings.$EnumSwitchMapping$1[antifraudResult.getStatus().ordinal()];
            if (i2 != 1) {
                int i3 = ColorUtils;
                int i4 = i3 + 13;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                if (i2 != 2) {
                    int i6 = i3 + 81;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    str = "generic";
                } else {
                    str = "pending";
                }
            } else {
                int i8 = WhenMappings.$EnumSwitchMapping$0[antifraudResult.getProductAction().ordinal()];
                if (i8 != 1) {
                    int i9 = ColorUtils;
                    int i10 = i9 + 53;
                    IsEnabledMessageCompanion = i10 % 128;
                    int i11 = i10 % 2;
                    if (i8 == 2) {
                        str = "createFraudReport";
                    } else if (i8 != 3) {
                        int i12 = i9 + 79;
                        IsEnabledMessageCompanion = i12 % 128;
                        int i13 = i12 % 2;
                        if (i8 != 4) {
                            int i14 = i9 + 39;
                            IsEnabledMessageCompanion = i14 % 128;
                            if (i14 % 2 == 0) {
                                throw null;
                            }
                            str = "denied";
                        } else {
                            str = "encourageFacialRegister";
                        }
                    } else {
                        str = "manualAnalysis";
                    }
                } else {
                    str = "requestIdentificationDocuments";
                }
            }
            antiFraudValidationChannelImpl.subject.onNext("failure ".concat(str));
        }
        return Unit.INSTANCE;
    }

    private static final Unit antifraudValidationNotLoggedIn$lambda$2(AntiFraudValidationChannelImpl antiFraudValidationChannelImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(antiFraudValidationChannelImpl, "");
        Intrinsics.checkNotNullParameter(th, "");
        antiFraudValidationChannelImpl.subject.onNext("failure generic");
        antiFraudValidationChannelImpl.reporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 67;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 36 / 0;
        }
        return unit;
    }

    @Override // br.com.xpinc.mobile.facade.AntifraudValidationChannel
    public final void antifraudValidationNotLoggedIn(int productType, String transactionId) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Activity activity = this.activity;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AntifraudSDK antifraudSDK = this.sdk;
        Activity activity2 = this.activity;
        if (transactionId == null) {
            transactionId = "";
        }
        Single<AntifraudResult> singleObserveOn = antifraudSDK.IsEnabledMessageCompanion(activity2, productType, transactionId, this.userSessionManager.ColorUtilsCompanion()).subscribeOn(this.ioScheduler).observeOn(this.mainScheduler);
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleObserveOn, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudValidationChannelImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 81;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                AntiFraudValidationChannelImpl antiFraudValidationChannelImpl = this.f$0;
                Throwable th = (Throwable) obj2;
                if (i5 == 0) {
                    return AntiFraudValidationChannelImpl.$r8$lambda$HWPLtjsfTgic0RHLTnIfw3wIGqk(antiFraudValidationChannelImpl, th);
                }
                AntiFraudValidationChannelImpl.$r8$lambda$HWPLtjsfTgic0RHLTnIfw3wIGqk(antiFraudValidationChannelImpl, th);
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
        }, new Function1() { // from class: br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudValidationChannelImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 65;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                Unit unit$r8$lambda$8hz4EIa2SBBaHGSZME3AwkLZD9k = AntiFraudValidationChannelImpl.$r8$lambda$8hz4EIa2SBBaHGSZME3AwkLZD9k(this.f$0, (AntifraudResult) obj2);
                int i6 = FlutterError + 47;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    return unit$r8$lambda$8hz4EIa2SBBaHGSZME3AwkLZD9k;
                }
                throw null;
            }
        }), this.compositeDisposable);
        int i3 = IsEnabledMessageCompanion + 29;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 62 / 0;
        }
    }

    private static final String eventListener$lambda$5(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        String str = (String) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 119;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 73 / 0;
        }
        return str;
    }

    private static final String eventListener$lambda$4(AntiFraudValidationChannelImpl antiFraudValidationChannelImpl, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antiFraudValidationChannelImpl, "");
        Intrinsics.checkNotNullParameter(th, "");
        antiFraudValidationChannelImpl.reporter.FlutterError(th);
        StringBuilder sb = new StringBuilder("failure ");
        sb.append(th);
        String string = sb.toString();
        int i2 = ColorUtils + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    private static final Unit eventListener$lambda$6(Function1 function1, String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNull(str);
            function1.invoke(str);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNull(str);
        function1.invoke(str);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final void eventListener$lambda$7(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 63;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.facade.event.FacadeEventChannel
    public final void eventListener(final Function1<Object, Unit> callback) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(callback, "");
        Observable<String> observableObserveOn = this.subject.observeOn(this.mainScheduler);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudValidationChannelImpl$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 41;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                String str$r8$lambda$Ekk6LtGu9DIQmiOcxA7C9768nbQ = AntiFraudValidationChannelImpl.$r8$lambda$Ekk6LtGu9DIQmiOcxA7C9768nbQ(this.f$0, (Throwable) obj);
                int i5 = FlutterError + 103;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return str$r8$lambda$Ekk6LtGu9DIQmiOcxA7C9768nbQ;
            }
        };
        Observable<String> observableOnErrorReturn = observableObserveOn.onErrorReturn(new Function() { // from class: br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudValidationChannelImpl$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 69;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                String str$r8$lambda$wDpNyMRMfGjKRImwMJRcOGWE7zs = AntiFraudValidationChannelImpl.$r8$lambda$wDpNyMRMfGjKRImwMJRcOGWE7zs(function1, obj);
                int i5 = ColorUtilsCompanion + 125;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return str$r8$lambda$wDpNyMRMfGjKRImwMJRcOGWE7zs;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudValidationChannelImpl$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 95;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$Lh1s4hOYnwUIxr6zVIMDsZk7OlU = AntiFraudValidationChannelImpl.$r8$lambda$Lh1s4hOYnwUIxr6zVIMDsZk7OlU(callback, (String) obj);
                if (i4 == 0) {
                    int i5 = 93 / 0;
                }
                return unit$r8$lambda$Lh1s4hOYnwUIxr6zVIMDsZk7OlU;
            }
        };
        Disposable disposableSubscribe = observableOnErrorReturn.subscribe(new Consumer() { // from class: br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudValidationChannelImpl$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 69;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                AntiFraudValidationChannelImpl.$r8$lambda$vQIW5CxwLDe_utSWf9q4On8HMUg(function12, obj);
                int i5 = FlutterError + 71;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, this.compositeDisposable);
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    public final void setCompositeDisposable(CompositeDisposable compositeDisposable) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(compositeDisposable, "");
        this.compositeDisposable = compositeDisposable;
        int i4 = IsEnabledMessageCompanion + 107;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final CompositeDisposable getCompositeDisposable() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 67;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        int i5 = i2 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return compositeDisposable;
        }
        throw null;
    }

    public static /* synthetic */ void getCompositeDisposable$annotations() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    public static /* synthetic */ String $r8$lambda$wDpNyMRMfGjKRImwMJRcOGWE7zs(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strEventListener$lambda$5 = eventListener$lambda$5(function1, obj);
        int i4 = ColorUtils + 119;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return strEventListener$lambda$5;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$vQIW5CxwLDe_utSWf9q4On8HMUg(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        eventListener$lambda$7(function1, obj);
        if (i3 == 0) {
            int i4 = 82 / 0;
        }
        int i5 = ColorUtils + 103;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$gtz--Gxurv2b7LJrHwi_bdLHygY, reason: not valid java name */
    public static /* synthetic */ Unit m464$r8$lambda$gtzGxurv2b7LJrHwi_bdLHygY(AntiFraudValidationChannelImpl antiFraudValidationChannelImpl, AntifraudResult antifraudResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return antifraudValidation$lambda$1(antiFraudValidationChannelImpl, antifraudResult);
        }
        antifraudValidation$lambda$1(antiFraudValidationChannelImpl, antifraudResult);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$SswulBLCnAAGW2uhqjH80rzRe9k(AntiFraudValidationChannelImpl antiFraudValidationChannelImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitAntifraudValidation$lambda$0 = antifraudValidation$lambda$0(antiFraudValidationChannelImpl, th);
        int i4 = IsEnabledMessageCompanion + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 43 / 0;
        }
        return unitAntifraudValidation$lambda$0;
    }

    public static /* synthetic */ Unit $r8$lambda$Lh1s4hOYnwUIxr6zVIMDsZk7OlU(Function1 function1, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            eventListener$lambda$6(function1, str);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitEventListener$lambda$6 = eventListener$lambda$6(function1, str);
        int i3 = ColorUtils + 109;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitEventListener$lambda$6;
    }

    public static /* synthetic */ Unit $r8$lambda$HWPLtjsfTgic0RHLTnIfw3wIGqk(AntiFraudValidationChannelImpl antiFraudValidationChannelImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitAntifraudValidationNotLoggedIn$lambda$2 = antifraudValidationNotLoggedIn$lambda$2(antiFraudValidationChannelImpl, th);
        int i4 = ColorUtils + 95;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitAntifraudValidationNotLoggedIn$lambda$2;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[AntifraudProductActionResult.values().length];
            try {
                iArr[AntifraudProductActionResult.IsEnabledMessage.ordinal()] = 1;
                int i = IsEnabledMessageCompanion + 113;
                FlutterError = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AntifraudProductActionResult.FlutterError.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AntifraudProductActionResult.ColorUtilsCompanion.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AntifraudProductActionResult.ColorUtils.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AntifraudStatusResult.values().length];
            try {
                iArr2[AntifraudStatusResult.IsEnabledMessageCompanion.ordinal()] = 1;
                int i4 = FlutterError + 85;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (Exception e2) {
                throw e2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[AntifraudStatusResult.FlutterError.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static /* synthetic */ String $r8$lambda$Ekk6LtGu9DIQmiOcxA7C9768nbQ(AntiFraudValidationChannelImpl antiFraudValidationChannelImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strEventListener$lambda$4 = eventListener$lambda$4(antiFraudValidationChannelImpl, th);
        int i4 = IsEnabledMessageCompanion + 123;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return strEventListener$lambda$4;
        }
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$8hz4EIa2SBBaHGSZME3AwkLZD9k(AntiFraudValidationChannelImpl antiFraudValidationChannelImpl, AntifraudResult antifraudResult) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitAntifraudValidationNotLoggedIn$lambda$3 = antifraudValidationNotLoggedIn$lambda$3(antiFraudValidationChannelImpl, antifraudResult);
        int i4 = IsEnabledMessageCompanion + 111;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unitAntifraudValidationNotLoggedIn$lambda$3;
    }
}
