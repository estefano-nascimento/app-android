package br.com.xpinc.pix.withdraw.places.data;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import br.com.xpinc.pix.pix_service.model.PixWithdrawPlacesResponse;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J>\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/pix/withdraw/places/data/PixWithdrawPlacesRepository;", "Lbr/com/xpinc/pix/withdraw/places/data/IPixWithdrawPlacesRepository;", "Lbr/com/xpinc/pix/pix_service/api/IPixRequestHandler;", "p0", "<init>", "(Lbr/com/xpinc/pix/pix_service/api/IPixRequestHandler;)V", "", "", "p1", "p2", "p3", "p4", "", "Lbr/com/xpinc/pix/pix_service/model/PixWithdrawPlacesResponse;", "IsEnabledMessage", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/pix/pix_service/api/IPixRequestHandler;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixWithdrawPlacesRepository implements IPixWithdrawPlacesRepository {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final IPixRequestHandler IsEnabledMessageCompanion;

    @Inject
    public PixWithdrawPlacesRepository(IPixRequestHandler iPixRequestHandler) {
        Intrinsics.checkNotNullParameter(iPixRequestHandler, "");
        this.IsEnabledMessageCompanion = iPixRequestHandler;
    }

    @Override // br.com.xpinc.pix.withdraw.places.data.IPixWithdrawPlacesRepository
    public final Object IsEnabledMessage(String str, boolean z, boolean z2, String str2, String str3, Continuation<? super List<PixWithdrawPlacesResponse>> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion.ColorUtilsCompanion(str, z, z2, str2, str3, continuation);
        }
        this.IsEnabledMessageCompanion.ColorUtilsCompanion(str, z, z2, str2, str3, continuation);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
