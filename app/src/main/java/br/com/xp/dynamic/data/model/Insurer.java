package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xp/dynamic/data/model/Insurer;", "", "", "id", "", "name", "document", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "copy", "(ILjava/lang/String;Ljava/lang/String;)Lbr/com/xp/dynamic/data/model/Insurer;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getId", "Ljava/lang/String;", "getName", "getDocument"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Insurer {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String document;
    private final int id;
    private final String name;

    public Insurer(int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.id = i;
        this.name = str;
        this.document = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.id;
        String str = this.name;
        String str2 = this.document;
        StringBuilder sb = new StringBuilder("Insurer(id=");
        sb.append(i2);
        sb.append(", name=");
        sb.append(str);
        sb.append(", document=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 53;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 71 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.id * 31) + this.name.hashCode()) * 31) + this.document.hashCode();
        int i4 = ColorUtils + 9;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.name;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = this.id;
        int i5 = i3 + 5;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final String getDocument() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.document;
        int i5 = i3 + 67;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 11;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Insurer)) {
            return false;
        }
        Insurer insurer = (Insurer) other;
        if (this.id != insurer.id) {
            int i5 = i2 + 7;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.name, insurer.name)) {
            return Intrinsics.areEqual(this.document, insurer.document);
        }
        int i7 = ColorUtils + 121;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final Insurer copy(int id, String name, String document) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(document, "");
        Insurer insurer = new Insurer(id, name, document);
        int i2 = FlutterError + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return insurer;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 113;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.document;
        int i4 = i2 + 59;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 113;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 103;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.id;
        if (i3 != 0) {
            int i5 = 70 / 0;
        }
        return i4;
    }

    public static /* synthetic */ Insurer copy$default(Insurer insurer, int i, String str, String str2, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = ColorUtils + 15;
        int i5 = i4 % 128;
        FlutterError = i5;
        Object obj2 = null;
        if (i4 % 2 != 0 ? (i2 & 1) != 0 : (i2 & 1) != 0) {
            int i6 = i5 + 25;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = insurer.id;
                obj2.hashCode();
                throw null;
            }
            i = insurer.id;
        }
        if ((i2 & 2) != 0) {
            int i8 = ColorUtils + 75;
            int i9 = i8 % 128;
            FlutterError = i9;
            if (i8 % 2 == 0) {
                String str3 = insurer.name;
                obj2.hashCode();
                throw null;
            }
            str = insurer.name;
            int i10 = i9 + 95;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
        }
        if ((i2 & 4) != 0) {
            str2 = insurer.document;
        }
        return insurer.copy(i, str, str2);
    }
}
