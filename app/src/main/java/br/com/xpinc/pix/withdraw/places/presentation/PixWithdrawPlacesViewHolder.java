package br.com.xpinc.pix.withdraw.places.presentation;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.pix.withdraw.places.presentation.model.PixWithdrawPlaceVO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/pix/withdraw/places/presentation/PixWithdrawPlacesViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "p0", "<init>", "(Landroid/view/View;)V", "Lbr/com/xpinc/pix/withdraw/places/presentation/model/PixWithdrawPlaceVO;", "", "FlutterError", "(Lbr/com/xpinc/pix/withdraw/places/presentation/model/PixWithdrawPlaceVO;)V", "IsEnabledMessageCompanion", "Landroid/view/View;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixWithdrawPlacesViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final View ColorUtilsCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PixWithdrawPlacesViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "");
        this.ColorUtilsCompanion = view;
    }

    public static void FlutterError(PixWithdrawPlaceVO p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i4 = FlutterError + 123;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 88 / 0;
        }
    }
}
