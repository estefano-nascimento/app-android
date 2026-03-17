package com.tencent.cloud.ai.network.okhttp3.internal.connection;

import com.tencent.cloud.ai.network.okhttp3.Call;
import com.tencent.cloud.ai.network.okhttp3.internal.connection.i;
import com.tencent.cloud.ai.network.okhttp3.m;
import com.tencent.cloud.ai.network.okhttp3.s;

/* JADX INFO: loaded from: classes10.dex */
public final class c {
    public static final /* synthetic */ boolean FlutterError = true;
    public s ArtificialStackFrames;
    public final com.tencent.cloud.ai.network.okhttp3.a ColorUtils;
    public final j ColorUtilsCompanion;
    public final f IsEnabledMessage;
    public final Call IsEnabledMessageCompanion;
    public final m Messages_gKt;
    public boolean ToggleMessage;
    public i.a ToggleMessageCompanion;
    public e WakelockPlusApi;
    public final i WakelockPlusApiCompanion;

    public c(j jVar, f fVar, com.tencent.cloud.ai.network.okhttp3.a aVar, Call call, m mVar) {
        this.ColorUtilsCompanion = jVar;
        this.IsEnabledMessage = fVar;
        this.ColorUtils = aVar;
        this.IsEnabledMessageCompanion = call;
        this.Messages_gKt = mVar;
        this.WakelockPlusApiCompanion = new i(aVar, fVar.ToggleMessage, call, mVar);
    }

    private boolean IsEnabledMessageCompanion() {
        e eVar = this.ColorUtilsCompanion.Messages_gKt;
        return eVar != null && eVar.WakelockPlusApiCompanionExternalSyntheticLambda0 == 0 && com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessageCompanion(eVar.FlutterError.FlutterError.ColorUtilsCompanion, this.ColorUtils.ColorUtilsCompanion);
    }

    public final boolean ColorUtils() {
        synchronized (this.IsEnabledMessage) {
            boolean z = true;
            if (this.ArtificialStackFrames != null) {
                return true;
            }
            if (IsEnabledMessageCompanion()) {
                this.ArtificialStackFrames = this.ColorUtilsCompanion.Messages_gKt.FlutterError;
                return true;
            }
            i.a aVar = this.ToggleMessageCompanion;
            if (aVar == null || aVar.ColorUtils >= aVar.IsEnabledMessageCompanion.size()) {
                i iVar = this.WakelockPlusApiCompanion;
                if (iVar.Messages_gKt >= iVar.IsEnabledMessageCompanion.size() && iVar.ToggleMessage.isEmpty()) {
                    z = false;
                }
            }
            return z;
        }
    }

    public final e IsEnabledMessage(int i, int i2, int i3, int i4, boolean z, boolean z2) throws Throwable {
        while (true) {
            e eVarIsEnabledMessage = IsEnabledMessage(i, i2, i3, i4, z);
            synchronized (this.IsEnabledMessage) {
                if (eVarIsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1 == 0 && eVarIsEnabledMessage.WakelockPlusApiCompanion == null) {
                    return eVarIsEnabledMessage;
                }
                if (eVarIsEnabledMessage.ColorUtilsCompanion(z2)) {
                    return eVarIsEnabledMessage;
                }
                eVarIsEnabledMessage.ColorUtils();
            }
        }
    }

