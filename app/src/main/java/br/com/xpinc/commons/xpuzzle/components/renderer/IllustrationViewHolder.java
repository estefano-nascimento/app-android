package br.com.xpinc.commons.xpuzzle.components.renderer;

import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0006\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/IllustrationViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/widget/ImageView;", "p0", "<init>", "(Landroid/widget/ImageView;)V", "ColorUtilsCompanion", "Landroid/widget/ImageView;", "ColorUtils", "()Landroid/widget/ImageView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class IllustrationViewHolder extends RecyclerView.ViewHolder {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final ImageView ColorUtilsCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IllustrationViewHolder(ImageView imageView) {
        super(imageView);
        Intrinsics.checkNotNullParameter(imageView, "");
        this.ColorUtilsCompanion = imageView;
    }

    public final ImageView ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ImageView imageView = this.ColorUtilsCompanion;
        if (i3 != 0) {
            int i4 = 12 / 0;
        }
        return imageView;
    }
}
