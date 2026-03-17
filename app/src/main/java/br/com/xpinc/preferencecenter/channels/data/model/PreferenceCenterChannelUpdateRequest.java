package br.com.xpinc.preferencecenter.channels.data.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannelUpdateRequest;", "", "", "Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannelUpdateItem;", "channels", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannelUpdateRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getChannels"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PreferenceCenterChannelUpdateRequest {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final List<PreferenceCenterChannelUpdateItem> channels;

    public PreferenceCenterChannelUpdateRequest(List<PreferenceCenterChannelUpdateItem> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.channels = list;
    }

    public final String toString() {
        int i = 2 % 2;
        List<PreferenceCenterChannelUpdateItem> list = this.channels;
        StringBuilder sb = new StringBuilder("PreferenceCenterChannelUpdateRequest(channels=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            iHashCode = this.channels.hashCode();
            int i3 = 96 / 0;
        } else {
            iHashCode = this.channels.hashCode();
        }
        int i4 = IsEnabledMessage + 23;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 39 / 0;
        }
        return iHashCode;
    }

    public final List<PreferenceCenterChannelUpdateItem> getChannels() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 5;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        List<PreferenceCenterChannelUpdateItem> list = this.channels;
        int i5 = i2 + 25;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 21;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 49;
            IsEnabledMessage = i5 % 128;
            return i5 % 2 == 0;
        }
        if (!(other instanceof PreferenceCenterChannelUpdateRequest)) {
            return false;
        }
        if (Intrinsics.areEqual(this.channels, ((PreferenceCenterChannelUpdateRequest) other).channels)) {
            return true;
        }
        int i6 = ColorUtils + 29;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final PreferenceCenterChannelUpdateRequest copy(List<PreferenceCenterChannelUpdateItem> channels) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(channels, "");
        PreferenceCenterChannelUpdateRequest preferenceCenterChannelUpdateRequest = new PreferenceCenterChannelUpdateRequest(channels);
        int i2 = IsEnabledMessage + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return preferenceCenterChannelUpdateRequest;
    }

    public final List<PreferenceCenterChannelUpdateItem> component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 27;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        List<PreferenceCenterChannelUpdateItem> list = this.channels;
        int i4 = i2 + 125;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PreferenceCenterChannelUpdateRequest copy$default(PreferenceCenterChannelUpdateRequest preferenceCenterChannelUpdateRequest, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 89;
        ColorUtils = i4 % 128;
        int i5 = i & 1;
        if (i4 % 2 != 0 ? i5 != 0 : i5 != 0) {
            int i6 = i3 + 15;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                List<PreferenceCenterChannelUpdateItem> list2 = preferenceCenterChannelUpdateRequest.channels;
                throw null;
            }
            list = preferenceCenterChannelUpdateRequest.channels;
        }
        return preferenceCenterChannelUpdateRequest.copy(list);
    }
}
