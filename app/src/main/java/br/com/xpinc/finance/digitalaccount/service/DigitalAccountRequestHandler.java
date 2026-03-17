package br.com.xpinc.finance.digitalaccount.service;

import br.com.xpinc.finance.digitalaccount.service.api.DigitalAccountApiGeeService;
import br.com.xpinc.finance.digitalaccount.service.api.DigitalAccountService;
import br.com.xpinc.finance.digitalaccount.service.model.BannerResponse;
import br.com.xpinc.finance.digitalaccount.service.model.CanReactivateResponse;
import br.com.xpinc.finance.digitalaccount.service.model.DigitalAccountDataResponse;
import br.com.xpinc.finance.digitalaccount.service.model.FinanceNavigationResponse;
import br.com.xpinc.finance.digitalaccount.service.model.InsuranceAccountAndCardResponse;
import br.com.xpinc.finance.digitalaccount.service.model.IsFlutterHomeAvailableResponse;
import br.com.xpinc.finance.digitalaccount.service.model.LastTransactionsResponse;
import br.com.xpinc.finance.digitalaccount.service.model.OverdraftResponse;
import br.com.xpinc.finance.digitalaccount.service.model.PortabilityWidgetDataResponse;
import br.com.xpinc.finance.service.core.mapper.XPFinanceBodyExtKt;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountResponse;
import br.com.xpinc.finance.service.core.request.RequestHandler;
import com.facetec.sdk.fp;
import com.google.apphosting.datastore.testing.DatastoreTestTrace;
import com.google.firebase.firestore.local.SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\bH\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u001b\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\bH\u0016¢\u0006\u0004\b\u0010\u0010\u000bJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\bH\u0016¢\u0006\u0004\b\u0012\u0010\u000bJ\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\bH\u0016¢\u0006\u0004\b\u0014\u0010\u000bJ\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\bH\u0016¢\u0006\u0004\b\u0016\u0010\u000bJ\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\bH\u0016¢\u0006\u0004\b\u0018\u0010\u000bJ\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\bH\u0016¢\u0006\u0004\b\u001a\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001bR\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001c"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/service/DigitalAccountRequestHandler;", "Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;", "Lbr/com/xpinc/finance/digitalaccount/service/api/DigitalAccountService;", "p0", "Lbr/com/xpinc/finance/digitalaccount/service/api/DigitalAccountApiGeeService;", "p1", "<init>", "(Lbr/com/xpinc/finance/digitalaccount/service/api/DigitalAccountService;Lbr/com/xpinc/finance/digitalaccount/service/api/DigitalAccountApiGeeService;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/digitalaccount/service/model/IsFlutterHomeAvailableResponse;", "Messages_gKt", "()Lio/reactivex/Single;", "Lbr/com/xpinc/finance/digitalaccount/service/model/FinanceNavigationResponse;", "IsEnabledMessage", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/digitalaccount/service/model/DigitalAccountDataResponse;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/digitalaccount/service/model/LastTransactionsResponse;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/digitalaccount/service/model/BannerResponse;", "ColorUtils", "Lbr/com/xpinc/finance/digitalaccount/service/model/PortabilityWidgetDataResponse;", "ToggleMessageCompanion", "Lbr/com/xpinc/finance/digitalaccount/service/model/CanReactivateResponse;", "FlutterError", "Lbr/com/xpinc/finance/digitalaccount/service/model/OverdraftResponse;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/finance/digitalaccount/service/api/DigitalAccountService;", "Lbr/com/xpinc/finance/digitalaccount/service/api/DigitalAccountApiGeeService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountRequestHandler implements IDigitalAccountRequestHandler {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final DigitalAccountService IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final DigitalAccountApiGeeService ColorUtils;

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~(i7 | i4 | i);
        int i9 = (~((~i) | i4)) | (~(i4 | i2));
        int i10 = i4 + i2 + i3 + (32217706 * i6) + (238734613 * i5);
        int i11 = i10 * i10;
        int i12 = (((-3446596) * i4) - 528416768) + (677943110 * i2) + (i8 * 1806788795) + ((-1806788795) * i7) + (1806788795 * i9) + ((-1810235392) * i3) + ((-154927104) * i6) + ((-131989504) * i5) + ((-1876361216) * i11);
        int i13 = ((i4 * 1127137324) - 440746823) + (i2 * 1127135646) + (i8 * 839) + (i7 * (-839)) + (i9 * 839) + (i3 * 1127136485) + (i6 * 976419026) + (i5 * 1106960329) + (i11 * 279773184);
        int i14 = i12 + (i13 * i13 * (-1943076864));
        return i14 != 1 ? i14 != 2 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    public DigitalAccountRequestHandler(DigitalAccountService digitalAccountService, DigitalAccountApiGeeService digitalAccountApiGeeService) {
        Intrinsics.checkNotNullParameter(digitalAccountService, "");
        Intrinsics.checkNotNullParameter(digitalAccountApiGeeService, "");
        this.IsEnabledMessage = digitalAccountService;
        this.ColorUtils = digitalAccountApiGeeService;
    }

    @Override // br.com.xpinc.finance.digitalaccount.service.IDigitalAccountRequestHandler
    public final Single<IsFlutterHomeAvailableResponse> Messages_gKt() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RequestHandler.Companion companion = RequestHandler.INSTANCE;
        Single<IsFlutterHomeAvailableResponse> singleIsEnabledMessage = RequestHandler.Companion.IsEnabledMessage(this.ColorUtils.ColorUtilsCompanion()).IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 63;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessage;
    }

    @Override // br.com.xpinc.finance.digitalaccount.service.IDigitalAccountRequestHandler
    public final Single<FinanceNavigationResponse> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RequestHandler.Companion companion = RequestHandler.INSTANCE;
        Single<FinanceNavigationResponse> singleIsEnabledMessage = RequestHandler.Companion.IsEnabledMessage(this.IsEnabledMessage.ColorUtilsCompanion()).IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessage;
    }

    private static final XPDigitalAccountBody ColorUtils(XPDigitalAccountResponse xPDigitalAccountResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDigitalAccountResponse, "");
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) XPFinanceBodyExtKt.ColorUtilsCompanion(new Object[]{xPDigitalAccountResponse}, 965167081, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -965167081);
        int i4 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 29 / 0;
        }
        return xPDigitalAccountBody;
    }

    private static final XPDigitalAccountBody IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return xPDigitalAccountBody;
    }

    @Override // br.com.xpinc.finance.digitalaccount.service.IDigitalAccountRequestHandler
    public final Single<XPDigitalAccountBody<DigitalAccountDataResponse>> ColorUtilsCompanion() {
        int i = 2 % 2;
        RequestHandler.Companion companion = RequestHandler.INSTANCE;
        Single singleIsEnabledMessage = RequestHandler.Companion.IsEnabledMessage(this.IsEnabledMessage.ColorUtils()).IsEnabledMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.digitalaccount.service.DigitalAccountRequestHandler$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 121;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                XPDigitalAccountBody xPDigitalAccountBodyIsEnabledMessage = DigitalAccountRequestHandler.IsEnabledMessage((XPDigitalAccountResponse) obj);
                int i5 = ColorUtils + 77;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return xPDigitalAccountBodyIsEnabledMessage;
            }
        };
        Single<XPDigitalAccountBody<DigitalAccountDataResponse>> map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.finance.digitalaccount.service.DigitalAccountRequestHandler$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 13;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                XPDigitalAccountBody xPDigitalAccountBodyFlutterError = DigitalAccountRequestHandler.FlutterError(function1, obj);
                int i5 = IsEnabledMessage + 117;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return xPDigitalAccountBodyFlutterError;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Boolean boolValueOf;
        InsuranceAccountAndCardResponse insuranceAccountAndCardResponse = (InsuranceAccountAndCardResponse) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(insuranceAccountAndCardResponse, "");
            boolValueOf = Boolean.valueOf(insuranceAccountAndCardResponse.isAvailable());
            int i3 = 67 / 0;
        } else {
            Intrinsics.checkNotNullParameter(insuranceAccountAndCardResponse, "");
            boolValueOf = Boolean.valueOf(insuranceAccountAndCardResponse.isAvailable());
        }
        int i4 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return boolValueOf;
    }

    private static final Boolean IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 59;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Throwable th = (Throwable) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(th, "");
            Boolean bool = Boolean.FALSE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(th, "");
        Boolean bool2 = Boolean.FALSE;
        int i3 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 20 / 0;
        }
        return bool2;
    }

    @Override // br.com.xpinc.finance.digitalaccount.service.IDigitalAccountRequestHandler
    public final Single<LastTransactionsResponse> IsEnabledMessageCompanion() {
        RequestHandler requestHandlerIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            RequestHandler.Companion companion = RequestHandler.INSTANCE;
            RequestHandler requestHandlerIsEnabledMessage2 = RequestHandler.Companion.IsEnabledMessage(this.IsEnabledMessage.FlutterError());
            int[] iArr = new int[0];
            iArr[0] = 28116;
            requestHandlerIsEnabledMessage = requestHandlerIsEnabledMessage2.IsEnabledMessage(iArr);
        } else {
            RequestHandler.Companion companion2 = RequestHandler.INSTANCE;
            requestHandlerIsEnabledMessage = RequestHandler.Companion.IsEnabledMessage(this.IsEnabledMessage.FlutterError()).IsEnabledMessage(204);
        }
        Single<LastTransactionsResponse> singleIsEnabledMessage = requestHandlerIsEnabledMessage.IsEnabledMessage();
        int i3 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return singleIsEnabledMessage;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        DigitalAccountRequestHandler digitalAccountRequestHandler = (DigitalAccountRequestHandler) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RequestHandler.Companion companion = RequestHandler.INSTANCE;
        Single singleIsEnabledMessage = RequestHandler.Companion.IsEnabledMessage(digitalAccountRequestHandler.IsEnabledMessage.IsEnabledMessageCompanion()).FlutterError(DatastoreTestTrace.FirestoreV1Action.MATCHING_DOCUMENTS_FIELD_NUMBER).IsEnabledMessage();
        int i4 = IsEnabledMessage + 45;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return singleIsEnabledMessage;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.service.IDigitalAccountRequestHandler
    public final Single<PortabilityWidgetDataResponse> ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RequestHandler.Companion companion = RequestHandler.INSTANCE;
        Single<PortabilityWidgetDataResponse> singleIsEnabledMessage = RequestHandler.Companion.IsEnabledMessage(this.IsEnabledMessage.ToggleMessageCompanion()).IsEnabledMessage();
        int i4 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return singleIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.service.IDigitalAccountRequestHandler
    public final Single<CanReactivateResponse> FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RequestHandler.Companion companion = RequestHandler.INSTANCE;
        Single<CanReactivateResponse> singleIsEnabledMessage = RequestHandler.Companion.IsEnabledMessage(this.IsEnabledMessage.IsEnabledMessage()).IsEnabledMessage();
        int i4 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessage;
    }

    @Override // br.com.xpinc.finance.digitalaccount.service.IDigitalAccountRequestHandler
    public final Single<OverdraftResponse> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RequestHandler.Companion companion = RequestHandler.INSTANCE;
        Single<OverdraftResponse> singleIsEnabledMessage = RequestHandler.Companion.IsEnabledMessage(this.ColorUtils.IsEnabledMessage()).IsEnabledMessage(423).IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessage;
    }

    @Override // br.com.xpinc.finance.digitalaccount.service.IDigitalAccountRequestHandler
    public final Single<BannerResponse> ColorUtils() {
        return (Single) ColorUtils(fp.AnonymousClass4.ColorUtils(), new Object[]{this}, -1736440979, fp.AnonymousClass4.ColorUtils(), 1736440980, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
    }

    private static final Boolean IsEnabledMessageCompanion(Throwable th) {
        return (Boolean) ColorUtils(fp.AnonymousClass4.ColorUtils(), new Object[]{th}, -534756436, fp.AnonymousClass4.ColorUtils(), 534756438, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
    }

    private static final Boolean FlutterError(InsuranceAccountAndCardResponse insuranceAccountAndCardResponse) {
        return (Boolean) ColorUtils(fp.AnonymousClass4.ColorUtils(), new Object[]{insuranceAccountAndCardResponse}, -364945692, fp.AnonymousClass4.ColorUtils(), 364945692, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
    }

    public static /* synthetic */ Boolean IsEnabledMessage(InsuranceAccountAndCardResponse insuranceAccountAndCardResponse) {
        Boolean bool;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i2 % 128;
        Object[] objArr = new Object[1];
        if (i2 % 2 != 0) {
            objArr[0] = insuranceAccountAndCardResponse;
            bool = (Boolean) ColorUtils(fp.AnonymousClass4.ColorUtils(), objArr, -364945692, fp.AnonymousClass4.ColorUtils(), 364945692, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
            int i3 = 4 / 0;
        } else {
            objArr[0] = insuranceAccountAndCardResponse;
            bool = (Boolean) ColorUtils(fp.AnonymousClass4.ColorUtils(), objArr, -364945692, fp.AnonymousClass4.ColorUtils(), 364945692, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
        }
        int i4 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 36 / 0;
        }
        return bool;
    }

    public static /* synthetic */ XPDigitalAccountBody FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        XPDigitalAccountBody xPDigitalAccountBodyIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return xPDigitalAccountBodyIsEnabledMessage;
    }

    public static /* synthetic */ Boolean ColorUtils(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (Boolean) ColorUtils(fp.AnonymousClass4.ColorUtils(), new Object[]{th}, -534756436, fp.AnonymousClass4.ColorUtils(), 534756438, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
        }
        int i3 = 69 / 0;
        return (Boolean) ColorUtils(fp.AnonymousClass4.ColorUtils(), new Object[]{th}, -534756436, fp.AnonymousClass4.ColorUtils(), 534756438, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
    }

    public static /* synthetic */ Boolean ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i4 = IsEnabledMessage + 61;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return boolIsEnabledMessageCompanion;
    }

    public static /* synthetic */ XPDigitalAccountBody IsEnabledMessage(XPDigitalAccountResponse xPDigitalAccountResponse) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(xPDigitalAccountResponse);
        }
        ColorUtils(xPDigitalAccountResponse);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
