package br.com.xpinc.global.customeradditionalquestions.components.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormOptionVO;", "", "", "id", "text", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/global/customeradditionalquestions/components/model/FormOptionVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "getText", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FormOptionVO {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String id;
    private final String text;
    private final String value;

    public FormOptionVO(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.id = str;
        this.text = str2;
        this.value = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.text;
        String str3 = this.value;
        StringBuilder sb = new StringBuilder("FormOptionVO(id=");
        sb.append(str);
        sb.append(", text=");
        sb.append(str2);
        sb.append(", value=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.id.hashCode() * 31) + this.text.hashCode()) * 31) + this.value.hashCode();
        int i4 = FlutterError + 97;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.value;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 87;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.text;
        int i5 = i2 + 25;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 43 / 0;
        }
        return str;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 93;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 5;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 9 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 35;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof FormOptionVO)) {
            int i3 = FlutterError + 115;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        FormOptionVO formOptionVO = (FormOptionVO) other;
        if (!Intrinsics.areEqual(this.id, formOptionVO.id) || !Intrinsics.areEqual(this.text, formOptionVO.text) || !Intrinsics.areEqual(this.value, formOptionVO.value)) {
            return false;
        }
        int i5 = FlutterError + 65;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    public final FormOptionVO copy(String id, String text, String value) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(text, "");
        Intrinsics.checkNotNullParameter(value, "");
        FormOptionVO formOptionVO = new FormOptionVO(id, text, value);
        int i2 = IsEnabledMessageCompanion + 113;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return formOptionVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 9 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.text;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 103;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ FormOptionVO copy$default(FormOptionVO formOptionVO, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = formOptionVO.id;
            int i3 = IsEnabledMessageCompanion + 27;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError + 31;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            str2 = formOptionVO.text;
        }
        if ((i & 4) != 0) {
            int i7 = FlutterError + 57;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                String str4 = formOptionVO.value;
                throw null;
            }
            str3 = formOptionVO.value;
        }
        FormOptionVO formOptionVOCopy = formOptionVO.copy(str, str2, str3);
        int i8 = IsEnabledMessageCompanion + 109;
        FlutterError = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 30 / 0;
        }
        return formOptionVOCopy;
    }
}
