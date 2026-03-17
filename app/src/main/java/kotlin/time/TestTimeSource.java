package kotlin.time;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lkotlin/time/TestTimeSource;", "Lkotlin/time/AbstractLongTimeSource;", "<init>", "()V", "Lkotlin/time/Duration;", "duration", "", "overflow-LRDsOJo", "(J)V", "overflow", "plusAssign-LRDsOJo", "plusAssign", "", "read", "()J", "reading", "J"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TestTimeSource extends AbstractLongTimeSource {
    private long reading;

    public TestTimeSource() {
        super(DurationUnit.NANOSECONDS);
        markNow();
    }

    /* JADX INFO: renamed from: plusAssign-LRDsOJo, reason: not valid java name */
    public final void m3354plusAssignLRDsOJo(long duration) {
        long jM3264toLongimpl = Duration.m3264toLongimpl(duration, getUnit());
        if (((jM3264toLongimpl - 1) | 1) != Long.MAX_VALUE) {
            long j = this.reading;
            long j2 = j + jM3264toLongimpl;
            if ((jM3264toLongimpl ^ j) >= 0 && (j ^ j2) < 0) {
                m3353overflowLRDsOJo(duration);
            }
            this.reading = j2;
            return;
        }
        long jM3221divUwyO8pc = Duration.m3221divUwyO8pc(duration, 2);
        if ((1 | (Duration.m3264toLongimpl(jM3221divUwyO8pc, getUnit()) - 1)) != Long.MAX_VALUE) {
            long j3 = this.reading;
            try {
                m3354plusAssignLRDsOJo(jM3221divUwyO8pc);
                m3354plusAssignLRDsOJo(Duration.m3253minusLRDsOJo(duration, jM3221divUwyO8pc));
                return;
            } catch (IllegalStateException e) {
                this.reading = j3;
                throw e;
            }
        }
        m3353overflowLRDsOJo(duration);
    }

    /* JADX INFO: renamed from: overflow-LRDsOJo, reason: not valid java name */
    private final void m3353overflowLRDsOJo(long duration) {
        StringBuilder sb = new StringBuilder("TestTimeSource will overflow if its reading ");
        sb.append(this.reading);
        sb.append(DurationUnitKt.shortName(getUnit()));
        sb.append(" is advanced by ");
        sb.append((Object) Duration.m3267toStringimpl(duration));
        sb.append('.');
        throw new IllegalStateException(sb.toString());
    }

    @Override // kotlin.time.AbstractLongTimeSource
    /* JADX INFO: renamed from: read, reason: from getter */
    protected final long getReading() {
        return this.reading;
    }
}
