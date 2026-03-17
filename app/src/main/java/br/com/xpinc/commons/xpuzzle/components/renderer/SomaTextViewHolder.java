package br.com.xpinc.commons.xpuzzle.components.renderer;

import androidx.recyclerview.widget.RecyclerView;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaTextViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/xpinc/soma/typography/SomaTextView;", "p0", "<init>", "(Lcom/xpinc/soma/typography/SomaTextView;)V", "ColorUtils", "Lcom/xpinc/soma/typography/SomaTextView;", "FlutterError", "()Lcom/xpinc/soma/typography/SomaTextView;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaTextViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SomaTextView IsEnabledMessageCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaTextViewHolder(SomaTextView somaTextView) {
        super(somaTextView);
        Intrinsics.checkNotNullParameter(somaTextView, "");
        this.IsEnabledMessageCompanion = somaTextView;
    }

    public final SomaTextView FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 71;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        SomaTextView somaTextView = this.IsEnabledMessageCompanion;
        int i5 = i2 + 47;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return somaTextView;
        }
        throw null;
    }
}
