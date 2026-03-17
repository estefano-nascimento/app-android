package androidx.media3.common;

import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.Util;
import com.google.common.base.Supplier;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class SimpleBasePlayer$$ExternalSyntheticLambda57 implements Supplier {
    public final /* synthetic */ int ColorUtils;
    public final /* synthetic */ SimpleBasePlayer.State ColorUtilsCompanion;
    public final /* synthetic */ int IsEnabledMessage;
    public final /* synthetic */ SimpleBasePlayer IsEnabledMessageCompanion;

    @Override // com.google.common.base.Supplier
    public final Object get() {
        SimpleBasePlayer simpleBasePlayer = this.IsEnabledMessageCompanion;
        SimpleBasePlayer.State state = this.ColorUtilsCompanion;
        int i = this.IsEnabledMessage;
        int i2 = this.ColorUtils;
        ArrayList arrayList = new ArrayList(state.ICustomTabsServiceDefault);
        Util.IsEnabledMessageCompanion(arrayList, i, i2);
        return SimpleBasePlayer.FlutterError(state, (List<SimpleBasePlayer.MediaItemData>) arrayList, simpleBasePlayer.FlutterError);
    }
}
