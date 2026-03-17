package br.com.xpinc.commons.xpuzzle.components.renderer;

import br.com.xpinc.commons.xpuzzle.components.model.SomaShortcutVO;
import br.com.xpinc.commons.xpuzzle.view.collectionshortcut.ShortcutItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaShortcutVO;", "Lbr/com/xpinc/commons/xpuzzle/view/collectionshortcut/ShortcutItem;", "ColorUtilsCompanion", "(Ljava/util/List;)Ljava/util/List;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class CollectionShortcutsRendererKt {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public static final List<ShortcutItem> ColorUtilsCompanion(List<SomaShortcutVO> list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        List<SomaShortcutVO> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        int i2 = ColorUtils + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        for (SomaShortcutVO somaShortcutVO : list2) {
            String tag = somaShortcutVO.getTag();
            String action = somaShortcutVO.getAction();
            String title = somaShortcutVO.getTitle();
            Boolean boolIsLoading = somaShortcutVO.isLoading();
            int count = somaShortcutVO.getCount();
            arrayList.add(new ShortcutItem(title, somaShortcutVO.getImage(), action, tag, boolIsLoading, somaShortcutVO.isHighlighted(), Integer.valueOf(count), somaShortcutVO.getAnalytics()));
        }
        return arrayList;
    }
}
