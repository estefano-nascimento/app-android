package br.com.xpinc.riskgenius.authorize.domain;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.riskgenius.authorize.data.AuthorizeRepository;
import br.com.xpinc.riskgenius.authorize.data.cache.AuthorizeRequestCache;
import br.com.xpinc.riskgenius.authorizefallback.data.AuthorizeFallbackRepository;
import br.com.xpinc.riskgenius.authorizefallback.data.cache.OfflineAuthorizeCache;
import br.com.xpinc.riskgenius.extension.RetryWhenUtilKt;
import br.com.xpinc.riskgenius.resource.exception.RiskGeniusNotAuthorizedRequestException;
import com.google.firebase.crashlytics.internal.metadata.QueueFile;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Maybe;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010H\u0086\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0014\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001aR\u0014\u0010\u0013\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001d"}, d2 = {"Lbr/com/xpinc/riskgenius/authorize/domain/AuthorizeUseCase;", "", "Lbr/com/xpinc/riskgenius/authorize/data/AuthorizeRepository;", "p0", "Lbr/com/xpinc/riskgenius/authorizefallback/data/AuthorizeFallbackRepository;", "p1", "Lbr/com/xpinc/riskgenius/authorize/data/cache/AuthorizeRequestCache;", "p2", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p3", "Lio/reactivex/Scheduler;", "p4", "Lbr/com/xpinc/riskgenius/authorizefallback/data/cache/OfflineAuthorizeCache;", "p5", "<init>", "(Lbr/com/xpinc/riskgenius/authorize/data/AuthorizeRepository;Lbr/com/xpinc/riskgenius/authorizefallback/data/AuthorizeFallbackRepository;Lbr/com/xpinc/riskgenius/authorize/data/cache/AuthorizeRequestCache;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lio/reactivex/Scheduler;Lbr/com/xpinc/riskgenius/authorizefallback/data/cache/OfflineAuthorizeCache;)V", "Lio/reactivex/Completable;", "ColorUtils", "()Lio/reactivex/Completable;", "FlutterError", "IsEnabledMessage", "Lbr/com/xpinc/riskgenius/authorize/data/AuthorizeRepository;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/riskgenius/authorizefallback/data/AuthorizeFallbackRepository;", "ColorUtilsCompanion", "Lbr/com/xpinc/riskgenius/authorize/data/cache/AuthorizeRequestCache;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "ToggleMessageCompanion", "Lio/reactivex/Scheduler;", "Lbr/com/xpinc/riskgenius/authorizefallback/data/cache/OfflineAuthorizeCache;", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AuthorizeUseCase {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IReporter IsEnabledMessage;
    private final AuthorizeRequestCache ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final AuthorizeFallbackRepository ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AuthorizeRepository IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final OfflineAuthorizeCache Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i4;
        int i9 = ~i5;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = ~(i4 | i);
        int i12 = i5 | i11;
        int i13 = (~(i5 | i)) | (~(i7 | i8 | i9)) | i11 | (~(i4 | i5));
        int i14 = i4 + i + i3 + (1272450877 * i2) + ((-51365948) * i6);
        int i15 = i14 * i14;
        int i16 = ((-261444822) * i4) + 922746880 + ((-1437248296) * i) + ((-1175803474) * i10) + (i12 * 587901737) + (587901737 * i13) + ((-849346560) * i3) + ((-1881145344) * i2) + ((-578813952) * i6) + ((-124846080) * i15);
        int i17 = (i4 * 1187242746) + 1002376400 + (i * 1187242392) + (i10 * (-354)) + (i12 * 177) + (i13 * 177) + (i3 * 1187242569) + (i2 * (-1484311963)) + (i6 * 1141305060) + (i15 * 516358144);
        int i18 = i16 + (i17 * i17 * (-861863936));
        return i18 != 1 ? i18 != 2 ? i18 != 3 ? ColorUtils(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr) : FlutterError(objArr);
    }

    public AuthorizeUseCase(AuthorizeRepository authorizeRepository, AuthorizeFallbackRepository authorizeFallbackRepository, AuthorizeRequestCache authorizeRequestCache, IReporter iReporter, Scheduler scheduler, OfflineAuthorizeCache offlineAuthorizeCache) {
        Intrinsics.checkNotNullParameter(authorizeRepository, "");
        Intrinsics.checkNotNullParameter(authorizeFallbackRepository, "");
        Intrinsics.checkNotNullParameter(authorizeRequestCache, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(offlineAuthorizeCache, "");
        this.IsEnabledMessageCompanion = authorizeRepository;
        this.ColorUtils = authorizeFallbackRepository;
        this.ColorUtilsCompanion = authorizeRequestCache;
        this.IsEnabledMessage = iReporter;
        this.FlutterError = scheduler;
        this.Messages_gKt = offlineAuthorizeCache;
    }

    private static final Boolean ColorUtils(AuthorizeUseCase authorizeUseCase) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(authorizeUseCase, "");
            return Boolean.valueOf(authorizeUseCase.ColorUtilsCompanion.ColorUtils());
        }
        Intrinsics.checkNotNullParameter(authorizeUseCase, "");
        Boolean.valueOf(authorizeUseCase.ColorUtilsCompanion.ColorUtils());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final boolean ColorUtils(Boolean bool) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bool, "");
        boolean zBooleanValue = bool.booleanValue();
        int i4 = Messages_gKt + 13;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    private static final boolean ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 119;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return ((Boolean) function1.invoke(obj)).booleanValue();
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ((Boolean) function1.invoke(obj)).booleanValue();
        throw null;
    }

    private static final Boolean WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 9;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Boolean) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Boolean IsEnabledMessageCompanion(AuthorizeUseCase authorizeUseCase, Boolean bool) {
        boolean zIsEmpty;
        int i = 2 % 2;
        int i2 = Messages_gKt + 21;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(authorizeUseCase, "");
            Intrinsics.checkNotNullParameter(bool, "");
            zIsEmpty = authorizeUseCase.ColorUtilsCompanion.IsEnabledMessageCompanion().isEmpty();
        } else {
            Intrinsics.checkNotNullParameter(authorizeUseCase, "");
            Intrinsics.checkNotNullParameter(bool, "");
            zIsEmpty = !authorizeUseCase.ColorUtilsCompanion.IsEnabledMessageCompanion().isEmpty();
        }
        return Boolean.valueOf(zIsEmpty);
    }

    private static final CompletableSource WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 33;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (CompletableSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        CompletableSource completableSource = (CompletableSource) function1.invoke(obj);
        int i3 = 91 / 0;
        return completableSource;
    }

    private static final CompletableSource FlutterError(AuthorizeUseCase authorizeUseCase, Boolean bool) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 119;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(authorizeUseCase, "");
            Intrinsics.checkNotNullParameter(bool, "");
            bool.booleanValue();
            throw null;
        }
        Intrinsics.checkNotNullParameter(authorizeUseCase, "");
        Intrinsics.checkNotNullParameter(bool, "");
        if (!bool.booleanValue()) {
            return authorizeUseCase.FlutterError();
        }
        Completable completableIsEnabledMessage = authorizeUseCase.IsEnabledMessageCompanion.IsEnabledMessage(authorizeUseCase.ColorUtilsCompanion.IsEnabledMessageCompanion());
        int i3 = Messages_gKt + 43;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return completableIsEnabledMessage;
    }

    private static final CompletableSource ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 71;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (CompletableSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        CompletableSource completableSource = (CompletableSource) function1.invoke(obj);
        int i3 = 45 / 0;
        return completableSource;
    }

    public final Completable ColorUtils() {
        int i = 2 % 2;
        Single singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.riskgenius.authorize.domain.AuthorizeUseCase$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 65;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                AuthorizeUseCase authorizeUseCase = this.IsEnabledMessage;
                if (i4 != 0) {
                    return AuthorizeUseCase.ColorUtilsCompanion(authorizeUseCase);
                }
                AuthorizeUseCase.ColorUtilsCompanion(authorizeUseCase);
                throw null;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.riskgenius.authorize.domain.AuthorizeUseCase$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 91;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolValueOf = Boolean.valueOf(AuthorizeUseCase.IsEnabledMessage((Boolean) obj));
                int i5 = IsEnabledMessageCompanion + 93;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return boolValueOf;
            }
        };
        Maybe maybeFilter = singleFromCallable.filter(new Predicate() { // from class: br.com.xpinc.riskgenius.authorize.domain.AuthorizeUseCase$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 41;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                boolean zColorUtils = AuthorizeUseCase.ColorUtils(function1, obj);
                int i5 = ColorUtils + 21;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return zColorUtils;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.riskgenius.authorize.domain.AuthorizeUseCase$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 105;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolIsEnabledMessage = AuthorizeUseCase.IsEnabledMessage(this.IsEnabledMessage, (Boolean) obj);
                int i5 = IsEnabledMessageCompanion + 67;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return boolIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Maybe map = maybeFilter.map(new Function() { // from class: br.com.xpinc.riskgenius.authorize.domain.AuthorizeUseCase$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 51;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolIsEnabledMessage = AuthorizeUseCase.IsEnabledMessage(function12, obj);
                int i5 = IsEnabledMessage + 51;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 98 / 0;
                }
                return boolIsEnabledMessage;
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.riskgenius.authorize.domain.AuthorizeUseCase$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 113;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                CompletableSource completableSource = (CompletableSource) AuthorizeUseCase.IsEnabledMessageCompanion(375544322, QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), -375544319, new Object[]{this.IsEnabledMessage, (Boolean) obj}, QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion());
                int i5 = ColorUtils + 7;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return completableSource;
            }
        };
        Completable completableFlatMapCompletable = map.flatMapCompletable(new Function() { // from class: br.com.xpinc.riskgenius.authorize.domain.AuthorizeUseCase$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 123;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    return (CompletableSource) AuthorizeUseCase.IsEnabledMessageCompanion(1033943682, QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), -1033943682, new Object[]{function13, obj}, QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion());
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "");
        Completable completableColorUtils = RetryWhenUtilKt.ColorUtils(completableFlatMapCompletable, this.FlutterError);
        final Function1 function14 = new Function1() { // from class: br.com.xpinc.riskgenius.authorize.domain.AuthorizeUseCase$$ExternalSyntheticLambda8
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 83;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                CompletableSource completableSourceColorUtils = AuthorizeUseCase.ColorUtils(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i5 = ColorUtilsCompanion + 93;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return completableSourceColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Completable completableOnErrorResumeNext = completableColorUtils.onErrorResumeNext(new Function() { // from class: br.com.xpinc.riskgenius.authorize.domain.AuthorizeUseCase$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 13;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                CompletableSource completableSourceColorUtilsCompanion = AuthorizeUseCase.ColorUtilsCompanion(function14, obj);
                int i5 = ColorUtils + 119;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 83 / 0;
                }
                return completableSourceColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableOnErrorResumeNext, "");
        int i2 = ToggleMessage + 117;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return completableOnErrorResumeNext;
    }

    private static final CompletableSource FlutterError(AuthorizeUseCase authorizeUseCase, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 75;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(authorizeUseCase, "");
            Intrinsics.checkNotNullParameter(th, "");
            authorizeUseCase.IsEnabledMessage.FlutterError(th);
            boolean z = th instanceof RiskGeniusNotAuthorizedRequestException;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(authorizeUseCase, "");
        Intrinsics.checkNotNullParameter(th, "");
        authorizeUseCase.IsEnabledMessage.FlutterError(th);
        if (!(th instanceof RiskGeniusNotAuthorizedRequestException)) {
            return authorizeUseCase.FlutterError();
        }
        Completable completableError = Completable.error(th);
        int i3 = Messages_gKt + 53;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return completableError;
        }
        throw null;
    }

    private final Completable FlutterError() {
        int i = 2 % 2;
        Completable completableColorUtils = RetryWhenUtilKt.ColorUtils(this.ColorUtils.IsEnabledMessageCompanion(this.Messages_gKt.ColorUtils()), this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.riskgenius.authorize.domain.AuthorizeUseCase$$ExternalSyntheticLambda10
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 29;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                boolean zIsEnabledMessageCompanion = AuthorizeUseCase.IsEnabledMessageCompanion(this.ColorUtils, (Throwable) obj);
                if (i4 == 0) {
                    return Boolean.valueOf(zIsEnabledMessageCompanion);
                }
                Boolean.valueOf(zIsEnabledMessageCompanion);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Completable completableOnErrorComplete = completableColorUtils.onErrorComplete(new Predicate() { // from class: br.com.xpinc.riskgenius.authorize.domain.AuthorizeUseCase$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 19;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                boolean zIsEnabledMessageCompanion = AuthorizeUseCase.IsEnabledMessageCompanion(function1, obj);
                if (i4 != 0) {
                    int i5 = 73 / 0;
                }
                return zIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableOnErrorComplete, "");
        int i2 = ToggleMessage + 97;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return completableOnErrorComplete;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 87;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = ToggleMessage + 101;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return Boolean.valueOf(zBooleanValue);
        }
        int i5 = 65 / 0;
        return Boolean.valueOf(zBooleanValue);
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        AuthorizeUseCase authorizeUseCase = (AuthorizeUseCase) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 85;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(authorizeUseCase, "");
            Intrinsics.checkNotNullParameter(th, "");
            authorizeUseCase.IsEnabledMessage.FlutterError(th);
        } else {
            Intrinsics.checkNotNullParameter(authorizeUseCase, "");
            Intrinsics.checkNotNullParameter(th, "");
            authorizeUseCase.IsEnabledMessage.FlutterError(th);
        }
        return Boolean.valueOf(!(th instanceof RiskGeniusNotAuthorizedRequestException));
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        AuthorizeUseCase authorizeUseCase = (AuthorizeUseCase) objArr[0];
        Boolean bool = (Boolean) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 73;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(authorizeUseCase, bool);
            throw null;
        }
        CompletableSource completableSourceFlutterError = FlutterError(authorizeUseCase, bool);
        int i3 = Messages_gKt + 87;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return completableSourceFlutterError;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceWakelockPlusApiCompanion = WakelockPlusApiCompanion(function1, obj);
        int i4 = ToggleMessage + 41;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return completableSourceWakelockPlusApiCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final boolean ColorUtilsCompanion(AuthorizeUseCase authorizeUseCase, Throwable th) {
        return ((Boolean) IsEnabledMessageCompanion(-2090492135, QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 2090492137, new Object[]{authorizeUseCase, th}, QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion())).booleanValue();
    }

    private static final boolean Messages_gKt(Function1 function1, Object obj) {
        return ((Boolean) IsEnabledMessageCompanion(-269783425, QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 269783426, new Object[]{function1, obj}, QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion())).booleanValue();
    }

    public static /* synthetic */ CompletableSource ColorUtilsCompanion(AuthorizeUseCase authorizeUseCase, Boolean bool) {
        return (CompletableSource) IsEnabledMessageCompanion(375544322, QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), -375544319, new Object[]{authorizeUseCase, bool}, QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion());
    }

    public static /* synthetic */ boolean ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 91;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ToggleMessageCompanion(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        boolean zToggleMessageCompanion = ToggleMessageCompanion(function1, obj);
        int i3 = Messages_gKt + 37;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return zToggleMessageCompanion;
    }

    public static /* synthetic */ boolean IsEnabledMessageCompanion(AuthorizeUseCase authorizeUseCase, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            int iColorUtilsCompanion = QueueFile.ElementInputStream.ColorUtilsCompanion();
            ((Boolean) IsEnabledMessageCompanion(-2090492135, QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 2090492137, new Object[]{authorizeUseCase, th}, iColorUtilsCompanion, QueueFile.ElementInputStream.ColorUtilsCompanion())).booleanValue();
            throw null;
        }
        int iColorUtilsCompanion2 = QueueFile.ElementInputStream.ColorUtilsCompanion();
        boolean zBooleanValue = ((Boolean) IsEnabledMessageCompanion(-2090492135, QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 2090492137, new Object[]{authorizeUseCase, th}, iColorUtilsCompanion2, QueueFile.ElementInputStream.ColorUtilsCompanion())).booleanValue();
        int i3 = Messages_gKt + 25;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return zBooleanValue;
    }

    public static /* synthetic */ Boolean IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        ToggleMessage = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            WakelockPlusApi(function1, obj);
            obj2.hashCode();
            throw null;
        }
        Boolean boolWakelockPlusApi = WakelockPlusApi(function1, obj);
        int i3 = Messages_gKt + 85;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return boolWakelockPlusApi;
        }
        throw null;
    }

    public static /* synthetic */ boolean IsEnabledMessage(Boolean bool) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtils = ColorUtils(bool);
        if (i3 == 0) {
            int i4 = 8 / 0;
        }
        int i5 = ToggleMessage + 85;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return zColorUtils;
    }

    public static /* synthetic */ CompletableSource FlutterError(Function1 function1, Object obj) {
        return (CompletableSource) IsEnabledMessageCompanion(1033943682, QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), -1033943682, new Object[]{function1, obj}, QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion());
    }

    public static /* synthetic */ CompletableSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceToggleMessage = ToggleMessage(function1, obj);
        int i4 = ToggleMessage + 61;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 73 / 0;
        }
        return completableSourceToggleMessage;
    }

    public static /* synthetic */ CompletableSource ColorUtils(AuthorizeUseCase authorizeUseCase, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(authorizeUseCase, th);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        CompletableSource completableSourceFlutterError = FlutterError(authorizeUseCase, th);
        int i3 = ToggleMessage + 63;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return completableSourceFlutterError;
    }

    public static /* synthetic */ Boolean ColorUtilsCompanion(AuthorizeUseCase authorizeUseCase) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 55;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtils = ColorUtils(authorizeUseCase);
        int i4 = Messages_gKt + 103;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return boolColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ Boolean IsEnabledMessage(AuthorizeUseCase authorizeUseCase, Boolean bool) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 91;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(authorizeUseCase, bool);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Boolean boolIsEnabledMessageCompanion = IsEnabledMessageCompanion(authorizeUseCase, bool);
        int i3 = ToggleMessage + 81;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return boolIsEnabledMessageCompanion;
    }

    public static /* synthetic */ boolean IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = QueueFile.ElementInputStream.ColorUtilsCompanion();
        boolean zBooleanValue = ((Boolean) IsEnabledMessageCompanion(-269783425, QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 269783426, new Object[]{function1, obj}, iColorUtilsCompanion, QueueFile.ElementInputStream.ColorUtilsCompanion())).booleanValue();
        int i4 = Messages_gKt + 87;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }
}
