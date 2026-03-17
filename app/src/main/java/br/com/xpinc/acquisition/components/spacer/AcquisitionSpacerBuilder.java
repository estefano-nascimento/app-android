package br.com.xpinc.acquisition.components.spacer;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import br.com.xpinc.acquisition.components.spacer.model.AcquisitionSpacerVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/components/spacer/AcquisitionSpacerBuilder;", "", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "Lbr/com/xpinc/acquisition/components/spacer/model/AcquisitionSpacerVO;", "Landroid/widget/Space;", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/components/spacer/model/AcquisitionSpacerVO;)Landroid/widget/Space;", "FlutterError", "Landroid/content/Context;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionSpacerBuilder {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Context IsEnabledMessageCompanion;

    public AcquisitionSpacerBuilder(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = context;
    }

    public final Space IsEnabledMessage(AcquisitionSpacerVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Space space = new Space(this.IsEnabledMessageCompanion);
        space.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        Function1<View, Unit> onRequestMargin = p0.getOnRequestMargin();
        if (onRequestMargin != null) {
            int i2 = ColorUtils + 65;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            onRequestMargin.invoke(space);
        }
        int i4 = IsEnabledMessage + 45;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 80 / 0;
        }
        return space;
    }
}
