package br.com.xpinc.finance.digitalaccount.home.data.repository;

import br.com.xpinc.finance.digitalaccount.home.data.model.PortabilityWidgetInfoWrapper;
import br.com.xpinc.finance.digitalaccount.service.IDigitalAccountRequestHandler;
import br.com.xpinc.finance.digitalaccount.service.model.DigitalAccountDataResponse;
import br.com.xpinc.finance.digitalaccount.service.model.LastTransactionsResponse;
import br.com.xpinc.finance.digitalaccount.service.model.OverdraftResponse;
import br.com.xpinc.finance.digitalaccount.service.model.PortabilityWidgetDataResponse;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.mobile.commons.firestore.IFirestore;
import br.com.xpinc.mobile.commons.session.balanceprovider.IBalanceProvider;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.AccountBalanceResult;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.FutureEntriesBalanceResult;
import br.com.xpinc.stock.R;
import com.dynatrace.android.agent.Global;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\u0018\u0000 $2\u00020\u0001:\u0001$B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\r\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f*\b\u0012\u0004\u0012\u00020\f0\u000b0\u000b0\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u00192\u0006\u0010\u0003\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\nH\u0016¢\u0006\u0004\b\u001d\u0010\u000eJ\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001e0\nH\u0016¢\u0006\u0004\b\u001a\u0010\u000eJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\nH\u0016¢\u0006\u0004\b \u0010\u000eR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010!R\u0014\u0010 \u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\"R\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010#"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/data/repository/DigitalAccountHomeRepository;", "Lbr/com/xpinc/finance/digitalaccount/home/data/repository/IDigitalAccountHomeRepository;", "Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;", "p0", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/IBalanceProvider;", "p1", "Lbr/com/xpinc/mobile/commons/firestore/IFirestore;", "p2", "<init>", "(Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;Lbr/com/xpinc/mobile/commons/session/balanceprovider/IBalanceProvider;Lbr/com/xpinc/mobile/commons/firestore/IFirestore;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/digitalaccount/service/model/DigitalAccountDataResponse;", "IsEnabledMessage", "()Lio/reactivex/Single;", "Lio/reactivex/Observable;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalanceResult;", "Messages_gKt", "()Lio/reactivex/Observable;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/FutureEntriesBalanceResult;", "WakelockPlusApi", "Lio/reactivex/Completable;", "ColorUtils", "()Lio/reactivex/Completable;", "", "Lio/reactivex/Flowable;", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Flowable;", "Lbr/com/xpinc/finance/digitalaccount/service/model/LastTransactionsResponse;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/digitalaccount/service/model/OverdraftResponse;", "", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/IBalanceProvider;", "Lbr/com/xpinc/mobile/commons/firestore/IFirestore;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountHomeRepository implements IDigitalAccountHomeRepository {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private final IFirestore ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IBalanceProvider IsEnabledMessageCompanion;
    private final IDigitalAccountRequestHandler IsEnabledMessage;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i4;
        int i9 = (~i3) | i8;
        int i10 = ~(i3 | i8);
        int i11 = i4 + i2 + i + ((-714989572) * i6) + (1142003473 * i5);
        int i12 = i11 * i11;
        int i13 = (((-190873766) * i4) - 1983905792) + (1136689320 * i2) + (i7 * (-1483702105)) + (1483702105 * i9) + ((-1483702105) * i10) + ((-1674575872) * i) + ((-1891631104) * i6) + ((-1355808768) * i5) + ((-1882259456) * i12);
        int i14 = (i4 * (-1158907614)) + 1427560840 + (i2 * (-1158905656)) + (i7 * 979) + (i9 * (-979)) + (i10 * 979) + (i * (-1158906635)) + (i6 * 1387703340) + (i5 * 1202573125) + (i12 * (-451215360));
        int i15 = i13 + (i14 * i14 * (-310837248));
        if (i15 == 1) {
            return ColorUtilsCompanion(objArr);
        }
        if (i15 == 2) {
            return IsEnabledMessage(objArr);
        }
        if (i15 == 3) {
            return ColorUtils(objArr);
        }
        if (i15 != 4) {
            return i15 != 5 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
        }
        DigitalAccountHomeRepository digitalAccountHomeRepository = (DigitalAccountHomeRepository) objArr[0];
        int i16 = 2 % 2;
        int i17 = ColorUtils + 11;
        IsEnabledMessageCompanion = i17 % 128;
        int i18 = i17 % 2;
        Completable completableIsEnabledMessageCompanion = digitalAccountHomeRepository.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        int i19 = ColorUtils + 103;
        IsEnabledMessageCompanion = i19 % 128;
        int i20 = i19 % 2;
        return completableIsEnabledMessageCompanion;
    }

    @Inject
    public DigitalAccountHomeRepository(IDigitalAccountRequestHandler iDigitalAccountRequestHandler, IBalanceProvider iBalanceProvider, IFirestore iFirestore) {
        Intrinsics.checkNotNullParameter(iDigitalAccountRequestHandler, "");
        Intrinsics.checkNotNullParameter(iBalanceProvider, "");
        Intrinsics.checkNotNullParameter(iFirestore, "");
        this.IsEnabledMessage = iDigitalAccountRequestHandler;
        this.IsEnabledMessageCompanion = iBalanceProvider;
        this.ColorUtilsCompanion = iFirestore;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/data/repository/DigitalAccountHomeRepository$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final PortabilityWidgetInfoWrapper ColorUtilsCompanion(PortabilityWidgetDataResponse portabilityWidgetDataResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(portabilityWidgetDataResponse, "");
        PortabilityWidgetInfoWrapper portabilityWidgetInfoWrapper = new PortabilityWidgetInfoWrapper(true, portabilityWidgetDataResponse);
        int i2 = ColorUtils + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return portabilityWidgetInfoWrapper;
    }

    private static final PortabilityWidgetInfoWrapper ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        PortabilityWidgetInfoWrapper portabilityWidgetInfoWrapper = (PortabilityWidgetInfoWrapper) function1.invoke(obj);
        int i4 = ColorUtils + 9;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return portabilityWidgetInfoWrapper;
    }

    private static final PortabilityWidgetInfoWrapper IsEnabledMessageCompanion(Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        PortabilityWidgetInfoWrapper portabilityWidgetInfoWrapper = new PortabilityWidgetInfoWrapper(false, null);
        int i2 = ColorUtils + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return portabilityWidgetInfoWrapper;
    }

    private static final XPDigitalAccountBody ColorUtilsCompanion(Function2 function2, Object obj, Object obj2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function2, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Intrinsics.checkNotNullParameter(obj2, "");
            return (XPDigitalAccountBody) function2.invoke(obj, obj2);
        }
        Intrinsics.checkNotNullParameter(function2, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Intrinsics.checkNotNullParameter(obj2, "");
        Object obj3 = null;
        obj3.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.data.repository.IDigitalAccountHomeRepository
    public final Single<XPDigitalAccountBody<DigitalAccountDataResponse>> IsEnabledMessage() {
        int i = 2 % 2;
        Single<XPDigitalAccountBody<DigitalAccountDataResponse>> singleColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion();
        Single<PortabilityWidgetDataResponse> singleToggleMessageCompanion = this.IsEnabledMessage.ToggleMessageCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.data.repository.DigitalAccountHomeRepository$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 105;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                PortabilityWidgetInfoWrapper portabilityWidgetInfoWrapperIsEnabledMessageCompanion = DigitalAccountHomeRepository.IsEnabledMessageCompanion((PortabilityWidgetDataResponse) obj);
                int i5 = IsEnabledMessageCompanion + 31;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return portabilityWidgetInfoWrapperIsEnabledMessageCompanion;
            }
        };
        Single singleOnErrorReturn = singleToggleMessageCompanion.map(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.data.repository.DigitalAccountHomeRepository$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 7;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    DigitalAccountHomeRepository.ColorUtilsCompanion(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                PortabilityWidgetInfoWrapper portabilityWidgetInfoWrapperColorUtilsCompanion = DigitalAccountHomeRepository.ColorUtilsCompanion(function1, obj);
                int i4 = ColorUtilsCompanion + 49;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return portabilityWidgetInfoWrapperColorUtilsCompanion;
            }
        }).onErrorReturn(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.data.repository.DigitalAccountHomeRepository$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 111;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                PortabilityWidgetInfoWrapper portabilityWidgetInfoWrapperColorUtilsCompanion = DigitalAccountHomeRepository.ColorUtilsCompanion((Throwable) obj);
                int i5 = FlutterError + 103;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return portabilityWidgetInfoWrapperColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function2 function2 = new Function2() { // from class: br.com.xpinc.finance.digitalaccount.home.data.repository.DigitalAccountHomeRepository$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 67;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                int iColorUtils = R.drawable.ColorUtils();
                XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) DigitalAccountHomeRepository.IsEnabledMessage(R.drawable.ColorUtils(), -1806454013, iColorUtils, new Object[]{(XPDigitalAccountBody) obj, (PortabilityWidgetInfoWrapper) obj2}, 1806454013, R.drawable.ColorUtils(), R.drawable.ColorUtils());
                int i5 = FlutterError + 31;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return xPDigitalAccountBody;
                }
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
        };
        Single<XPDigitalAccountBody<DigitalAccountDataResponse>> singleZip = Single.zip(singleColorUtilsCompanion, singleOnErrorReturn, new BiFunction() { // from class: br.com.xpinc.finance.digitalaccount.home.data.repository.DigitalAccountHomeRepository$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 57;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Function2 function22 = function2;
                if (i4 != 0) {
                    return DigitalAccountHomeRepository.IsEnabledMessageCompanion(function22, obj, obj2);
                }
                DigitalAccountHomeRepository.IsEnabledMessageCompanion(function22, obj, obj2);
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleZip, "");
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return singleZip;
    }

    private static final XPDigitalAccountBody ColorUtils(XPDigitalAccountBody xPDigitalAccountBody, PortabilityWidgetInfoWrapper portabilityWidgetInfoWrapper) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
        Intrinsics.checkNotNullParameter(portabilityWidgetInfoWrapper, "");
        XPDigitalAccountBody xPDigitalAccountBodyCopy$default = XPDigitalAccountBody.copy$default(xPDigitalAccountBody, null, false, null, DigitalAccountDataResponse.copy$default((DigitalAccountDataResponse) xPDigitalAccountBody.getResult(), null, null, null, false, null, false, null, null, null, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, portabilityWidgetInfoWrapper.getData(), 4095, null), 7, null);
        int i4 = IsEnabledMessageCompanion + 123;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 39 / 0;
        }
        return xPDigitalAccountBodyCopy$default;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.data.repository.IDigitalAccountHomeRepository
    public final Observable<AccountBalanceResult> Messages_gKt() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Observable<AccountBalanceResult> observableColorUtils = this.IsEnabledMessageCompanion.ColorUtils();
        int i4 = ColorUtils + 35;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return observableColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.data.repository.IDigitalAccountHomeRepository
    public final Observable<FutureEntriesBalanceResult> WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Observable<FutureEntriesBalanceResult> observableIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage();
        int i4 = ColorUtils + 95;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return observableIsEnabledMessage;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = IsEnabledMessageCompanion + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return Boolean.valueOf(zBooleanValue);
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final boolean ColorUtilsCompanion(DocumentSnapshot documentSnapshot) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(documentSnapshot, "");
        if (documentSnapshot.get("LastUpdate") != null) {
            int i4 = ColorUtils + 115;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        int i6 = ColorUtils + 95;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    private static final String FlutterError(DocumentSnapshot documentSnapshot) {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(documentSnapshot, "");
            Object obj = documentSnapshot.get("LastUpdate");
            Intrinsics.checkNotNull(obj, "");
            str = (String) obj;
            int i3 = 18 / 0;
        } else {
            Intrinsics.checkNotNullParameter(documentSnapshot, "");
            Object obj2 = documentSnapshot.get("LastUpdate");
            Intrinsics.checkNotNull(obj2, "");
            str = (String) obj2;
        }
        int i4 = ColorUtils + 101;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    private static final String Messages_gKt(Function1 function1, Object obj) {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            str = (String) function1.invoke(obj);
            int i3 = 20 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            str = (String) function1.invoke(obj);
        }
        int i4 = IsEnabledMessageCompanion + 55;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 46 / 0;
        }
        return str;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.data.repository.IDigitalAccountHomeRepository
    public final Flowable<String> FlutterError(String p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        StringBuilder sb = new StringBuilder("digital-account-reactive-balance-v1/");
        sb.append(p0);
        sb.append(Global.HYPHEN);
        sb.append(p1);
        Flowable<DocumentSnapshot> flowableIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage(sb.toString());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.data.repository.DigitalAccountHomeRepository$$ExternalSyntheticLambda12
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 15;
                ColorUtilsCompanion = i3 % 128;
                DocumentSnapshot documentSnapshot = (DocumentSnapshot) obj;
                Object[] objArr = new Object[1];
                if (i3 % 2 != 0) {
                    objArr[0] = documentSnapshot;
                    int iColorUtils = R.drawable.ColorUtils();
                    return Boolean.valueOf(((Boolean) DigitalAccountHomeRepository.IsEnabledMessage(R.drawable.ColorUtils(), 760468016, iColorUtils, objArr, -760468015, R.drawable.ColorUtils(), R.drawable.ColorUtils())).booleanValue());
                }
                objArr[0] = documentSnapshot;
                int iColorUtils2 = R.drawable.ColorUtils();
                Boolean.valueOf(((Boolean) DigitalAccountHomeRepository.IsEnabledMessage(R.drawable.ColorUtils(), 760468016, iColorUtils2, objArr, -760468015, R.drawable.ColorUtils(), R.drawable.ColorUtils())).booleanValue());
                throw null;
            }
        };
        Flowable<DocumentSnapshot> flowableFilter = flowableIsEnabledMessage.filter(new Predicate() { // from class: br.com.xpinc.finance.digitalaccount.home.data.repository.DigitalAccountHomeRepository$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 7;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return DigitalAccountHomeRepository.FlutterError(function12, obj);
                }
                DigitalAccountHomeRepository.FlutterError(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.data.repository.DigitalAccountHomeRepository$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 41;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                String strIsEnabledMessage = DigitalAccountHomeRepository.IsEnabledMessage((DocumentSnapshot) obj);
                if (i4 != 0) {
                    int i5 = 52 / 0;
                }
                return strIsEnabledMessage;
            }
        };
        Flowable map = flowableFilter.map(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.data.repository.DigitalAccountHomeRepository$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                String str;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 113;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    Object[] objArr = {function12, obj};
                    str = (String) DigitalAccountHomeRepository.IsEnabledMessage(R.drawable.ColorUtils(), -1585791352, R.drawable.ColorUtils(), objArr, 1585791354, R.drawable.ColorUtils(), R.drawable.ColorUtils());
                    int i4 = 89 / 0;
                } else {
                    Object[] objArr2 = {function12, obj};
                    str = (String) DigitalAccountHomeRepository.IsEnabledMessage(R.drawable.ColorUtils(), -1585791352, R.drawable.ColorUtils(), objArr2, 1585791354, R.drawable.ColorUtils(), R.drawable.ColorUtils());
                }
                int i5 = ColorUtilsCompanion + 51;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return str;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.data.repository.IDigitalAccountHomeRepository
    public final Single<LastTransactionsResponse> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Single<LastTransactionsResponse> singleIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion();
        int i4 = ColorUtils + 79;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return singleIsEnabledMessageCompanion;
        }
        throw null;
    }

    private static final OverdraftResponse WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtils = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        OverdraftResponse overdraftResponse = (OverdraftResponse) function1.invoke(obj);
        int i3 = ColorUtils + 49;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return overdraftResponse;
        }
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.data.repository.IDigitalAccountHomeRepository
    public final Single<OverdraftResponse> FlutterError() {
        int i = 2 % 2;
        Single<OverdraftResponse> singleWakelockPlusApiCompanion = this.IsEnabledMessage.WakelockPlusApiCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.data.repository.DigitalAccountHomeRepository$$ExternalSyntheticLambda8
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 43;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                OverdraftResponse overdraftResponseColorUtilsCompanion = DigitalAccountHomeRepository.ColorUtilsCompanion((OverdraftResponse) obj);
                int i5 = FlutterError + 29;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return overdraftResponseColorUtilsCompanion;
                }
                throw null;
            }
        };
        Single<OverdraftResponse> singleSubscribeOn = singleWakelockPlusApiCompanion.map(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.data.repository.DigitalAccountHomeRepository$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 29;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    DigitalAccountHomeRepository.IsEnabledMessageCompanion(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                OverdraftResponse overdraftResponseIsEnabledMessageCompanion = DigitalAccountHomeRepository.IsEnabledMessageCompanion(function1, obj);
                int i4 = IsEnabledMessage + 101;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return overdraftResponseIsEnabledMessageCompanion;
            }
        }).subscribeOn(Schedulers.ColorUtilsCompanion());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "");
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 58 / 0;
        }
        return singleSubscribeOn;
    }

    private static final Double FlutterError(XPDigitalAccountBody xPDigitalAccountBody) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
            Double.valueOf(((DigitalAccountDataResponse) xPDigitalAccountBody.getResult()).getAvailableOverdraft());
            throw null;
        }
        Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
        Double dValueOf = Double.valueOf(((DigitalAccountDataResponse) xPDigitalAccountBody.getResult()).getAvailableOverdraft());
        int i3 = IsEnabledMessageCompanion + 21;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return dValueOf;
    }

    private static final Double WakelockPlusApi(Function1 function1, Object obj) {
        Double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            d = (Double) function1.invoke(obj);
            int i3 = 72 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            d = (Double) function1.invoke(obj);
        }
        int i4 = IsEnabledMessageCompanion + 57;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 83 / 0;
        }
        return d;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.data.repository.IDigitalAccountHomeRepository
    public final Single<Double> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Single<XPDigitalAccountBody<DigitalAccountDataResponse>> singleColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.home.data.repository.DigitalAccountHomeRepository$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 25;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                int iColorUtils = R.drawable.ColorUtils();
                Double d = (Double) DigitalAccountHomeRepository.IsEnabledMessage(R.drawable.ColorUtils(), -131418635, iColorUtils, new Object[]{(XPDigitalAccountBody) obj}, 131418640, R.drawable.ColorUtils(), R.drawable.ColorUtils());
                int i5 = FlutterError + 67;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return d;
            }
        };
        Single<Double> singleSubscribeOn = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.finance.digitalaccount.home.data.repository.DigitalAccountHomeRepository$$ExternalSyntheticLambda11
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 95;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Double dColorUtils = DigitalAccountHomeRepository.ColorUtils(function1, obj);
                int i5 = IsEnabledMessage + 41;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return dColorUtils;
            }
        }).subscribeOn(Schedulers.ColorUtilsCompanion());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "");
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return singleSubscribeOn;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Double dFlutterError = FlutterError(xPDigitalAccountBody);
        int i4 = IsEnabledMessageCompanion + 105;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return dFlutterError;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtils = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Messages_gKt(function1, obj);
            obj2.hashCode();
            throw null;
        }
        String strMessages_gKt = Messages_gKt(function1, obj);
        int i3 = ColorUtils + 27;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return strMessages_gKt;
        }
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        DocumentSnapshot documentSnapshot = (DocumentSnapshot) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtilsCompanion = ColorUtilsCompanion(documentSnapshot);
        int i4 = IsEnabledMessageCompanion + 33;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return Boolean.valueOf(zColorUtilsCompanion);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) objArr[0];
        PortabilityWidgetInfoWrapper portabilityWidgetInfoWrapper = (PortabilityWidgetInfoWrapper) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(xPDigitalAccountBody, portabilityWidgetInfoWrapper);
        }
        ColorUtils(xPDigitalAccountBody, portabilityWidgetInfoWrapper);
        throw null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.data.repository.IDigitalAccountHomeRepository
    public final Completable ColorUtils() {
        Object[] objArr = {this};
        return (Completable) IsEnabledMessage(R.drawable.ColorUtils(), -603731341, R.drawable.ColorUtils(), objArr, 603731345, R.drawable.ColorUtils(), R.drawable.ColorUtils());
    }

    private static final boolean ToggleMessage(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return ((Boolean) IsEnabledMessage(R.drawable.ColorUtils(), 477349528, R.drawable.ColorUtils(), objArr, -477349525, R.drawable.ColorUtils(), R.drawable.ColorUtils())).booleanValue();
    }

    private static final OverdraftResponse IsEnabledMessage(OverdraftResponse overdraftResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(overdraftResponse, "");
        if (i3 == 0) {
            int i4 = 83 / 0;
        }
        return overdraftResponse;
    }

    static {
        int i = WakelockPlusApi + 9;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ OverdraftResponse IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        OverdraftResponse overdraftResponseWakelockPlusApiCompanion = WakelockPlusApiCompanion(function1, obj);
        int i4 = IsEnabledMessageCompanion + 57;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return overdraftResponseWakelockPlusApiCompanion;
    }

    public static /* synthetic */ XPDigitalAccountBody IsEnabledMessageCompanion(Function2 function2, Object obj, Object obj2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        XPDigitalAccountBody xPDigitalAccountBodyColorUtilsCompanion = ColorUtilsCompanion(function2, obj, obj2);
        int i4 = ColorUtils + 15;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return xPDigitalAccountBodyColorUtilsCompanion;
        }
        Object obj3 = null;
        obj3.hashCode();
        throw null;
    }

    public static /* synthetic */ Double ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Double dWakelockPlusApi = WakelockPlusApi(function1, obj);
        int i4 = ColorUtils + 75;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return dWakelockPlusApi;
    }

    public static /* synthetic */ PortabilityWidgetInfoWrapper IsEnabledMessageCompanion(PortabilityWidgetDataResponse portabilityWidgetDataResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PortabilityWidgetInfoWrapper portabilityWidgetInfoWrapperColorUtilsCompanion = ColorUtilsCompanion(portabilityWidgetDataResponse);
        int i4 = IsEnabledMessageCompanion + 13;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return portabilityWidgetInfoWrapperColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ OverdraftResponse ColorUtilsCompanion(OverdraftResponse overdraftResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        OverdraftResponse overdraftResponseIsEnabledMessage = IsEnabledMessage(overdraftResponse);
        int i4 = IsEnabledMessageCompanion + 95;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 76 / 0;
        }
        return overdraftResponseIsEnabledMessage;
    }

    public static /* synthetic */ String IsEnabledMessage(DocumentSnapshot documentSnapshot) {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError(documentSnapshot);
        int i4 = ColorUtils + 11;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return strFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ boolean IsEnabledMessageCompanion(DocumentSnapshot documentSnapshot) {
        Object[] objArr = {documentSnapshot};
        return ((Boolean) IsEnabledMessage(R.drawable.ColorUtils(), 760468016, R.drawable.ColorUtils(), objArr, -760468015, R.drawable.ColorUtils(), R.drawable.ColorUtils())).booleanValue();
    }

    public static /* synthetic */ boolean FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = R.drawable.ColorUtils();
        boolean zBooleanValue = ((Boolean) IsEnabledMessage(R.drawable.ColorUtils(), 477349528, iColorUtils, new Object[]{function1, obj}, -477349525, R.drawable.ColorUtils(), R.drawable.ColorUtils())).booleanValue();
        int i4 = IsEnabledMessageCompanion + 19;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    public static /* synthetic */ PortabilityWidgetInfoWrapper ColorUtilsCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(th);
        }
        IsEnabledMessageCompanion(th);
        throw null;
    }

    public static /* synthetic */ PortabilityWidgetInfoWrapper ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ToggleMessageCompanion(function1, obj);
        }
        ToggleMessageCompanion(function1, obj);
        throw null;
    }

    public static /* synthetic */ Double ColorUtils(XPDigitalAccountBody xPDigitalAccountBody) {
        Object[] objArr = {xPDigitalAccountBody};
        return (Double) IsEnabledMessage(R.drawable.ColorUtils(), -131418635, R.drawable.ColorUtils(), objArr, 131418640, R.drawable.ColorUtils(), R.drawable.ColorUtils());
    }

    public static /* synthetic */ XPDigitalAccountBody FlutterError(XPDigitalAccountBody xPDigitalAccountBody, PortabilityWidgetInfoWrapper portabilityWidgetInfoWrapper) {
        Object[] objArr = {xPDigitalAccountBody, portabilityWidgetInfoWrapper};
        return (XPDigitalAccountBody) IsEnabledMessage(R.drawable.ColorUtils(), -1806454013, R.drawable.ColorUtils(), objArr, 1806454013, R.drawable.ColorUtils(), R.drawable.ColorUtils());
    }

    public static /* synthetic */ String IsEnabledMessage(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (String) IsEnabledMessage(R.drawable.ColorUtils(), -1585791352, R.drawable.ColorUtils(), objArr, 1585791354, R.drawable.ColorUtils(), R.drawable.ColorUtils());
    }
}
