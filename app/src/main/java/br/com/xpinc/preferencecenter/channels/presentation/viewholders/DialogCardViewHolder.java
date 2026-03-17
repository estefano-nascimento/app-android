package br.com.xpinc.preferencecenter.channels.presentation.viewholders;

import android.content.Context;
import br.com.xpinc.preferencecenter.R;
import br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO;
import br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsAdapter;
import br.com.xpinc.widgets.shared.extensions.ContextExtensionKt;
import com.google.android.material.color.MaterialColors;
import com.xpinc.soma.infoview.SomaInfoView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\b\u0010\n"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/DialogCardViewHolder;", "Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsAdapter$ChannelsViewHolder;", "Lcom/xpinc/soma/infoview/SomaInfoView;", "p0", "<init>", "(Lcom/xpinc/soma/infoview/SomaInfoView;)V", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;", "", "ColorUtils", "(Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;)V", "Lcom/xpinc/soma/infoview/SomaInfoView;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DialogCardViewHolder extends PreferenceCenterChannelsAdapter.ChannelsViewHolder {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SomaInfoView IsEnabledMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogCardViewHolder(SomaInfoView somaInfoView) {
        super(somaInfoView);
        Intrinsics.checkNotNullParameter(somaInfoView, "");
        this.IsEnabledMessage = somaInfoView;
    }

    @Override // br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsAdapter.ChannelsViewHolder
    public final void ColorUtils(PreferenceCenterDataVO p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            boolean z = p0 instanceof PreferenceCenterDataVO.PreferenceCenterDialogCard;
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        PreferenceCenterDataVO.PreferenceCenterDialogCard preferenceCenterDialogCard = p0 instanceof PreferenceCenterDataVO.PreferenceCenterDialogCard ? (PreferenceCenterDataVO.PreferenceCenterDialogCard) p0 : null;
        if (preferenceCenterDialogCard != null) {
            String title = preferenceCenterDialogCard.getTitle();
            if (title != null) {
                int i3 = ColorUtilsCompanion + 33;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    this.IsEnabledMessage.setTitle(title);
                    obj.hashCode();
                    throw null;
                }
                this.IsEnabledMessage.setTitle(title);
            }
            String description = preferenceCenterDialogCard.getDescription();
            if (description != null) {
                int i4 = ColorUtilsCompanion + 15;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                this.IsEnabledMessage.setMessage(description);
            }
            String icon = preferenceCenterDialogCard.getIcon();
            if (icon != null) {
                SomaInfoView somaInfoView = this.IsEnabledMessage;
                somaInfoView.setIconColor(MaterialColors.getColor(somaInfoView, R.attr.IsEnabledMessage));
                SomaInfoView somaInfoView2 = this.IsEnabledMessage;
                Context context = somaInfoView2.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                somaInfoView2.setIcon(ContextExtensionKt.IsEnabledMessageCompanion(context, icon));
            }
        }
    }
}
