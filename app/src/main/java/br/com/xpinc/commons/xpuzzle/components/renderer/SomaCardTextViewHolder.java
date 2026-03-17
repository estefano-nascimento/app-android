package br.com.xpinc.commons.xpuzzle.components.renderer;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import com.xpinc.soma.cards.SomaCardText;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012*\u0010\t\u001a&\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u0006\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004j\u0004\u0018\u0001`\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R>\u0010\u0015\u001a&\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u0006\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004j\u0004\u0018\u0001`\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000e\u0010\u0014R\u001a\u0010\u0016\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCardTextViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/xpinc/soma/cards/SomaCardText;", "p0", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/RequestContent;", "p1", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p2", "<init>", "(Lcom/xpinc/soma/cards/SomaCardText;Lkotlin/jvm/functions/Function2;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "ColorUtils", "Lcom/xpinc/soma/cards/SomaCardText;", "FlutterError", "()Lcom/xpinc/soma/cards/SomaCardText;", "IsEnabledMessage", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "()Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardTextViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final SomaCardText ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function2<String, String, Unit> ColorUtilsCompanion;
    private final IAnalytics IsEnabledMessageCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SomaCardTextViewHolder(SomaCardText somaCardText, Function2<? super String, ? super String, Unit> function2, IAnalytics iAnalytics) {
        super(somaCardText);
        Intrinsics.checkNotNullParameter(somaCardText, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.ColorUtils = somaCardText;
        this.ColorUtilsCompanion = function2;
        this.IsEnabledMessageCompanion = iAnalytics;
    }

    public final Function2<String, String, Unit> ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtilsCompanion;
        }
        throw null;
    }

    public final SomaCardText FlutterError() {
        SomaCardText somaCardText;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 15;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            somaCardText = this.ColorUtils;
            int i4 = 41 / 0;
        } else {
            somaCardText = this.ColorUtils;
        }
        int i5 = i2 + 79;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return somaCardText;
    }

    public final IAnalytics IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IAnalytics iAnalytics = this.IsEnabledMessageCompanion;
        if (i3 != 0) {
            int i4 = 94 / 0;
        }
        return iAnalytics;
    }
}
