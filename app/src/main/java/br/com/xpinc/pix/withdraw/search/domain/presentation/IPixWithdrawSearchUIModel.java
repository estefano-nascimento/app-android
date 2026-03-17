package br.com.xpinc.pix.withdraw.search.domain.presentation;

import br.com.xpinc.pix.withdraw.search.domain.model.PixWithdrawCity;
import br.com.xpinc.pix.withdraw.search.domain.model.PixWithdrawState;
import br.com.xpinc.pix.withdraw.search.domain.presentation.model.PixWithdrawCityVO;
import br.com.xpinc.pix.withdraw.search.domain.presentation.model.PixWithdrawStateVO;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H&¢\u0006\u0004\b\n\u0010\u0007"}, d2 = {"Lbr/com/xpinc/pix/withdraw/search/domain/presentation/IPixWithdrawSearchUIModel;", "", "", "Lbr/com/xpinc/pix/withdraw/search/domain/model/PixWithdrawState;", "p0", "Lbr/com/xpinc/pix/withdraw/search/domain/presentation/model/PixWithdrawStateVO;", "ColorUtils", "(Ljava/util/List;)Ljava/util/List;", "Lbr/com/xpinc/pix/withdraw/search/domain/model/PixWithdrawCity;", "Lbr/com/xpinc/pix/withdraw/search/domain/presentation/model/PixWithdrawCityVO;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IPixWithdrawSearchUIModel {
    List<PixWithdrawStateVO> ColorUtils(List<PixWithdrawState> p0);

    List<PixWithdrawCityVO> IsEnabledMessageCompanion(List<PixWithdrawCity> p0);
}
