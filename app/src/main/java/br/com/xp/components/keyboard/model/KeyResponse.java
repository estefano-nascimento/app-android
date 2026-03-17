package br.com.xp.components.keyboard.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ.\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\nR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\f"}, d2 = {"Lbr/com/xp/components/keyboard/model/KeyResponse;", "", "", "id", "", "", "options", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xp/components/keyboard/model/KeyResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "Ljava/util/List;", "getOptions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class KeyResponse {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String id;
    private final List<Integer> options;

    public KeyResponse(String str, List<Integer> list) {
        this.id = str;
        this.options = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        List<Integer> list = this.options;
        StringBuilder sb = new StringBuilder("KeyResponse(id=");
        sb.append(str);
        sb.append(", options=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        String str = this.id;
        int iHashCode = 0;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        List<Integer> list = this.options;
        if (list != null) {
            int i2 = ColorUtilsCompanion + 113;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = list.hashCode();
            int i4 = ColorUtilsCompanion + 33;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = (iHashCode2 * 31) + iHashCode;
        int i7 = FlutterError + 37;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            return i6;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<Integer> getOptions() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<Integer> list = this.options;
        int i5 = i3 + 43;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 113;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 75;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 111;
            FlutterError = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof KeyResponse)) {
            return false;
        }
        KeyResponse keyResponse = (KeyResponse) other;
        if (!Intrinsics.areEqual(this.id, keyResponse.id)) {
            int i3 = FlutterError + 17;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.options, keyResponse.options)) {
            return true;
        }
        int i5 = ColorUtilsCompanion + 19;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final KeyResponse copy(String id, List<Integer> options) {
        int i = 2 % 2;
        KeyResponse keyResponse = new KeyResponse(id, options);
        int i2 = FlutterError + 49;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 55 / 0;
        }
        return keyResponse;
    }

    public final List<Integer> component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.options;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 85;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.id;
            int i4 = 46 / 0;
        } else {
            str = this.id;
        }
        int i5 = i2 + 57;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KeyResponse copy$default(KeyResponse keyResponse, String str, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = keyResponse.id;
            int i3 = ColorUtilsCompanion + 67;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 3 % 4;
            }
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError + 123;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                List<Integer> list2 = keyResponse.options;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            list = keyResponse.options;
        }
        KeyResponse keyResponseCopy = keyResponse.copy(str, list);
        int i6 = ColorUtilsCompanion + 23;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return keyResponseCopy;
    }
}
