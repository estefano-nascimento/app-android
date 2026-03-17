package br.com.xpinc.xp.local.auth.model;

import com.google.gson.annotations.SerializedName;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JH\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0011\u0010\u001e\u001a\u00020\u00158G¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b \u0010\fR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b#\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b$\u0010\f"}, d2 = {"Lbr/com/xpinc/xp/local/auth/model/AuthenticateParameters;", "", "", "title", "negative", "subtitle", "description", "", "restore", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/xp/local/auth/model/AuthenticateParameters;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDescription", "isEmpty", "()Z", "getNegative", "Ljava/util/List;", "getRestore", "getSubtitle", "getTitle"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AuthenticateParameters {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    @SerializedName("description")
    private final String description;

    @SerializedName("negative")
    private final String negative;

    @SerializedName("restore")
    private final List<String> restore;

    @SerializedName("subtitle")
    private final String subtitle;

    @SerializedName("title")
    private final String title;

    public AuthenticateParameters(String str, String str2, String str3, String str4, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.title = str;
        this.negative = str2;
        this.subtitle = str3;
        this.description = str4;
        this.restore = list;
    }

    public final boolean isEmpty() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{this.title, this.subtitle, this.description});
        boolean z = true;
        if ((listListOf instanceof Collection) && listListOf.isEmpty()) {
            z = false;
        } else {
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                if (((String) it.next()).length() == 0) {
                    break;
                }
            }
            z = false;
        }
        int i4 = IsEnabledMessage + 107;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.negative;
        String str3 = this.subtitle;
        String str4 = this.description;
        List<String> list = this.restore;
        StringBuilder sb = new StringBuilder("AuthenticateParameters(title=");
        sb.append(str);
        sb.append(", negative=");
        sb.append(str2);
        sb.append(", subtitle=");
        sb.append(str3);
        sb.append(", description=");
        sb.append(str4);
        sb.append(", restore=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.title.hashCode() * 31) + this.negative.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.description.hashCode()) * 31) + this.restore.hashCode();
        int i4 = IsEnabledMessage + 105;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSubtitle() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 29;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.subtitle;
            int i4 = 29 / 0;
        } else {
            str = this.subtitle;
        }
        int i5 = i2 + 105;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<String> getRestore() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.restore;
        }
        throw null;
    }

    public final String getNegative() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.negative;
        int i5 = i2 + 117;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.description;
        int i4 = i3 + 113;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 121;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        if (this == other) {
            int i5 = i2 + 81;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return true;
            }
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof AuthenticateParameters)) {
            int i6 = i2 + 119;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        AuthenticateParameters authenticateParameters = (AuthenticateParameters) other;
        if (!Intrinsics.areEqual(this.title, authenticateParameters.title) || !Intrinsics.areEqual(this.negative, authenticateParameters.negative)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.subtitle, authenticateParameters.subtitle)) {
            int i8 = IsEnabledMessage + 1;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.description, authenticateParameters.description)) {
            if (Intrinsics.areEqual(this.restore, authenticateParameters.restore)) {
                return true;
            }
            int i10 = IsEnabledMessage + 57;
            ColorUtils = i10 % 128;
            return i10 % 2 == 0;
        }
        int i11 = IsEnabledMessage + 39;
        ColorUtils = i11 % 128;
        if (i11 % 2 != 0) {
            return false;
        }
        obj.hashCode();
        throw null;
    }

    public final AuthenticateParameters copy(String title, String negative, String subtitle, String description, List<String> restore) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(negative, "");
        Intrinsics.checkNotNullParameter(subtitle, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(restore, "");
        AuthenticateParameters authenticateParameters = new AuthenticateParameters(title, negative, subtitle, description, restore);
        int i2 = ColorUtils + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return authenticateParameters;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<String> component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        List<String> list = this.restore;
        int i4 = i3 + 125;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 25;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 93;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 107;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.subtitle;
        int i5 = i2 + 107;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 19;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.negative;
        int i5 = i2 + 21;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 5;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 7;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AuthenticateParameters copy$default(AuthenticateParameters authenticateParameters, String str, String str2, String str3, String str4, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 9;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            str = authenticateParameters.title;
        }
        String str5 = str;
        if ((i & 2) != 0) {
            str2 = authenticateParameters.negative;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            int i5 = i4 + 55;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            str3 = authenticateParameters.subtitle;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = authenticateParameters.description;
            int i7 = i4 + 41;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            int i9 = i4 + 107;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            list = authenticateParameters.restore;
            int i11 = i4 + 25;
            ColorUtils = i11 % 128;
            if (i11 % 2 == 0) {
                int i12 = 3 / 3;
            }
        }
        return authenticateParameters.copy(str5, str6, str7, str8, list);
    }
}
