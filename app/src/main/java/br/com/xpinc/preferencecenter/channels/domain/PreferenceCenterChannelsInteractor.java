package br.com.xpinc.preferencecenter.channels.domain;

import br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO;
import br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO;
import io.reactivex.Completable;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0004\u001a\u00020\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\u0004\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0003H&¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0003H&¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\f0\u00130\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/domain/PreferenceCenterChannelsInteractor;", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterChannelsVO;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;", "p0", "Lio/reactivex/Completable;", "ColorUtils", "(Ljava/util/List;)Lio/reactivex/Completable;", "", "(Ljava/util/List;)Z", "p1", "IsEnabledMessage", "(ZLbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterChannelsVO;)Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterChannelsVO;", "ColorUtilsCompanion", "(Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterChannelsVO;)Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterChannelsVO;", "Lkotlin/Pair;", "", "FlutterError", "(Ljava/util/List;)Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PreferenceCenterChannelsInteractor {
    Completable ColorUtils(List<? extends PreferenceCenterDataVO> p0);

    PreferenceCenterChannelsVO ColorUtilsCompanion(PreferenceCenterDataVO p0, PreferenceCenterChannelsVO p1);

    List<Pair<String, Boolean>> FlutterError(List<? extends PreferenceCenterDataVO> p0);

    PreferenceCenterChannelsVO IsEnabledMessage(boolean p0, PreferenceCenterChannelsVO p1);

    Single<PreferenceCenterChannelsVO> IsEnabledMessageCompanion();

    boolean IsEnabledMessageCompanion(List<? extends PreferenceCenterDataVO> p0);
}
