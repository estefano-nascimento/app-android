package br.com.xpinc.commons.xpuzzle.components.renderer;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.xpuzzle.components.model.CollectionSomaAvatarSquareVO;
import br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemVO;
import br.com.xpinc.commons.xpuzzle.components.renderer.SomaAvatarSquareViewViewHolder;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleBounds;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStyle;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import com.appsamurai.storyly.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B4\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u001b\u0010\f\u001a\u0017\u0012\t\u0012\u00070\b¢\u0006\u0002\b\t\u0012\u0004\u0012\u00020\n0\u0007j\u0002`\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0015\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R\u0014\u0010\u0011\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R)\u0010\u001b\u001a\u0017\u0012\t\u0012\u00070\b¢\u0006\u0002\b\t\u0012\u0004\u0012\u00020\n0\u0007j\u0002`\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001a"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaAvatarSquareViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaAvatarSquareViewViewHolder;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "p0", "Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionSomaAvatarSquareVO;", "p1", "Lkotlin/Function1;", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemVO;", "Lkotlin/ParameterName;", "", "Lbr/com/xpinc/commons/xpuzzle/components/renderer/OnClickListener;", "p2", "<init>", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionSomaAvatarSquareVO;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "", "ColorUtilsCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaAvatarSquareViewViewHolder;", "getItemCount", "()I", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaAvatarSquareViewViewHolder;I)V", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "IsEnabledMessage", "Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionSomaAvatarSquareVO;", "Lkotlin/jvm/functions/Function1;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaAvatarSquareViewAdapter extends RecyclerView.Adapter<SomaAvatarSquareViewViewHolder> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function1<SomaAvatarSquareItemVO, Unit> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CollectionSomaAvatarSquareVO ColorUtilsCompanion;
    private final XPuzzleVO IsEnabledMessageCompanion;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 47;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessageCompanion((SomaAvatarSquareViewViewHolder) viewHolder, i);
        int i5 = ColorUtils + 97;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 123;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        SomaAvatarSquareViewViewHolder somaAvatarSquareViewViewHolderColorUtilsCompanion = ColorUtilsCompanion(viewGroup);
        int i5 = FlutterError + 91;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return somaAvatarSquareViewViewHolderColorUtilsCompanion;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SomaAvatarSquareViewAdapter(XPuzzleVO xPuzzleVO, CollectionSomaAvatarSquareVO collectionSomaAvatarSquareVO, Function1<? super SomaAvatarSquareItemVO, Unit> function1) {
        Intrinsics.checkNotNullParameter(xPuzzleVO, "");
        Intrinsics.checkNotNullParameter(collectionSomaAvatarSquareVO, "");
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessageCompanion = xPuzzleVO;
        this.ColorUtilsCompanion = collectionSomaAvatarSquareVO;
        this.ColorUtils = function1;
    }

    private SomaAvatarSquareViewViewHolder ColorUtilsCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        SomaAvatarSquareViewViewHolder.Companion companion = SomaAvatarSquareViewViewHolder.INSTANCE;
        SomaAvatarSquareViewViewHolder somaAvatarSquareViewViewHolderColorUtils = SomaAvatarSquareViewViewHolder.Companion.ColorUtils(viewGroup, this.ColorUtilsCompanion);
        int i4 = FlutterError + 103;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return somaAvatarSquareViewViewHolderColorUtils;
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int size = this.ColorUtilsCompanion.getItems().size();
        int i4 = FlutterError + 89;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 5 / 0;
        }
        return size;
    }

    private void IsEnabledMessageCompanion(SomaAvatarSquareViewViewHolder p0, int p1) {
        XPuzzleBounds bounds;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.IsEnabledMessageCompanion(this.ColorUtilsCompanion.getItems().get(p1), this.ColorUtils);
        int itemCount = getItemCount();
        XPuzzleStyle style = this.IsEnabledMessageCompanion.getStyle();
        if (style != null) {
            bounds = style.getBounds();
        } else {
            int i2 = FlutterError + 63;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            bounds = null;
        }
        SomaAvatarSquareViewViewHolder.IsEnabledMessageCompanion(1479071345, -1479071344, j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), new Object[]{p0, Integer.valueOf(p1), Integer.valueOf(itemCount), bounds}, j.ColorUtils());
        int i4 = FlutterError + 105;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 20 / 0;
        }
    }
}
