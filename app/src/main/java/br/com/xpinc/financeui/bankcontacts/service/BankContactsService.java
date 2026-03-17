package br.com.xpinc.financeui.bankcontacts.service;

import br.com.xpinc.finance.service.core.request.RequestHandler;
import br.com.xpinc.financeui.bankcontacts.service.api.BankContactsAPIService;
import br.com.xpinc.financeui.bankcontacts.service.model.ActionBoolResponse;
import br.com.xpinc.financeui.bankcontacts.service.model.BankContactResponse;
import br.com.xpinc.financeui.bankcontacts.service.model.BankContactsBaseResponse;
import br.com.xpinc.financeui.bankcontacts.service.model.BeneficiaryLimitResponse;
import br.com.xpinc.financeui.bankcontacts.service.model.ProductFilterEnum;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.rx2.RxSingleKt$$ExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u00072\u0006\u0010\u0003\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\t\u0010\u000eJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\nJ%\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00072\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/service/BankContactsService;", "Lbr/com/xpinc/financeui/bankcontacts/service/IBankContactsService;", "Lbr/com/xpinc/financeui/bankcontacts/service/api/BankContactsAPIService;", "p0", "<init>", "(Lbr/com/xpinc/financeui/bankcontacts/service/api/BankContactsAPIService;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/financeui/bankcontacts/service/model/BeneficiaryLimitResponse;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/financeui/bankcontacts/service/model/ProductFilterEnum;", "", "Lbr/com/xpinc/financeui/bankcontacts/service/model/BankContactResponse;", "(Lbr/com/xpinc/financeui/bankcontacts/service/model/ProductFilterEnum;)Lio/reactivex/Single;", "", "FlutterError", "p1", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/financeui/bankcontacts/service/api/BankContactsAPIService;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankContactsService implements IBankContactsService {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final BankContactsAPIService IsEnabledMessage;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = i2 | i5 | i7;
        int i9 = ~i2;
        int i10 = (~i5) | i7;
        int i11 = (~i10) | i9;
        int i12 = (~(i5 | i7 | i9)) | (~(i10 | i2));
        int i13 = i + i2 + i3 + (2053704882 * i4) + ((-167119771) * i6);
        int i14 = i13 * i13;
        int i15 = (((-385660469) * i) - 1543503872) + (1501345335 * i2) + (1203980746 * i8) + (i11 * (-1203980746)) + ((-1203980746) * i12) + ((-1589641216) * i3) + (511705088 * i4) + ((-1639972864) * i6) + (1278279680 * i14);
        int i16 = ((i * (-1228230693)) - 288632672) + (i2 * (-1228230521)) + (i8 * (-86)) + (i11 * 86) + (i12 * 86) + (i3 * (-1228230607)) + (i4 * 927583762) + (i6 * (-1784727723)) + (i14 * 1163984896);
        int i17 = i15 + (i16 * i16 * 992935936);
        if (i17 == 1) {
            return FlutterError(objArr);
        }
        if (i17 != 2) {
            return i17 != 3 ? ColorUtilsCompanion(objArr) : ColorUtils(objArr);
        }
        BankContactsService bankContactsService = (BankContactsService) objArr[0];
        ProductFilterEnum productFilterEnum = (ProductFilterEnum) objArr[1];
        int i18 = 2 % 2;
        Intrinsics.checkNotNullParameter(productFilterEnum, "");
        RequestHandler.Companion companion = RequestHandler.INSTANCE;
        Single singleIsEnabledMessage = RequestHandler.Companion.IsEnabledMessage(bankContactsService.IsEnabledMessage.IsEnabledMessage(productFilterEnum.getBackEndValue())).IsEnabledMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.service.BankContactsService$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i19 = 2 % 2;
                int i20 = IsEnabledMessage + 69;
                FlutterError = i20 % 128;
                int i21 = i20 % 2;
                List list = (List) BankContactsService.IsEnabledMessage(1403164926, -1403164923, new Object[]{(BankContactsBaseResponse) obj}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage());
                int i22 = FlutterError + 63;
                IsEnabledMessage = i22 % 128;
                int i23 = i22 % 2;
                return list;
            }
        };
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.financeui.bankcontacts.service.BankContactsService$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i19 = 2 % 2;
                int i20 = IsEnabledMessage + 1;
                ColorUtilsCompanion = i20 % 128;
                if (i20 % 2 == 0) {
                    BankContactsService.FlutterError(function1, obj);
                    throw null;
                }
                List listFlutterError = BankContactsService.FlutterError(function1, obj);
                int i21 = IsEnabledMessage + 29;
                ColorUtilsCompanion = i21 % 128;
                int i22 = i21 % 2;
                return listFlutterError;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i19 = IsEnabledMessage + 103;
        FlutterError = i19 % 128;
        int i20 = i19 % 2;
        return map;
    }

    public BankContactsService(BankContactsAPIService bankContactsAPIService) {
        Intrinsics.checkNotNullParameter(bankContactsAPIService, "");
        this.IsEnabledMessage = bankContactsAPIService;
    }

    private static final BeneficiaryLimitResponse FlutterError(BankContactsBaseResponse bankContactsBaseResponse) {
        BeneficiaryLimitResponse beneficiaryLimitResponse;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bankContactsBaseResponse, "");
            beneficiaryLimitResponse = (BeneficiaryLimitResponse) bankContactsBaseResponse.getResult();
            int i3 = 58 / 0;
        } else {
            Intrinsics.checkNotNullParameter(bankContactsBaseResponse, "");
            beneficiaryLimitResponse = (BeneficiaryLimitResponse) bankContactsBaseResponse.getResult();
        }
        int i4 = IsEnabledMessage + 33;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 10 / 0;
        }
        return beneficiaryLimitResponse;
    }

    private static final BeneficiaryLimitResponse ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (BeneficiaryLimitResponse) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xpinc.financeui.bankcontacts.service.IBankContactsService
    public final Single<BeneficiaryLimitResponse> ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RequestHandler.Companion companion = RequestHandler.INSTANCE;
        Single singleIsEnabledMessage = RequestHandler.Companion.IsEnabledMessage(this.IsEnabledMessage.FlutterError(p0)).IsEnabledMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.service.BankContactsService$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 37;
                IsEnabledMessage = i3 % 128;
                BankContactsBaseResponse bankContactsBaseResponse = (BankContactsBaseResponse) obj;
                Object[] objArr = new Object[1];
                if (i3 % 2 != 0) {
                    objArr[0] = bankContactsBaseResponse;
                    return (BeneficiaryLimitResponse) BankContactsService.IsEnabledMessage(-2108965008, 2108965008, objArr, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage());
                }
                objArr[0] = bankContactsBaseResponse;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<BeneficiaryLimitResponse> map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.financeui.bankcontacts.service.BankContactsService$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 107;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                BeneficiaryLimitResponse beneficiaryLimitResponseColorUtils = BankContactsService.ColorUtils(function1, obj);
                int i5 = ColorUtils + 67;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return beneficiaryLimitResponseColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessage + 13;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final List WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (List) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i3 = 14 / 0;
        return list;
    }

    private static final List ColorUtils(BankContactsBaseResponse bankContactsBaseResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(bankContactsBaseResponse, "");
            return (List) bankContactsBaseResponse.getResult();
        }
        Intrinsics.checkNotNullParameter(bankContactsBaseResponse, "");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Boolean ColorUtils(ActionBoolResponse actionBoolResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(actionBoolResponse, "");
        Boolean boolValueOf = Boolean.valueOf(actionBoolResponse.isValid());
        int i4 = FlutterError + 81;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 22 / 0;
        }
        return boolValueOf;
    }

    private static final Boolean ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        IsEnabledMessage = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i3 = IsEnabledMessage + 49;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return bool;
        }
        throw null;
    }

    @Override // br.com.xpinc.financeui.bankcontacts.service.IBankContactsService
    public final Single<Boolean> FlutterError(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RequestHandler.Companion companion = RequestHandler.INSTANCE;
        Single singleIsEnabledMessage = RequestHandler.Companion.IsEnabledMessage(this.IsEnabledMessage.ColorUtilsCompanion(p0)).IsEnabledMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.service.BankContactsService$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 57;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolIsEnabledMessageCompanion = BankContactsService.IsEnabledMessageCompanion((ActionBoolResponse) obj);
                if (i4 == 0) {
                    int i5 = 7 / 0;
                }
                return boolIsEnabledMessageCompanion;
            }
        };
        Single<Boolean> map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.financeui.bankcontacts.service.BankContactsService$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 5;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolIsEnabledMessage = BankContactsService.IsEnabledMessage(function1, obj);
                int i5 = ColorUtilsCompanion + 45;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return boolIsEnabledMessage;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = FlutterError + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Boolean IsEnabledMessage(ActionBoolResponse actionBoolResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(actionBoolResponse, "");
        Boolean boolValueOf = Boolean.valueOf(actionBoolResponse.isValid());
        int i4 = IsEnabledMessage + 93;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return boolValueOf;
        }
        throw null;
    }

    private static final Boolean IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        IsEnabledMessage = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i3 = IsEnabledMessage + 49;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return bool;
        }
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.financeui.bankcontacts.service.IBankContactsService
    public final Single<Boolean> ColorUtils(String p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        RequestHandler.Companion companion = RequestHandler.INSTANCE;
        Single singleIsEnabledMessage = RequestHandler.Companion.IsEnabledMessage(this.IsEnabledMessage.ColorUtils(p0, p1)).IsEnabledMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.service.BankContactsService$$ExternalSyntheticLambda6
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 37;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolColorUtilsCompanion = BankContactsService.ColorUtilsCompanion((ActionBoolResponse) obj);
                int i5 = IsEnabledMessageCompanion + 11;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return boolColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<Boolean> map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.financeui.bankcontacts.service.BankContactsService$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 41;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
                Boolean bool = (Boolean) BankContactsService.IsEnabledMessage(1601090898, -1601090897, new Object[]{function1, obj}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage());
                int i4 = IsEnabledMessage + 15;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return bool;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessage + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        BankContactsBaseResponse bankContactsBaseResponse = (BankContactsBaseResponse) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(bankContactsBaseResponse);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List listColorUtils = ColorUtils(bankContactsBaseResponse);
        int i3 = FlutterError + 23;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return listColorUtils;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i4 = FlutterError + 7;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return boolIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        BankContactsBaseResponse bankContactsBaseResponse = (BankContactsBaseResponse) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(bankContactsBaseResponse);
            throw null;
        }
        BeneficiaryLimitResponse beneficiaryLimitResponseFlutterError = FlutterError(bankContactsBaseResponse);
        int i3 = IsEnabledMessage + 23;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return beneficiaryLimitResponseFlutterError;
    }

    @Override // br.com.xpinc.financeui.bankcontacts.service.IBankContactsService
    public final Single<List<BankContactResponse>> ColorUtilsCompanion(ProductFilterEnum p0) {
        return (Single) IsEnabledMessage(830732873, -830732871, new Object[]{this, p0}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage());
    }

    public static /* synthetic */ Boolean IsEnabledMessageCompanion(ActionBoolResponse actionBoolResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtils = ColorUtils(actionBoolResponse);
        int i4 = FlutterError + 65;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return boolColorUtils;
    }

    public static /* synthetic */ List FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        List listWakelockPlusApi = WakelockPlusApi(function1, obj);
        int i4 = FlutterError + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return listWakelockPlusApi;
    }

    public static /* synthetic */ Boolean ColorUtilsCompanion(ActionBoolResponse actionBoolResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessage = IsEnabledMessage(actionBoolResponse);
        int i4 = FlutterError + 15;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return boolIsEnabledMessage;
    }

    public static /* synthetic */ Boolean IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessage = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            ToggleMessage(function1, obj);
            obj2.hashCode();
            throw null;
        }
        Boolean boolToggleMessage = ToggleMessage(function1, obj);
        int i3 = FlutterError + 91;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return boolToggleMessage;
        }
        throw null;
    }

    public static /* synthetic */ Boolean ColorUtilsCompanion(Function1 function1, Object obj) {
        return (Boolean) IsEnabledMessage(1601090898, -1601090897, new Object[]{function1, obj}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage());
    }

    public static /* synthetic */ BeneficiaryLimitResponse ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        BeneficiaryLimitResponse beneficiaryLimitResponseToggleMessageCompanion = ToggleMessageCompanion(function1, obj);
        int i4 = IsEnabledMessage + 121;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return beneficiaryLimitResponseToggleMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ BeneficiaryLimitResponse ColorUtilsCompanion(BankContactsBaseResponse bankContactsBaseResponse) {
        return (BeneficiaryLimitResponse) IsEnabledMessage(-2108965008, 2108965008, new Object[]{bankContactsBaseResponse}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage());
    }

    public static /* synthetic */ List IsEnabledMessageCompanion(BankContactsBaseResponse bankContactsBaseResponse) {
        return (List) IsEnabledMessage(1403164926, -1403164923, new Object[]{bankContactsBaseResponse}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage());
    }
}
