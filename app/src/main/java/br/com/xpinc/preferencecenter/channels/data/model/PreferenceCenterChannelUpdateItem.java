package br.com.xpinc.preferencecenter.channels.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\tR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0005\u0010\u000b"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannelUpdateItem;", "", "", "id", "", "isEnabled", "<init>", "(Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "copy", "(Ljava/lang/String;Z)Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannelUpdateItem;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PreferenceCenterChannelUpdateItem {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String id;
    private final boolean isEnabled;

    public PreferenceCenterChannelUpdateItem(String str, boolean z) {
        this.id = str;
        this.isEnabled = z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        boolean z = this.isEnabled;
        StringBuilder sb = new StringBuilder("PreferenceCenterChannelUpdateItem(id=");
        sb.append(str);
        sb.append(", isEnabled=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 41 / 0;
        }
        return string;
    }

    public final boolean isEnabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 37;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isEnabled;
        int i5 = i2 + 19;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027 A[PHI: r2
      0x0027: PHI (r2v4 java.lang.String) = (r2v2 java.lang.String), (r2v5 java.lang.String) binds: [B:8:0x0019, B:5:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannelUpdateItem.IsEnabledMessage
            int r2 = r1 + 1
            int r3 = r2 % 128
            br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannelUpdateItem.FlutterError = r3
            int r2 = r2 % r0
            r3 = 0
            if (r2 == 0) goto L17
            java.lang.String r2 = r5.id
            r4 = 74
            int r4 = r4 / r3
            if (r2 != 0) goto L27
            goto L1b
        L17:
            java.lang.String r2 = r5.id
            if (r2 != 0) goto L27
        L1b:
            int r1 = r1 + 27
            int r2 = r1 % 128
            br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannelUpdateItem.FlutterError = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L2b
            r0 = 4
            int r0 = r0 / r0
            goto L2b
        L27:
            int r3 = r2.hashCode()
        L2b:
            int r3 = r3 * 31
            boolean r0 = r5.isEnabled
            int r0 = kotlin.UByte$$ExternalSyntheticBackport0.m(r0)
            int r3 = r3 + r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannelUpdateItem.hashCode():int");
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.id;
        if (i3 == 0) {
            int i4 = 84 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 109;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof PreferenceCenterChannelUpdateItem)) {
            return false;
        }
        PreferenceCenterChannelUpdateItem preferenceCenterChannelUpdateItem = (PreferenceCenterChannelUpdateItem) other;
        if (!Intrinsics.areEqual(this.id, preferenceCenterChannelUpdateItem.id)) {
            return false;
        }
        if (this.isEnabled == preferenceCenterChannelUpdateItem.isEnabled) {
            return true;
        }
        int i4 = IsEnabledMessage + 93;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final PreferenceCenterChannelUpdateItem copy(String id, boolean isEnabled) {
        int i = 2 % 2;
        PreferenceCenterChannelUpdateItem preferenceCenterChannelUpdateItem = new PreferenceCenterChannelUpdateItem(id, isEnabled);
        int i2 = IsEnabledMessage + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return preferenceCenterChannelUpdateItem;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.isEnabled;
        int i5 = i3 + 29;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 46 / 0;
        }
        return z;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 87;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PreferenceCenterChannelUpdateItem copy$default(PreferenceCenterChannelUpdateItem preferenceCenterChannelUpdateItem, String str, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 35;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 83;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                str = preferenceCenterChannelUpdateItem.id;
                int i7 = 52 / 0;
            } else {
                str = preferenceCenterChannelUpdateItem.id;
            }
            int i8 = i4 + 21;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
        }
        if ((i & 2) != 0) {
            int i10 = IsEnabledMessage + 55;
            FlutterError = i10 % 128;
            if (i10 % 2 != 0) {
                boolean z2 = preferenceCenterChannelUpdateItem.isEnabled;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            z = preferenceCenterChannelUpdateItem.isEnabled;
        }
        return preferenceCenterChannelUpdateItem.copy(str, z);
    }
}
