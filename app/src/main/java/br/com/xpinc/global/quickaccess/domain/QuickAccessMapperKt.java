package br.com.xpinc.global.quickaccess.domain;

import br.com.xpinc.commons.xpuzzle.view.collectionshortcut.ShortcutItem;
import br.com.xpinc.global.quickaccess.data.service.model.QuickAccessVO;
import br.com.xpinc.global.quickaccess.data.service.model.ShortcutVO;
import br.com.xpinc.global.quickaccess.domain.model.QuickAccessContent;
import br.com.xpinc.mobile.commons.widgets.extension.ViewExtensionKt;
import br.com.xpinc.mobile.commons.widgets.presentation.builder.WidgetContent;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.xpinc.soma.view.StateComponent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0007*\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/global/quickaccess/data/service/model/QuickAccessVO;", "Lbr/com/xpinc/global/quickaccess/domain/model/QuickAccessContent;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/global/quickaccess/data/service/model/QuickAccessVO;)Lbr/com/xpinc/global/quickaccess/domain/model/QuickAccessContent;", "Lbr/com/xpinc/mobile/commons/widgets/presentation/builder/WidgetContent;", "ColorUtils", "(Lbr/com/xpinc/mobile/commons/widgets/presentation/builder/WidgetContent;)Lbr/com/xpinc/global/quickaccess/domain/model/QuickAccessContent;", "", "Lbr/com/xpinc/global/quickaccess/data/service/model/ShortcutVO;", "Lbr/com/xpinc/commons/xpuzzle/view/collectionshortcut/ShortcutItem;", "IsEnabledMessage", "(Ljava/util/List;)Ljava/util/List;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class QuickAccessMapperKt {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public static final QuickAccessContent IsEnabledMessageCompanion(QuickAccessVO quickAccessVO) {
        int i = 2 % 2;
        QuickAccessContent quickAccessContent = new QuickAccessContent(StateComponent.State.ColorUtilsCompanion, "", quickAccessVO);
        int i2 = ColorUtils + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return quickAccessContent;
    }

    public static final QuickAccessContent ColorUtils(WidgetContent widgetContent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(widgetContent, "");
        StateComponent.State stateFlutterError = ViewExtensionKt.FlutterError(widgetContent.getWidget().getState());
        String message = widgetContent.getWidget().getMessage();
        Object data = widgetContent.getWidget().getData();
        QuickAccessVO quickAccessVO = null;
        if (data != null) {
            Object objConvertValue = new ObjectMapper().convertValue(data, (Class<Object>) QuickAccessVO.class);
            if (objConvertValue == null) {
                throw new NullPointerException("null cannot be cast to non-null type br.com.xpinc.global.quickaccess.data.service.model.QuickAccessVO");
            }
            int i2 = ColorUtils + 103;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            quickAccessVO = (QuickAccessVO) objConvertValue;
            int i4 = i3 + 15;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        } else {
            int i6 = IsEnabledMessageCompanion + 75;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 3 % 5;
            }
        }
        return new QuickAccessContent(stateFlutterError, message, quickAccessVO);
    }

    public static final List<ShortcutItem> IsEnabledMessage(List<ShortcutVO> list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        List<ShortcutVO> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (ShortcutVO shortcutVO : list2) {
            int i2 = IsEnabledMessageCompanion + 111;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            String tag = shortcutVO.getTag();
            String action = shortcutVO.getAction();
            String title = shortcutVO.getTitle();
            Boolean boolIsLoading = shortcutVO.isLoading();
            Integer badgeCount = shortcutVO.getBadgeCount();
            arrayList.add(new ShortcutItem(title, shortcutVO.getImage(), action, tag, boolIsLoading, shortcutVO.isHighlighted(), Integer.valueOf(badgeCount != null ? badgeCount.intValue() : 0), shortcutVO.getAnalytics()));
            int i4 = ColorUtils + 19;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        return arrayList;
    }
}
