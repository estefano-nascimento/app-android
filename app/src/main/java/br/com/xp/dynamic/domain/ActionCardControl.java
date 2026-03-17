package br.com.xp.dynamic.domain;

import br.com.xp.dynamic.data.model.ButtonVO;
import br.com.xp.dynamic.data.model.CardVO;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/dynamic/domain/ActionCardControl;", "", "Lbr/com/xp/dynamic/data/model/CardVO;", "cardVO", "Lbr/com/xp/dynamic/data/model/ButtonVO;", "action", "", "onCardActionSelected", "(Lbr/com/xp/dynamic/data/model/CardVO;Lbr/com/xp/dynamic/data/model/ButtonVO;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ActionCardControl {
    void onCardActionSelected(CardVO cardVO, ButtonVO action);
}
