package br.com.xp.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001B)\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00018\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xp/dynamic/data/model/SimpleVO;", "", "", Constants.KEY, "title", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "()V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "getTitle", "Ljava/lang/Object;", "getValue", "()Ljava/lang/Object;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class SimpleVO {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final String key;
    private final String title;
    private final Object value;

    public SimpleVO(@JsonProperty(Constants.KEY) String str, @JsonProperty("title") String str2, @JsonProperty("value") Object obj) {
        Intrinsics.checkNotNullParameter(str, "");
        this.key = str;
        this.title = str2;
        this.value = obj;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SimpleVO(String str, String str2, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessageCompanion + 115;
            ColorUtils = i2 % 128;
            Object obj2 = null;
            if (i2 % 2 == 0) {
                obj2.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            str2 = null;
        }
        this(str, str2, obj);
    }

    public SimpleVO() {
        this("", "", null);
    }

    public boolean equals(Object other) {
        Class<?> cls;
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        Class<?> cls2 = getClass();
        Object obj = null;
        if (other != null) {
            int i2 = ColorUtils + 93;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            cls = other.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            int i4 = ColorUtils + 119;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        Intrinsics.checkNotNull(other, "");
        SimpleVO simpleVO = (SimpleVO) other;
        Object obj2 = this.value;
        if (obj2 == null) {
            return true;
        }
        int i6 = IsEnabledMessageCompanion + 121;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        Object obj3 = simpleVO.value;
        if (i7 != 0) {
            return obj2.equals(obj3);
        }
        obj2.equals(obj3);
        obj.hashCode();
        throw null;
    }

    public int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = this.value;
        if (obj == null) {
            return 0;
        }
        int iHashCode = obj.hashCode();
        int i4 = IsEnabledMessageCompanion + 47;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final Object getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Object obj = this.value;
        int i5 = i3 + 11;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return obj;
    }

    public final String getTitle() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.title;
            int i4 = 13 / 0;
        } else {
            str = this.title;
        }
        int i5 = i3 + 75;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getKey() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.key;
        int i4 = i3 + 77;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 78 / 0;
        }
        return str;
    }
}
