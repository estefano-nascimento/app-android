package br.com.xp.components.radio.model;

import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\rJ\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u000f"}, d2 = {"Lbr/com/xp/components/radio/model/RadioItem;", "", "", "title", "", "id", "", "selected", "<init>", "(Ljava/lang/String;IZ)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "()Z", "copy", "(Ljava/lang/String;IZ)Lbr/com/xp/components/radio/model/RadioItem;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getTitle", "I", "getId", "Z", "getSelected"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RadioItem {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final int id;
    private final boolean selected;
    private final String title;

    public RadioItem(String str, int i, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        this.id = i;
        this.selected = z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        int i2 = this.id;
        boolean z = this.selected;
        StringBuilder sb = new StringBuilder("RadioItem(title=");
        sb.append(str);
        sb.append(", id=");
        sb.append(i2);
        sb.append(", selected=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.title.hashCode();
        return i3 == 0 ? (((iHashCode % 67) % this.id) + 35) * ResponseStatus$$ExternalSyntheticBackport0.m(this.selected) : (((iHashCode * 31) + this.id) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.selected);
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 43;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 113;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 47 / 0;
        }
        return str;
    }

    public final boolean getSelected() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.selected;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = this.id;
        int i5 = i3 + 63;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xp.components.radio.model.RadioItem) == true) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        r6 = (br.com.xp.components.radio.model.RadioItem) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.title, r6.title) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        if (r5.id == r6.id) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0036, code lost:
    
        if (r5.selected == r6.selected) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0038, code lost:
    
        r6 = br.com.xp.components.radio.model.RadioItem.IsEnabledMessage + 69;
        br.com.xp.components.radio.model.RadioItem.ColorUtilsCompanion = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0041, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0042, code lost:
    
        r6 = br.com.xp.components.radio.model.RadioItem.ColorUtilsCompanion + 21;
        br.com.xp.components.radio.model.RadioItem.IsEnabledMessage = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
    
        if ((r6 % 2) == 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004e, code lost:
    
        r6 = null;
        r6.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:
    
        throw null;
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
            int r1 = br.com.xp.components.radio.model.RadioItem.IsEnabledMessage
            int r1 = r1 + 103
            int r2 = r1 % 128
            br.com.xp.components.radio.model.RadioItem.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L16
            r1 = 18
            int r1 = r1 / r3
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r2
        L19:
            boolean r1 = r6 instanceof br.com.xp.components.radio.model.RadioItem
            if (r1 == r2) goto L1e
            return r3
        L1e:
            br.com.xp.components.radio.model.RadioItem r6 = (br.com.xp.components.radio.model.RadioItem) r6
            java.lang.String r1 = r5.title
            java.lang.String r4 = r6.title
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L2b
            return r3
        L2b:
            int r1 = r5.id
            int r4 = r6.id
            if (r1 == r4) goto L32
            return r3
        L32:
            boolean r1 = r5.selected
            boolean r6 = r6.selected
            if (r1 == r6) goto L42
            int r6 = br.com.xp.components.radio.model.RadioItem.IsEnabledMessage
            int r6 = r6 + 69
            int r1 = r6 % 128
            br.com.xp.components.radio.model.RadioItem.ColorUtilsCompanion = r1
            int r6 = r6 % r0
            return r3
        L42:
            int r6 = br.com.xp.components.radio.model.RadioItem.ColorUtilsCompanion
            int r6 = r6 + 21
            int r1 = r6 % 128
            br.com.xp.components.radio.model.RadioItem.IsEnabledMessage = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L4e
            return r2
        L4e:
            r6 = 0
            r6.hashCode()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.radio.model.RadioItem.equals(java.lang.Object):boolean");
    }

    public final RadioItem copy(String title, int id, boolean selected) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        RadioItem radioItem = new RadioItem(title, id, selected);
        int i2 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return radioItem;
        }
        throw null;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.selected;
        int i5 = i3 + 59;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 69;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.id;
        int i6 = i2 + 45;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 101;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ RadioItem copy$default(RadioItem radioItem, String str, int i, boolean z, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = ColorUtilsCompanion + 27;
        int i5 = i4 % 128;
        IsEnabledMessage = i5;
        int i6 = i4 % 2;
        if ((i2 & 1) != 0) {
            str = radioItem.title;
        }
        if ((i2 & 2) != 0) {
            int i7 = i5 + 57;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = radioItem.id;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            i = radioItem.id;
        }
        if ((i2 & 4) != 0) {
            z = radioItem.selected;
        }
        RadioItem radioItemCopy = radioItem.copy(str, i, z);
        int i9 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i9 % 128;
        int i10 = i9 % 2;
        return radioItemCopy;
    }
}
