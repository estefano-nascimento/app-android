package androidx.media3.common;

import androidx.media3.common.SimpleBasePlayer;
import com.google.common.base.Supplier;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class SimpleBasePlayer$$ExternalSyntheticLambda56 implements Supplier {
    public final /* synthetic */ SimpleBasePlayer.State ColorUtils;
    public final /* synthetic */ SimpleBasePlayer ColorUtilsCompanion;
    public final /* synthetic */ int IsEnabledMessage;
    public final /* synthetic */ List IsEnabledMessageCompanion;

    @Override // com.google.common.base.Supplier
    public final Object get() {
        SimpleBasePlayer simpleBasePlayer = this.ColorUtilsCompanion;
        SimpleBasePlayer.State state = this.ColorUtils;
        List list = this.IsEnabledMessageCompanion;
        int i = this.IsEnabledMessage;
        ArrayList arrayList = new ArrayList(state.ICustomTabsServiceDefault);
        for (int i2 = 0; i2 < list.size(); i2++) {
            arrayList.add(i2 + i, SimpleBasePlayer.ColorUtilsCompanion((MediaItem) list.get(i2)));
        }
        return !state.ICustomTabsServiceDefault.isEmpty() ? SimpleBasePlayer.FlutterError(state, (List<SimpleBasePlayer.MediaItemData>) arrayList, simpleBasePlayer.FlutterError) : SimpleBasePlayer.FlutterError(state, arrayList, state.ToggleMessage, state.WakelockPlusApi.IsEnabledMessageCompanion());
    }
}
