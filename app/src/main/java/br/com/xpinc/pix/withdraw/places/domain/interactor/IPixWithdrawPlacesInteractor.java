package br.com.xpinc.pix.withdraw.places.domain.interactor;

import br.com.xpinc.pix.withdraw.places.domain.model.PixWithdrawPlaces;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J>\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/pix/withdraw/places/domain/interactor/IPixWithdrawPlacesInteractor;", "", "", "p0", "", "p1", "p2", "p3", "p4", "", "Lbr/com/xpinc/pix/withdraw/places/domain/model/PixWithdrawPlaces;", "ColorUtilsCompanion", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IPixWithdrawPlacesInteractor {

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    Object ColorUtilsCompanion(String str, boolean z, boolean z2, String str2, String str3, Continuation<? super List<PixWithdrawPlaces>> continuation);
}
