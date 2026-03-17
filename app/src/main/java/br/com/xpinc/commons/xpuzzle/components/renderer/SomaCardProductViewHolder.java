package br.com.xpinc.commons.xpuzzle.components.renderer;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import com.xpinc.soma.cards.SomaCardProduct;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012*\u0010\t\u001a&\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u0006\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004j\u0004\u0018\u0001`\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R>\u0010\u0013\u001a&\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u0006\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004j\u0004\u0018\u0001`\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0010\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCardProductViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/xpinc/soma/cards/SomaCardProduct;", "p0", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/RequestContent;", "p1", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p2", "<init>", "(Lcom/xpinc/soma/cards/SomaCardProduct;Lkotlin/jvm/functions/Function2;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "IsEnabledMessageCompanion", "Lcom/xpinc/soma/cards/SomaCardProduct;", "FlutterError", "()Lcom/xpinc/soma/cards/SomaCardProduct;", "IsEnabledMessage", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function2;", "ColorUtils", "()Lkotlin/jvm/functions/Function2;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "()Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardProductViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Function2<String, String, Unit> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IAnalytics FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SomaCardProduct IsEnabledMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SomaCardProductViewHolder(SomaCardProduct somaCardProduct, Function2<? super String, ? super String, Unit> function2, IAnalytics iAnalytics) {
        super(somaCardProduct);
        Intrinsics.checkNotNullParameter(somaCardProduct, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.IsEnabledMessage = somaCardProduct;
        this.ColorUtilsCompanion = function2;
        this.FlutterError = iAnalytics;
    }

    public final Function2<String, String, Unit> ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SomaCardProduct FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage;
        }
        throw null;
    }

    public final IAnalytics IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 17;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        IAnalytics iAnalytics = this.FlutterError;
        int i4 = i2 + 45;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 65 / 0;
        }
        return iAnalytics;
    }
}
