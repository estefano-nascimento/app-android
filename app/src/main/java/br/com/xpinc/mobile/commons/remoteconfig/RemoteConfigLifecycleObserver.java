package br.com.xpinc.mobile.commons.remoteconfig;

import androidx.view.Lifecycle;
import androidx.view.LifecycleObserver;
import androidx.view.OnLifecycleEvent;
import br.com.xp.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.remoteconfig.data.RemoteConfigCache;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.rx.CompletableTaskKt;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Completable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.time.Duration;
import kotlin.time.TimeSource;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017"}, d2 = {"Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfigLifecycleObserver;", "Landroidx/lifecycle/LifecycleObserver;", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p0", "Lbr/com/xpinc/mobile/commons/remoteconfig/data/RemoteConfigCache;", "p1", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p2", "<init>", "(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;Lbr/com/xpinc/mobile/commons/remoteconfig/data/RemoteConfigCache;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "", "onAppCreate", "()V", "onAppDestroy", "IsEnabledMessageCompanion", "IsEnabledMessage", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "FlutterError", "ColorUtils", "Lbr/com/xpinc/mobile/commons/remoteconfig/data/RemoteConfigCache;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lio/reactivex/disposables/Disposable;", "Lio/reactivex/disposables/Disposable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RemoteConfigLifecycleObserver implements LifecycleObserver {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final RemoteConfigCache IsEnabledMessageCompanion;
    private final IReporter ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private Disposable IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FirebaseRemoteConfig FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Disposable ColorUtils;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i3;
        int i9 = ~(i7 | i8);
        int i10 = ~(i2 | i3);
        int i11 = i9 | i10 | (~(i2 | i));
        int i12 = i8 | i2;
        int i13 = (~((~i) | i2)) | i10;
        int i14 = i2 + i3 + i6 + (111814883 * i4) + (1975835455 * i5);
        int i15 = i14 * i14;
        int i16 = (((-1960851331) * i2) - 1583611904) + (47848387 * i3) + (i11 * (-2101222338)) + ((-92522620) * i12) + ((-2101222338) * i13) + ((-2053373952) * i6) + ((-648806400) * i4) + (1432616960 * i5) + (442957824 * i15);
        int i17 = ((i2 * 961080817) - 60187382) + (i3 * 961079119) + (i11 * 566) + (i12 * (-1132)) + (i13 * 566) + (i6 * 961079685) + (i4 * 1618335983) + (i5 * 193609403) + (i15 * 1988296704);
        int i18 = i16 + (i17 * i17 * 176226304);
        return i18 != 1 ? i18 != 2 ? IsEnabledMessage(objArr) : ColorUtils(objArr) : ColorUtilsCompanion(objArr);
    }

    @Inject
    public RemoteConfigLifecycleObserver(FirebaseRemoteConfig firebaseRemoteConfig, RemoteConfigCache remoteConfigCache, IReporter iReporter) {
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        Intrinsics.checkNotNullParameter(remoteConfigCache, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.FlutterError = firebaseRemoteConfig;
        this.IsEnabledMessageCompanion = remoteConfigCache;
        this.ColorUtilsCompanion = iReporter;
    }

    public static final /* synthetic */ FirebaseRemoteConfig ColorUtilsCompanion(RemoteConfigLifecycleObserver remoteConfigLifecycleObserver) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 23;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        FirebaseRemoteConfig firebaseRemoteConfig = remoteConfigLifecycleObserver.FlutterError;
        int i5 = i2 + 23;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return firebaseRemoteConfig;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        WakelockPlusApi = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ToggleMessageCompanion + 71;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static final Unit ColorUtils(RemoteConfigLifecycleObserver remoteConfigLifecycleObserver, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(remoteConfigLifecycleObserver, "");
        remoteConfigLifecycleObserver.ColorUtilsCompanion.FlutterError("set_defaults_async", "Error while setting default remote config values");
        IReporter iReporter = remoteConfigLifecycleObserver.ColorUtilsCompanion;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 51;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 15 / 0;
        }
        return unit;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 107;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(Ref.LongRef longRef, TimeSource.Monotonic monotonic) {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 7;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(longRef, "");
            Intrinsics.checkNotNullParameter(monotonic, "");
            longRef.element = monotonic.m3357markNowz9LOYto();
            unit = Unit.INSTANCE;
            int i3 = 19 / 0;
        } else {
            Intrinsics.checkNotNullParameter(longRef, "");
            Intrinsics.checkNotNullParameter(monotonic, "");
            longRef.element = monotonic.m3357markNowz9LOYto();
            unit = Unit.INSTANCE;
        }
        int i4 = ToggleMessageCompanion + 27;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final boolean ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = WakelockPlusApi + 83;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    private static final boolean IsEnabledMessage(RemoteConfigLifecycleObserver remoteConfigLifecycleObserver, Throwable th) {
        boolean z;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 113;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(remoteConfigLifecycleObserver, "");
            Intrinsics.checkNotNullParameter(th, "");
            remoteConfigLifecycleObserver.ColorUtilsCompanion.FlutterError("fetch_and_activate", "Error while loading remote config");
            remoteConfigLifecycleObserver.ColorUtilsCompanion.FlutterError(th);
            z = false;
        } else {
            Intrinsics.checkNotNullParameter(remoteConfigLifecycleObserver, "");
            Intrinsics.checkNotNullParameter(th, "");
            remoteConfigLifecycleObserver.ColorUtilsCompanion.FlutterError("fetch_and_activate", "Error while loading remote config");
            remoteConfigLifecycleObserver.ColorUtilsCompanion.FlutterError(th);
            z = true;
        }
        int i3 = WakelockPlusApi + 63;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void FlutterError(Ref.LongRef longRef, TimeSource.Monotonic monotonic, Ref.LongRef longRef2, RemoteConfigLifecycleObserver remoteConfigLifecycleObserver) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 91;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(longRef, "");
        Intrinsics.checkNotNullParameter(monotonic, "");
        Intrinsics.checkNotNullParameter(longRef2, "");
        Intrinsics.checkNotNullParameter(remoteConfigLifecycleObserver, "");
        longRef.element = Duration.m3236getInWholeMillisecondsimpl(TimeSource.Monotonic.ValueTimeMark.m3368minus6eNON_k(monotonic.m3357markNowz9LOYto(), longRef2.element));
        remoteConfigLifecycleObserver.IsEnabledMessageCompanion.FlutterError((int) longRef.element);
        IsEnabledMessage(SafeObserver.ColorUtils(), 269560666, -269560665, new Object[]{remoteConfigLifecycleObserver}, SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), SafeObserver.ColorUtils());
        int i4 = ToggleMessageCompanion + 7;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onAppCreate() {
        int i = 2 % 2;
        final TimeSource.Monotonic monotonic = TimeSource.Monotonic.INSTANCE;
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = monotonic.m3357markNowz9LOYto();
        final Ref.LongRef longRef2 = new Ref.LongRef();
        Task<Void> defaultsAsync = this.FlutterError.setDefaultsAsync(MapsKt.mapOf(new Pair("should_go_to_splash_after_flutter_restore", Boolean.TRUE)));
        Intrinsics.checkNotNullExpressionValue(defaultsAsync, "");
        Completable completableSubscribeOn = CompletableTaskKt.ColorUtilsCompanion(defaultsAsync).subscribeOn(Schedulers.ColorUtilsCompanion());
        Action action = new Action() { // from class: br.com.xpinc.mobile.commons.remoteconfig.RemoteConfigLifecycleObserver$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 87;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    RemoteConfigLifecycleObserver.IsEnabledMessage(SafeObserver.ColorUtils(), 1185976542, -1185976542, new Object[0], SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), SafeObserver.ColorUtils());
                    throw null;
                }
                RemoteConfigLifecycleObserver.IsEnabledMessage(SafeObserver.ColorUtils(), 1185976542, -1185976542, new Object[0], SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), SafeObserver.ColorUtils());
                int i4 = IsEnabledMessageCompanion + 77;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.remoteconfig.RemoteConfigLifecycleObserver$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 81;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = RemoteConfigLifecycleObserver.FlutterError(this.ColorUtils, (Throwable) obj);
                int i5 = IsEnabledMessageCompanion + 55;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        };
        this.ColorUtils = completableSubscribeOn.subscribe(action, new Consumer() { // from class: br.com.xpinc.mobile.commons.remoteconfig.RemoteConfigLifecycleObserver$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 113;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                RemoteConfigLifecycleObserver.ColorUtils(function1, obj);
                int i5 = FlutterError + 27;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Task<Boolean> taskFetchAndActivate = this.FlutterError.fetchAndActivate();
        Intrinsics.checkNotNullExpressionValue(taskFetchAndActivate, "");
        Completable completableColorUtilsCompanion = CompletableTaskKt.ColorUtilsCompanion(taskFetchAndActivate);
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.mobile.commons.remoteconfig.RemoteConfigLifecycleObserver$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 47;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = RemoteConfigLifecycleObserver.ColorUtils(longRef, monotonic);
                int i5 = FlutterError + 17;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 63 / 0;
                }
                return unitColorUtils;
            }
        };
        Completable completableDoOnSubscribe = completableColorUtilsCompanion.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.mobile.commons.remoteconfig.RemoteConfigLifecycleObserver$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 39;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                RemoteConfigLifecycleObserver.IsEnabledMessageCompanion(function12, obj);
                if (i4 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.mobile.commons.remoteconfig.RemoteConfigLifecycleObserver$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 5;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolValueOf = Boolean.valueOf(RemoteConfigLifecycleObserver.IsEnabledMessageCompanion(this.FlutterError, (Throwable) obj));
                int i5 = ColorUtilsCompanion + 75;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return boolValueOf;
            }
        };
        this.IsEnabledMessage = completableDoOnSubscribe.onErrorComplete(new Predicate() { // from class: br.com.xpinc.mobile.commons.remoteconfig.RemoteConfigLifecycleObserver$$ExternalSyntheticLambda6
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 91;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    RemoteConfigLifecycleObserver.ColorUtilsCompanion(function13, obj);
                    obj2.hashCode();
                    throw null;
                }
                boolean zColorUtilsCompanion = RemoteConfigLifecycleObserver.ColorUtilsCompanion(function13, obj);
                int i4 = IsEnabledMessage + 11;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return zColorUtilsCompanion;
                }
                throw null;
            }
        }).doOnComplete(new Action() { // from class: br.com.xpinc.mobile.commons.remoteconfig.RemoteConfigLifecycleObserver$$ExternalSyntheticLambda7
            private static int IsEnabledMessageCompanion = 0;
            private static int Messages_gKt = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 73;
                Messages_gKt = i3 % 128;
                if (i3 % 2 == 0) {
                    RemoteConfigLifecycleObserver.IsEnabledMessageCompanion(longRef2, monotonic, longRef, this);
                    throw null;
                }
                RemoteConfigLifecycleObserver.IsEnabledMessageCompanion(longRef2, monotonic, longRef, this);
                int i4 = IsEnabledMessageCompanion + 103;
                Messages_gKt = i4 % 128;
                int i5 = i4 % 2;
            }
        }).subscribe();
        int i2 = WakelockPlusApi + 43;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onAppDestroy() {
        int i = 2 % 2;
        Disposable disposable = this.IsEnabledMessage;
        Object obj = null;
        if (disposable != null) {
            int i2 = ToggleMessageCompanion + 119;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 == 0) {
                disposable.dispose();
                obj.hashCode();
                throw null;
            }
            disposable.dispose();
        }
        Disposable disposable2 = this.ColorUtils;
        if (disposable2 != null) {
            int i3 = ToggleMessageCompanion + 61;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            disposable2.dispose();
        }
        this.IsEnabledMessage = null;
        this.ColorUtils = null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        RemoteConfigLifecycleObserver remoteConfigLifecycleObserver = (RemoteConfigLifecycleObserver) objArr[0];
        int i = 2 % 2;
        remoteConfigLifecycleObserver.FlutterError.addOnConfigUpdateListener(new RemoteConfigLifecycleObserver$listenRealtimeUpdates$1(remoteConfigLifecycleObserver));
        int i2 = WakelockPlusApi + 79;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        IsEnabledMessage(SafeObserver.ColorUtils(), 1306143520, -1306143518, new Object[]{function1, obj}, SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), SafeObserver.ColorUtils());
    }

    private final void IsEnabledMessageCompanion() {
        IsEnabledMessage(SafeObserver.ColorUtils(), 269560666, -269560665, new Object[]{this}, SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), SafeObserver.ColorUtils());
    }

    public static /* synthetic */ Unit FlutterError(RemoteConfigLifecycleObserver remoteConfigLifecycleObserver, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 51;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(remoteConfigLifecycleObserver, th);
        int i4 = WakelockPlusApi + 35;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ boolean ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 27;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            ToggleMessageCompanion(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        boolean zToggleMessageCompanion = ToggleMessageCompanion(function1, obj);
        int i3 = ToggleMessageCompanion + 113;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return zToggleMessageCompanion;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 17;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        int i4 = ToggleMessageCompanion + 101;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(Ref.LongRef longRef, TimeSource.Monotonic monotonic) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 93;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(longRef, monotonic);
        int i4 = ToggleMessageCompanion + 5;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Ref.LongRef longRef, TimeSource.Monotonic monotonic, Ref.LongRef longRef2, RemoteConfigLifecycleObserver remoteConfigLifecycleObserver) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 99;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(longRef, monotonic, longRef2, remoteConfigLifecycleObserver);
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApi + 73;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 83;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(SafeObserver.ColorUtils(), 1306143520, -1306143518, new Object[]{function1, obj}, SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), SafeObserver.ColorUtils());
        int i4 = WakelockPlusApi + 11;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ boolean IsEnabledMessageCompanion(RemoteConfigLifecycleObserver remoteConfigLifecycleObserver, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 21;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessage(remoteConfigLifecycleObserver, th);
            obj.hashCode();
            throw null;
        }
        boolean zIsEnabledMessage = IsEnabledMessage(remoteConfigLifecycleObserver, th);
        int i3 = ToggleMessageCompanion + 99;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            return zIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }
}
