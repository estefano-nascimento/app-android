package br.com.xpinc.mobile.commons.configuration.domain.request;

import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ4\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r"}, d2 = {"Lbr/com/xpinc/mobile/commons/configuration/domain/request/ConfigRequest;", "", "", "brand", "platform", "", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/mobile/commons/configuration/domain/request/ConfigRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getBrand", "getPlatform", "Ljava/util/List;", "getApplication"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ConfigRequest {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final List<String> application;
    private final String brand;
    private final String platform;

    public ConfigRequest(String str, String str2, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.brand = str;
        this.platform = str2;
        this.application = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.brand;
        String str2 = this.platform;
        List<String> list = this.application;
        StringBuilder sb = new StringBuilder("ConfigRequest(brand=");
        sb.append(str);
        sb.append(", platform=");
        sb.append(str2);
        sb.append(", application=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.brand.hashCode() * 31) + this.platform.hashCode()) * 31) + this.application.hashCode();
        int i4 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getPlatform() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 111;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.platform;
        int i5 = i2 + 19;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBrand() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 9;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.brand;
        int i4 = i2 + 15;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final List<String> getApplication() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        List<String> list = this.application;
        int i5 = i3 + 103;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigRequest)) {
            int i2 = IsEnabledMessage + 79;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        ConfigRequest configRequest = (ConfigRequest) other;
        if (!Intrinsics.areEqual(this.brand, configRequest.brand)) {
            int i4 = ColorUtilsCompanion + 7;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.platform, configRequest.platform)) {
            return false;
        }
        if (Intrinsics.areEqual(this.application, configRequest.application)) {
            return true;
        }
        int i6 = ColorUtilsCompanion + 57;
        IsEnabledMessage = i6 % 128;
        return i6 % 2 != 0;
    }

    public final ConfigRequest copy(String brand, String platform, List<String> application) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(brand, "");
        Intrinsics.checkNotNullParameter(platform, "");
        Intrinsics.checkNotNullParameter(application, "");
        ConfigRequest configRequest = new ConfigRequest(brand, platform, application);
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return configRequest;
    }

    public final List<String> component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        List<String> list = this.application;
        if (i3 != 0) {
            int i4 = 98 / 0;
        }
        return list;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 109;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.platform;
        int i4 = i2 + 33;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 43;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.brand;
        int i5 = i2 + 39;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 92 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ConfigRequest copy$default(ConfigRequest configRequest, String str, String str2, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 43;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            str = configRequest.brand;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 1;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                String str3 = configRequest.platform;
                throw null;
            }
            str2 = configRequest.platform;
        }
        if ((i & 4) != 0) {
            list = configRequest.application;
        }
        ConfigRequest configRequestCopy = configRequest.copy(str, str2, list);
        int i6 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return configRequestCopy;
    }
}
