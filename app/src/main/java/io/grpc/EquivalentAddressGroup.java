package io.grpc;

import com.google.common.base.Preconditions;
import io.grpc.Attributes;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class EquivalentAddressGroup {
    public static final Attributes.Key<String> IsEnabledMessageCompanion = Attributes.Key.FlutterError("io.grpc.EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE");
    public final List<SocketAddress> ColorUtils;
    public final Attributes ColorUtilsCompanion;
    private final int IsEnabledMessage;

    /* JADX INFO: loaded from: classes2.dex */
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Attr {
    }

    public EquivalentAddressGroup(List<SocketAddress> list) {
        this(list, Attributes.FlutterError);
    }

    public EquivalentAddressGroup(List<SocketAddress> list, Attributes attributes) {
        Preconditions.checkArgument(!list.isEmpty(), "addrs is empty");
        List<SocketAddress> listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.ColorUtils = listUnmodifiableList;
        this.ColorUtilsCompanion = (Attributes) Preconditions.checkNotNull(attributes, "attrs");
        this.IsEnabledMessage = listUnmodifiableList.hashCode();
    }

    public EquivalentAddressGroup(SocketAddress socketAddress) {
        this(socketAddress, Attributes.FlutterError);
    }

    private EquivalentAddressGroup(SocketAddress socketAddress, Attributes attributes) {
        this((List<SocketAddress>) Collections.singletonList(socketAddress), attributes);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        sb.append(this.ColorUtils);
        sb.append("/");
        sb.append(this.ColorUtilsCompanion);
        sb.append("]");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof EquivalentAddressGroup)) {
            return false;
        }
        EquivalentAddressGroup equivalentAddressGroup = (EquivalentAddressGroup) obj;
        if (this.ColorUtils.size() != equivalentAddressGroup.ColorUtils.size()) {
            return false;
        }
        for (int i = 0; i < this.ColorUtils.size(); i++) {
            if (!this.ColorUtils.get(i).equals(equivalentAddressGroup.ColorUtils.get(i))) {
                return false;
            }
        }
        return this.ColorUtilsCompanion.equals(equivalentAddressGroup.ColorUtilsCompanion);
    }

    public final int hashCode() {
        return this.IsEnabledMessage;
    }
}
