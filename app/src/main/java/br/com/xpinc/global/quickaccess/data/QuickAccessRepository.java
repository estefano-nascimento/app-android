package br.com.xpinc.global.quickaccess.data;

import br.com.xpinc.global.quickaccess.data.service.model.QuickAccessVO;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J/\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/global/quickaccess/data/QuickAccessRepository;", "", "", "p0", "", "p1", "p2", "Lio/reactivex/Single;", "Lbr/com/xpinc/global/quickaccess/data/service/model/QuickAccessVO;", "IsEnabledMessageCompanion", "(Ljava/lang/String;II)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface QuickAccessRepository {
    Single<QuickAccessVO> IsEnabledMessageCompanion(String p0, int p1, int p2);
}
