package br.com.xpinc.finance.service.core.mapper;

import br.com.xpinc.finance.service.core.model.PaymentErrorType;
import br.com.xpinc.finance.service.core.model.ProcessErrorDetails;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountResponse;
import br.com.xpinc.finance.service.core.model.XPPaymentBody;
import br.com.xpinc.finance.service.core.model.XPPaymentResponse;
import br.com.xpinc.finance.service.core.model.exceptions.MappingException;
import br.com.xpinc.finance.service.core.model.exceptions.NotInitializedException;
import br.com.xpinc.finance.service.core.model.exceptions.ProcessErrorDetailsException;
import br.com.xpinc.finance.service.core.model.exceptions.ProcessErrorException;
import br.com.xpinc.finance.service.core.model.exceptions.ValidationErrorException;
import com.google.firebase.firestore.local.SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a#\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a1\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\t\"\u0004\b\u0000\u0010\u0000*\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0018\u00010\t¢\u0006\u0004\b\u0003\u0010\n"}, d2 = {"T", "Lbr/com/xpinc/finance/service/core/model/XPPaymentResponse;", "Lbr/com/xpinc/finance/service/core/model/XPPaymentBody;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/service/core/model/XPPaymentResponse;)Lbr/com/xpinc/finance/service/core/model/XPPaymentBody;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountResponse;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "FlutterError", "(Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountResponse;)Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lio/reactivex/Single;", "(Lio/reactivex/Single;)Lio/reactivex/Single;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class XPFinanceBodyExtKt {
    private static int ColorUtils = 1;
    private static int FlutterError;

    public static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i;
        int i9 = ~(i7 | i8);
        int i10 = (~(i7 | i3)) | i9 | (~(i8 | i3));
        int i11 = ~i3;
        int i12 = (~(i11 | i8 | i6)) | (~(i7 | i11 | i));
        int i13 = i6 + i + i4 + ((-195996979) * i2) + ((-904719387) * i5);
        int i14 = i13 * i13;
        int i15 = (i6 * 1886715248) + 940376064 + (1886715248 * i) + (i10 * (-42925423)) + (i9 * (-42925423)) + ((-42925423) * i12) + (1843789824 * i4) + ((-1389494272) * i2) + (1623064576 * i5) + (1510801408 * i14);
        int i16 = (i6 * 1590984816) + 1398186415 + (i * 1590984816) + (i10 * 737) + (i9 * 737) + (i12 * 737) + (i4 * 1590985553) + (i2 * (-1025631779)) + (i5 * 1121679989) + (i14 * 622657536);
        return i15 + ((i16 * i16) * (-1928134656)) != 1 ? ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr);
    }

    private static <T> XPPaymentBody<T> ColorUtilsCompanion(XPPaymentResponse<T> xPPaymentResponse) throws ProcessErrorException, MappingException, ValidationErrorException, ProcessErrorDetailsException {
        String message;
        String title;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPPaymentResponse, "");
        if (xPPaymentResponse.getResult() != null) {
            return new XPPaymentBody<>(xPPaymentResponse.getResult(), xPPaymentResponse.isParamValid(), xPPaymentResponse.getValidationErrorMessages(), xPPaymentResponse.getHasHandlerBeenProcessedWithoutErrors(), xPPaymentResponse.getProcessErrorMessages());
        }
        if (xPPaymentResponse.getProcessErrorDetails() == null) {
            if (!xPPaymentResponse.getProcessErrorMessages().isEmpty()) {
                throw new ProcessErrorException(xPPaymentResponse.toString(), (String) CollectionsKt.firstOrNull((List) xPPaymentResponse.getValidationErrorMessages()), (String) CollectionsKt.firstOrNull((List) xPPaymentResponse.getProcessErrorMessages()));
            }
            if (!xPPaymentResponse.getValidationErrorMessages().isEmpty()) {
                throw new ValidationErrorException(xPPaymentResponse.toString(), (String) CollectionsKt.firstOrNull((List) xPPaymentResponse.getValidationErrorMessages()), (String) CollectionsKt.firstOrNull((List) xPPaymentResponse.getValidationErrorMessages()));
            }
            throw new MappingException(xPPaymentResponse.toString(), null, 2, null);
        }
        ProcessErrorDetails processErrorDetails = (ProcessErrorDetails) CollectionsKt.firstOrNull((List) xPPaymentResponse.getProcessErrorDetails());
        if (processErrorDetails != null) {
            message = processErrorDetails.getMessage();
        } else {
            int i2 = ColorUtils + 15;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            message = null;
        }
        ProcessErrorDetails processErrorDetails2 = (ProcessErrorDetails) CollectionsKt.firstOrNull((List) xPPaymentResponse.getProcessErrorDetails());
        if (processErrorDetails2 != null) {
            int i4 = ColorUtils + 75;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            title = processErrorDetails2.getTitle();
        } else {
            title = null;
        }
        PaymentErrorType.Companion companion = PaymentErrorType.INSTANCE;
        ProcessErrorDetails processErrorDetails3 = (ProcessErrorDetails) CollectionsKt.firstOrNull((List) xPPaymentResponse.getProcessErrorDetails());
        PaymentErrorType paymentErrorTypeColorUtilsCompanion = PaymentErrorType.Companion.ColorUtilsCompanion(processErrorDetails3 != null ? Integer.valueOf(processErrorDetails3.getCodeType()) : null);
        ProcessErrorDetails processErrorDetails4 = (ProcessErrorDetails) CollectionsKt.firstOrNull((List) xPPaymentResponse.getProcessErrorDetails());
        throw new ProcessErrorDetailsException(message, title, paymentErrorTypeColorUtilsCompanion, processErrorDetails4 != null ? Integer.valueOf(processErrorDetails4.getCode()) : null);
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) throws MappingException, ValidationErrorException {
        XPDigitalAccountResponse xPDigitalAccountResponse = (XPDigitalAccountResponse) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xPDigitalAccountResponse, "");
            xPDigitalAccountResponse.getResult();
            throw null;
        }
        Intrinsics.checkNotNullParameter(xPDigitalAccountResponse, "");
        if (xPDigitalAccountResponse.getResult() == null) {
            if (!xPDigitalAccountResponse.getMessages().isEmpty()) {
                throw new ValidationErrorException(xPDigitalAccountResponse.toString(), (String) CollectionsKt.firstOrNull((List) xPDigitalAccountResponse.getMessages()), (String) CollectionsKt.firstOrNull((List) xPDigitalAccountResponse.getErrorMessages()));
            }
            throw new MappingException(xPDigitalAccountResponse.toString(), null, 2, null);
        }
        XPDigitalAccountBody xPDigitalAccountBody = new XPDigitalAccountBody(xPDigitalAccountResponse.getErrorMessages(), xPDigitalAccountResponse.isValid(), xPDigitalAccountResponse.getMessages(), xPDigitalAccountResponse.getResult());
        int i3 = FlutterError + 69;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return xPDigitalAccountBody;
    }

    private static final XPDigitalAccountBody FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) function1.invoke(obj);
        int i4 = FlutterError + 11;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return xPDigitalAccountBody;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final XPDigitalAccountBody ColorUtils(XPDigitalAccountResponse xPDigitalAccountResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDigitalAccountResponse, "");
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) ColorUtilsCompanion(new Object[]{xPDigitalAccountResponse}, 965167081, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -965167081);
        int i4 = FlutterError + 45;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return xPDigitalAccountBody;
    }

    public static final <T> Single<XPDigitalAccountBody<T>> ColorUtilsCompanion(Single<XPDigitalAccountResponse<T>> single) throws NotInitializedException {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (single != null) {
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.service.core.mapper.XPFinanceBodyExtKt$$ExternalSyntheticLambda0
                private static int FlutterError = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    int i3 = 2 % 2;
                    int i4 = FlutterError + 41;
                    IsEnabledMessage = i4 % 128;
                    XPDigitalAccountResponse xPDigitalAccountResponse = (XPDigitalAccountResponse) obj2;
                    if (i4 % 2 == 0) {
                        return XPFinanceBodyExtKt.IsEnabledMessageCompanion(xPDigitalAccountResponse);
                    }
                    XPFinanceBodyExtKt.IsEnabledMessageCompanion(xPDigitalAccountResponse);
                    throw null;
                }
            };
            Single<XPDigitalAccountBody<T>> single2 = (Single<XPDigitalAccountBody<T>>) single.map(new Function() { // from class: br.com.xpinc.finance.service.core.mapper.XPFinanceBodyExtKt$$ExternalSyntheticLambda1
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj2) {
                    int i3 = 2 % 2;
                    int i4 = ColorUtilsCompanion + 71;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    XPDigitalAccountBody xPDigitalAccountBodyIsEnabledMessage = XPFinanceBodyExtKt.IsEnabledMessage(function1, obj2);
                    int i6 = ColorUtilsCompanion + 35;
                    FlutterError = i6 % 128;
                    if (i6 % 2 != 0) {
                        int i7 = 94 / 0;
                    }
                    return xPDigitalAccountBodyIsEnabledMessage;
                }
            });
            if (single2 != null) {
                int i3 = FlutterError;
                int i4 = i3 + 25;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                int i6 = i3 + 11;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    return single2;
                }
                obj.hashCode();
                throw null;
            }
        }
        throw new NotInitializedException();
    }

    private static final XPPaymentBody IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (XPPaymentBody) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        XPPaymentBody xPPaymentBody = (XPPaymentBody) function1.invoke(obj);
        int i3 = 4 / 0;
        return xPPaymentBody;
    }

    private static final XPPaymentBody ColorUtils(XPPaymentResponse xPPaymentResponse) throws ProcessErrorException, MappingException, ValidationErrorException, ProcessErrorDetailsException {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPPaymentResponse, "");
        XPPaymentBody xPPaymentBodyColorUtilsCompanion = ColorUtilsCompanion(xPPaymentResponse);
        int i4 = FlutterError + 41;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return xPPaymentBodyColorUtilsCompanion;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(function1, obj);
        }
        IsEnabledMessageCompanion(function1, obj);
        throw null;
    }

    public static final <T> XPDigitalAccountBody<T> FlutterError(XPDigitalAccountResponse<T> xPDigitalAccountResponse) {
        return (XPDigitalAccountBody) ColorUtilsCompanion(new Object[]{xPDigitalAccountResponse}, 965167081, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -965167081);
    }

    public static /* synthetic */ XPDigitalAccountBody IsEnabledMessageCompanion(XPDigitalAccountResponse xPDigitalAccountResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        XPDigitalAccountBody xPDigitalAccountBodyColorUtils = ColorUtils(xPDigitalAccountResponse);
        int i4 = FlutterError + 111;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return xPDigitalAccountBodyColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ XPPaymentBody ColorUtils(Function1 function1, Object obj) {
        return (XPPaymentBody) ColorUtilsCompanion(new Object[]{function1, obj}, 1115140382, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -1115140381);
    }

    public static /* synthetic */ XPDigitalAccountBody IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(function1, obj);
            throw null;
        }
        XPDigitalAccountBody xPDigitalAccountBodyFlutterError = FlutterError(function1, obj);
        int i3 = FlutterError + 97;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 30 / 0;
        }
        return xPDigitalAccountBodyFlutterError;
    }

    public static /* synthetic */ XPPaymentBody IsEnabledMessage(XPPaymentResponse xPPaymentResponse) throws ProcessErrorException, MappingException, ValidationErrorException, ProcessErrorDetailsException {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        XPPaymentBody xPPaymentBodyColorUtils = ColorUtils(xPPaymentResponse);
        int i4 = FlutterError + 7;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 83 / 0;
        }
        return xPPaymentBodyColorUtils;
    }
}
