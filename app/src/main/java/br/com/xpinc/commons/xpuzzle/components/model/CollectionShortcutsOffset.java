package br.com.xpinc.commons.xpuzzle.components.model;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionShortcutsOffset;", "", "", TtmlNode.LEFT, TtmlNode.RIGHT, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionShortcutsOffset;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLeft", "getRight"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CollectionShortcutsOffset {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String left;
    private final String right;

    public CollectionShortcutsOffset(@JsonProperty(TtmlNode.LEFT) String str, @JsonProperty(TtmlNode.RIGHT) String str2) {
        this.left = str;
        this.right = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CollectionShortcutsOffset(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = FlutterError;
            int i3 = i2 + 47;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i4 = i2 + 77;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str = "";
        }
        if ((i & 2) != 0) {
            int i7 = 2 % 2;
            str2 = "";
        }
        this(str, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.left;
        String str2 = this.right;
        StringBuilder sb = new StringBuilder("CollectionShortcutsOffset(left=");
        sb.append(str);
        sb.append(", right=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.left;
        int iHashCode2 = 0;
        if (str == null) {
            int i2 = ColorUtilsCompanion + 21;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.right;
        if (str2 != null) {
            int i4 = ColorUtilsCompanion + 37;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = str2.hashCode();
        }
        return (iHashCode * 31) + iHashCode2;
    }

    public final String getRight() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.right;
        int i5 = i3 + 99;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getLeft() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 91;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.left;
        int i5 = i2 + 53;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 13 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectionShortcutsOffset)) {
            return false;
        }
        CollectionShortcutsOffset collectionShortcutsOffset = (CollectionShortcutsOffset) other;
        if (!Intrinsics.areEqual(this.left, collectionShortcutsOffset.left)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.right, collectionShortcutsOffset.right)) {
            int i2 = FlutterError + 57;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        int i4 = ColorUtilsCompanion + 89;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 76 / 0;
        }
        return true;
    }

    public final CollectionShortcutsOffset copy(@JsonProperty(TtmlNode.LEFT) String left, @JsonProperty(TtmlNode.RIGHT) String right) {
        int i = 2 % 2;
        CollectionShortcutsOffset collectionShortcutsOffset = new CollectionShortcutsOffset(left, right);
        int i2 = FlutterError + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return collectionShortcutsOffset;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.right;
        int i5 = i3 + 117;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.left;
        }
        throw null;
    }

    public static /* synthetic */ CollectionShortcutsOffset copy$default(CollectionShortcutsOffset collectionShortcutsOffset, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 55;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = collectionShortcutsOffset.left;
        }
        if ((i & 2) != 0) {
            str2 = collectionShortcutsOffset.right;
        }
        CollectionShortcutsOffset collectionShortcutsOffsetCopy = collectionShortcutsOffset.copy(str, str2);
        int i4 = ColorUtilsCompanion + 11;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return collectionShortcutsOffsetCopy;
    }

    public CollectionShortcutsOffset() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
