package br.com.xpinc.finance.transference.service;

import br.com.xpinc.finance.service.core.mapper.XPFinanceBodyExtKt;
import br.com.xpinc.finance.service.core.model.SignatureKeys;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountResponse;
import br.com.xpinc.finance.service.core.model.exceptions.NotInitializedException;
import br.com.xpinc.finance.service.core.request.RequestHandler;
import br.com.xpinc.finance.transference.service.model.AccountDetailsResponse;
import br.com.xpinc.finance.transference.service.model.BusinessDayValidationResponse;
import br.com.xpinc.finance.transference.service.model.CancelWithdrawalResponse;
import br.com.xpinc.finance.transference.service.model.DigitalAccountLimitResponse;
import br.com.xpinc.finance.transference.service.model.DigitalAccountTransferenceContextResponse;
import br.com.xpinc.finance.transference.service.model.DigitalAccountValidationDateResponse;
import br.com.xpinc.finance.transference.service.model.From;
import br.com.xpinc.finance.transference.service.model.TEDBanksResponse;
import br.com.xpinc.finance.transference.service.model.TransferenceRequestException;
import br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest;
import br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountResponse;
import br.com.xpinc.finance.transference.service.model.TransferenceUsingAgencyAndAccountV2Request;
import br.com.xpinc.finance.transference.service.model.TransferenceUsingAgencyAndAccountV2Response;
import br.com.xpinc.finance.transference.service.model.WithdrawalContextResponse;
import com.facetec.sdk.fp;
import com.google.firebase.firestore.local.SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\n\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000e*\b\u0012\u0004\u0012\u00020\u000e0\r0\r0\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\n\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\bH\u0016¢\u0006\u0004\b\u0011\u0010\u000bJ+\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00130\b2\u0006\u0010\u0003\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0014J1\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\r0\b2\u0006\u0010\u0003\u001a\u00020\u00152\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016H\u0016¢\u0006\u0004\b\u0011\u0010\u0018J\u001b\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\r0\bH\u0016¢\u0006\u0004\b\u001a\u0010\u000bJ\u001b\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\r0\bH\u0016¢\u0006\u0004\b\u001c\u0010\u000bJ#\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\r0\b2\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001eJ#\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\r0\b2\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u001eJ)\u0010\n\u001a\u00020#2\u0006\u0010\u0003\u001a\u00020 2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\n\u0010$J%\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\b2\u0006\u0010\u0003\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u0012H\u0016¢\u0006\u0004\b&\u0010'J/\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020%0\b2\u0006\u0010\u0003\u001a\u00020 2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\"\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001a\u0010(J\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020*0\b2\u0006\u0010\u0003\u001a\u00020)H\u0016¢\u0006\u0004\b\u0011\u0010+J\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020*0\b2\u0006\u0010\u0003\u001a\u00020)H\u0016¢\u0006\u0004\b\u001c\u0010+R\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010,R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010-"}, d2 = {"Lbr/com/xpinc/finance/transference/service/TransferenceRequestHandler;", "Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;", "Lbr/com/xpinc/finance/transference/service/TransferenceService;", "p0", "", "p1", "<init>", "(Lbr/com/xpinc/finance/transference/service/TransferenceService;Ljava/lang/String;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/service/model/TEDBanksResponse;", "FlutterError", "()Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/service/model/TransferenceToOtherXPAccountRequest;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/transference/service/model/TransferenceToOtherXPAccountResponse;", "(Lbr/com/xpinc/finance/transference/service/model/TransferenceToOtherXPAccountRequest;)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/service/model/AccountDetailsResponse;", "ColorUtilsCompanion", "", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountResponse;", "(ILjava/lang/String;)Lio/reactivex/Single;", "", "", "Lbr/com/xpinc/finance/transference/service/model/CancelWithdrawalResponse;", "(JLjava/util/List;)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/service/model/WithdrawalContextResponse;", "ColorUtils", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountTransferenceContextResponse;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountValidationDateResponse;", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/service/model/BusinessDayValidationResponse;", "", "Lbr/com/xpinc/finance/transference/service/model/From;", "p2", "Lio/reactivex/Completable;", "(DLjava/lang/String;Lbr/com/xpinc/finance/transference/service/model/From;)Lio/reactivex/Completable;", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountLimitResponse;", "IsEnabledMessage", "(DI)Lio/reactivex/Single;", "(DLjava/lang/String;I)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Request;", "Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Response;", "(Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Request;)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/service/TransferenceService;", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferenceRequestHandler implements ITransferenceRequestHandler {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final TransferenceService ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String FlutterError;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i6;
        int i9 = (~i2) | i8;
        int i10 = ~(i2 | i8);
        int i11 = i6 + i5 + i3 + ((-714989572) * i) + (1142003473 * i4);
        int i12 = i11 * i11;
        int i13 = (((-190873766) * i6) - 1983905792) + (1136689320 * i5) + (i7 * (-1483702105)) + (1483702105 * i9) + ((-1483702105) * i10) + ((-1674575872) * i3) + ((-1891631104) * i) + ((-1355808768) * i4) + ((-1882259456) * i12);
        int i14 = (i6 * (-1158907614)) + 1427560840 + (i5 * (-1158905656)) + (i7 * 979) + (i9 * (-979)) + (i10 * 979) + (i3 * (-1158906635)) + (i * 1387703340) + (i4 * 1202573125) + (i12 * (-451215360));
        int i15 = i13 + (i14 * i14 * (-310837248));
        if (i15 == 1) {
            Function1 function1 = (Function1) objArr[0];
            Object obj = objArr[1];
            int i16 = 2 % 2;
            int i17 = ColorUtils + 17;
            IsEnabledMessage = i17 % 128;
            int i18 = i17 % 2;
            XPDigitalAccountBody xPDigitalAccountBodyWakelockPlusApi = WakelockPlusApi(function1, obj);
            int i19 = IsEnabledMessage + 69;
            ColorUtils = i19 % 128;
            int i20 = i19 % 2;
            return xPDigitalAccountBodyWakelockPlusApi;
        }
        if (i15 == 2) {
            return FlutterError(objArr);
        }
        if (i15 == 3) {
            Function1 function12 = (Function1) objArr[0];
            Object obj2 = objArr[1];
            int i21 = 2 % 2;
            int i22 = ColorUtils + 97;
            IsEnabledMessage = i22 % 128;
            int i23 = i22 % 2;
            XPDigitalAccountBody xPDigitalAccountBodyMessages_gKt = Messages_gKt(function12, obj2);
            int i24 = IsEnabledMessage + 77;
            ColorUtils = i24 % 128;
            int i25 = i24 % 2;
            return xPDigitalAccountBodyMessages_gKt;
        }
        if (i15 == 4) {
            return IsEnabledMessage(objArr);
        }
        if (i15 != 5) {
            return IsEnabledMessageCompanion(objArr);
        }
        TransferenceRequestHandler transferenceRequestHandler = (TransferenceRequestHandler) objArr[0];
        int i26 = 2 % 2;
        int i27 = ColorUtils + 27;
        IsEnabledMessage = i27 % 128;
        int i28 = i27 % 2;
        RequestHandler.Companion companion = RequestHandler.INSTANCE;
        Single singleIsEnabledMessage = RequestHandler.Companion.IsEnabledMessage(transferenceRequestHandler.ColorUtils.FlutterError()).IsEnabledMessage();
        int i29 = IsEnabledMessage + 85;
        ColorUtils = i29 % 128;
        int i30 = i29 % 2;
        return singleIsEnabledMessage;
    }

    public TransferenceRequestHandler(TransferenceService transferenceService, String str) {
        Intrinsics.checkNotNullParameter(transferenceService, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtils = transferenceService;
        this.FlutterError = str;
    }

    @Override // br.com.xpinc.finance.transference.service.ITransferenceRequestHandler
    public final Single<TEDBanksResponse> FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RequestHandler.Companion companion = RequestHandler.INSTANCE;
        Single<TEDBanksResponse> singleIsEnabledMessage = RequestHandler.Companion.IsEnabledMessage(this.ColorUtils.IsEnabledMessage()).IsEnabledMessage();
        int i4 = IsEnabledMessage + 57;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessage;
    }

    private static final XPDigitalAccountBody ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) function1.invoke(obj);
        int i3 = IsEnabledMessage + 69;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 55 / 0;
        }
        return xPDigitalAccountBody;
    }

    private static final XPDigitalAccountBody ToggleMessageCompanion(XPDigitalAccountResponse xPDigitalAccountResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xPDigitalAccountResponse, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(xPDigitalAccountResponse, "");
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) XPFinanceBodyExtKt.ColorUtilsCompanion(new Object[]{xPDigitalAccountResponse}, 965167081, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -965167081);
        int i3 = ColorUtils + 31;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return xPDigitalAccountBody;
    }

    @Override // br.com.xpinc.finance.transference.service.ITransferenceRequestHandler
    public final Single<XPDigitalAccountBody<TransferenceToOtherXPAccountResponse>> FlutterError(TransferenceToOtherXPAccountRequest p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RequestHandler.Companion companion = RequestHandler.INSTANCE;
        Single singleIsEnabledMessage = RequestHandler.Companion.IsEnabledMessage(this.ColorUtils.IsEnabledMessage(TransferenceToOtherXPAccountRequest.copy$default(p0, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, null, null, this.FlutterError, 63, null))).IsEnabledMessage(401).FlutterError(Reflection.getOrCreateKotlinClass(TransferenceRequestException.class)).IsEnabledMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.transference.service.TransferenceRequestHandler$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 39;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                XPDigitalAccountBody xPDigitalAccountBodyIsEnabledMessageCompanion = TransferenceRequestHandler.IsEnabledMessageCompanion((XPDigitalAccountResponse) obj);
                int i5 = FlutterError + 119;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return xPDigitalAccountBodyIsEnabledMessageCompanion;
                }
                throw null;
            }
        };
        Single<XPDigitalAccountBody<TransferenceToOtherXPAccountResponse>> map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.finance.transference.service.TransferenceRequestHandler$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                XPDigitalAccountBody xPDigitalAccountBodyColorUtils;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 9;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    xPDigitalAccountBodyColorUtils = TransferenceRequestHandler.ColorUtils(function1, obj);
                    int i4 = 64 / 0;
                } else {
                    xPDigitalAccountBodyColorUtils = TransferenceRequestHandler.ColorUtils(function1, obj);
                }
                int i5 = ColorUtils + 57;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 58 / 0;
                }
                return xPDigitalAccountBodyColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessage + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 64 / 0;
        }
        return map;
    }

    private static final XPDigitalAccountBody Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) function1.invoke(obj);
        int i4 = IsEnabledMessage + 31;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return xPDigitalAccountBody;
    }

    private static final XPDigitalAccountBody WakelockPlusApiCompanion(XPDigitalAccountResponse xPDigitalAccountResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDigitalAccountResponse, "");
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) XPFinanceBodyExtKt.ColorUtilsCompanion(new Object[]{xPDigitalAccountResponse}, 965167081, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -965167081);
        int i4 = IsEnabledMessage + 101;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return xPDigitalAccountBody;
    }

    private static final XPDigitalAccountBody WakelockPlusApi(XPDigitalAccountResponse xPDigitalAccountResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDigitalAccountResponse, "");
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) XPFinanceBodyExtKt.ColorUtilsCompanion(new Object[]{xPDigitalAccountResponse}, 965167081, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -965167081);
        int i4 = IsEnabledMessage + 77;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 26 / 0;
        }
        return xPDigitalAccountBody;
    }

    private static final XPDigitalAccountBody WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) function1.invoke(obj);
        int i4 = IsEnabledMessage + 89;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return xPDigitalAccountBody;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.service.ITransferenceRequestHandler
    public final Single<XPDigitalAccountResponse<AccountDetailsResponse>> ColorUtilsCompanion(int p0, String p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        RequestHandler.Companion companion = RequestHandler.INSTANCE;
        Single<XPDigitalAccountResponse<AccountDetailsResponse>> singleIsEnabledMessage = RequestHandler.Companion.IsEnabledMessage(this.ColorUtils.IsEnabledMessageCompanion(3, p1)).IsEnabledMessage(400).IsEnabledMessage();
        int i4 = IsEnabledMessage + 87;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return singleIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.service.ITransferenceRequestHandler
    public final Single<XPDigitalAccountBody<CancelWithdrawalResponse>> ColorUtilsCompanion(long p0, List<String> p1) throws NotInitializedException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        Single<XPDigitalAccountBody<CancelWithdrawalResponse>> singleColorUtilsCompanion = XPFinanceBodyExtKt.ColorUtilsCompanion(this.ColorUtils.ColorUtilsCompanion(p0, new SignatureKeys(p1)));
        int i2 = ColorUtils + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return singleColorUtilsCompanion;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) throws NotInitializedException {
        Single singleColorUtilsCompanion;
        TransferenceRequestHandler transferenceRequestHandler = (TransferenceRequestHandler) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            singleColorUtilsCompanion = XPFinanceBodyExtKt.ColorUtilsCompanion(transferenceRequestHandler.ColorUtils.IsEnabledMessageCompanion());
            int i3 = 24 / 0;
        } else {
            singleColorUtilsCompanion = XPFinanceBodyExtKt.ColorUtilsCompanion(transferenceRequestHandler.ColorUtils.IsEnabledMessageCompanion());
        }
        int i4 = ColorUtils + 105;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 48 / 0;
        }
        return singleColorUtilsCompanion;
    }

    private static final XPDigitalAccountBody ColorUtilsCompanion(XPDigitalAccountResponse xPDigitalAccountResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDigitalAccountResponse, "");
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) XPFinanceBodyExtKt.ColorUtilsCompanion(new Object[]{xPDigitalAccountResponse}, 965167081, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -965167081);
        int i4 = ColorUtils + 89;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return xPDigitalAccountBody;
    }

    private static final XPDigitalAccountBody IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) function1.invoke(obj);
        int i4 = ColorUtils + 33;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return xPDigitalAccountBody;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.service.ITransferenceRequestHandler
    public final Single<XPDigitalAccountBody<DigitalAccountTransferenceContextResponse>> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        RequestHandler.Companion companion = RequestHandler.INSTANCE;
        Single singleIsEnabledMessage = RequestHandler.Companion.IsEnabledMessage(this.ColorUtils.ColorUtils()).IsEnabledMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.transference.service.TransferenceRequestHandler$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 37;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                XPDigitalAccountBody xPDigitalAccountBodyColorUtils = TransferenceRequestHandler.ColorUtils((XPDigitalAccountResponse) obj);
                int i5 = ColorUtils + 91;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return xPDigitalAccountBodyColorUtils;
            }
        };
        Single<XPDigitalAccountBody<DigitalAccountTransferenceContextResponse>> map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.finance.transference.service.TransferenceRequestHandler$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 51;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                XPDigitalAccountBody xPDigitalAccountBodyColorUtilsCompanion = TransferenceRequestHandler.ColorUtilsCompanion(function1, obj);
                if (i4 != 0) {
                    int i5 = 7 / 0;
                }
                return xPDigitalAccountBodyColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessage + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) throws NotInitializedException {
        TransferenceRequestHandler transferenceRequestHandler = (TransferenceRequestHandler) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Single singleColorUtilsCompanion = XPFinanceBodyExtKt.ColorUtilsCompanion(transferenceRequestHandler.ColorUtils.FlutterError(str));
        int i4 = ColorUtils + 119;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 19 / 0;
        }
        return singleColorUtilsCompanion;
    }

    @Override // br.com.xpinc.finance.transference.service.ITransferenceRequestHandler
    public final Single<XPDigitalAccountBody<BusinessDayValidationResponse>> ColorUtilsCompanion(String p0) throws NotInitializedException {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<XPDigitalAccountBody<BusinessDayValidationResponse>> singleColorUtilsCompanion = XPFinanceBodyExtKt.ColorUtilsCompanion(this.ColorUtils.IsEnabledMessageCompanion(p0));
        int i4 = IsEnabledMessage + 37;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return singleColorUtilsCompanion;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c A[PHI: r7
      0x002c: PHI (r7v3 int) = (r7v2 int), (r7v8 int) binds: [B:8:0x002a, B:5:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xpinc.finance.transference.service.ITransferenceRequestHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.reactivex.Completable FlutterError(double r4, java.lang.String r6, br.com.xpinc.finance.transference.service.model.From r7) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.service.TransferenceRequestHandler.IsEnabledMessage
            int r1 = r1 + 57
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.service.TransferenceRequestHandler.ColorUtils = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r2)
            int[] r1 = br.com.xpinc.finance.transference.service.TransferenceRequestHandler.WhenMappings.$EnumSwitchMapping$0
            int r7 = r7.ordinal()
            r7 = r1[r7]
            if (r7 == 0) goto L51
            goto L2c
        L1e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r2)
            int[] r1 = br.com.xpinc.finance.transference.service.TransferenceRequestHandler.WhenMappings.$EnumSwitchMapping$0
            int r7 = r7.ordinal()
            r7 = r1[r7]
            r1 = 1
            if (r7 == r1) goto L51
        L2c:
            int r1 = br.com.xpinc.finance.transference.service.TransferenceRequestHandler.IsEnabledMessage
            int r1 = r1 + 117
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.service.TransferenceRequestHandler.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L3b
            r1 = 3
            if (r7 != r1) goto L4b
            goto L3d
        L3b:
            if (r7 != r0) goto L4b
        L3d:
            int r2 = r2 + 67
            int r7 = r2 % 128
            br.com.xpinc.finance.transference.service.TransferenceRequestHandler.IsEnabledMessage = r7
            int r2 = r2 % r0
            br.com.xpinc.finance.transference.service.TransferenceService r7 = r3.ColorUtils
            io.reactivex.Single r4 = r7.ColorUtilsCompanion(r4, r6)
            goto L57
        L4b:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L51:
            br.com.xpinc.finance.transference.service.TransferenceService r7 = r3.ColorUtils
            io.reactivex.Single r4 = r7.FlutterError(r4, r6)
        L57:
            br.com.xpinc.finance.service.core.request.RequestHandler$Companion r5 = br.com.xpinc.finance.service.core.request.RequestHandler.INSTANCE
            br.com.xpinc.finance.service.core.request.RequestHandler r4 = br.com.xpinc.finance.service.core.request.RequestHandler.Companion.IsEnabledMessage(r4)
            io.reactivex.Completable r4 = r4.ColorUtils()
            int r5 = br.com.xpinc.finance.transference.service.TransferenceRequestHandler.IsEnabledMessage
            int r5 = r5 + 85
            int r6 = r5 % 128
            br.com.xpinc.finance.transference.service.TransferenceRequestHandler.ColorUtils = r6
            int r5 = r5 % r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.service.TransferenceRequestHandler.FlutterError(double, java.lang.String, br.com.xpinc.finance.transference.service.model.From):io.reactivex.Completable");
    }

    @Override // br.com.xpinc.finance.transference.service.ITransferenceRequestHandler
    public final Single<DigitalAccountLimitResponse> IsEnabledMessage(double p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RequestHandler.Companion companion = RequestHandler.INSTANCE;
        Single<DigitalAccountLimitResponse> singleIsEnabledMessage = RequestHandler.Companion.IsEnabledMessage(this.ColorUtils.FlutterError(p0, p1)).FlutterError(Reflection.getOrCreateKotlinClass(TransferenceRequestException.class)).IsEnabledMessage();
        int i4 = IsEnabledMessage + 15;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessage;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        TransferenceRequestHandler transferenceRequestHandler = (TransferenceRequestHandler) objArr[0];
        double dDoubleValue = ((Number) objArr[1]).doubleValue();
        String str = (String) objArr[2];
        int iIntValue = ((Number) objArr[3]).intValue();
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            RequestHandler.Companion companion = RequestHandler.INSTANCE;
            return RequestHandler.Companion.IsEnabledMessage(transferenceRequestHandler.ColorUtils.IsEnabledMessage(dDoubleValue, str, iIntValue)).FlutterError(Reflection.getOrCreateKotlinClass(TransferenceRequestException.class)).IsEnabledMessage();
        }
        RequestHandler.Companion companion2 = RequestHandler.INSTANCE;
        RequestHandler.Companion.IsEnabledMessage(transferenceRequestHandler.ColorUtils.IsEnabledMessage(dDoubleValue, str, iIntValue)).FlutterError(Reflection.getOrCreateKotlinClass(TransferenceRequestException.class)).IsEnabledMessage();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.service.ITransferenceRequestHandler
    public final Single<TransferenceUsingAgencyAndAccountV2Response> ColorUtilsCompanion(TransferenceUsingAgencyAndAccountV2Request p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RequestHandler.Companion companion = RequestHandler.INSTANCE;
        Single<TransferenceUsingAgencyAndAccountV2Response> singleIsEnabledMessage = RequestHandler.Companion.IsEnabledMessage(this.ColorUtils.IsEnabledMessageCompanion(TransferenceUsingAgencyAndAccountV2Request.copy$default(p0, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, this.FlutterError, null, null, null, null, null, 503, null))).IsEnabledMessage(401).FlutterError(Reflection.getOrCreateKotlinClass(TransferenceRequestException.class)).IsEnabledMessage();
        int i4 = ColorUtils + 91;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return singleIsEnabledMessage;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.service.ITransferenceRequestHandler
    public final Single<TransferenceUsingAgencyAndAccountV2Response> IsEnabledMessageCompanion(TransferenceUsingAgencyAndAccountV2Request p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RequestHandler.Companion companion = RequestHandler.INSTANCE;
        Single<TransferenceUsingAgencyAndAccountV2Response> singleIsEnabledMessage = RequestHandler.Companion.IsEnabledMessage(this.ColorUtils.FlutterError(TransferenceUsingAgencyAndAccountV2Request.copy$default(p0, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, this.FlutterError, null, null, null, null, null, 503, null))).IsEnabledMessage(401).FlutterError(Reflection.getOrCreateKotlinClass(TransferenceRequestException.class)).IsEnabledMessage();
        int i4 = IsEnabledMessage + 15;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessage;
    }

    @Override // br.com.xpinc.finance.transference.service.ITransferenceRequestHandler
    public final Single<XPDigitalAccountBody<WithdrawalContextResponse>> ColorUtils() {
        return (Single) IsEnabledMessage(fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), new Object[]{this}, fp.AnonymousClass4.ColorUtils(), 563317822, -563317820);
    }

    @Override // br.com.xpinc.finance.transference.service.ITransferenceRequestHandler
    public final Single<AccountDetailsResponse> ColorUtilsCompanion() {
        return (Single) IsEnabledMessage(fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), new Object[]{this}, fp.AnonymousClass4.ColorUtils(), 1296254811, -1296254806);
    }

    @Override // br.com.xpinc.finance.transference.service.ITransferenceRequestHandler
    public final Single<DigitalAccountLimitResponse> ColorUtils(double p0, String p1, int p2) {
        return (Single) IsEnabledMessage(fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), new Object[]{this, Double.valueOf(p0), p1, Integer.valueOf(p2)}, fp.AnonymousClass4.ColorUtils(), -1157781805, 1157781805);
    }

    @Override // br.com.xpinc.finance.transference.service.ITransferenceRequestHandler
    public final Single<XPDigitalAccountBody<DigitalAccountValidationDateResponse>> ColorUtils(String p0) {
        return (Single) IsEnabledMessage(fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), new Object[]{this, p0}, fp.AnonymousClass4.ColorUtils(), 1902626398, -1902626394);
    }

    public static /* synthetic */ XPDigitalAccountBody IsEnabledMessage(XPDigitalAccountResponse xPDigitalAccountResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        XPDigitalAccountBody xPDigitalAccountBodyWakelockPlusApi = WakelockPlusApi(xPDigitalAccountResponse);
        int i4 = IsEnabledMessage + 89;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return xPDigitalAccountBodyWakelockPlusApi;
    }

    public static /* synthetic */ XPDigitalAccountBody IsEnabledMessage(Function1 function1, Object obj) {
        return (XPDigitalAccountBody) IsEnabledMessage(fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), new Object[]{function1, obj}, fp.AnonymousClass4.ColorUtils(), -169701521, 169701522);
    }

    public static /* synthetic */ XPDigitalAccountBody FlutterError(XPDigitalAccountResponse xPDigitalAccountResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return WakelockPlusApiCompanion(xPDigitalAccountResponse);
        }
        WakelockPlusApiCompanion(xPDigitalAccountResponse);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ XPDigitalAccountBody ColorUtils(XPDigitalAccountResponse xPDigitalAccountResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        XPDigitalAccountBody xPDigitalAccountBodyColorUtilsCompanion = ColorUtilsCompanion(xPDigitalAccountResponse);
        int i4 = ColorUtils + 73;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return xPDigitalAccountBodyColorUtilsCompanion;
    }

    public static /* synthetic */ XPDigitalAccountBody IsEnabledMessageCompanion(XPDigitalAccountResponse xPDigitalAccountResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        XPDigitalAccountBody xPDigitalAccountBodyToggleMessageCompanion = ToggleMessageCompanion(xPDigitalAccountResponse);
        int i4 = IsEnabledMessage + 35;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 58 / 0;
        }
        return xPDigitalAccountBodyToggleMessageCompanion;
    }

    public static /* synthetic */ XPDigitalAccountBody FlutterError(Function1 function1, Object obj) {
        return (XPDigitalAccountBody) IsEnabledMessage(fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), new Object[]{function1, obj}, fp.AnonymousClass4.ColorUtils(), 105906343, -105906340);
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[From.values().length];
            try {
                iArr[From.INVESTMENT_ACCOUNT.ordinal()] = 1;
                int i = ColorUtils + 29;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[From.DIGITAL_ACCOUNT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = IsEnabledMessage + 3;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public static /* synthetic */ XPDigitalAccountBody ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        XPDigitalAccountBody xPDigitalAccountBodyIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i4 = IsEnabledMessage + 81;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return xPDigitalAccountBodyIsEnabledMessageCompanion;
    }

    public static /* synthetic */ XPDigitalAccountBody ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ToggleMessage(function1, obj);
        }
        ToggleMessage(function1, obj);
        throw null;
    }
}
