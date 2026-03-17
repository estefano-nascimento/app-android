package br.com.xp.dynamic.presentation.adapter.renderers;

import br.com.xp.dynamic.data.model.OptionPreviewVO;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0004"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/OptionPreviewWithButtonControl;", "", "", "onFilterOptionClicked", "()V", "Lbr/com/xp/dynamic/data/model/OptionPreviewVO;", "optionPreviewVO", "onMoreOptionClicked", "(Lbr/com/xp/dynamic/data/model/OptionPreviewVO;)V", "onHintClicked"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface OptionPreviewWithButtonControl {
    void onFilterOptionClicked();

    void onHintClicked();

    void onMoreOptionClicked(OptionPreviewVO optionPreviewVO);
}
