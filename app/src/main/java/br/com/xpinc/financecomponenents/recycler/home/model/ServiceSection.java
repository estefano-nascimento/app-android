package br.com.xpinc.financecomponenents.recycler.home.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\b"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/ServiceSection;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSection;", "", "Lbr/com/xpinc/financecomponenents/recycler/home/model/Service;", "services", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/financecomponenents/recycler/home/model/ServiceSection;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getServices"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ServiceSection implements IHomeSection {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final List<Service> services;

    public ServiceSection(List<Service> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.services = list;
    }

    public final String toString() {
        int i = 2 % 2;
        List<Service> list = this.services;
        StringBuilder sb = new StringBuilder("ServiceSection(services=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.services.hashCode();
        int i4 = ColorUtilsCompanion + 29;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<Service> getServices() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<Service> list = this.services;
        int i5 = i3 + 1;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 107;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof ServiceSection)) {
            int i3 = ColorUtilsCompanion + 51;
            ColorUtils = i3 % 128;
            return i3 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.services, ((ServiceSection) other).services)) {
            return true;
        }
        int i4 = ColorUtils + 85;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final ServiceSection copy(List<Service> services) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(services, "");
        ServiceSection serviceSection = new ServiceSection(services);
        int i2 = ColorUtils + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return serviceSection;
    }

    public final List<Service> component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<Service> list = this.services;
        int i5 = i3 + 113;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ServiceSection copy$default(ServiceSection serviceSection, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 121;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                list = serviceSection.services;
                int i4 = 84 / 0;
            } else {
                list = serviceSection.services;
            }
        }
        ServiceSection serviceSectionCopy = serviceSection.copy(list);
        int i5 = ColorUtils + 37;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return serviceSectionCopy;
    }
}
