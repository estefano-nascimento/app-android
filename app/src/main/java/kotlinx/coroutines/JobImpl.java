package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000b\u001a\u00020\u00078\u0011X\u0090\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\tR\u0014\u0010\u0011\u001a\u00020\u00078QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\t"}, d2 = {"Lkotlinx/coroutines/JobImpl;", "Lkotlinx/coroutines/JobSupport;", "Lkotlinx/coroutines/CompletableJob;", "Lkotlinx/coroutines/Job;", "p0", "<init>", "(Lkotlinx/coroutines/Job;)V", "", "IsEnabledMessage", "()Z", "", "IsEnabledMessageCompanion", "(Ljava/lang/Throwable;)Z", "ColorUtilsCompanion", "Z", "U_", "S_", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class JobImpl extends JobSupport implements CompletableJob {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean IsEnabledMessageCompanion;

    @Override // kotlinx.coroutines.JobSupport
    public final boolean S_() {
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043 A[EDGE_INSN: B:25:0x0043->B:26:0x0044 BREAK  A[LOOP:0: B:12:0x0023->B:33:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public JobImpl(kotlinx.coroutines.Job r5) {
        /*
            r4 = this;
            r0 = 1
            r4.<init>(r0)
            r4.ColorUtils(r5)
            kotlinx.coroutines.ChildHandle r5 = r4.Z_()
            boolean r1 = r5 instanceof kotlinx.coroutines.ChildHandleNode
            r2 = 0
            if (r1 == 0) goto L13
            kotlinx.coroutines.ChildHandleNode r5 = (kotlinx.coroutines.ChildHandleNode) r5
            goto L14
        L13:
            r5 = r2
        L14:
            if (r5 == 0) goto L43
            kotlinx.coroutines.JobSupport r5 = r5.IsEnabledMessage
            java.lang.String r1 = ""
            if (r5 == 0) goto L1d
            goto L21
        L1d:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r5 = r2
        L21:
            if (r5 == 0) goto L43
        L23:
            boolean r3 = r5.getIsEnabledMessageCompanion()
            if (r3 == 0) goto L2a
            goto L44
        L2a:
            kotlinx.coroutines.ChildHandle r5 = r5.Z_()
            boolean r3 = r5 instanceof kotlinx.coroutines.ChildHandleNode
            if (r3 == 0) goto L35
            kotlinx.coroutines.ChildHandleNode r5 = (kotlinx.coroutines.ChildHandleNode) r5
            goto L36
        L35:
            r5 = r2
        L36:
            if (r5 == 0) goto L43
            kotlinx.coroutines.JobSupport r5 = r5.IsEnabledMessage
            if (r5 == 0) goto L3d
            goto L41
        L3d:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r5 = r2
        L41:
            if (r5 != 0) goto L23
        L43:
            r0 = 0
        L44:
            r4.IsEnabledMessageCompanion = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobImpl.<init>(kotlinx.coroutines.Job):void");
    }

    @Override // kotlinx.coroutines.CompletableJob
    public final boolean IsEnabledMessage() {
        return ToggleMessageCompanion(Unit.INSTANCE);
    }

    @Override // kotlinx.coroutines.CompletableJob
    public final boolean IsEnabledMessageCompanion(Throwable p0) {
        return ToggleMessageCompanion(new CompletedExceptionally(p0));
    }

    @Override // kotlinx.coroutines.JobSupport
    /* JADX INFO: renamed from: U_, reason: from getter */
    public final boolean getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
