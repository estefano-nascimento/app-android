package br.com.xpinc.riskgenius.simulate.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ<\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR(\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/model/SimulateResultVO;", "", "", "state", "Lbr/com/xpinc/riskgenius/simulate/model/SimulateContentVO;", "content", "", "authorizePayload", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/riskgenius/simulate/model/SimulateContentVO;Ljava/util/Map;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/riskgenius/simulate/model/SimulateContentVO;", "component3", "()Ljava/util/Map;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/riskgenius/simulate/model/SimulateContentVO;Ljava/util/Map;)Lbr/com/xpinc/riskgenius/simulate/model/SimulateResultVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getState", "Lbr/com/xpinc/riskgenius/simulate/model/SimulateContentVO;", "getContent", "Ljava/util/Map;", "getAuthorizePayload"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SimulateResultVO {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Map<String, Object> authorizePayload;
    private final SimulateContentVO content;
    private final String state;

    public SimulateResultVO(String str, SimulateContentVO simulateContentVO, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(simulateContentVO, "");
        Intrinsics.checkNotNullParameter(map, "");
        this.state = str;
        this.content = simulateContentVO;
        this.authorizePayload = map;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.state;
        SimulateContentVO simulateContentVO = this.content;
        Map<String, Object> map = this.authorizePayload;
        StringBuilder sb = new StringBuilder("SimulateResultVO(state=");
        sb.append(str);
        sb.append(", content=");
        sb.append(simulateContentVO);
        sb.append(", authorizePayload=");
        sb.append(map);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        FlutterError = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (((this.state.hashCode() % 117) - this.content.hashCode()) + 106) / this.authorizePayload.hashCode() : (((this.state.hashCode() * 31) + this.content.hashCode()) * 31) + this.authorizePayload.hashCode();
        int i3 = IsEnabledMessage + 3;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getState() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.state;
        if (i3 != 0) {
            int i4 = 75 / 0;
        }
        return str;
    }

    public final SimulateContentVO getContent() {
        SimulateContentVO simulateContentVO;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            simulateContentVO = this.content;
            int i4 = 76 / 0;
        } else {
            simulateContentVO = this.content;
        }
        int i5 = i3 + 79;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return simulateContentVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Map<String, Object> getAuthorizePayload() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 123;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Map<String, Object> map = this.authorizePayload;
        int i5 = i2 + 19;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if ((!(r6 instanceof br.com.xpinc.riskgenius.simulate.model.SimulateResultVO)) == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r1 = r1 + 23;
        br.com.xpinc.riskgenius.simulate.model.SimulateResultVO.FlutterError = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
    
        r6 = (br.com.xpinc.riskgenius.simulate.model.SimulateResultVO) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.state, r6.state) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.content, r6.content) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        r6 = br.com.xpinc.riskgenius.simulate.model.SimulateResultVO.FlutterError + 111;
        br.com.xpinc.riskgenius.simulate.model.SimulateResultVO.IsEnabledMessage = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.authorizePayload, r6.authorizePayload) != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0051, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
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
            int r1 = br.com.xpinc.riskgenius.simulate.model.SimulateResultVO.IsEnabledMessage
            int r2 = r1 + 19
            int r3 = r2 % 128
            br.com.xpinc.riskgenius.simulate.model.SimulateResultVO.FlutterError = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L16
            r2 = 44
            int r2 = r2 / r4
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r3
        L19:
            boolean r2 = r6 instanceof br.com.xpinc.riskgenius.simulate.model.SimulateResultVO
            r2 = r2 ^ r3
            if (r2 == 0) goto L26
            int r1 = r1 + 23
            int r6 = r1 % 128
            br.com.xpinc.riskgenius.simulate.model.SimulateResultVO.FlutterError = r6
            int r1 = r1 % r0
            return r4
        L26:
            br.com.xpinc.riskgenius.simulate.model.SimulateResultVO r6 = (br.com.xpinc.riskgenius.simulate.model.SimulateResultVO) r6
            java.lang.String r1 = r5.state
            java.lang.String r2 = r6.state
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L33
            return r4
        L33:
            br.com.xpinc.riskgenius.simulate.model.SimulateContentVO r1 = r5.content
            br.com.xpinc.riskgenius.simulate.model.SimulateContentVO r2 = r6.content
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L47
            int r6 = br.com.xpinc.riskgenius.simulate.model.SimulateResultVO.FlutterError
            int r6 = r6 + 111
            int r1 = r6 % 128
            br.com.xpinc.riskgenius.simulate.model.SimulateResultVO.IsEnabledMessage = r1
            int r6 = r6 % r0
            return r4
        L47:
            java.util.Map<java.lang.String, java.lang.Object> r0 = r5.authorizePayload
            java.util.Map<java.lang.String, java.lang.Object> r6 = r6.authorizePayload
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 != 0) goto L52
            return r4
        L52:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.riskgenius.simulate.model.SimulateResultVO.equals(java.lang.Object):boolean");
    }

    public final SimulateResultVO copy(String state, SimulateContentVO content, Map<String, ? extends Object> authorizePayload) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(state, "");
        Intrinsics.checkNotNullParameter(content, "");
        Intrinsics.checkNotNullParameter(authorizePayload, "");
        SimulateResultVO simulateResultVO = new SimulateResultVO(state, content, authorizePayload);
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return simulateResultVO;
    }

    public final Map<String, Object> component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.authorizePayload;
        }
        throw null;
    }

    public final SimulateContentVO component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        SimulateContentVO simulateContentVO = this.content;
        int i4 = i3 + 95;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return simulateContentVO;
        }
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 3;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.state;
            int i4 = 35 / 0;
        } else {
            str = this.state;
        }
        int i5 = i2 + 25;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SimulateResultVO copy$default(SimulateResultVO simulateResultVO, String str, SimulateContentVO simulateContentVO, Map map, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 117;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                String str2 = simulateResultVO.state;
                throw null;
            }
            str = simulateResultVO.state;
        }
        if ((i & 2) != 0) {
            simulateContentVO = simulateResultVO.content;
            int i4 = FlutterError + 3;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        if ((i & 4) != 0) {
            map = simulateResultVO.authorizePayload;
            int i6 = IsEnabledMessage + 61;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
        return simulateResultVO.copy(str, simulateContentVO, map);
    }
}
