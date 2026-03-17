package br.com.xpinc.finance.service.core.mapper;

import br.com.xpinc.finance.service.core.model.XPDigitalAccountPagingBody;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountPagingResponse;
import br.com.xpinc.finance.service.core.model.exceptions.MappingException;
import br.com.xpinc.finance.service.core.model.exceptions.ProcessErrorException;
import br.com.xpinc.finance.service.core.model.exceptions.ValidationErrorException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a#\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountPagingResponse;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountPagingBody;", "FlutterError", "(Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountPagingResponse;)Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountPagingBody;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class XPDigitalAccountPagingResponseExtKt {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    private static <T> XPDigitalAccountPagingBody<T> FlutterError(XPDigitalAccountPagingResponse<T> xPDigitalAccountPagingResponse) throws ProcessErrorException, MappingException, ValidationErrorException {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDigitalAccountPagingResponse, "");
        if (xPDigitalAccountPagingResponse.getResult() != null) {
            return new XPDigitalAccountPagingBody<>(xPDigitalAccountPagingResponse.getErrorMessages(), xPDigitalAccountPagingResponse.isValid(), xPDigitalAccountPagingResponse.getMessages(), xPDigitalAccountPagingResponse.getPagination(), xPDigitalAccountPagingResponse.getResult());
        }
        if (!xPDigitalAccountPagingResponse.getErrorMessages().isEmpty()) {
            throw new ProcessErrorException(xPDigitalAccountPagingResponse.toString(), (String) CollectionsKt.firstOrNull((List) xPDigitalAccountPagingResponse.getMessages()), (String) CollectionsKt.firstOrNull((List) xPDigitalAccountPagingResponse.getErrorMessages()));
        }
        int i4 = ColorUtils + 53;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0 ? !(!xPDigitalAccountPagingResponse.getMessages().isEmpty()) : !(!xPDigitalAccountPagingResponse.getMessages().isEmpty())) {
            throw new MappingException(xPDigitalAccountPagingResponse.toString(), null, 2, null);
        }
        throw new ValidationErrorException(xPDigitalAccountPagingResponse.toString(), (String) CollectionsKt.firstOrNull((List) xPDigitalAccountPagingResponse.getMessages()), (String) CollectionsKt.firstOrNull((List) xPDigitalAccountPagingResponse.getErrorMessages()));
    }

    private static final XPDigitalAccountPagingBody ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        XPDigitalAccountPagingBody xPDigitalAccountPagingBody = (XPDigitalAccountPagingBody) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 111;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 89 / 0;
        }
        return xPDigitalAccountPagingBody;
    }

    private static final XPDigitalAccountPagingBody ColorUtils(XPDigitalAccountPagingResponse xPDigitalAccountPagingResponse) throws ProcessErrorException, MappingException, ValidationErrorException {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDigitalAccountPagingResponse, "");
        XPDigitalAccountPagingBody xPDigitalAccountPagingBodyFlutterError = FlutterError(xPDigitalAccountPagingResponse);
        int i4 = ColorUtilsCompanion + 43;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return xPDigitalAccountPagingBodyFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ XPDigitalAccountPagingBody IsEnabledMessageCompanion(XPDigitalAccountPagingResponse xPDigitalAccountPagingResponse) throws ProcessErrorException, MappingException, ValidationErrorException {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        XPDigitalAccountPagingBody xPDigitalAccountPagingBodyColorUtils = ColorUtils(xPDigitalAccountPagingResponse);
        int i4 = ColorUtilsCompanion + 45;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 54 / 0;
        }
        return xPDigitalAccountPagingBodyColorUtils;
    }

    public static /* synthetic */ XPDigitalAccountPagingBody IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(function1, obj);
            throw null;
        }
        XPDigitalAccountPagingBody xPDigitalAccountPagingBodyColorUtils = ColorUtils(function1, obj);
        int i3 = ColorUtilsCompanion + 43;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return xPDigitalAccountPagingBodyColorUtils;
    }
}
