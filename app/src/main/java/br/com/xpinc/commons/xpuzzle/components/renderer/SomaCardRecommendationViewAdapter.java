package br.com.xpinc.commons.xpuzzle.components.renderer;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.xpuzzle.components.model.CollectionSomaCardRecommendationVO;
import br.com.xpinc.commons.xpuzzle.components.model.SomaCardRecommendationItemVO;
import br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardRecommendationViewHolder;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleBounds;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStyle;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B4\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u001b\u0010\f\u001a\u0017\u0012\t\u0012\u00070\b¢\u0006\u0002\b\t\u0012\u0004\u0012\u00020\n0\u0007j\u0002`\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0017\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR)\u0010\u0011\u001a\u0017\u0012\t\u0012\u00070\b¢\u0006\u0002\b\t\u0012\u0004\u0012\u00020\n0\u0007j\u0002`\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001c"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCardRecommendationViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCardRecommendationViewHolder;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "p0", "Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionSomaCardRecommendationVO;", "p1", "Lkotlin/Function1;", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardRecommendationItemVO;", "Lkotlin/ParameterName;", "", "Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCardRecommendationItemOnClickListener;", "p2", "<init>", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionSomaCardRecommendationVO;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "", "IsEnabledMessageCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCardRecommendationViewHolder;", "getItemCount", "()I", "ColorUtilsCompanion", "(Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCardRecommendationViewHolder;I)V", "IsEnabledMessage", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "ColorUtils", "FlutterError", "Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionSomaCardRecommendationVO;", "Lkotlin/jvm/functions/Function1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardRecommendationViewAdapter extends RecyclerView.Adapter<SomaCardRecommendationViewHolder> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function1<SomaCardRecommendationItemVO, Unit> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CollectionSomaCardRecommendationVO IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final XPuzzleVO ColorUtils;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 107;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion((SomaCardRecommendationViewHolder) viewHolder, i);
        int i5 = ColorUtils + 43;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 111;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        SomaCardRecommendationViewHolder somaCardRecommendationViewHolderIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewGroup);
        if (i4 != 0) {
            throw null;
        }
        int i5 = IsEnabledMessageCompanion + 69;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return somaCardRecommendationViewHolderIsEnabledMessageCompanion;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SomaCardRecommendationViewAdapter(XPuzzleVO xPuzzleVO, CollectionSomaCardRecommendationVO collectionSomaCardRecommendationVO, Function1<? super SomaCardRecommendationItemVO, Unit> function1) {
        Intrinsics.checkNotNullParameter(xPuzzleVO, "");
        Intrinsics.checkNotNullParameter(collectionSomaCardRecommendationVO, "");
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtils = xPuzzleVO;
        this.IsEnabledMessage = collectionSomaCardRecommendationVO;
        this.IsEnabledMessageCompanion = function1;
    }

    private SomaCardRecommendationViewHolder IsEnabledMessageCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(viewGroup, "");
            SomaCardRecommendationViewHolder.Companion companion = SomaCardRecommendationViewHolder.INSTANCE;
            return SomaCardRecommendationViewHolder.Companion.IsEnabledMessage(viewGroup, this.IsEnabledMessage);
        }
        Intrinsics.checkNotNullParameter(viewGroup, "");
        SomaCardRecommendationViewHolder.Companion companion2 = SomaCardRecommendationViewHolder.INSTANCE;
        SomaCardRecommendationViewHolder.Companion.IsEnabledMessage(viewGroup, this.IsEnabledMessage);
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int size = this.IsEnabledMessage.getItems().size();
        int i4 = IsEnabledMessageCompanion + 39;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return size;
    }

    private void ColorUtilsCompanion(SomaCardRecommendationViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.IsEnabledMessageCompanion(this.IsEnabledMessage.getItems().get(p1), this.IsEnabledMessageCompanion);
        int itemCount = getItemCount();
        XPuzzleStyle style = this.ColorUtils.getStyle();
        XPuzzleBounds bounds = null;
        if (style != null) {
            int i4 = ColorUtils + 21;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                style.getBounds();
                bounds.hashCode();
                throw null;
            }
            bounds = style.getBounds();
        }
        p0.IsEnabledMessageCompanion(p1, itemCount, bounds);
    }
}
