package br.com.xpinc.acquisition.base.model.checkboxterm;

import br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J@\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001f\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b\b\u0010\u0011"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/checkboxterm/AcquisitionCheckboxTermDataResponse;", "", "Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;", "rules", "", "text", "linkText", "", "isChecked", "<init>", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "component1", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;", "component2", "()Ljava/lang/String;", "component3", "component4", "()Ljava/lang/Boolean;", "copy", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lbr/com/xpinc/acquisition/base/model/checkboxterm/AcquisitionCheckboxTermDataResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;", "getRules", "Ljava/lang/String;", "getText", "getLinkText", "Ljava/lang/Boolean;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionCheckboxTermDataResponse {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Boolean isChecked;
    private final String linkText;
    private final AcquisitionRulesResponse rules;
    private final String text;

    public AcquisitionCheckboxTermDataResponse(AcquisitionRulesResponse acquisitionRulesResponse, String str, String str2, Boolean bool) {
        this.rules = acquisitionRulesResponse;
        this.text = str;
        this.linkText = str2;
        this.isChecked = bool;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionCheckboxTermDataResponse(AcquisitionRulesResponse acquisitionRulesResponse, String str, String str2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 123;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            acquisitionRulesResponse = null;
        }
        str = (i & 2) != 0 ? null : str;
        if ((i & 4) != 0) {
            int i3 = IsEnabledMessageCompanion + 49;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            str2 = null;
        }
        this(acquisitionRulesResponse, str, str2, (i & 8) != 0 ? null : bool);
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionRulesResponse acquisitionRulesResponse = this.rules;
        String str = this.text;
        String str2 = this.linkText;
        Boolean bool = this.isChecked;
        StringBuilder sb = new StringBuilder("AcquisitionCheckboxTermDataResponse(rules=");
        sb.append(acquisitionRulesResponse);
        sb.append(", text=");
        sb.append(str);
        sb.append(", linkText=");
        sb.append(str2);
        sb.append(", isChecked=");
        sb.append(bool);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 84 / 0;
        }
        return string;
    }

    public final Boolean isChecked() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 87;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.isChecked;
        int i5 = i2 + 69;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 53 / 0;
        }
        return bool;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        AcquisitionRulesResponse acquisitionRulesResponse = this.rules;
        int i2 = 0;
        int iHashCode3 = acquisitionRulesResponse == null ? 0 : acquisitionRulesResponse.hashCode();
        String str = this.text;
        if (str == null) {
            int i3 = FlutterError + 99;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.linkText;
        if (str2 == null) {
            int i5 = FlutterError + 23;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        Boolean bool = this.isChecked;
        if (bool != null) {
            int i7 = FlutterError + 121;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            int iHashCode4 = bool.hashCode();
            if (i8 == 0) {
                int i9 = 67 / 0;
            }
            i2 = iHashCode4;
        }
        return (((((iHashCode3 * 31) + iHashCode) * 31) + iHashCode2) * 31) + i2;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 73;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.text;
        int i5 = i2 + 21;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 52 / 0;
        }
        return str;
    }

    public final AcquisitionRulesResponse getRules() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionRulesResponse acquisitionRulesResponse = this.rules;
        int i5 = i3 + 97;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 2 / 0;
        }
        return acquisitionRulesResponse;
    }

    public final String getLinkText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.linkText;
        int i5 = i3 + 41;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.acquisition.base.model.checkboxterm.AcquisitionCheckboxTermDataResponse) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r6 = (br.com.xpinc.acquisition.base.model.checkboxterm.AcquisitionCheckboxTermDataResponse) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.rules, r6.rules)) == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.text, r6.text) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
    
        r6 = br.com.xpinc.acquisition.base.model.checkboxterm.AcquisitionCheckboxTermDataResponse.IsEnabledMessageCompanion + 5;
        br.com.xpinc.acquisition.base.model.checkboxterm.AcquisitionCheckboxTermDataResponse.FlutterError = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.linkText, r6.linkText) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
    
        r6 = br.com.xpinc.acquisition.base.model.checkboxterm.AcquisitionCheckboxTermDataResponse.IsEnabledMessageCompanion + 107;
        br.com.xpinc.acquisition.base.model.checkboxterm.AcquisitionCheckboxTermDataResponse.FlutterError = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005b, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.isChecked, r6.isChecked) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005e, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005f, code lost:
    
        r2 = r2 + 29;
        br.com.xpinc.acquisition.base.model.checkboxterm.AcquisitionCheckboxTermDataResponse.FlutterError = r2 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0066, code lost:
    
        if ((r2 % 2) == 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.base.model.checkboxterm.AcquisitionCheckboxTermDataResponse.FlutterError
            int r1 = r1 + 7
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.model.checkboxterm.AcquisitionCheckboxTermDataResponse.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L16
            r1 = 92
            int r1 = r1 / r4
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r3
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.acquisition.base.model.checkboxterm.AcquisitionCheckboxTermDataResponse
            if (r1 == 0) goto L5f
            br.com.xpinc.acquisition.base.model.checkboxterm.AcquisitionCheckboxTermDataResponse r6 = (br.com.xpinc.acquisition.base.model.checkboxterm.AcquisitionCheckboxTermDataResponse) r6
            br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse r1 = r5.rules
            br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse r2 = r6.rules
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r1 = r1 ^ r3
            if (r1 == 0) goto L2b
            return r4
        L2b:
            java.lang.String r1 = r5.text
            java.lang.String r2 = r6.text
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L3f
            int r6 = br.com.xpinc.acquisition.base.model.checkboxterm.AcquisitionCheckboxTermDataResponse.IsEnabledMessageCompanion
            int r6 = r6 + 5
            int r1 = r6 % 128
            br.com.xpinc.acquisition.base.model.checkboxterm.AcquisitionCheckboxTermDataResponse.FlutterError = r1
            int r6 = r6 % r0
            return r4
        L3f:
            java.lang.String r1 = r5.linkText
            java.lang.String r2 = r6.linkText
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L53
            int r6 = br.com.xpinc.acquisition.base.model.checkboxterm.AcquisitionCheckboxTermDataResponse.IsEnabledMessageCompanion
            int r6 = r6 + 107
            int r1 = r6 % 128
            br.com.xpinc.acquisition.base.model.checkboxterm.AcquisitionCheckboxTermDataResponse.FlutterError = r1
            int r6 = r6 % r0
            return r4
        L53:
            java.lang.Boolean r0 = r5.isChecked
            java.lang.Boolean r6 = r6.isChecked
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 != 0) goto L5e
            return r4
        L5e:
            return r3
        L5f:
            int r2 = r2 + 29
            int r6 = r2 % 128
            br.com.xpinc.acquisition.base.model.checkboxterm.AcquisitionCheckboxTermDataResponse.FlutterError = r6
            int r2 = r2 % r0
            if (r2 == 0) goto L69
            goto L6a
        L69:
            r3 = r4
        L6a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.model.checkboxterm.AcquisitionCheckboxTermDataResponse.equals(java.lang.Object):boolean");
    }

    public final AcquisitionCheckboxTermDataResponse copy(AcquisitionRulesResponse rules, String text, String linkText, Boolean isChecked) {
        int i = 2 % 2;
        AcquisitionCheckboxTermDataResponse acquisitionCheckboxTermDataResponse = new AcquisitionCheckboxTermDataResponse(rules, text, linkText, isChecked);
        int i2 = IsEnabledMessageCompanion + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionCheckboxTermDataResponse;
    }

    public final Boolean component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Boolean bool = this.isChecked;
        int i5 = i3 + 41;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 75;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.linkText;
        int i4 = i2 + 3;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.text;
            int i4 = 74 / 0;
        } else {
            str = this.text;
        }
        int i5 = i3 + 125;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionRulesResponse component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 49;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionRulesResponse acquisitionRulesResponse = this.rules;
        int i5 = i2 + 87;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 86 / 0;
        }
        return acquisitionRulesResponse;
    }

    public static /* synthetic */ AcquisitionCheckboxTermDataResponse copy$default(AcquisitionCheckboxTermDataResponse acquisitionCheckboxTermDataResponse, AcquisitionRulesResponse acquisitionRulesResponse, String str, String str2, Boolean bool, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            acquisitionRulesResponse = acquisitionCheckboxTermDataResponse.rules;
        }
        if ((i & 2) != 0) {
            str = acquisitionCheckboxTermDataResponse.text;
        }
        if ((i & 4) != 0) {
            str2 = acquisitionCheckboxTermDataResponse.linkText;
        }
        if ((i & 8) != 0) {
            int i3 = FlutterError + 117;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            bool = acquisitionCheckboxTermDataResponse.isChecked;
        }
        AcquisitionCheckboxTermDataResponse acquisitionCheckboxTermDataResponseCopy = acquisitionCheckboxTermDataResponse.copy(acquisitionRulesResponse, str, str2, bool);
        int i5 = IsEnabledMessageCompanion + 13;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionCheckboxTermDataResponseCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public AcquisitionCheckboxTermDataResponse() {
        this(null, null, null, null, 15, null);
    }
}
