package com.adobe.marketing.mobile.aepcomposeui;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import com.adobe.marketing.mobile.aepcomposeui.state.AepCardUIState;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005B\u0019\b\u0004\u0012\u0006\u0010\u0006\u001a\u00028\u0000\u0012\u0006\u0010\u0007\u001a\u00028\u0001¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0006\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015\u0082\u0001\u0003\u0016\u0017\u0018"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/BaseAepUI;", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;", "T", "Lcom/adobe/marketing/mobile/aepcomposeui/state/AepCardUIState;", "S", "Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;", MessagingConstants.ContentCard.UIKeys.TEMPLATE, "state", "<init>", "(Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;Lcom/adobe/marketing/mobile/aepcomposeui/state/AepCardUIState;)V", "getState", "()Lcom/adobe/marketing/mobile/aepcomposeui/state/AepCardUIState;", "getTemplate", "()Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;", "newState", "", "updateState", "(Lcom/adobe/marketing/mobile/aepcomposeui/state/AepCardUIState;)V", "Landroidx/compose/runtime/MutableState;", "_state", "Landroidx/compose/runtime/MutableState;", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;", "Lcom/adobe/marketing/mobile/aepcomposeui/ImageOnlyUI;", "Lcom/adobe/marketing/mobile/aepcomposeui/LargeImageUI;", "Lcom/adobe/marketing/mobile/aepcomposeui/SmallImageUI;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class BaseAepUI<T extends AepUITemplate, S extends AepCardUIState> implements AepUI<T, S> {
    public static final int $stable = 0;
    private final MutableState<S> _state;
    private final T template;

    private BaseAepUI(T t, S s) {
        this.template = t;
        this._state = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(s, null, 2, null);
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.AepUI
    public void updateState(S newState) {
        Intrinsics.checkNotNullParameter(newState, "");
        this._state.IsEnabledMessage(newState);
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.AepUI
    public S getState() {
        return this._state.getIsEnabledMessage();
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.AepUI
    public T getTemplate() {
        return this.template;
    }

    public /* synthetic */ BaseAepUI(AepUITemplate aepUITemplate, AepCardUIState aepCardUIState, DefaultConstructorMarker defaultConstructorMarker) {
        this(aepUITemplate, aepCardUIState);
    }
}
