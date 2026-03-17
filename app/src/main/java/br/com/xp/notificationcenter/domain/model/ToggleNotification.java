package br.com.xp.notificationcenter.domain.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xp/notificationcenter/domain/model/ToggleNotification;", "", "", "block", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xp/notificationcenter/domain/model/ToggleNotification;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getBlock"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToggleNotification {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final boolean block;

    public ToggleNotification(@Json(name = "Block") boolean z) {
        this.block = z;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.block;
        StringBuilder sb = new StringBuilder("ToggleNotification(block=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.block;
        if (i3 == 0) {
            return UByte$$ExternalSyntheticBackport0.m(z);
        }
        UByte$$ExternalSyntheticBackport0.m(z);
        throw null;
    }

    public final boolean getBlock() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        boolean z = this.block;
        int i4 = i3 + 115;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 68 / 0;
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if ((r6 instanceof br.com.xp.notificationcenter.domain.model.ToggleNotification) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
    
        if (r5.block == ((br.com.xp.notificationcenter.domain.model.ToggleNotification) r6).block) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0031, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r2 = r2 + 49;
        br.com.xp.notificationcenter.domain.model.ToggleNotification.FlutterError = r2 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        if ((r2 % 2) != 0) goto L19;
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
            int r1 = br.com.xp.notificationcenter.domain.model.ToggleNotification.FlutterError
            int r1 = r1 + 35
            int r2 = r1 % 128
            br.com.xp.notificationcenter.domain.model.ToggleNotification.IsEnabledMessage = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L16
            r1 = 12
            int r1 = r1 / r4
            if (r5 != r6) goto L23
            goto L18
        L16:
            if (r5 != r6) goto L23
        L18:
            int r2 = r2 + 49
            int r6 = r2 % 128
            br.com.xp.notificationcenter.domain.model.ToggleNotification.FlutterError = r6
            int r2 = r2 % r0
            if (r2 != 0) goto L22
            r3 = r4
        L22:
            return r3
        L23:
            boolean r0 = r6 instanceof br.com.xp.notificationcenter.domain.model.ToggleNotification
            if (r0 != 0) goto L28
            return r4
        L28:
            br.com.xp.notificationcenter.domain.model.ToggleNotification r6 = (br.com.xp.notificationcenter.domain.model.ToggleNotification) r6
            boolean r0 = r5.block
            boolean r6 = r6.block
            if (r0 == r6) goto L31
            return r4
        L31:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.notificationcenter.domain.model.ToggleNotification.equals(java.lang.Object):boolean");
    }

    public final ToggleNotification copy(@Json(name = "Block") boolean block) {
        int i = 2 % 2;
        ToggleNotification toggleNotification = new ToggleNotification(block);
        int i2 = FlutterError + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return toggleNotification;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.block;
        if (i3 == 0) {
            int i4 = 31 / 0;
        }
        return z;
    }

    public static /* synthetic */ ToggleNotification copy$default(ToggleNotification toggleNotification, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 125;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            z = toggleNotification.block;
        }
        ToggleNotification toggleNotificationCopy = toggleNotification.copy(z);
        int i5 = FlutterError + 31;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return toggleNotificationCopy;
        }
        throw null;
    }
}
