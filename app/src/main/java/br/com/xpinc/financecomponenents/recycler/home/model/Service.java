package br.com.xpinc.financecomponenents.recycler.home.model;

import br.com.xpinc.financecomponenents.patterns.ServiceNavigationAction;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JB\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0011J\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010\u0013R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010$\u001a\u0004\b%\u0010\u0015"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/Service;", "", "", "title", "description", "", "iconRes", "", "hasNewIndicator", "Lbr/com/xpinc/financecomponenents/patterns/ServiceNavigationAction;", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZLbr/com/xpinc/financecomponenents/patterns/ServiceNavigationAction;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "()Z", "component5", "()Lbr/com/xpinc/financecomponenents/patterns/ServiceNavigationAction;", "copy", "(Ljava/lang/String;Ljava/lang/String;IZLbr/com/xpinc/financecomponenents/patterns/ServiceNavigationAction;)Lbr/com/xpinc/financecomponenents/recycler/home/model/Service;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "I", "getIconRes", "Z", "getHasNewIndicator", "Lbr/com/xpinc/financecomponenents/patterns/ServiceNavigationAction;", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Service {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final ServiceNavigationAction action;
    private final String description;
    private final boolean hasNewIndicator;
    private final int iconRes;
    private final String title;

    public Service(String str, String str2, int i, boolean z, ServiceNavigationAction serviceNavigationAction) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(serviceNavigationAction, "");
        this.title = str;
        this.description = str2;
        this.iconRes = i;
        this.hasNewIndicator = z;
        this.action = serviceNavigationAction;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        int i2 = this.iconRes;
        boolean z = this.hasNewIndicator;
        ServiceNavigationAction serviceNavigationAction = this.action;
        StringBuilder sb = new StringBuilder("Service(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", iconRes=");
        sb.append(i2);
        sb.append(", hasNewIndicator=");
        sb.append(z);
        sb.append(", action=");
        sb.append(serviceNavigationAction);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessage + 113;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        IsEnabledMessage = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (((((((this.title.hashCode() << 104) / this.description.hashCode()) - 33) * this.iconRes) << 116) * UByte$$ExternalSyntheticBackport0.m(this.hasNewIndicator)) + 80) % this.action.hashCode() : (((((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.iconRes) * 31) + UByte$$ExternalSyntheticBackport0.m(this.hasNewIndicator)) * 31) + this.action.hashCode();
        int i3 = FlutterError + 125;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getIconRes() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.iconRes;
        int i6 = i3 + 37;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getHasNewIndicator() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.hasNewIndicator;
        if (i3 != 0) {
            int i4 = 86 / 0;
        }
        return z;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 81;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 15;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final ServiceNavigationAction getAction() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 123;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ServiceNavigationAction serviceNavigationAction = this.action;
        int i5 = i2 + 51;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return serviceNavigationAction;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 51;
            FlutterError = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof Service)) {
            int i3 = IsEnabledMessage + 73;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        Service service = (Service) other;
        if (Intrinsics.areEqual(this.title, service.title)) {
            return Intrinsics.areEqual(this.description, service.description) && this.iconRes == service.iconRes && this.hasNewIndicator == service.hasNewIndicator && Intrinsics.areEqual(this.action, service.action);
        }
        int i5 = IsEnabledMessage + 111;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final Service copy(String title, String description, int iconRes, boolean hasNewIndicator, ServiceNavigationAction action) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(action, "");
        Service service = new Service(title, description, iconRes, hasNewIndicator, action);
        int i2 = FlutterError + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return service;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ServiceNavigationAction component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 117;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ServiceNavigationAction serviceNavigationAction = this.action;
        int i5 = i2 + 77;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return serviceNavigationAction;
        }
        throw null;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.hasNewIndicator;
        int i5 = i3 + 51;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 111;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.iconRes;
        int i6 = i2 + 43;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 125;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 9;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 57;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ Service copy$default(Service service, String str, String str2, int i, boolean z, ServiceNavigationAction serviceNavigationAction, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            str = service.title;
        }
        String str3 = str;
        if ((i2 & 2) != 0) {
            int i4 = FlutterError + 41;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            str2 = service.description;
        }
        String str4 = str2;
        Object obj2 = null;
        if ((i2 & 4) != 0) {
            int i6 = IsEnabledMessage + 123;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = service.iconRes;
                obj2.hashCode();
                throw null;
            }
            i = service.iconRes;
        }
        int i8 = i;
        if ((i2 & 8) != 0) {
            z = service.hasNewIndicator;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            int i9 = IsEnabledMessage + 53;
            FlutterError = i9 % 128;
            if (i9 % 2 == 0) {
                ServiceNavigationAction serviceNavigationAction2 = service.action;
                throw null;
            }
            serviceNavigationAction = service.action;
        }
        return service.copy(str3, str4, i8, z2, serviceNavigationAction);
    }
}
