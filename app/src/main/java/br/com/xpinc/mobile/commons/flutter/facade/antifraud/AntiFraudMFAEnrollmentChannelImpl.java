package br.com.xpinc.mobile.commons.flutter.facade.antifraud;

import android.app.Activity;
import androidx.view.Lifecycle;
import androidx.view.OnLifecycleEvent;
import br.com.xpinc.antifraud.AntifraudSDK;
import br.com.xpinc.antifraud.CanEnrollMfaFailStatus;
import br.com.xpinc.antifraud.CanEnrollMfaResult;
import br.com.xpinc.antifraud.MFABehavior;
import br.com.xpinc.antifraud.MFAEnrollmentResult;
import br.com.xpinc.antifraud.MFAFailStatus;
import br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentFacade;
import br.com.xpinc.mobile.commons.flutter.facade.antifraud.di.AntiFraudMFAChannelSubjectKey;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import com.google.firebase.messaging.Constants;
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
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u000e\b\u0001\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001d\u001a\u00020\u00122\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00120\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\t\u0010\"R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010#R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\f\u0010#R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010$R(\u0010&\u001a\u00020%8\u0007@\u0007X\u0086\u000e¢\u0006\u0018\n\u0004\b&\u0010'\u0012\u0004\b,\u0010\u0014\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/facade/antifraud/AntiFraudMFAEnrollmentChannelImpl;", "Lbr/com/xpinc/mobile/commons/flutter/facade/antifraud/AntiFraudMFAEnrollmentFacade;", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "userSessionManager", "Landroid/app/Activity;", "activity", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "reporter", "Lbr/com/xpinc/antifraud/AntifraudSDK;", "sdk", "Lio/reactivex/Scheduler;", "ioScheduler", "mainScheduler", "Lio/reactivex/subjects/PublishSubject;", "", "subject", "<init>", "(Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;Landroid/app/Activity;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/antifraud/AntifraudSDK;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lio/reactivex/subjects/PublishSubject;)V", "", "onDestroy", "()V", "canEnrollMFA", "", "behavior", "antifraudMFAEnrollment", "(I)V", "Lkotlin/Function1;", "", "callback", "eventListener", "(Lkotlin/jvm/functions/Function1;)V", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "Landroid/app/Activity;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lbr/com/xpinc/antifraud/AntifraudSDK;", "Lio/reactivex/Scheduler;", "Lio/reactivex/subjects/PublishSubject;", "Lio/reactivex/disposables/CompositeDisposable;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getCompositeDisposable", "()Lio/reactivex/disposables/CompositeDisposable;", "setCompositeDisposable", "(Lio/reactivex/disposables/CompositeDisposable;)V", "getCompositeDisposable$annotations"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntiFraudMFAEnrollmentChannelImpl implements AntiFraudMFAEnrollmentFacade {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Activity activity;
    private CompositeDisposable compositeDisposable;
    private final Scheduler ioScheduler;
    private final Scheduler mainScheduler;
    private final IReporter reporter;
    private final AntifraudSDK sdk;
    private final PublishSubject<String> subject;
    private final UserSessionManager userSessionManager;

    @Inject
    public AntiFraudMFAEnrollmentChannelImpl(UserSessionManager userSessionManager, Activity activity, IReporter iReporter, AntifraudSDK antifraudSDK, Scheduler scheduler, Scheduler scheduler2, @AntiFraudMFAChannelSubjectKey PublishSubject<String> publishSubject) {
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

    @Override // br.com.xpinc.mobile.facade.AntifraudMFAEnrollmentChannel, br.com.xpinc.mobile.facade.BaseChannel
    public final String getChannelName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String channelName = AntiFraudMFAEnrollmentFacade.DefaultImpls.getChannelName(this);
        int i4 = FlutterError + 95;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 8 / 0;
        }
        return channelName;
    }

    @Override // br.com.xpinc.mobile.facade.AntifraudMFAEnrollmentChannel, br.com.xpinc.mobile.facade.BaseEventChannel
    public final String getEventChannelName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return AntiFraudMFAEnrollmentFacade.DefaultImpls.getEventChannelName(this);
        }
        AntiFraudMFAEnrollmentFacade.DefaultImpls.getEventChannelName(this);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.compositeDisposable.ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 81;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0065 A[PHI: r6
      0x0065: PHI (r6v6 int) = (r6v5 int), (r6v16 int) binds: [B:15:0x0063, B:12:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit canEnrollMFA$lambda$1(br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl r5, br.com.xpinc.antifraud.CanEnrollMfaResult r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl.ColorUtilsCompanion
            r2 = 3
            int r1 = r1 + r2
            int r3 = r1 % 128
            br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl.FlutterError = r3
            int r1 = r1 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            br.com.xpinc.antifraud.CanEnrollMfaResultStatus r6 = r6.getStatus()
            boolean r1 = r6 instanceof br.com.xpinc.antifraud.CanEnrollMfaResultStatus.FAILED
            r3 = 1
            if (r1 == r3) goto L39
            br.com.xpinc.antifraud.CanEnrollMfaResultStatus$SUCCESS r1 = br.com.xpinc.antifraud.CanEnrollMfaResultStatus.SUCCESS.INSTANCE
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
            if (r6 == 0) goto L33
            int r6 = br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl.FlutterError
            int r6 = r6 + 47
            int r1 = r6 % 128
            br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl.ColorUtilsCompanion = r1
            int r6 = r6 % r0
            io.reactivex.subjects.PublishSubject<java.lang.String> r5 = r5.subject
            java.lang.String r6 = "available"
            r5.onNext(r6)
            goto L88
        L33:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L39:
            int r1 = br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl.FlutterError
            int r1 = r1 + 101
            int r4 = r1 % 128
            br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl.ColorUtilsCompanion = r4
            int r1 = r1 % r0
            if (r1 != 0) goto L55
            br.com.xpinc.antifraud.CanEnrollMfaResultStatus$FAILED r6 = (br.com.xpinc.antifraud.CanEnrollMfaResultStatus.FAILED) r6
            br.com.xpinc.antifraud.CanEnrollMfaFailStatus r6 = r6.getFailStatus()
            int[] r1 = br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl.WhenMappings.$EnumSwitchMapping$0
            int r6 = r6.ordinal()
            r6 = r1[r6]
            if (r6 == 0) goto L81
            goto L65
        L55:
            br.com.xpinc.antifraud.CanEnrollMfaResultStatus$FAILED r6 = (br.com.xpinc.antifraud.CanEnrollMfaResultStatus.FAILED) r6
            br.com.xpinc.antifraud.CanEnrollMfaFailStatus r6 = r6.getFailStatus()
            int[] r1 = br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl.WhenMappings.$EnumSwitchMapping$0
            int r6 = r6.ordinal()
            r6 = r1[r6]
            if (r6 == r3) goto L81
        L65:
            int r1 = br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl.FlutterError
            int r1 = r1 + 21
            int r3 = r1 % 128
            br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl.ColorUtilsCompanion = r3
            int r1 = r1 % r0
            if (r6 == r0) goto L7e
            if (r6 == r2) goto L7b
            r0 = 4
            if (r6 == r0) goto L78
            java.lang.String r6 = "denied"
            goto L83
        L78:
            java.lang.String r6 = "pending"
            goto L83
        L7b:
            java.lang.String r6 = "notEligible"
            goto L83
        L7e:
            java.lang.String r6 = "active"
            goto L83
        L81:
            java.lang.String r6 = "error"
        L83:
            io.reactivex.subjects.PublishSubject<java.lang.String> r5 = r5.subject
            r5.onNext(r6)
        L88:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl.canEnrollMFA$lambda$1(br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl, br.com.xpinc.antifraud.CanEnrollMfaResult):kotlin.Unit");
    }

    private static final Unit canEnrollMFA$lambda$0(AntiFraudMFAEnrollmentChannelImpl antiFraudMFAEnrollmentChannelImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(antiFraudMFAEnrollmentChannelImpl, "");
        Intrinsics.checkNotNullParameter(th, "");
        antiFraudMFAEnrollmentChannelImpl.subject.onNext(Constants.IPC_BUNDLE_KEY_SEND_ERROR);
        antiFraudMFAEnrollmentChannelImpl.reporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 9;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xpinc.mobile.facade.AntifraudMFAEnrollmentChannel
    public final void canEnrollMFA() {
        int i = 2 % 2;
        Single<CanEnrollMfaResult> singleObserveOn = this.sdk.FlutterError(this.activity, "").subscribeOn(this.ioScheduler).observeOn(this.mainScheduler);
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleObserveOn, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl$$ExternalSyntheticLambda6
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 103;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$tCryw0hjd72lE3YFq5GLmqvBpwk = AntiFraudMFAEnrollmentChannelImpl.$r8$lambda$tCryw0hjd72lE3YFq5GLmqvBpwk(this.f$0, (Throwable) obj);
                int i5 = IsEnabledMessage + 1;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit$r8$lambda$tCryw0hjd72lE3YFq5GLmqvBpwk;
                }
                throw null;
            }
        }, new Function1() { // from class: br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 1;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    AntiFraudMFAEnrollmentChannelImpl.m460$r8$lambda$VBCHFvig9wJ6Adwqgcn5N7226o(this.f$0, (CanEnrollMfaResult) obj);
                    throw null;
                }
                Unit unitM460$r8$lambda$VBCHFvig9wJ6Adwqgcn5N7226o = AntiFraudMFAEnrollmentChannelImpl.m460$r8$lambda$VBCHFvig9wJ6Adwqgcn5N7226o(this.f$0, (CanEnrollMfaResult) obj);
                int i4 = ColorUtilsCompanion + 35;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 19 / 0;
                }
                return unitM460$r8$lambda$VBCHFvig9wJ6Adwqgcn5N7226o;
            }
        }), this.compositeDisposable);
        int i2 = FlutterError + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d A[PHI: r4
      0x003d: PHI (r4v14 int) = (r4v13 int), (r4v25 int) binds: [B:10:0x003b, B:7:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit antifraudMFAEnrollment$lambda$4(br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl r3, br.com.xpinc.antifraud.MFAEnrollmentResult r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            br.com.xpinc.antifraud.MFAResultStatus r4 = r4.getStatus()
            boolean r1 = r4 instanceof br.com.xpinc.antifraud.MFAResultStatus.FAILED
            if (r1 == 0) goto L68
            int r1 = br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl.FlutterError
            int r1 = r1 + 13
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 1
            if (r1 != 0) goto L2d
            br.com.xpinc.antifraud.MFAResultStatus$FAILED r4 = (br.com.xpinc.antifraud.MFAResultStatus.FAILED) r4
            br.com.xpinc.antifraud.MFAFailStatus r4 = r4.getFailStatus()
            int[] r1 = br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl.WhenMappings.$EnumSwitchMapping$1
            int r4 = r4.ordinal()
            r4 = r1[r4]
            if (r4 == r2) goto L5a
            goto L3d
        L2d:
            br.com.xpinc.antifraud.MFAResultStatus$FAILED r4 = (br.com.xpinc.antifraud.MFAResultStatus.FAILED) r4
            br.com.xpinc.antifraud.MFAFailStatus r4 = r4.getFailStatus()
            int[] r1 = br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl.WhenMappings.$EnumSwitchMapping$1
            int r4 = r4.ordinal()
            r4 = r1[r4]
            if (r4 == r2) goto L5a
        L3d:
            int r1 = br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl.ColorUtilsCompanion
            int r1 = r1 + 123
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl.FlutterError = r2
            int r1 = r1 % r0
            if (r4 == r0) goto L57
            r1 = 3
            if (r4 == r1) goto L54
            r1 = 4
            if (r4 == r1) goto L51
            java.lang.String r4 = "generic"
            goto L5c
        L51:
            java.lang.String r4 = "pending"
            goto L5c
        L54:
            java.lang.String r4 = "notEligible"
            goto L5c
        L57:
            java.lang.String r4 = "alreadyEncouraged"
            goto L5c
        L5a:
            java.lang.String r4 = "userClosed"
        L5c:
            io.reactivex.subjects.PublishSubject<java.lang.String> r3 = r3.subject
            java.lang.String r1 = "failure "
            java.lang.String r4 = r1.concat(r4)
            r3.onNext(r4)
            goto L95
        L68:
            br.com.xpinc.antifraud.MFAResultStatus$SUCCESS r1 = br.com.xpinc.antifraud.MFAResultStatus.SUCCESS.INSTANCE
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
            if (r4 == 0) goto La8
            int r4 = br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl.FlutterError
            int r4 = r4 + 69
            int r1 = r4 % 128
            br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl.ColorUtilsCompanion = r1
            int r4 = r4 % r0
            java.lang.String r1 = "success"
            if (r4 != 0) goto L87
            io.reactivex.subjects.PublishSubject<java.lang.String> r3 = r3.subject
            r3.onNext(r1)
            r3 = 42
            int r3 = r3 / 0
            goto L8c
        L87:
            io.reactivex.subjects.PublishSubject<java.lang.String> r3 = r3.subject
            r3.onNext(r1)
        L8c:
            int r3 = br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl.FlutterError
            int r3 = r3 + 21
            int r4 = r3 % 128
            br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl.ColorUtilsCompanion = r4
            int r3 = r3 % r0
        L95:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            int r4 = br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl.ColorUtilsCompanion
            int r4 = r4 + 71
            int r1 = r4 % 128
            br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl.FlutterError = r1
            int r4 = r4 % r0
            if (r4 != 0) goto La3
            return r3
        La3:
            r3 = 0
            r3.hashCode()
            throw r3
        La8:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl.antifraudMFAEnrollment$lambda$4(br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl, br.com.xpinc.antifraud.MFAEnrollmentResult):kotlin.Unit");
    }

    private static final Unit antifraudMFAEnrollment$lambda$3(AntiFraudMFAEnrollmentChannelImpl antiFraudMFAEnrollmentChannelImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(antiFraudMFAEnrollmentChannelImpl, "");
            Intrinsics.checkNotNullParameter(th, "");
            antiFraudMFAEnrollmentChannelImpl.subject.onNext("failure generic");
            antiFraudMFAEnrollmentChannelImpl.reporter.FlutterError(th);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(antiFraudMFAEnrollmentChannelImpl, "");
        Intrinsics.checkNotNullParameter(th, "");
        antiFraudMFAEnrollmentChannelImpl.subject.onNext("failure generic");
        antiFraudMFAEnrollmentChannelImpl.reporter.FlutterError(th);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ColorUtilsCompanion + 119;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    @Override // br.com.xpinc.mobile.facade.AntifraudMFAEnrollmentChannel
    public final void antifraudMFAEnrollment(int behavior) {
        MFABehavior mFABehavior;
        MFABehavior mFABehavior2;
        int i = 2 % 2;
        AntifraudSDK antifraudSDK = this.sdk;
        Activity activity = this.activity;
        String strColorUtilsCompanion = this.userSessionManager.ColorUtilsCompanion();
        MFABehavior[] mFABehaviorArrValues = MFABehavior.values();
        int length = mFABehaviorArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                mFABehavior = null;
                break;
            }
            mFABehavior = mFABehaviorArrValues[i2];
            if (mFABehavior.FlutterError() == behavior) {
                break;
            }
            int i3 = FlutterError + 41;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            i2++;
        }
        if (mFABehavior == null) {
            int i5 = ColorUtilsCompanion + 107;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            mFABehavior2 = MFABehavior.ColorUtilsCompanion;
        } else {
            mFABehavior2 = mFABehavior;
        }
        Single singleObserveOn = AntifraudSDK.IsEnabledMessage(antifraudSDK, activity, strColorUtilsCompanion, mFABehavior2, true, true, 0, false, false, 224).subscribeOn(this.ioScheduler).observeOn(this.mainScheduler);
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleObserveOn, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessage + 93;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                Unit unitM461$r8$lambda$Whp99SAdSE6zwbruujiLOnQagA = AntiFraudMFAEnrollmentChannelImpl.m461$r8$lambda$Whp99SAdSE6zwbruujiLOnQagA(this.f$0, (Throwable) obj);
                int i10 = IsEnabledMessage + 89;
                IsEnabledMessageCompanion = i10 % 128;
                int i11 = i10 % 2;
                return unitM461$r8$lambda$Whp99SAdSE6zwbruujiLOnQagA;
            }
        }, new Function1() { // from class: br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitM459$r8$lambda$NoE5ZVeQkdJyMqX_2d7xbM7S5A;
                int i7 = 2 % 2;
                int i8 = IsEnabledMessageCompanion + 73;
                FlutterError = i8 % 128;
                if (i8 % 2 != 0) {
                    unitM459$r8$lambda$NoE5ZVeQkdJyMqX_2d7xbM7S5A = AntiFraudMFAEnrollmentChannelImpl.m459$r8$lambda$NoE5ZVeQkdJyMqX_2d7xbM7S5A(this.f$0, (MFAEnrollmentResult) obj);
                    int i9 = 6 / 0;
                } else {
                    unitM459$r8$lambda$NoE5ZVeQkdJyMqX_2d7xbM7S5A = AntiFraudMFAEnrollmentChannelImpl.m459$r8$lambda$NoE5ZVeQkdJyMqX_2d7xbM7S5A(this.f$0, (MFAEnrollmentResult) obj);
                }
                int i10 = IsEnabledMessageCompanion + 119;
                FlutterError = i10 % 128;
                if (i10 % 2 != 0) {
                    int i11 = 57 / 0;
                }
                return unitM459$r8$lambda$NoE5ZVeQkdJyMqX_2d7xbM7S5A;
            }
        }), this.compositeDisposable);
        int i7 = FlutterError + 7;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
    }

    private static final String eventListener$lambda$6(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        String str = (String) function1.invoke(obj);
        int i3 = ColorUtilsCompanion + 35;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return str;
    }

    private static final String eventListener$lambda$5(AntiFraudMFAEnrollmentChannelImpl antiFraudMFAEnrollmentChannelImpl, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antiFraudMFAEnrollmentChannelImpl, "");
        Intrinsics.checkNotNullParameter(th, "");
        antiFraudMFAEnrollmentChannelImpl.reporter.FlutterError(th);
        StringBuilder sb = new StringBuilder("failure ");
        sb.append(th);
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    private static final Unit eventListener$lambda$7(Function1 function1, String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNull(str);
            function1.invoke(str);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNull(str);
        function1.invoke(str);
        int i3 = 43 / 0;
        return Unit.INSTANCE;
    }

    private static final void eventListener$lambda$8(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = FlutterError + 35;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.facade.event.FacadeEventChannel
    public final void eventListener(final Function1<Object, Unit> callback) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(callback, "");
        Observable<String> observableObserveOn = this.subject.observeOn(this.mainScheduler);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 85;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                String strM462$r8$lambda$fAlbfK512rnt69Cl3R9zjy3DJU = AntiFraudMFAEnrollmentChannelImpl.m462$r8$lambda$fAlbfK512rnt69Cl3R9zjy3DJU(this.f$0, (Throwable) obj);
                int i5 = IsEnabledMessageCompanion + 15;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return strM462$r8$lambda$fAlbfK512rnt69Cl3R9zjy3DJU;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Observable<String> observableOnErrorReturn = observableObserveOn.onErrorReturn(new Function() { // from class: br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 111;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    AntiFraudMFAEnrollmentChannelImpl.$r8$lambda$nDtLDppqxzHhsOJCqHP8nJvFUvg(function1, obj);
                    throw null;
                }
                String str$r8$lambda$nDtLDppqxzHhsOJCqHP8nJvFUvg = AntiFraudMFAEnrollmentChannelImpl.$r8$lambda$nDtLDppqxzHhsOJCqHP8nJvFUvg(function1, obj);
                int i4 = FlutterError + 81;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 60 / 0;
                }
                return str$r8$lambda$nDtLDppqxzHhsOJCqHP8nJvFUvg;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 31;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM463$r8$lambda$gHdch9Vr7vBVYflWtXiAq4JhFk = AntiFraudMFAEnrollmentChannelImpl.m463$r8$lambda$gHdch9Vr7vBVYflWtXiAq4JhFk(callback, (String) obj);
                int i5 = FlutterError + 117;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitM463$r8$lambda$gHdch9Vr7vBVYflWtXiAq4JhFk;
                }
                throw null;
            }
        };
        Disposable disposableSubscribe = observableOnErrorReturn.subscribe(new Consumer() { // from class: br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 89;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AntiFraudMFAEnrollmentChannelImpl.$r8$lambda$DkE6MiDQp6_OKB4MeH_42QDoJUw(function12, obj);
                int i5 = IsEnabledMessage + 11;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, this.compositeDisposable);
        int i2 = ColorUtilsCompanion + 83;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 89 / 0;
        }
    }

    public final void setCompositeDisposable(CompositeDisposable compositeDisposable) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(compositeDisposable, "");
        this.compositeDisposable = compositeDisposable;
        int i4 = ColorUtilsCompanion + 19;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final CompositeDisposable getCompositeDisposable() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        if (i3 != 0) {
            int i4 = 57 / 0;
        }
        return compositeDisposable;
    }

    public static /* synthetic */ void getCompositeDisposable$annotations() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$tCryw0hjd72lE3YFq5GLmqvBpwk(AntiFraudMFAEnrollmentChannelImpl antiFraudMFAEnrollmentChannelImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitCanEnrollMFA$lambda$0 = canEnrollMFA$lambda$0(antiFraudMFAEnrollmentChannelImpl, th);
        int i4 = FlutterError + 29;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 94 / 0;
        }
        return unitCanEnrollMFA$lambda$0;
    }

    public static /* synthetic */ String $r8$lambda$nDtLDppqxzHhsOJCqHP8nJvFUvg(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String strEventListener$lambda$6 = eventListener$lambda$6(function1, obj);
        int i4 = FlutterError + 73;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strEventListener$lambda$6;
    }

    /* JADX INFO: renamed from: $r8$lambda$gHdch9Vr7vBVYflWt-XiAq4JhFk, reason: not valid java name */
    public static /* synthetic */ Unit m463$r8$lambda$gHdch9Vr7vBVYflWtXiAq4JhFk(Function1 function1, String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            eventListener$lambda$7(function1, str);
            throw null;
        }
        Unit unitEventListener$lambda$7 = eventListener$lambda$7(function1, str);
        int i3 = FlutterError + 111;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 41 / 0;
        }
        return unitEventListener$lambda$7;
    }

    /* JADX INFO: renamed from: $r8$lambda$fAlbfK512rnt69Cl-3R9zjy3DJU, reason: not valid java name */
    public static /* synthetic */ String m462$r8$lambda$fAlbfK512rnt69Cl3R9zjy3DJU(AntiFraudMFAEnrollmentChannelImpl antiFraudMFAEnrollmentChannelImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return eventListener$lambda$5(antiFraudMFAEnrollmentChannelImpl, th);
        }
        eventListener$lambda$5(antiFraudMFAEnrollmentChannelImpl, th);
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$Whp99SAdSE6zwbruujiLO-nQagA, reason: not valid java name */
    public static /* synthetic */ Unit m461$r8$lambda$Whp99SAdSE6zwbruujiLOnQagA(AntiFraudMFAEnrollmentChannelImpl antiFraudMFAEnrollmentChannelImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return antifraudMFAEnrollment$lambda$3(antiFraudMFAEnrollmentChannelImpl, th);
        }
        antifraudMFAEnrollment$lambda$3(antiFraudMFAEnrollmentChannelImpl, th);
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$VBCHFvig-9wJ6Adwqgcn5N7226o, reason: not valid java name */
    public static /* synthetic */ Unit m460$r8$lambda$VBCHFvig9wJ6Adwqgcn5N7226o(AntiFraudMFAEnrollmentChannelImpl antiFraudMFAEnrollmentChannelImpl, CanEnrollMfaResult canEnrollMfaResult) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return canEnrollMFA$lambda$1(antiFraudMFAEnrollmentChannelImpl, canEnrollMfaResult);
        }
        canEnrollMFA$lambda$1(antiFraudMFAEnrollmentChannelImpl, canEnrollMfaResult);
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[CanEnrollMfaFailStatus.values().length];
            try {
                iArr[CanEnrollMfaFailStatus.ColorUtilsCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CanEnrollMfaFailStatus.FlutterError.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CanEnrollMfaFailStatus.ColorUtils.ordinal()] = 3;
                int i = IsEnabledMessage + 11;
                FlutterError = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CanEnrollMfaFailStatus.IsEnabledMessage.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[MFAFailStatus.values().length];
            try {
                iArr2[MFAFailStatus.WakelockPlusApiCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[MFAFailStatus.ColorUtils.ordinal()] = 2;
                int i3 = FlutterError + 41;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 2 % 2;
                }
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[MFAFailStatus.IsEnabledMessageCompanion.ordinal()] = 3;
                int i5 = 2 % 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[MFAFailStatus.ToggleMessage.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$N-oE5ZVeQkdJyMqX_2d7xbM7S5A, reason: not valid java name */
    public static /* synthetic */ Unit m459$r8$lambda$NoE5ZVeQkdJyMqX_2d7xbM7S5A(AntiFraudMFAEnrollmentChannelImpl antiFraudMFAEnrollmentChannelImpl, MFAEnrollmentResult mFAEnrollmentResult) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitAntifraudMFAEnrollment$lambda$4 = antifraudMFAEnrollment$lambda$4(antiFraudMFAEnrollmentChannelImpl, mFAEnrollmentResult);
        int i4 = FlutterError + 121;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitAntifraudMFAEnrollment$lambda$4;
        }
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$DkE6MiDQp6_OKB4MeH_42QDoJUw(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        eventListener$lambda$8(function1, obj);
        int i4 = ColorUtilsCompanion + 57;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
