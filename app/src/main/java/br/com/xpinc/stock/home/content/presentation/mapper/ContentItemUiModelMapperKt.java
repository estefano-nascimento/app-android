package br.com.xpinc.stock.home.content.presentation.mapper;

import br.com.xpinc.stock.home.content.domain.model.ContentItem;
import br.com.xpinc.stock.home.content.presentation.model.ContentItemUiModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/content/domain/model/ContentItem;", "Lbr/com/xpinc/stock/home/content/presentation/model/ContentItemUiModel;", "FlutterError", "(Lbr/com/xpinc/stock/home/content/domain/model/ContentItem;)Lbr/com/xpinc/stock/home/content/presentation/model/ContentItemUiModel;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ContentItemUiModelMapperKt {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public static final ContentItemUiModel FlutterError(ContentItem contentItem) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(contentItem, "");
        ContentItemUiModel contentItemUiModel = new ContentItemUiModel(contentItem.getImageUrl(), contentItem.getTitle(), contentItem.getDescription(), contentItem.getUrl(), false);
        int i2 = ColorUtilsCompanion + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return contentItemUiModel;
    }
}
