package br.com.xpinc.preferencecenter.channels.presentation.viewholders;

import android.view.View;
import br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO;
import br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsAdapter;
import br.com.xpinc.preferencecenter.databinding.ItemPreferenceCenterDescriptionBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/DescriptionViewHolder;", "Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsAdapter$ChannelsViewHolder;", "Lbr/com/xpinc/preferencecenter/databinding/ItemPreferenceCenterDescriptionBinding;", "p0", "<init>", "(Lbr/com/xpinc/preferencecenter/databinding/ItemPreferenceCenterDescriptionBinding;)V", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;", "", "ColorUtils", "(Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;)V", "IsEnabledMessage", "Lbr/com/xpinc/preferencecenter/databinding/ItemPreferenceCenterDescriptionBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DescriptionViewHolder extends PreferenceCenterChannelsAdapter.ChannelsViewHolder {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final ItemPreferenceCenterDescriptionBinding IsEnabledMessage;

    /* JADX WARN: Illegal instructions before constructor call */
    public DescriptionViewHolder(ItemPreferenceCenterDescriptionBinding itemPreferenceCenterDescriptionBinding) {
        Intrinsics.checkNotNullParameter(itemPreferenceCenterDescriptionBinding, "");
        View root = itemPreferenceCenterDescriptionBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        super(root);
        this.IsEnabledMessage = itemPreferenceCenterDescriptionBinding;
    }

    @Override // br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsAdapter.ChannelsViewHolder
    public final void ColorUtils(PreferenceCenterDataVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        PreferenceCenterDataVO.ChannelDescription channelDescription = null;
        if (!(!(p0 instanceof PreferenceCenterDataVO.ChannelDescription))) {
            int i2 = ColorUtils + 67;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            channelDescription = (PreferenceCenterDataVO.ChannelDescription) p0;
        }
        if (channelDescription != null) {
            int i3 = ColorUtils + 1;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            this.IsEnabledMessage.IsEnabledMessage.setText(channelDescription.getText());
        }
    }
}
