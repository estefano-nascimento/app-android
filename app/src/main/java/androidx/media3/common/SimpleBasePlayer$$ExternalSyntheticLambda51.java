package androidx.media3.common;

import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.Util;
import com.google.common.base.Supplier;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class SimpleBasePlayer$$ExternalSyntheticLambda51 implements Supplier {
    public final /* synthetic */ SimpleBasePlayer ColorUtils;
    public final /* synthetic */ int ColorUtilsCompanion;
    public final /* synthetic */ SimpleBasePlayer.State FlutterError;
    public final /* synthetic */ int IsEnabledMessage;
    public final /* synthetic */ int IsEnabledMessageCompanion;

    @Override // com.google.common.base.Supplier
    public final Object get() {
        SimpleBasePlayer simpleBasePlayer = this.ColorUtils;
        SimpleBasePlayer.State state = this.FlutterError;
        int i = this.IsEnabledMessageCompanion;
        int i2 = this.IsEnabledMessage;
        int i3 = this.ColorUtilsCompanion;
        ArrayList arrayList = new ArrayList(state.ICustomTabsServiceDefault);
        Util.FlutterError(arrayList, i, i2, i3);
        return SimpleBasePlayer.FlutterError(state, (List<SimpleBasePlayer.MediaItemData>) arrayList, simpleBasePlayer.FlutterError);
    }
}
