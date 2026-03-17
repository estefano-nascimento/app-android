package com.adobe.marketing.mobile.aepcomposeui;

import com.adobe.marketing.mobile.aepcomposeui.state.SmallImageCardUIState;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.SmallImageTemplate;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\b"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/SmallImageUI;", "Lcom/adobe/marketing/mobile/aepcomposeui/BaseAepUI;", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/SmallImageTemplate;", "Lcom/adobe/marketing/mobile/aepcomposeui/state/SmallImageCardUIState;", MessagingConstants.ContentCard.UIKeys.TEMPLATE, "state", "<init>", "(Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/SmallImageTemplate;Lcom/adobe/marketing/mobile/aepcomposeui/state/SmallImageCardUIState;)V", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/SmallImageTemplate;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SmallImageUI extends BaseAepUI<SmallImageTemplate, SmallImageCardUIState> {
    public static final int $stable = 8;
    private final SmallImageTemplate template;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmallImageUI(SmallImageTemplate smallImageTemplate, SmallImageCardUIState smallImageCardUIState) {
        super(smallImageTemplate, smallImageCardUIState, null);
        Intrinsics.checkNotNullParameter(smallImageTemplate, "");
        Intrinsics.checkNotNullParameter(smallImageCardUIState, "");
        this.template = smallImageTemplate;
    }
}
