package br.com.xp.components.keyboard.model;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\b"}, d2 = {"Lbr/com/xp/components/keyboard/model/ListKeyRequest;", "", "", "", UserMetadata.KEYDATA_FILENAME, "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xp/components/keyboard/model/ListKeyRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getKeys"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ListKeyRequest {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final List<String> keys;

    public ListKeyRequest(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.keys = list;
    }

    public final String toString() {
        int i = 2 % 2;
        List<String> list = this.keys;
        StringBuilder sb = new StringBuilder("ListKeyRequest(keys=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.keys.hashCode();
        int i4 = ColorUtilsCompanion + 121;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<String> getKeys() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<String> list = this.keys;
        int i5 = i3 + 39;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListKeyRequest)) {
            int i2 = FlutterError + 9;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.keys, ((ListKeyRequest) other).keys)) {
            return true;
        }
        int i4 = FlutterError + 55;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final ListKeyRequest copy(List<String> keys) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(keys, "");
        ListKeyRequest listKeyRequest = new ListKeyRequest(keys);
        int i2 = FlutterError + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return listKeyRequest;
    }

    public final List<String> component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<String> list = this.keys;
        int i5 = i3 + 45;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ListKeyRequest copy$default(ListKeyRequest listKeyRequest, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 81;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            if (i3 % 2 == 0) {
                List<String> list2 = listKeyRequest.keys;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            list = listKeyRequest.keys;
            int i5 = i4 + 83;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        ListKeyRequest listKeyRequestCopy = listKeyRequest.copy(list);
        int i7 = ColorUtilsCompanion + 59;
        FlutterError = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 15 / 0;
        }
        return listKeyRequestCopy;
    }
}
