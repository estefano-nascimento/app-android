package br.com.xpinc.preferencecenter.channels.domain;

import br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannelUpdateRequest;
import br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannels;
import br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO;
import br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u00020\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f0\u00072\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/domain/PreferenceCenterChannelsMapper;", "", "Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannels;", "p0", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterChannelsVO;", "IsEnabledMessage", "(Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannels;)Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterChannelsVO;", "", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;", "Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannelUpdateRequest;", "FlutterError", "(Ljava/util/List;)Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannelUpdateRequest;", "Lkotlin/Pair;", "", "", "ColorUtils", "(Ljava/util/List;)Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PreferenceCenterChannelsMapper {
    List<Pair<String, Boolean>> ColorUtils(List<? extends PreferenceCenterDataVO> p0);

    PreferenceCenterChannelUpdateRequest FlutterError(List<? extends PreferenceCenterDataVO> p0);

    PreferenceCenterChannelsVO IsEnabledMessage(PreferenceCenterChannels p0);
}
