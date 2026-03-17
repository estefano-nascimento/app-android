package br.com.xpinc.commons.biometric.model;

import com.squareup.moshi.Json;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JJ\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\u000e\b\u0003\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\fR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0011R\u0011\u0010#\u001a\u00020\u00158G¢\u0006\u0006\u001a\u0004\b#\u0010$"}, d2 = {"Lbr/com/xpinc/commons/biometric/model/AuthenticateParameters;", "", "", "title", "negative", "subtitle", "description", "", "restore", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/commons/biometric/model/AuthenticateParameters;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getNegative", "getSubtitle", "getDescription", "Ljava/util/List;", "getRestore", "isEmpty", "()Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AuthenticateParameters {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final String description;
    private final String negative;
    private final List<String> restore;
    private final String subtitle;
    private final String title;

    public AuthenticateParameters(@Json(name = "title") String str, @Json(name = "negative") String str2, @Json(name = "subtitle") String str3, @Json(name = "description") String str4, @Json(name = "restore") List<String> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.title = str;
        this.negative = str2;
        this.subtitle = str3;
        this.description = str4;
        this.restore = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AuthenticateParameters(String str, String str2, String str3, String str4, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 25;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i4 = i2 + 9;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str3 = "";
        }
        this(str, str2, str3, str4, list);
    }

    public final boolean isEmpty() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{this.title, this.description});
        if (listListOf instanceof Collection) {
            int i4 = FlutterError + 71;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (listListOf.isEmpty()) {
                return false;
            }
        }
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            int i6 = FlutterError + 123;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                ((String) it.next()).length();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (((String) it.next()).length() == 0) {
                return true;
            }
        }
        return false;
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
        int i2 = ColorUtilsCompanion + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.title.hashCode();
        int iHashCode3 = this.negative.hashCode();
        String str = this.subtitle;
        if (str == null) {
            int i4 = FlutterError + 5;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int iHashCode4 = (((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode) * 31) + this.description.hashCode()) * 31) + this.restore.hashCode();
        int i6 = ColorUtilsCompanion + 57;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 92 / 0;
        }
        return iHashCode4;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.subtitle;
        int i5 = i3 + 107;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<String> getRestore() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 49;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.restore;
        int i5 = i2 + 85;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String getNegative() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 107;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.negative;
        int i5 = i2 + 91;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 81 / 0;
        }
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 31;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.description;
        int i4 = i2 + 99;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 17;
            FlutterError = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof AuthenticateParameters)) {
            return false;
        }
        AuthenticateParameters authenticateParameters = (AuthenticateParameters) other;
        if (!Intrinsics.areEqual(this.title, authenticateParameters.title) || !Intrinsics.areEqual(this.negative, authenticateParameters.negative)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.subtitle, authenticateParameters.subtitle)) {
            int i3 = FlutterError + 57;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.description, authenticateParameters.description)) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.restore, authenticateParameters.restore))) {
            return true;
        }
        int i5 = FlutterError + 21;
        ColorUtilsCompanion = i5 % 128;
        return i5 % 2 != 0;
    }

    public final AuthenticateParameters copy(@Json(name = "title") String title, @Json(name = "negative") String negative, @Json(name = "subtitle") String subtitle, @Json(name = "description") String description, @Json(name = "restore") List<String> restore) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(negative, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(restore, "");
        AuthenticateParameters authenticateParameters = new AuthenticateParameters(title, negative, subtitle, description, restore);
        int i2 = FlutterError + 43;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return authenticateParameters;
        }
        throw null;
    }

    public final List<String> component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.restore;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 81;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.subtitle;
        if (i3 != 0) {
            int i4 = 94 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.negative;
        int i4 = i3 + 83;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 109;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 103;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AuthenticateParameters copy$default(AuthenticateParameters authenticateParameters, String str, String str2, String str3, String str4, List list, int i, Object obj) {
        List<String> list2;
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 47;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = authenticateParameters.title;
        }
        String str5 = str;
        if ((i & 2) != 0) {
            str2 = authenticateParameters.negative;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = authenticateParameters.subtitle;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            int i6 = i3 + 57;
            int i7 = i6 % 128;
            ColorUtilsCompanion = i7;
            int i8 = i6 % 2;
            str4 = authenticateParameters.description;
            int i9 = i7 + 47;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            int i11 = FlutterError + 99;
            int i12 = i11 % 128;
            ColorUtilsCompanion = i12;
            if (i11 % 2 != 0) {
                list2 = authenticateParameters.restore;
                int i13 = 96 / 0;
            } else {
                list2 = authenticateParameters.restore;
            }
            list = list2;
            int i14 = i12 + 101;
            FlutterError = i14 % 128;
            if (i14 % 2 == 0) {
                int i15 = 5 / 2;
            }
        }
        return authenticateParameters.copy(str5, str6, str7, str8, list);
    }
}
