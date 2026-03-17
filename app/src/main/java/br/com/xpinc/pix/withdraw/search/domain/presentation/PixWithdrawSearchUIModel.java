package br.com.xpinc.pix.withdraw.search.domain.presentation;

import br.com.xpinc.pix.withdraw.search.domain.model.PixWithdrawCity;
import br.com.xpinc.pix.withdraw.search.domain.model.PixWithdrawState;
import br.com.xpinc.pix.withdraw.search.domain.presentation.model.PixWithdrawCityVO;
import br.com.xpinc.pix.withdraw.search.domain.presentation.model.PixWithdrawStateVO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\n0\u0004H\u0016¢\u0006\u0004\b\f\u0010\t"}, d2 = {"Lbr/com/xpinc/pix/withdraw/search/domain/presentation/PixWithdrawSearchUIModel;", "Lbr/com/xpinc/pix/withdraw/search/domain/presentation/IPixWithdrawSearchUIModel;", "<init>", "()V", "", "Lbr/com/xpinc/pix/withdraw/search/domain/model/PixWithdrawState;", "p0", "Lbr/com/xpinc/pix/withdraw/search/domain/presentation/model/PixWithdrawStateVO;", "ColorUtils", "(Ljava/util/List;)Ljava/util/List;", "Lbr/com/xpinc/pix/withdraw/search/domain/model/PixWithdrawCity;", "Lbr/com/xpinc/pix/withdraw/search/domain/presentation/model/PixWithdrawCityVO;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixWithdrawSearchUIModel implements IPixWithdrawSearchUIModel {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    @Inject
    public PixWithdrawSearchUIModel() {
    }

    @Override // br.com.xpinc.pix.withdraw.search.domain.presentation.IPixWithdrawSearchUIModel
    public final List<PixWithdrawStateVO> ColorUtils(List<PixWithdrawState> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        List<PixWithdrawState> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        int i2 = ColorUtilsCompanion + 75;
        while (true) {
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            if (!it.hasNext()) {
                return arrayList;
            }
            PixWithdrawState pixWithdrawState = (PixWithdrawState) it.next();
            arrayList.add(new PixWithdrawStateVO(pixWithdrawState.getState(), pixWithdrawState.getName()));
            i2 = ColorUtilsCompanion + 103;
        }
    }

    @Override // br.com.xpinc.pix.withdraw.search.domain.presentation.IPixWithdrawSearchUIModel
    public final List<PixWithdrawCityVO> IsEnabledMessageCompanion(List<PixWithdrawCity> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        List<PixWithdrawCity> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (PixWithdrawCity pixWithdrawCity : list) {
            arrayList.add(new PixWithdrawCityVO(pixWithdrawCity.getId(), pixWithdrawCity.getName()));
            int i2 = ColorUtils + 35;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        return arrayList;
    }
}
