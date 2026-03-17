package br.com.xpinc.commons.xpuzzle.extracontent.domain.model.exception;

import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/extracontent/domain/model/exception/XPuzzlePositionNotFoundException;", "", "", "p0", "", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "p1", "<init>", "(ILjava/util/List;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPuzzlePositionNotFoundException extends Throwable {
    public XPuzzlePositionNotFoundException(int i, List<XPuzzleVO> list) {
        Intrinsics.checkNotNullParameter(list, "");
        StringBuilder sb = new StringBuilder("Could not find any component for position ");
        sb.append(i);
        sb.append(" into ");
        sb.append(list);
        sb.append(".");
        super(sb.toString());
    }
}