    public final void IsEnabledMessage() {
        if (!FlutterError && Thread.holdsLock(this.IsEnabledMessage)) {
            throw new AssertionError();
        }
        synchronized (this.IsEnabledMessage) {
            this.ToggleMessage = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0210, code lost:
    
        r7.addAll(r5.ToggleMessage);
        r5.ToggleMessage.clear();
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x021a, code lost:
    
        r23.ToggleMessageCompanion = new com.tencent.cloud.ai.network.okhttp3.internal.connection.i.a(r7);
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x04a7, code lost:
    
        throw new java.io.IOException("TLS tunnel buffered too many bytes!");
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x06c6, code lost:
    
        r1 = r9.FlutterError;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x06cc, code lost:
    
        if (r1.FlutterError.ToggleMessageCompanion == null) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x06d6, code lost:
    
        if (r1.IsEnabledMessageCompanion.type() != java.net.Proxy.Type.HTTP) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x06da, code lost:
    
        if (r9.ColorUtils == null) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x06e9, code lost:
    
        throw new com.tencent.cloud.ai.network.okhttp3.internal.connection.h(new java.net.ProtocolException("Too many tunnel connections attempted: 21"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x06ec, code lost:
    
        if (r9.WakelockPlusApiCompanion == null) goto L316;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x06ee, code lost:
    
        r1 = r9.IsEnabledMessageCompanion;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x06f0, code lost:
    
        monitor-enter(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x06f1, code lost:
    
        r2 = r9.WakelockPlusApiCompanion;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x06f3, code lost:
    
        monitor-enter(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x06f4, code lost:
    
        r3 = r2.ICustomTabsCallbackStubProxy;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x06fa, code lost:
    
        if ((r3.FlutterError & 16) == 0) goto L303;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x06fc, code lost:
    
        r12 = r3.IsEnabledMessage[4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0702, code lost:
    
        r12 = Integer.MAX_VALUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x0705, code lost:
    
        monitor-exit(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x0706, code lost:
    
        r9.WakelockPlusApiCompanioncodec2 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0708, code lost:
    
        monitor-exit(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x0712, code lost:
    
        r2 = r23.IsEnabledMessage.ToggleMessage;
        r3 = r9.FlutterError;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x071a, code lost:
    
        monitor-enter(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x071b, code lost:
    
        r2.IsEnabledMessage.remove(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x0720, code lost:
    
        monitor-exit(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x0721, code lost:
    
        r2 = r23.IsEnabledMessage;
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x0723, code lost:
    
        monitor-enter(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x0725, code lost:
    
        r23.WakelockPlusApi = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x0734, code lost:
    
        if (r23.IsEnabledMessage.ColorUtils(r23.ColorUtils, r23.ColorUtilsCompanion, r22, true) == false) goto L326;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x0736, code lost:
    
        r9.WakelockPlusApiCodec = true;
        r8 = r9.ColorUtilsCompanion;
        r9 = r23.ColorUtilsCompanion.Messages_gKt;
        r23.ArtificialStackFrames = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x0741, code lost:
    
        r3 = r23.IsEnabledMessage;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x0745, code lost:
    
        if (com.tencent.cloud.ai.network.okhttp3.internal.connection.f.ColorUtils != false) goto L333;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x074b, code lost:
    
        if (java.lang.Thread.holdsLock(r3) == false) goto L331;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x0753, code lost:
    
        throw new java.lang.AssertionError();
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x0756, code lost:
    
        if (r3.ToggleMessageCompanion != false) goto L336;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x0758, code lost:
    
        r3.ToggleMessageCompanion = true;
        com.tencent.cloud.ai.network.okhttp3.internal.connection.f.FlutterError.execute(r3.IsEnabledMessageCompanion);
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x0762, code lost:
    
        r3.WakelockPlusApiCompanion.add(r9);
        r23.ColorUtilsCompanion.FlutterError(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x076c, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x076d, code lost:
    
        monitor-exit(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x076e, code lost:
    
        com.tencent.cloud.ai.network.okhttp3.internal.c.FlutterError(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x0771, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x020e, code lost:
    
        if (r7.isEmpty() == false) goto L101;
     */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x07d6 A[Catch: all -> 0x07dd, TryCatch #23 {all -> 0x07dd, blocks: (B:367:0x07d0, B:369:0x07d6, B:370:0x07db, B:371:0x07dc), top: B:458:0x07d0 }] */
    /* JADX WARN: Removed duplicated region for block: B:371:0x07dc A[Catch: all -> 0x07dd, TRY_LEAVE, TryCatch #23 {all -> 0x07dd, blocks: (B:367:0x07d0, B:369:0x07d6, B:370:0x07db, B:371:0x07dc), top: B:458:0x07d0 }] */
    /* JADX WARN: Removed duplicated region for block: B:449:0x07e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.tencent.cloud.ai.network.okhttp3.internal.connection.e IsEnabledMessage(int r24, int r25, int r26, int r27, boolean r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2184
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.cloud.ai.network.okhttp3.internal.connection.c.IsEnabledMessage(int, int, int, int, boolean):com.tencent.cloud.ai.network.okhttp3.internal.connection.e");
    }
}
