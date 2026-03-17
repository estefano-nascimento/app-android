package br.com.xpinc.pix.withdraw.search.domain.interactor;

import br.com.xpinc.pix.withdraw.search.domain.model.PixWithdrawCity;
import br.com.xpinc.pix.withdraw.search.domain.model.PixWithdrawState;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\u0006\u0010\u0007\u001a\u00020\u0006H¦@¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/pix/withdraw/search/domain/interactor/IPixWithdrawSearchInteractor;", "", "", "Lbr/com/xpinc/pix/withdraw/search/domain/model/PixWithdrawState;", "IsEnabledMessage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "p0", "Lbr/com/xpinc/pix/withdraw/search/domain/model/PixWithdrawCity;", "ColorUtils", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IPixWithdrawSearchInteractor {
    Object ColorUtils(String str, Continuation<? super List<PixWithdrawCity>> continuation);

    Object IsEnabledMessage(Continuation<? super List<PixWithdrawState>> continuation);
}
