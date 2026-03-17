package br.com.xpinc.commons.xpuzzle.components.renderer;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.xpuzzle.view.collectionservices.CollectionSomaCardServiceView;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012*\u0010\u000b\u001a&\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\b\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006j\u0004\u0018\u0001`\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0012\u0010\u0015R>\u0010\u0010\u001a&\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\b\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006j\u0004\u0018\u0001`\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/CollectionServicesViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/CollectionSomaCardServiceView;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p1", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/RequestContent;", "p2", "<init>", "(Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/CollectionSomaCardServiceView;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Lkotlin/jvm/functions/Function2;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/CollectionSomaCardServiceView;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/commons/xpuzzle/view/collectionservices/CollectionSomaCardServiceView;", "ColorUtils", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "()Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "FlutterError", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CollectionServicesViewHolder extends RecyclerView.ViewHolder {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Function2<String, String, Unit> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CollectionSomaCardServiceView ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IAnalytics FlutterError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CollectionServicesViewHolder(CollectionSomaCardServiceView collectionSomaCardServiceView, IAnalytics iAnalytics, Function2<? super String, ? super String, Unit> function2) {
        super(collectionSomaCardServiceView);
        Intrinsics.checkNotNullParameter(collectionSomaCardServiceView, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.ColorUtils = collectionSomaCardServiceView;
        this.FlutterError = iAnalytics;
        this.IsEnabledMessageCompanion = function2;
    }

    public final Function2<String, String, Unit> FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Function2<String, String, Unit> function2 = this.IsEnabledMessageCompanion;
        if (i3 != 0) {
            int i4 = 24 / 0;
        }
        return function2;
    }

    public final CollectionSomaCardServiceView IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        CollectionSomaCardServiceView collectionSomaCardServiceView = this.ColorUtils;
        int i5 = i3 + 31;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return collectionSomaCardServiceView;
        }
        throw null;
    }

    public final IAnalytics ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 113;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        IAnalytics iAnalytics = this.FlutterError;
        int i5 = i2 + 61;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return iAnalytics;
    }
}
