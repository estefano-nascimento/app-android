package br.com.xpinc.preferencecenter.channels.data;

import br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannelUpdateRequest;
import br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannels;
import io.reactivex.Completable;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u0006\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH&¢\u0006\u0004\b\u0006\u0010\n"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/data/PreferenceCenterChannelsRepository;", "", "", "p0", "Lio/reactivex/Single;", "Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannels;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannelUpdateRequest;", "Lio/reactivex/Completable;", "(Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannelUpdateRequest;)Lio/reactivex/Completable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PreferenceCenterChannelsRepository {
    Completable IsEnabledMessageCompanion(PreferenceCenterChannelUpdateRequest p0);

    Single<PreferenceCenterChannels> IsEnabledMessageCompanion(String p0);
}
