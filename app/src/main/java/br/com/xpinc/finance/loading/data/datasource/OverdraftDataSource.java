package br.com.xpinc.finance.loading.data.datasource;

import br.com.xpinc.finance.digitalaccount.service.IDigitalAccountRequestHandler;
import br.com.xpinc.finance.digitalaccount.service.model.OverdraftResponse;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/loading/data/datasource/OverdraftDataSource;", "Lbr/com/xpinc/finance/loading/data/datasource/IFeatureDataSource;", "Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;", "p0", "<init>", "(Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OverdraftDataSource implements IFeatureDataSource {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IDigitalAccountRequestHandler FlutterError;

    @Inject
    public OverdraftDataSource(IDigitalAccountRequestHandler iDigitalAccountRequestHandler) {
        Intrinsics.checkNotNullParameter(iDigitalAccountRequestHandler, "");
        this.FlutterError = iDigitalAccountRequestHandler;
    }

    private static final CompletableSource ColorUtils(OverdraftResponse overdraftResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(overdraftResponse, "");
        Completable completableComplete = Completable.complete();
        int i4 = ColorUtils + 49;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 86 / 0;
        }
        return completableComplete;
    }

    private static final CompletableSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        CompletableSource completableSource = (CompletableSource) function1.invoke(obj);
        int i4 = ColorUtils + 51;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return completableSource;
    }

    public static /* synthetic */ CompletableSource FlutterError(OverdraftResponse overdraftResponse) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceColorUtils = ColorUtils(overdraftResponse);
        int i4 = ColorUtils + 83;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return completableSourceColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ CompletableSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = ColorUtils + 29;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return completableSourceIsEnabledMessage;
        }
        throw null;
    }
}
