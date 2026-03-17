package br.com.xpinc.commons.xpuzzle.extracontent.domain;

import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\tH&¢\u0006\u0004\b\f\u0010\rJ%\u0010\f\u001a\u00020\u00052\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\b\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\u000eJ%\u0010\u000f\u001a\u00020\u00052\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\b\u001a\u00020\u000bH&¢\u0006\u0004\b\u000f\u0010\u000e"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/extracontent/domain/XPuzzleUseCase;", "", "", "p0", "Lio/reactivex/Single;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "p1", "", "p2", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Ljava/lang/Integer;", "(Ljava/util/List;I)Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface XPuzzleUseCase {
    XPuzzleVO ColorUtils(List<XPuzzleVO> p0, int p1);

    Single<XPuzzleVO> ColorUtilsCompanion(String p0);

    XPuzzleVO IsEnabledMessageCompanion(List<XPuzzleVO> p0, int p1);

    Integer IsEnabledMessageCompanion(String p0, String p1, List<XPuzzleVO> p2);
}
