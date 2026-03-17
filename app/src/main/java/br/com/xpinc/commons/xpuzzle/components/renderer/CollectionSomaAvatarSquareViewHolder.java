package br.com.xpinc.commons.xpuzzle.components.renderer;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.xpuzzle.components.model.CollectionSomaAvatarSquareVO;
import br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemVO;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J:\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\t2\u001b\u0010\u000f\u001a\u0017\u0012\t\u0012\u00070\u000b¢\u0006\u0002\b\f\u0012\u0004\u0012\u00020\r0\nj\u0002`\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0015\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0010\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/CollectionSomaAvatarSquareViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p1", "<init>", "(Landroidx/recyclerview/widget/RecyclerView;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionSomaAvatarSquareVO;", "Lkotlin/Function1;", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemVO;", "Lkotlin/ParameterName;", "", "Lbr/com/xpinc/commons/xpuzzle/components/renderer/OnClickListener;", "p2", "ColorUtilsCompanion", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionSomaAvatarSquareVO;Lkotlin/jvm/functions/Function1;)V", "Landroidx/recyclerview/widget/RecyclerView;", "ColorUtils", "()Landroidx/recyclerview/widget/RecyclerView;", "FlutterError", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "()Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CollectionSomaAvatarSquareViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RecyclerView FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IAnalytics ColorUtilsCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionSomaAvatarSquareViewHolder(RecyclerView recyclerView, IAnalytics iAnalytics) {
        super(recyclerView);
        Intrinsics.checkNotNullParameter(recyclerView, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.FlutterError = recyclerView;
        this.ColorUtilsCompanion = iAnalytics;
    }

    public final void ColorUtilsCompanion(XPuzzleVO p0, CollectionSomaAvatarSquareVO p1, Function1<? super SomaAvatarSquareItemVO, Unit> p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        this.FlutterError.setAdapter(new SomaAvatarSquareViewAdapter(p0, p1, p2));
        int i2 = ColorUtils + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    public final RecyclerView ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 119;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        RecyclerView recyclerView = this.FlutterError;
        int i4 = i2 + 85;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return recyclerView;
    }

    public final IAnalytics IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 93;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        IAnalytics iAnalytics = this.ColorUtilsCompanion;
        int i4 = i2 + 85;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return iAnalytics;
        }
        obj.hashCode();
        throw null;
    }
}
