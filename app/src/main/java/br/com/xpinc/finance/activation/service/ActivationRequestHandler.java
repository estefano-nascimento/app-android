package br.com.xpinc.finance.activation.service;

import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.finance.activation.service.api.IActivationAccountService;
import br.com.xpinc.finance.activation.service.model.ActivationRequestWithAntiFraud;
import br.com.xpinc.finance.activation.service.model.ActivationRequestWithBiometry;
import br.com.xpinc.finance.activation.service.model.ActivationRequestWithOtp;
import br.com.xpinc.finance.activation.service.model.ActivationResponse;
import br.com.xpinc.finance.activation.service.model.BankAccountStatusResponse;
import br.com.xpinc.finance.activation.service.model.BankActivationTermResponse;
import br.com.xpinc.finance.activation.service.model.BannerResponse;
import br.com.xpinc.finance.activation.service.model.DigitalAccountWaitListResponse;
import br.com.xpinc.finance.activation.service.model.DigitalAccountWaitListResponseException;
import br.com.xpinc.finance.activation.service.model.cards.TermAndConditionContentResponse;
import br.com.xpinc.finance.service.core.mapper.XPFinanceBodyExtKt;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.service.core.model.exceptions.NotInitializedException;
import br.com.xpinc.finance.service.core.request.RequestHandler;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import com.google.apphosting.datastore.testing.DatastoreTestTrace;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\n\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\n\u0010\u0011J#\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\b2\u0006\u0010\u0003\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\b2\u0006\u0010\u0003\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001d0\bH\u0016¢\u0006\u0004\b\u0018\u0010\u000bJ\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001e0\bH\u0016¢\u0006\u0004\b\u001b\u0010\u000bJ\u001b\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00130\bH\u0016¢\u0006\u0004\b\u0015\u0010\u000bJ\u001b\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u00130\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\n\u0010!R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\""}, d2 = {"Lbr/com/xpinc/finance/activation/service/ActivationRequestHandler;", "Lbr/com/xpinc/finance/activation/service/IActivationRequestHandler;", "Lbr/com/xpinc/finance/activation/service/api/IActivationAccountService;", "p0", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "p1", "<init>", "(Lbr/com/xpinc/finance/activation/service/api/IActivationAccountService;Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/activation/service/model/BannerResponse;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "", "Lbr/com/xpinc/finance/activation/service/model/cards/TermAndConditionContentResponse;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lio/reactivex/Completable;", "(Ljava/lang/String;)Lio/reactivex/Completable;", "Lbr/com/xpinc/finance/activation/service/model/ActivationRequestWithOtp;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/activation/service/model/ActivationResponse;", "FlutterError", "(Lbr/com/xpinc/finance/activation/service/model/ActivationRequestWithOtp;)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/activation/service/model/ActivationRequestWithBiometry;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/activation/service/model/ActivationRequestWithBiometry;)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/activation/service/model/ActivationRequestWithAntiFraud;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/activation/service/model/ActivationRequestWithAntiFraud;)Lio/reactivex/Completable;", "Lbr/com/xpinc/finance/activation/service/model/DigitalAccountWaitListResponse;", "", "Lbr/com/xpinc/finance/activation/service/model/BankAccountStatusResponse;", "Lbr/com/xpinc/finance/activation/service/model/BankActivationTermResponse;", "Lbr/com/xpinc/finance/activation/service/api/IActivationAccountService;", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ActivationRequestHandler implements IActivationRequestHandler {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final UserSessionManager FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IActivationAccountService ColorUtils;

    public static /* synthetic */ Object ColorUtils(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) throws NotInitializedException {
        int i7 = ~i5;
        int i8 = ~i2;
        int i9 = ~i3;
        int i10 = (~(i7 | i8 | i9)) | (~(i5 | i2));
        int i11 = ~(i3 | i2);
        int i12 = i10 | i11;
        int i13 = ~(i7 | i2);
        int i14 = i11 | i7 | (~(i8 | i9));
        int i15 = i5 + i2 + i6 + (1349231875 * i) + (1735201104 * i4);
        int i16 = i15 * i15;
        int i17 = ((-413510627) * i5) + 1558183936 + (237349861 * i2) + (i12 * 325430244) + (325430244 * i13) + ((-325430244) * i14) + ((-88080384) * i6) + ((-1337982976) * i) + (469762048 * i4) + (1272971264 * i16);
        int i18 = ((i5 * 236314795) - 374860141) + (i2 * 236313123) + (i12 * (-836)) + (i13 * (-836)) + (i14 * 836) + (i6 * 236313959) + (i * (-66979019)) + (i4 * (-1872492752)) + (i16 * (-417333248));
        int i19 = i17 + (i18 * i18 * 639631360);
        if (i19 == 1) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i19 == 2) {
            return IsEnabledMessage(objArr);
        }
        if (i19 != 3) {
            return FlutterError(objArr);
        }
        ActivationRequestHandler activationRequestHandler = (ActivationRequestHandler) objArr[0];
        ActivationRequestWithBiometry activationRequestWithBiometry = (ActivationRequestWithBiometry) objArr[1];
        int i20 = 2 % 2;
        int i21 = IsEnabledMessage + 93;
        ColorUtils = i21 % 128;
        int i22 = i21 % 2;
        Intrinsics.checkNotNullParameter(activationRequestWithBiometry, "");
        RequestHandler.Companion companion = RequestHandler.INSTANCE;
        Single singleColorUtilsCompanion = XPFinanceBodyExtKt.ColorUtilsCompanion(RequestHandler.Companion.IsEnabledMessage(activationRequestHandler.ColorUtils.IsEnabledMessage(ActivationRequestWithBiometry.copy$default(activationRequestWithBiometry, null, false, activationRequestHandler.FlutterError.ColorUtilsCompanion(), 3, null))).FlutterError(DatastoreTestTrace.FirestoreV1Action.DATABASE_CONTENTS_BEFORE_ACTION_FIELD_NUMBER).IsEnabledMessage());
        int i23 = ColorUtils + 45;
        IsEnabledMessage = i23 % 128;
        int i24 = i23 % 2;
        return singleColorUtilsCompanion;
    }

    public ActivationRequestHandler(IActivationAccountService iActivationAccountService, UserSessionManager userSessionManager) {
        Intrinsics.checkNotNullParameter(iActivationAccountService, "");
        Intrinsics.checkNotNullParameter(userSessionManager, "");
        this.ColorUtils = iActivationAccountService;
        this.FlutterError = userSessionManager;
    }

    @Override // br.com.xpinc.finance.activation.service.IActivationRequestHandler
    public final Single<BannerResponse> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RequestHandler.Companion companion = RequestHandler.INSTANCE;
        Single<BannerResponse> singleIsEnabledMessage = RequestHandler.Companion.IsEnabledMessage(this.ColorUtils.FlutterError()).FlutterError(DatastoreTestTrace.FirestoreV1Action.MATCHING_DOCUMENTS_FIELD_NUMBER).IsEnabledMessage();
        int i4 = ColorUtils + 47;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessage;
    }

    @Override // br.com.xpinc.finance.activation.service.IActivationRequestHandler
    public final Single<TermAndConditionContentResponse> ColorUtils(String p0) {
        Single<TermAndConditionContentResponse> singleIsEnabledMessage;
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            RequestHandler.Companion companion = RequestHandler.INSTANCE;
            singleIsEnabledMessage = RequestHandler.Companion.IsEnabledMessage(this.ColorUtils.IsEnabledMessageCompanion(p0)).IsEnabledMessage();
            int i3 = 64 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            RequestHandler.Companion companion2 = RequestHandler.INSTANCE;
            singleIsEnabledMessage = RequestHandler.Companion.IsEnabledMessage(this.ColorUtils.IsEnabledMessageCompanion(p0)).IsEnabledMessage();
        }
        int i4 = IsEnabledMessage + 19;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessage;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        ActivationRequestHandler activationRequestHandler = (ActivationRequestHandler) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            RequestHandler.Companion companion = RequestHandler.INSTANCE;
            RequestHandler.Companion.IsEnabledMessage(activationRequestHandler.ColorUtils.ColorUtilsCompanion(str)).ColorUtils();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        RequestHandler.Companion companion2 = RequestHandler.INSTANCE;
        Completable completableColorUtils = RequestHandler.Companion.IsEnabledMessage(activationRequestHandler.ColorUtils.ColorUtilsCompanion(str)).ColorUtils();
        int i3 = IsEnabledMessage + 5;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return completableColorUtils;
    }

    @Override // br.com.xpinc.finance.activation.service.IActivationRequestHandler
    public final Single<XPDigitalAccountBody<ActivationResponse>> FlutterError(ActivationRequestWithOtp p0) throws NotInitializedException {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RequestHandler.Companion companion = RequestHandler.INSTANCE;
        Single<XPDigitalAccountBody<ActivationResponse>> singleColorUtilsCompanion = XPFinanceBodyExtKt.ColorUtilsCompanion(RequestHandler.Companion.IsEnabledMessage(this.ColorUtils.IsEnabledMessage(ActivationRequestWithOtp.copy$default(p0, null, null, false, this.FlutterError.ColorUtilsCompanion(), 7, null))).FlutterError(DatastoreTestTrace.FirestoreV1Action.DATABASE_CONTENTS_BEFORE_ACTION_FIELD_NUMBER).IsEnabledMessage());
        int i4 = IsEnabledMessage + 75;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return singleColorUtilsCompanion;
        }
        throw null;
    }

    private static final CompletableSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        CompletableSource completableSource = (CompletableSource) function1.invoke(obj);
        int i4 = IsEnabledMessage + 111;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 76 / 0;
        }
        return completableSource;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        ActivationRequestHandler activationRequestHandler = (ActivationRequestHandler) objArr[0];
        ActivationRequestWithAntiFraud activationRequestWithAntiFraud = (ActivationRequestWithAntiFraud) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(activationRequestWithAntiFraud, "");
        Single<Response<Void>> singleColorUtils = activationRequestHandler.ColorUtils.ColorUtils(activationRequestWithAntiFraud);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.activation.service.ActivationRequestHandler$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 61;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                CompletableSource completableSourceFlutterError = ActivationRequestHandler.FlutterError((Response) obj);
                int i5 = IsEnabledMessage + 29;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return completableSourceFlutterError;
            }
        };
        Completable completableFlatMapCompletable = singleColorUtils.flatMapCompletable(new Function() { // from class: br.com.xpinc.finance.activation.service.ActivationRequestHandler$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 67;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                CompletableSource completableSourceIsEnabledMessage = ActivationRequestHandler.IsEnabledMessage(function1, obj);
                int i5 = FlutterError + 119;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return completableSourceIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "");
        int i2 = IsEnabledMessage + 77;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return completableFlatMapCompletable;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final CompletableSource ColorUtils(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        int iCode = response.rawResponse.code();
        if (iCode == 202) {
            int i4 = ColorUtils + 23;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return Completable.complete();
        }
        StringBuilder sb = new StringBuilder("Erro na ativação, code ");
        sb.append(iCode);
        Completable completableError = Completable.error(new RuntimeException(sb.toString()));
        int i6 = ColorUtils + 65;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return completableError;
    }

    private static final DigitalAccountWaitListResponse ToggleMessage(Function1 function1, Object obj) {
        DigitalAccountWaitListResponse digitalAccountWaitListResponse;
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            digitalAccountWaitListResponse = (DigitalAccountWaitListResponse) function1.invoke(obj);
            int i3 = 24 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            digitalAccountWaitListResponse = (DigitalAccountWaitListResponse) function1.invoke(obj);
        }
        int i4 = IsEnabledMessage + 61;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountWaitListResponse;
    }

    @Override // br.com.xpinc.finance.activation.service.IActivationRequestHandler
    public final Single<DigitalAccountWaitListResponse> ColorUtilsCompanion() {
        int i = 2 % 2;
        Single<Response<Void>> singleIsEnabledMessage = this.ColorUtils.IsEnabledMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.activation.service.ActivationRequestHandler$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws DigitalAccountWaitListResponseException {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 11;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountWaitListResponse digitalAccountWaitListResponseIsEnabledMessage = ActivationRequestHandler.IsEnabledMessage((Response) obj);
                if (i4 != 0) {
                    int i5 = 96 / 0;
                }
                int i6 = IsEnabledMessageCompanion + 59;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    return digitalAccountWaitListResponseIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.finance.activation.service.ActivationRequestHandler$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 21;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountWaitListResponse digitalAccountWaitListResponseColorUtilsCompanion = ActivationRequestHandler.ColorUtilsCompanion(function1, obj);
                int i5 = IsEnabledMessageCompanion + 67;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 99 / 0;
                }
                return digitalAccountWaitListResponseColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtils + 111;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final DigitalAccountWaitListResponse ToggleMessage(Response response) throws DigitalAccountWaitListResponseException {
        DigitalAccountWaitListResponse digitalAccountWaitListResponse;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        int iCode = response.rawResponse.code();
        if (iCode == 200) {
            digitalAccountWaitListResponse = DigitalAccountWaitListResponse.ALREADY_IN_WAIT_LIST;
        } else {
            if (iCode != 201) {
                throw new DigitalAccountWaitListResponseException(iCode);
            }
            int i2 = ColorUtils + 43;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            digitalAccountWaitListResponse = DigitalAccountWaitListResponse.INSERTED_IN_WAIT_LIST;
        }
        int i4 = IsEnabledMessage + 87;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountWaitListResponse;
    }

    private static final Boolean ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Boolean) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xpinc.finance.activation.service.IActivationRequestHandler
    public final Single<Boolean> IsEnabledMessage() {
        int i = 2 % 2;
        Single<Response<Void>> singleIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.activation.service.ActivationRequestHandler$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 59;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolIsEnabledMessageCompanion = ActivationRequestHandler.IsEnabledMessageCompanion((Response) obj);
                int i5 = IsEnabledMessageCompanion + 25;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return boolIsEnabledMessageCompanion;
            }
        };
        Single map = singleIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.finance.activation.service.ActivationRequestHandler$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 103;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolIsEnabledMessageCompanion = ActivationRequestHandler.IsEnabledMessageCompanion(function1, obj);
                if (i4 != 0) {
                    int i5 = 31 / 0;
                }
                return boolIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessage + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b A[PHI: r3
      0x002b: PHI (r3v3 int) = (r3v2 int), (r3v16 int) binds: [B:8:0x0029, B:5:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final java.lang.Boolean ColorUtilsCompanion(retrofit2.Response r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.activation.service.ActivationRequestHandler.ColorUtils
            int r1 = r1 + 33
            int r2 = r1 % 128
            br.com.xpinc.finance.activation.service.ActivationRequestHandler.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            okhttp3.Response r3 = r3.rawResponse
            int r3 = r3.code()
            r1 = 7645(0x1ddd, float:1.0713E-41)
            if (r3 == r1) goto L40
            goto L2b
        L1e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            okhttp3.Response r3 = r3.rawResponse
            int r3 = r3.code()
            r1 = 200(0xc8, float:2.8E-43)
            if (r3 == r1) goto L40
        L2b:
            r1 = 204(0xcc, float:2.86E-43)
            if (r3 != r1) goto L3a
            int r3 = br.com.xpinc.finance.activation.service.ActivationRequestHandler.ColorUtils
            int r3 = r3 + 89
            int r1 = r3 % 128
            br.com.xpinc.finance.activation.service.ActivationRequestHandler.IsEnabledMessage = r1
            int r3 = r3 % r0
            r3 = 0
            goto L4a
        L3a:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            r3.<init>()
            throw r3
        L40:
            int r3 = br.com.xpinc.finance.activation.service.ActivationRequestHandler.ColorUtils
            int r3 = r3 + 101
            int r1 = r3 % 128
            br.com.xpinc.finance.activation.service.ActivationRequestHandler.IsEnabledMessage = r1
            int r3 = r3 % r0
            r3 = 1
        L4a:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.activation.service.ActivationRequestHandler.ColorUtilsCompanion(retrofit2.Response):java.lang.Boolean");
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) throws NotInitializedException {
        ActivationRequestHandler activationRequestHandler = (ActivationRequestHandler) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            RequestHandler.Companion companion = RequestHandler.INSTANCE;
            Single singleColorUtilsCompanion = XPFinanceBodyExtKt.ColorUtilsCompanion(RequestHandler.Companion.IsEnabledMessage(activationRequestHandler.ColorUtils.ColorUtilsCompanion()).IsEnabledMessage());
            int i3 = ColorUtils + 21;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                return singleColorUtilsCompanion;
            }
            obj.hashCode();
            throw null;
        }
        RequestHandler.Companion companion2 = RequestHandler.INSTANCE;
        XPFinanceBodyExtKt.ColorUtilsCompanion(RequestHandler.Companion.IsEnabledMessage(activationRequestHandler.ColorUtils.ColorUtilsCompanion()).IsEnabledMessage());
        throw null;
    }

    @Override // br.com.xpinc.finance.activation.service.IActivationRequestHandler
    public final Single<XPDigitalAccountBody<BankActivationTermResponse>> ColorUtils() throws NotInitializedException {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RequestHandler.Companion companion = RequestHandler.INSTANCE;
        Single<XPDigitalAccountBody<BankActivationTermResponse>> singleColorUtilsCompanion = XPFinanceBodyExtKt.ColorUtilsCompanion(RequestHandler.Companion.IsEnabledMessage(this.ColorUtils.ColorUtils()).IsEnabledMessage());
        int i4 = IsEnabledMessage + 31;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return singleColorUtilsCompanion;
    }

    @Override // br.com.xpinc.finance.activation.service.IActivationRequestHandler
    public final Completable IsEnabledMessageCompanion(String p0) {
        return (Completable) ColorUtils(new Object[]{this, p0}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 257694433, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -257694432, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
    }

    @Override // br.com.xpinc.finance.activation.service.IActivationRequestHandler
    public final Single<XPDigitalAccountBody<BankAccountStatusResponse>> FlutterError() {
        return (Single) ColorUtils(new Object[]{this}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -1798790628, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1798790630, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
    }

    @Override // br.com.xpinc.finance.activation.service.IActivationRequestHandler
    public final Single<XPDigitalAccountBody<ActivationResponse>> ColorUtilsCompanion(ActivationRequestWithBiometry p0) {
        return (Single) ColorUtils(new Object[]{this, p0}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 923242778, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -923242775, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
    }

    @Override // br.com.xpinc.finance.activation.service.IActivationRequestHandler
    public final Completable IsEnabledMessage(ActivationRequestWithAntiFraud p0) {
        return (Completable) ColorUtils(new Object[]{this, p0}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), -2034063549, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 2034063549, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
    }

    public static /* synthetic */ DigitalAccountWaitListResponse ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            ToggleMessage(function1, obj);
            throw null;
        }
        DigitalAccountWaitListResponse digitalAccountWaitListResponseToggleMessage = ToggleMessage(function1, obj);
        int i3 = IsEnabledMessage + 53;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 76 / 0;
        }
        return digitalAccountWaitListResponseToggleMessage;
    }

    public static /* synthetic */ Boolean IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(function1, obj);
        }
        ColorUtils(function1, obj);
        throw null;
    }

    public static /* synthetic */ CompletableSource FlutterError(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceColorUtils = ColorUtils(response);
        int i4 = ColorUtils + 125;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return completableSourceColorUtils;
    }

    public static /* synthetic */ Boolean IsEnabledMessageCompanion(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtilsCompanion = ColorUtilsCompanion(response);
        int i4 = IsEnabledMessage + 95;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return boolColorUtilsCompanion;
    }

    public static /* synthetic */ DigitalAccountWaitListResponse IsEnabledMessage(Response response) throws DigitalAccountWaitListResponseException {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountWaitListResponse digitalAccountWaitListResponseToggleMessage = ToggleMessage(response);
        int i4 = IsEnabledMessage + 27;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return digitalAccountWaitListResponseToggleMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ CompletableSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        CompletableSource completableSourceFlutterError = FlutterError(function1, obj);
        int i3 = ColorUtils + 117;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return completableSourceFlutterError;
    }
}
