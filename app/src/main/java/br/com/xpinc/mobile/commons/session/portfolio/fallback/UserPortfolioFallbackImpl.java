package br.com.xpinc.mobile.commons.session.portfolio.fallback;

import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.portfolio.provider.data.repository.PortfolioRepository;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Completable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Date;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u0001.B5\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0015\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u000f\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010 R\u0014\u0010\"\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010\u001c\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\u0012\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010&R\u0014\u0010(\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010*R\u0016\u0010\u001e\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010-"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/portfolio/fallback/UserPortfolioFallbackImpl;", "Lbr/com/xpinc/mobile/commons/session/portfolio/fallback/UserPortfolioFallback;", "Landroidx/lifecycle/LifecycleEventObserver;", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p0", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/repository/PortfolioRepository;", "p1", "Lio/reactivex/Scheduler;", "p2", "p3", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p4", "<init>", "(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/repository/PortfolioRepository;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "Lio/reactivex/Completable;", "ColorUtils", "()Lio/reactivex/Completable;", "", "IsEnabledMessage", "()V", "", "FlutterError", "()J", "Landroidx/lifecycle/LifecycleOwner;", "Landroidx/lifecycle/Lifecycle$Event;", "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "", "IsEnabledMessageCompanion", "(Ljava/lang/Throwable;)V", "ToggleMessageCompanion", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/repository/PortfolioRepository;", "Lio/reactivex/Scheduler;", "WakelockPlusApi", "ColorUtilsCompanion", "WakelockPlusApiCompanion", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "", "Z", "J", "Messages_gKt", "Ljava/util/Date;", "Ljava/util/Date;", "ToggleMessage", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UserPortfolioFallbackImpl implements UserPortfolioFallback, LifecycleEventObserver {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private boolean IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private CompositeDisposable ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final long Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Date ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final PortfolioRepository FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final IReporter IsEnabledMessageCompanion;

    @Inject
    public UserPortfolioFallbackImpl(FirebaseRemoteConfig firebaseRemoteConfig, PortfolioRepository portfolioRepository, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, IReporter iReporter) {
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        Intrinsics.checkNotNullParameter(portfolioRepository, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.FlutterError = portfolioRepository;
        this.ColorUtils = scheduler;
        this.ColorUtilsCompanion = scheduler2;
        this.IsEnabledMessageCompanion = iReporter;
        this.ToggleMessageCompanion = new CompositeDisposable();
        this.IsEnabledMessage = firebaseRemoteConfig.getBoolean("is_myportfolio_fallback_on");
        long j = firebaseRemoteConfig.getLong("myportfolio_fallback_option_min_seconds");
        if (j == 0) {
            int i = ToggleMessage + 27;
            Messages_gKt = i % 128;
            int i2 = i % 2;
            int i3 = 2 % 2;
            j = 60;
        }
        this.Messages_gKt = j;
        int i4 = ToggleMessage + 85;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(UserPortfolioFallbackImpl userPortfolioFallbackImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 19;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        userPortfolioFallbackImpl.IsEnabledMessageCompanion(th);
        if (i3 == 0) {
            int i4 = 63 / 0;
        }
        int i5 = ToggleMessage + 95;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/portfolio/fallback/UserPortfolioFallbackImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.mobile.commons.session.portfolio.fallback.UserPortfolioFallback
    public final Completable ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        if ((!this.IsEnabledMessage) || FlutterError() <= this.Messages_gKt) {
            Completable completableComplete = Completable.complete();
            Intrinsics.checkNotNullExpressionValue(completableComplete, "");
            return completableComplete;
        }
        this.ToggleMessage = new Date();
        Completable completableIsEnabledMessage = this.FlutterError.IsEnabledMessage();
        int i3 = ToggleMessage + 3;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return completableIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.session.portfolio.fallback.UserPortfolioFallback
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 5;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage = false;
        } else {
            this.IsEnabledMessage = true;
        }
    }

    private final long FlutterError() {
        int i = 2 % 2;
        if (this.ToggleMessage != null) {
            long time = new Date().getTime();
            Date date = this.ToggleMessage;
            Intrinsics.checkNotNull(date);
            return (time - date.getTime()) / 1000;
        }
        int i2 = Messages_gKt + 119;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 9;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return 60L;
        }
        throw null;
    }

    /* JADX INFO: renamed from: br.com.xpinc.mobile.commons.session.portfolio.fallback.UserPortfolioFallbackImpl$onStateChanged$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        public final void ColorUtilsCompanion(Throwable th) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 45;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(th, "");
            UserPortfolioFallbackImpl.IsEnabledMessageCompanion((UserPortfolioFallbackImpl) this.receiver, th);
            int i4 = IsEnabledMessage + 121;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(Throwable th) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 83;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            ColorUtilsCompanion(th);
            Unit unit = Unit.INSTANCE;
            int i4 = ColorUtils + 105;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return unit;
        }

        AnonymousClass1(Object obj) {
            super(1, obj, UserPortfolioFallbackImpl.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Ljava/lang/Throwable;)V", 0);
        }
    }

    private static final Unit IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 83;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 31;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 70 / 0;
        }
        return unit;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0034, code lost:
    
        r6 = br.com.xpinc.mobile.commons.session.portfolio.fallback.UserPortfolioFallbackImpl.Messages_gKt + 117;
        br.com.xpinc.mobile.commons.session.portfolio.fallback.UserPortfolioFallbackImpl.ToggleMessage = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003d, code lost:
    
        if ((r6 % 2) == 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
    
        if (r5 != 5) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        if (r5 != 3) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0046, code lost:
    
        r4.ToggleMessageCompanion.ColorUtilsCompanion();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        r4.ToggleMessage = new java.util.Date();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0054, code lost:
    
        FlutterError();
        r5 = ColorUtils().observeOn(r4.ColorUtils).subscribeOn(r4.ColorUtilsCompanion);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, "");
        io.reactivex.rxkotlin.DisposableKt.addTo(io.reactivex.rxkotlin.SubscribersKt.subscribeBy(r5, new br.com.xpinc.mobile.commons.session.portfolio.fallback.UserPortfolioFallbackImpl.AnonymousClass1(r4), (kotlin.jvm.functions.Function0<kotlin.Unit>) new br.com.xpinc.mobile.commons.session.portfolio.fallback.UserPortfolioFallbackImpl$$ExternalSyntheticLambda0()), r4.ToggleMessageCompanion);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001f, code lost:
    
        if (r5 != 1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0030, code lost:
    
        if (r5 != 1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0032, code lost:
    
        if (r5 == 2) goto L19;
     */
    @Override // androidx.view.LifecycleEventObserver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onStateChanged(androidx.view.LifecycleOwner r5, androidx.lifecycle.Lifecycle.Event r6) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.session.portfolio.fallback.UserPortfolioFallbackImpl.ToggleMessage
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.session.portfolio.fallback.UserPortfolioFallbackImpl.Messages_gKt = r2
            int r1 = r1 % r0
            r2 = 1
            java.lang.String r3 = ""
            if (r1 != 0) goto L22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
            int[] r5 = br.com.xpinc.mobile.commons.session.portfolio.fallback.UserPortfolioFallbackImpl.WhenMappings.$EnumSwitchMapping$0
            int r6 = r6.ordinal()
            r5 = r5[r6]
            if (r5 == r2) goto L54
            goto L32
        L22:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
            int[] r5 = br.com.xpinc.mobile.commons.session.portfolio.fallback.UserPortfolioFallbackImpl.WhenMappings.$EnumSwitchMapping$0
            int r6 = r6.ordinal()
            r5 = r5[r6]
            if (r5 == r2) goto L54
        L32:
            if (r5 == r0) goto L4c
            int r6 = br.com.xpinc.mobile.commons.session.portfolio.fallback.UserPortfolioFallbackImpl.Messages_gKt
            int r6 = r6 + 117
            int r1 = r6 % 128
            br.com.xpinc.mobile.commons.session.portfolio.fallback.UserPortfolioFallbackImpl.ToggleMessage = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L43
            r6 = 5
            if (r5 != r6) goto L7f
            goto L46
        L43:
            r6 = 3
            if (r5 != r6) goto L7f
        L46:
            io.reactivex.disposables.CompositeDisposable r5 = r4.ToggleMessageCompanion
            r5.ColorUtilsCompanion()
            return
        L4c:
            java.util.Date r5 = new java.util.Date
            r5.<init>()
            r4.ToggleMessage = r5
            return
        L54:
            r4.FlutterError()
            io.reactivex.Completable r5 = r4.ColorUtils()
            io.reactivex.Scheduler r6 = r4.ColorUtils
            io.reactivex.Completable r5 = r5.observeOn(r6)
            io.reactivex.Scheduler r6 = r4.ColorUtilsCompanion
            io.reactivex.Completable r5 = r5.subscribeOn(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r3)
            br.com.xpinc.mobile.commons.session.portfolio.fallback.UserPortfolioFallbackImpl$onStateChanged$1 r6 = new br.com.xpinc.mobile.commons.session.portfolio.fallback.UserPortfolioFallbackImpl$onStateChanged$1
            r6.<init>(r4)
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            br.com.xpinc.mobile.commons.session.portfolio.fallback.UserPortfolioFallbackImpl$$ExternalSyntheticLambda0 r0 = new br.com.xpinc.mobile.commons.session.portfolio.fallback.UserPortfolioFallbackImpl$$ExternalSyntheticLambda0
            r0.<init>()
            io.reactivex.disposables.Disposable r5 = io.reactivex.rxkotlin.SubscribersKt.subscribeBy(r5, r6, r0)
            io.reactivex.disposables.CompositeDisposable r6 = r4.ToggleMessageCompanion
            io.reactivex.rxkotlin.DisposableKt.addTo(r5, r6)
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.session.portfolio.fallback.UserPortfolioFallbackImpl.onStateChanged(androidx.lifecycle.LifecycleOwner, androidx.lifecycle.Lifecycle$Event):void");
    }

    private final void IsEnabledMessageCompanion(Throwable p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 119;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.FlutterError(p0);
            int i3 = 14 / 0;
        } else {
            this.IsEnabledMessageCompanion.FlutterError(p0);
        }
        int i4 = ToggleMessage + 67;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 1;
                int i = ColorUtilsCompanion + 107;
                ColorUtils = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 2;
                int i4 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i5 = ColorUtils + 103;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
        }
    }

    static {
        int i = WakelockPlusApiCodec + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        if (i % 2 != 0) {
            int i2 = 39 / 0;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 89;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }
}
