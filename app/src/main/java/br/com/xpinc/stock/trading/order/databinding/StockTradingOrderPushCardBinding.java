package br.com.xpinc.stock.trading.order.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.stock.trading.order.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingOrderPushCardBinding implements ViewBinding {
    private static int WakelockPlusApiCompanioncodec2 = 0;
    private static int _BOUNDARY = 1;
    public final SomaTextView ArtificialStackFrames;
    public final LinearLayoutCompat ColorUtils;
    public final SomaButton ColorUtilsCompanion;
    public final LinkText FlutterError;
    public final RecyclerView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    public final LinearLayout Messages_gKt;
    public final View ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final CardView WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCodec;
    public final SomaButton WakelockPlusApiCompanion;
    public final SomaTextView WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final LinearLayoutCompat WakelockPlusApiCompanionExternalSyntheticLambda1;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 31;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private StockTradingOrderPushCardBinding(LinearLayoutCompat linearLayoutCompat, LinearLayoutCompat linearLayoutCompat2, LinkText linkText, RecyclerView recyclerView, SomaTextView somaTextView, SomaButton somaButton, CardView cardView, SomaButton somaButton2, View view, LinearLayout linearLayout, SomaTextView somaTextView2, SomaTextView somaTextView3, SomaTextView somaTextView4, SomaTextView somaTextView5) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = linearLayoutCompat;
        this.ColorUtils = linearLayoutCompat2;
        this.FlutterError = linkText;
        this.IsEnabledMessage = recyclerView;
        this.IsEnabledMessageCompanion = somaTextView;
        this.ColorUtilsCompanion = somaButton;
        this.WakelockPlusApi = cardView;
        this.WakelockPlusApiCompanion = somaButton2;
        this.ToggleMessage = view;
        this.Messages_gKt = linearLayout;
        this.ToggleMessageCompanion = somaTextView2;
        this.ArtificialStackFrames = somaTextView3;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = somaTextView4;
        this.WakelockPlusApiCodec = somaTextView5;
    }

    public static StockTradingOrderPushCardBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanioncodec2 + 27;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.IsEnabledMessage;
            z = true;
        } else {
            i = R.layout.IsEnabledMessage;
            z = false;
        }
        View viewInflate = layoutInflater.inflate(i, viewGroup, z);
        viewGroup.addView(viewInflate);
        return IsEnabledMessage(viewInflate);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0069 A[PHI: r3
      0x0069: PHI (r3v9 com.xpinc.soma.buttons.SomaButton) = (r3v8 com.xpinc.soma.buttons.SomaButton), (r3v20 com.xpinc.soma.buttons.SomaButton) binds: [B:18:0x0067, B:15:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d7 A[PHI: r1
      0x00d7: PHI (r1v5 com.xpinc.soma.typography.SomaTextView) = (r1v4 com.xpinc.soma.typography.SomaTextView), (r1v9 com.xpinc.soma.typography.SomaTextView) binds: [B:37:0x00d5, B:34:0x00ca] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.stock.trading.order.databinding.StockTradingOrderPushCardBinding IsEnabledMessage(android.view.View r19) {
        /*
            Method dump skipped, instruction units count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.order.databinding.StockTradingOrderPushCardBinding.IsEnabledMessage(android.view.View):br.com.xpinc.stock.trading.order.databinding.StockTradingOrderPushCardBinding");
    }

    private LinearLayoutCompat IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 57;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        int i4 = i2 % 2;
        LinearLayoutCompat linearLayoutCompat = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i5 = i3 + 23;
        _BOUNDARY = i5 % 128;
        int i6 = i5 % 2;
        return linearLayoutCompat;
    }
}
