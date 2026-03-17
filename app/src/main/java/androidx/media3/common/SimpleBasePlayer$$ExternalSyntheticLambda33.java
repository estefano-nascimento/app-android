package androidx.media3.common;

import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.Util;
import com.google.common.base.Supplier;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class SimpleBasePlayer$$ExternalSyntheticLambda33 implements Supplier {
    public final /* synthetic */ List ColorUtils;
    public final /* synthetic */ SimpleBasePlayer.State ColorUtilsCompanion;
    public final /* synthetic */ int FlutterError;
    public final /* synthetic */ SimpleBasePlayer IsEnabledMessage;
    public final /* synthetic */ int IsEnabledMessageCompanion;

    @Override // com.google.common.base.Supplier
    public final Object get() {
        SimpleBasePlayer simpleBasePlayer = this.IsEnabledMessage;
        SimpleBasePlayer.State state = this.ColorUtilsCompanion;
        List list = this.ColorUtils;
        int i = this.FlutterError;
        int i2 = this.IsEnabledMessageCompanion;
        ArrayList arrayList = new ArrayList(state.ICustomTabsServiceDefault);
        for (int i3 = 0; i3 < list.size(); i3++) {
            arrayList.add(i3 + i, SimpleBasePlayer.ColorUtilsCompanion((MediaItem) list.get(i3)));
        }
        SimpleBasePlayer.State stateFlutterError = !state.ICustomTabsServiceDefault.isEmpty() ? SimpleBasePlayer.FlutterError(state, (List<SimpleBasePlayer.MediaItemData>) arrayList, simpleBasePlayer.FlutterError) : SimpleBasePlayer.FlutterError(state, arrayList, state.ToggleMessage, state.WakelockPlusApi.IsEnabledMessageCompanion());
        if (i2 >= i) {
            return stateFlutterError;
        }
        Util.IsEnabledMessageCompanion(arrayList, i2, i);
        return SimpleBasePlayer.FlutterError(stateFlutterError, (List<SimpleBasePlayer.MediaItemData>) arrayList, simpleBasePlayer.FlutterError);
    }
}
