package br.com.xpinc.pix.withdraw.search.data.repository;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import br.com.xpinc.pix.pix_service.model.PixWithdrawCityResponse;
import br.com.xpinc.pix.pix_service.model.PixWithdrawStateResponse;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0096@¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\u0003\u001a\u00020\nH\u0096@¢\u0006\u0004\b\b\u0010\fR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/pix/withdraw/search/data/repository/PixWithdrawSearchRepository;", "Lbr/com/xpinc/pix/withdraw/search/data/repository/IPixWithdrawSearchRepository;", "Lbr/com/xpinc/pix/pix_service/api/IPixRequestHandler;", "p0", "<init>", "(Lbr/com/xpinc/pix/pix_service/api/IPixRequestHandler;)V", "", "Lbr/com/xpinc/pix/pix_service/model/PixWithdrawStateResponse;", "IsEnabledMessageCompanion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lbr/com/xpinc/pix/pix_service/model/PixWithdrawCityResponse;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ColorUtilsCompanion", "Lbr/com/xpinc/pix/pix_service/api/IPixRequestHandler;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixWithdrawSearchRepository implements IPixWithdrawSearchRepository {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final IPixRequestHandler ColorUtilsCompanion;

    @Inject
    public PixWithdrawSearchRepository(IPixRequestHandler iPixRequestHandler) {
        Intrinsics.checkNotNullParameter(iPixRequestHandler, "");
        this.ColorUtilsCompanion = iPixRequestHandler;
    }

    @Override // br.com.xpinc.pix.withdraw.search.data.repository.IPixWithdrawSearchRepository
    public final Object IsEnabledMessageCompanion(Continuation<? super List<PixWithdrawStateResponse>> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion.ColorUtilsCompanion(continuation);
        }
        this.ColorUtilsCompanion.ColorUtilsCompanion(continuation);
        throw null;
    }

    @Override // br.com.xpinc.pix.withdraw.search.data.repository.IPixWithdrawSearchRepository
    public final Object IsEnabledMessageCompanion(String str, Continuation<? super List<PixWithdrawCityResponse>> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage(str, continuation);
        int i4 = IsEnabledMessageCompanion + 5;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 26 / 0;
        }
        return objIsEnabledMessage;
    }
}
