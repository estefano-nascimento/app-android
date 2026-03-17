package io.ktor.utils.io;

import com.appsflyer.AppsFlyerProperties;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004"}, d2 = {"Lio/ktor/utils/io/ReaderJob;", "Lkotlinx/coroutines/Job;", "Lio/ktor/utils/io/ByteWriteChannel;", "getChannel", "()Lio/ktor/utils/io/ByteWriteChannel;", AppsFlyerProperties.CHANNEL}, k = 1, mv = {1, 4, 1})
public interface ReaderJob extends Job {
    ByteWriteChannel getChannel();

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
    public static final class DefaultImpls {
        @Deprecated(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
        public static Job plus(ReaderJob readerJob, Job job) {
            Intrinsics.checkNotNullParameter(job, "");
            return Job.DefaultImpls.ColorUtilsCompanion(job);
        }

        public static CoroutineContext plus(ReaderJob readerJob, CoroutineContext coroutineContext) {
            Intrinsics.checkNotNullParameter(coroutineContext, "");
            return Job.DefaultImpls.ColorUtils(readerJob, coroutineContext);
        }

        public static CoroutineContext minusKey(ReaderJob readerJob, CoroutineContext.Key<?> key) {
            Intrinsics.checkNotNullParameter(key, "");
            return Job.DefaultImpls.ColorUtils(readerJob, key);
        }

        public static <E extends CoroutineContext.Element> E get(ReaderJob readerJob, CoroutineContext.Key<E> key) {
            Intrinsics.checkNotNullParameter(key, "");
            return (E) Job.DefaultImpls.IsEnabledMessageCompanion(readerJob, key);
        }

        public static <R> R fold(ReaderJob readerJob, R r, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            Intrinsics.checkNotNullParameter(function2, "");
            return (R) Job.DefaultImpls.ColorUtils(readerJob, r, function2);
        }
    }
}
