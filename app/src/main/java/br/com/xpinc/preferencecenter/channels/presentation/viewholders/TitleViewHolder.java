package br.com.xpinc.preferencecenter.channels.presentation.viewholders;

import android.view.View;
import br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO;
import br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsAdapter;
import br.com.xpinc.preferencecenter.databinding.ItemPreferenceCenterTitleBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/presentation/viewholders/TitleViewHolder;", "Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsAdapter$ChannelsViewHolder;", "Lbr/com/xpinc/preferencecenter/databinding/ItemPreferenceCenterTitleBinding;", "p0", "<init>", "(Lbr/com/xpinc/preferencecenter/databinding/ItemPreferenceCenterTitleBinding;)V", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;", "", "ColorUtils", "(Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;)V", "IsEnabledMessage", "Lbr/com/xpinc/preferencecenter/databinding/ItemPreferenceCenterTitleBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TitleViewHolder extends PreferenceCenterChannelsAdapter.ChannelsViewHolder {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ItemPreferenceCenterTitleBinding ColorUtils;

    /* JADX WARN: Illegal instructions before constructor call */
    public TitleViewHolder(ItemPreferenceCenterTitleBinding itemPreferenceCenterTitleBinding) {
        Intrinsics.checkNotNullParameter(itemPreferenceCenterTitleBinding, "");
        View root = itemPreferenceCenterTitleBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        super(root);
        this.ColorUtils = itemPreferenceCenterTitleBinding;
    }

    @Override // br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsAdapter.ChannelsViewHolder
    public final void ColorUtils(PreferenceCenterDataVO p0) {
        PreferenceCenterDataVO.ChannelTitle channelTitle;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Object obj = null;
        if (p0 instanceof PreferenceCenterDataVO.ChannelTitle) {
            int i2 = FlutterError + 47;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            channelTitle = (PreferenceCenterDataVO.ChannelTitle) p0;
        } else {
            channelTitle = null;
        }
        if (channelTitle != null) {
            int i4 = FlutterError + 3;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            this.ColorUtils.FlutterError.setText(channelTitle.getText());
        }
        int i6 = IsEnabledMessageCompanion + 77;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }
}
